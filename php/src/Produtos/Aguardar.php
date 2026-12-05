<?php

declare(strict_types=1);

namespace Ppid\Sdk\Produtos;

use Microsoft\Kiota\Http\Middleware\Options\HeadersInspectionHandlerOption;
use Ppid\Sdk\Nucleo\PrazoOption;
use Ppid\Sdk\Nucleo\Relogio;
use Ppid\Sdk\Nucleo\RetryAfter;
use Ppid\Sdk\PpidError;
use Ppid\Sdk\PpidTempoEsgotado;
use Ppid\Sdk\RastroSemArgumentos;

/**
 * Esperas das fachadas: o laço dos `aguardar` e a espera pela propagação da operação do Core ao KYC.
 *
 * @internal
 */
final class Aguardar
{
    /** Intervalo entre leituras quando o servidor não manda `Retry-After`. */
    public const INTERVALO_PADRAO_MS = 2_000;

    /** Tempo extra da última leitura, feita quando o prazo já acabou. */
    public const FOLGA_LEITURA_FINAL_MS = 1_000;

    /** Primeira espera da propagação; dobra a cada repetição até {@see ESPERA_MAXIMA_PROPAGACAO_MS}. */
    public const ESPERA_INICIAL_PROPAGACAO_MS = 250;

    public const ESPERA_MAXIMA_PROPAGACAO_MS = 2_000;

    /**
     * Lê até `$pronto` ser verdadeiro. Entre leituras espera o `Retry-After` (senão 2 s), sem passar do prazo; a última
     * leitura acontece no prazo. Cada leitura é limitada pelo que resta do prazo (a final ganha uma folga curta).
     * Prazo vencido sem resultado final ⇒ {@see PpidTempoEsgotado} com o id da operação.
     *
     * @template T of object
     * @param callable(list<\Microsoft\Kiota\Abstractions\RequestOption>): (T|null) $ler leitura pela API Kiota, com as opções dadas
     * @param callable(T): bool $pronto
     * @param (callable(): ?int)|null $propagacao fim da janela de propagação do id (criado por este cliente), ou `null`:
     *        enquanto houver, um 404 `RESOURCE_NOT_FOUND` é "a operação ainda não chegou ao KYC" e a leitura é repetida
     * @return T
     */
    public static function executar(callable $ler, callable $pronto, int $prazoMs, string $operacaoId, Relogio $relogio, string $operacao, ?callable $propagacao = null): object
    {
        if ($prazoMs < 0) {
            throw new \InvalidArgumentException('O prazo não pode ser negativo.');
        }
        $limite = $relogio->agora() + $prazoMs;
        $repeticoesPropagacao = 0;
        while (true) {
            $restanteLeitura = $limite - $relogio->agora();
            $prazoLeitura = new PrazoOption($relogio->agora() + ($restanteLeitura > 0 ? $restanteLeitura : self::FOLGA_LEITURA_FINAL_MS));
            $inspecao = new HeadersInspectionHandlerOption(true);
            try {
                $valor = $ler([$inspecao, $prazoLeitura]);
            } catch (PpidError $erro) {
                if ($prazoLeitura->esgotado()) {
                    throw new PpidTempoEsgotado($operacaoId, $prazoMs);
                }
                $fimPropagacao = self::naoEncontrado($erro) && $propagacao !== null ? $propagacao() : null;
                if ($fimPropagacao === null) {
                    throw $erro;
                }
                $restantePrazo = $limite - $relogio->agora();
                if ($restantePrazo <= 0) {
                    throw new PpidTempoEsgotado($operacaoId, $prazoMs);
                }
                $relogio->dormir(min(self::esperaPropagacao($repeticoesPropagacao), $fimPropagacao - $relogio->agora(), $restantePrazo));
                $repeticoesPropagacao += 1;
                continue;
            }
            if ($valor === null) {
                throw new PpidError(0, 'RESPOSTA_VAZIA', 'Resposta vazia', "A API não devolveu corpo na leitura de $operacao.");
            }
            if ($pronto($valor)) {
                return $valor;
            }
            $restante = $limite - $relogio->agora();
            if ($restante <= 0) {
                throw new PpidTempoEsgotado($operacaoId, $prazoMs);
            }
            $bruto = $inspecao->getResponseHeaders()->get('retry-after')[0] ?? null;
            $espera = RetryAfter::ler($bruto, $relogio->agora()) ?? self::INTERVALO_PADRAO_MS;
            $relogio->dormir(min($espera, $restante));
        }
    }

    /** Espera antes da repetição `n` (a partir de 0): 250, 500, 1000, 2000, 2000… (sem jitter). */
    public static function esperaPropagacao(int $n): int
    {
        return min(self::ESPERA_MAXIMA_PROPAGACAO_MS, self::ESPERA_INICIAL_PROPAGACAO_MS * 2 ** min($n, 10));
    }

    /** 409 `OPERATION_NOT_READY`: o KYC ainda não conhece a operação; o envio não foi aceito e pode ser repetido. */
    public static function naoPronta(\Throwable $erro): bool
    {
        return $erro instanceof PpidError && $erro->status === 409 && $erro->code === 'OPERATION_NOT_READY';
    }

    /** 404 `RESOURCE_NOT_FOUND` (do serviço): a operação ainda não chegou ao KYC. Outro 404 (rota, gateway) não conta. */
    public static function naoEncontrado(\Throwable $erro): bool
    {
        return $erro instanceof PpidError && $erro->status === 404 && $erro->code === 'RESOURCE_NOT_FOUND';
    }

    /**
     * Fim da espera pela chegada da operação no envio da imagem: o menor entre o prazo informado e a janela de 15 s,
     * contado de `$agora`.
     */
    public static function limiteEnvio(int $agora, ?int $prazoMs): int
    {
        return $agora + min($prazoMs ?? IdsRecentes::JANELA_PROPAGACAO_MS, IdsRecentes::JANELA_PROPAGACAO_MS);
    }

    /**
     * Chama `$fn` e, enquanto o erro for `$repetir($erro)`, espera o backoff e chama de novo, até `$limite` (instante do
     * relógio). A última tentativa acontece no limite; depois disso sobe o último erro.
     *
     * @template T
     * @param callable(): T $fn
     * @param callable(\Throwable): bool $repetir
     * @return T
     */
    public static function repetirDurantePropagacao(callable $fn, callable $repetir, int $limite, Relogio $relogio): mixed
    {
        for ($n = 0; ; $n += 1) {
            try {
                return $fn();
            } catch (\Throwable $erro) {
                // O rastro levaria o `$fn` (closure com o uploadToken) como argumento: sai sem os argumentos.
                if (!$repetir($erro)) {
                    RastroSemArgumentos::limpar($erro);
                    throw $erro;
                }
                $restante = $limite - $relogio->agora();
                if ($restante <= 0) {
                    RastroSemArgumentos::limpar($erro);
                    throw $erro;
                }
                $relogio->dormir(min(self::esperaPropagacao($n), $restante));
            }
        }
    }

    /**
     * Leitura de uma operação: 404 de um id criado aqui, dentro da janela, é repetido; id desconhecido sobe na hora.
     *
     * @template T
     * @param callable(): T $fn
     * @return T
     */
    public static function lerDurantePropagacao(callable $fn, IdsRecentes $recentes, string $id, Relogio $relogio): mixed
    {
        $limite = $recentes->limite($id);
        if ($limite === null) {
            return $fn();
        }
        return self::repetirDurantePropagacao($fn, self::naoEncontrado(...), $limite, $relogio);
    }
}
