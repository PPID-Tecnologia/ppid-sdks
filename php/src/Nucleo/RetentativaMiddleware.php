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
            $segundos = $this->timeoutMs / 1000;
            $opcoes['timeout'] = $segundos;
            $opcoes['connect_timeout'] = $segundos;

            for ($tentativa = 0; ; $tentativa += 1) {
                if ($tentativa > 0) {
                    Transporte::rebobinar($requisicao);
                }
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
                    if ($tentativa >= $limite) {
                        return Create::rejectionFor(PpidError::deRede($tempo, $this->timeoutMs));
                    }
                    $espera = RetryAfter::backoffMs($tentativa);
                    $this->logger->warning('http.retentativa', ['metodo' => $metodo, 'caminho' => $caminho, 'tentativa' => $tentativa + 1, 'motivo' => $tempo ? 'tempo' : 'rede', 'esperaMs' => $espera]);
                    $this->relogio->dormir($espera);
                    continue;
                }
                $status = $resposta->getStatusCode();
                if (!RetryAfter::retentavel($status) || $tentativa >= $limite) {
                    return Create::promiseFor($resposta);
                }
                $espera = RetryAfter::ler($resposta->getHeaderLine('Retry-After') ?: null, $this->relogio->agora()) ?? RetryAfter::backoffMs($tentativa);
                $this->logger->warning('http.retentativa', ['metodo' => $metodo, 'caminho' => $caminho, 'tentativa' => $tentativa + 1, 'status' => $status, 'esperaMs' => $espera]);
                $this->relogio->dormir($espera);
            }
        };
    }
}
