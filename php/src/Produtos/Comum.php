<?php

declare(strict_types=1);

namespace Ppid\Sdk\Produtos;

use Ppid\Sdk\Nucleo\NucleoInterno;
use Ppid\Sdk\PpidError;
use Ppid\Sdk\RastroSemArgumentos;
use Psr\Http\Message\StreamInterface;

/**
 * Utilidades das fachadas de produto.
 *
 * @internal
 */
final class Comum
{
    /** Tempo máximo sem chegar nenhum byte do PDF depois dos cabeçalhos (o corpo, em si, não tem prazo total). */
    public const INATIVIDADE_PDF_S = 300;

    /**
     * Cabeçalhos opcionais das criações: `Idempotency-Key` e `X-Sandbox-Scenario`.
     *
     * @return array<string, string>
     */
    public static function cabecalhosCriacao(?string $chaveIdempotencia, ?string $cenarioSandbox): array
    {
        $cabecalhos = [];
        if ($chaveIdempotencia !== null && $chaveIdempotencia !== '') {
            $cabecalhos['Idempotency-Key'] = $chaveIdempotencia;
        }
        if ($cenarioSandbox !== null && $cenarioSandbox !== '') {
            $cabecalhos['X-Sandbox-Scenario'] = $cenarioSandbox;
        }
        return $cabecalhos;
    }

    /**
     * Faz a chamada pela API Kiota e devolve a resposta já lida. A leitura da resposta é do Kiota, que lança
     * `InvalidArgumentException` (ou `TypeError`) quando um campo vem com um valor que esta versão do SDK não conhece,
     * como um `estado` novo: isso vira {@see PpidError} `RESPOSTA_INVALIDA`, sem o valor, sem o corpo e sem a exceção
     * original encadeada. Qualquer outra exceção que não seja do SDK sobe como veio, mas sem os argumentos no rastro
     * (as closures daqui guardam o `uploadToken`).
     *
     * @template T
     * @param callable(): T $chamada
     * @return T
     */
    public static function esperar(callable $chamada, string $operacao): mixed
    {
        try {
            return $chamada();
        } catch (PpidError $erro) {
            throw $erro;
        } catch (\InvalidArgumentException | \TypeError) {
            throw new PpidError(0, 'RESPOSTA_INVALIDA', 'Resposta inválida', "A resposta da API em $operacao tem um valor que esta versão do SDK não conhece; atualize o SDK.", false);
        } catch (\Throwable $erro) {
            RastroSemArgumentos::limpar($erro);
            throw $erro;
        }
    }

    /**
     * Corpo vazio onde a API devia devolver conteúdo.
     *
     * @template T of object
     * @param T|null $valor
     * @return T
     */
    public static function exigir(?object $valor, string $operacao): object
    {
        if ($valor === null) {
            throw new PpidError(0, 'RESPOSTA_VAZIA', 'Resposta vazia', "A API não devolveu corpo em $operacao.");
        }
        return $valor;
    }

    /** Texto não vazio, ou erro de resposta inválida. */
    public static function exigirId(?string $valor, string $operacao): string
    {
        if ($valor === null || $valor === '') {
            throw new PpidError(0, 'RESPOSTA_INVALIDA', 'Resposta inválida', "A API não devolveu o id em $operacao.");
        }
        return $valor;
    }

    /**
     * Baixa um PDF pela cadeia completa (erro, idempotência, retentativa, token) e devolve o corpo em stream, sem
     * lê-lo para a memória. O `timeoutMs` vale até os cabeçalhos; depois, cada leitura do corpo espera até
     * {@see INATIVIDADE_PDF_S} segundos por novos bytes, sem prazo total: um PDF que chega devagar não é cortado.
     *
     * @param list<string> $segmentos
     */
    public static function baixarPdf(NucleoInterno $interno, array $segmentos): StreamInterface
    {
        $url = $interno->urlBase . '/' . implode('/', array_map('rawurlencode', $segmentos));
        $resposta = $interno->http->request('GET', $url, [
            'headers' => ['Accept' => 'application/pdf'],
            'stream' => true,
            'read_timeout' => self::INATIVIDADE_PDF_S,
        ]);
        return $resposta->getBody();
    }
}
