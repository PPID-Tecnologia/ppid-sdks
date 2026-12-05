<?php

declare(strict_types=1);

namespace Ppid\Sdk\Nucleo;

use GuzzleHttp\Promise\Create;
use GuzzleHttp\Promise\PromiseInterface;
use Ppid\Sdk\PpidError;
use Ppid\Sdk\RastroSemArgumentos;
use Psr\Http\Message\RequestInterface;
use Psr\Log\LoggerInterface;

/**
 * Middleware Guzzle: repete falha de rede, tempo esgotado e 429/502/503/504, respeitando `Retry-After` (segundos ou
 * data HTTP) ou, sem ele, backoff exponencial com jitter. POST/PATCH só repetem com `Idempotency-Key` ou na lista de
 * repetição segura; corpo que não pode ser reenviado nunca repete. Cada tentativa tem o seu `timeoutMs`.
 *
 * Com uma {@see PrazoOption} na requisição (leituras dos `aguardar`), cada tentativa fica limitada também ao que resta
 * do prazo, e nenhuma espera ou tentativa passa dele: vencido o prazo, a opção é marcada e a chamada falha com
 * `TEMPO_ESGOTADO`, sem mais repetições.
 */
final class RetentativaMiddleware
{
    public function __construct(
        private readonly int $maxRetentativas,
        private readonly int $timeoutMs,
        private readonly Relogio $relogio,
        private readonly LoggerInterface $logger,
    ) {
    }

    public function __invoke(callable $proximo): callable
    {
        return function (RequestInterface $requisicao, array $opcoes) use ($proximo): PromiseInterface {
            $metodo = strtoupper($requisicao->getMethod());
            $caminho = Transporte::caminho($requisicao);
            $naoIdempotente = $metodo === 'POST' || $metodo === 'PATCH';
            $repetivel = Transporte::corpoRepetivel($requisicao)
                && (!$naoIdempotente || $requisicao->hasHeader('Idempotency-Key') || Operacoes::repeticaoSegura($metodo, $caminho));
            $limite = $repetivel ? $this->maxRetentativas : 0;
            $prazo = $opcoes[PrazoOption::class] ?? null;
            $prazo = $prazo instanceof PrazoOption ? $prazo : null;

            for ($tentativa = 0; ; $tentativa += 1) {
                if ($tentativa > 0) {
                    Transporte::rebobinar($requisicao);
                }
                $tempoMs = $this->timeoutMs;
                $limitadaPeloPrazo = false;
                if ($prazo !== null) {
                    $resta = $prazo->limite - $this->relogio->agora();
                    if ($resta <= 0) {
                        return $this->esgotar($prazo);
                    }
                    if ($resta < $tempoMs) {
                        $tempoMs = $resta;
                        $limitadaPeloPrazo = true;
                    }
                }
                // Nunca zero: no Guzzle, 0 é "sem limite".
                $segundos = max($tempoMs, 1) / 1000;
                $opcoes['timeout'] = $segundos;
                $opcoes['connect_timeout'] = $segundos;
                try {
                    $resposta = $proximo($requisicao, $opcoes)->wait();
                } catch (PpidError $erro) {
                    return Create::rejectionFor($erro);
                } catch (\Throwable $erro) {
                    if (!Transporte::falhaDeTransporte($erro)) {
                        RastroSemArgumentos::limpar($erro);
                        return Create::rejectionFor($erro);
                    }
                    $tempo = Transporte::ehTempo($erro);
                    if ($prazo !== null && ($limitadaPeloPrazo && $tempo || $this->relogio->agora() >= $prazo->limite)) {
                        return $this->esgotar($prazo);
                    }
                    if ($tentativa >= $limite) {
                        return Create::rejectionFor(PpidError::deRede($tempo, $this->timeoutMs));
                    }
                    $espera = RetryAfter::backoffMs($tentativa);
                    if ($prazo !== null && $this->relogio->agora() + $espera >= $prazo->limite) {
                        return $this->esgotar($prazo);
                    }
                    $this->logger->warning('http.retentativa', ['metodo' => $metodo, 'caminho' => $caminho, 'tentativa' => $tentativa + 1, 'motivo' => $tempo ? 'tempo' : 'rede', 'esperaMs' => $espera]);
                    $this->relogio->dormir($espera);
                    continue;
                }
                $status = $resposta->getStatusCode();
                if (!RetryAfter::retentavel($status) || $tentativa >= $limite) {
                    return Create::promiseFor($resposta);
                }
                $espera = RetryAfter::ler($resposta->getHeaderLine('Retry-After') ?: null, $this->relogio->agora()) ?? RetryAfter::backoffMs($tentativa);
                if ($prazo !== null && $this->relogio->agora() + $espera >= $prazo->limite) {
                    return $this->esgotar($prazo);
                }
                $this->logger->warning('http.retentativa', ['metodo' => $metodo, 'caminho' => $caminho, 'tentativa' => $tentativa + 1, 'status' => $status, 'esperaMs' => $espera]);
                $this->relogio->dormir($espera);
            }
        };
    }

    /** Prazo da leitura vencido: marca a opção e falha com `TEMPO_ESGOTADO`, sem nova tentativa. */
    private function esgotar(PrazoOption $prazo): PromiseInterface
    {
        $prazo->marcarEsgotado();
        return Create::rejectionFor(PpidError::deRede(true, $this->timeoutMs));
    }
}
