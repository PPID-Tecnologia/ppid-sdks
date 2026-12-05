<?php

declare(strict_types=1);

namespace Ppid\Sdk\Nucleo;

use GuzzleHttp\Promise\Create;
use GuzzleHttp\Promise\PromiseInterface;
use Ppid\Sdk\PpidError;
use Psr\Http\Message\RequestInterface;
use Psr\Log\LoggerInterface;

/**
 * Middleware Guzzle, o mais externo: resposta de erro (≥ 400, depois das retentativas) vira `PpidError` a partir do
 * `problem+json`, também nas chamadas cruas pelo cliente Kiota.
 */
final class ErroMiddleware
{
    public function __construct(private readonly LoggerInterface $logger)
    {
    }

    public function __invoke(callable $proximo): callable
    {
        return function (RequestInterface $requisicao, array $opcoes) use ($proximo): PromiseInterface {
            try {
                $resposta = $proximo($requisicao, $opcoes)->wait();
            } catch (\Throwable $erro) {
                return Create::rejectionFor($erro);
            }
            $status = $resposta->getStatusCode();
            if ($status < 400) {
                return Create::promiseFor($resposta);
            }
            try {
                $texto = (string) $resposta->getBody();
            } catch (\Throwable) {
                $texto = '';
            }
            $corpo = $texto !== '' ? json_decode($texto, true) : null;
            $erro = PpidError::deProblema($status, $corpo);
            $this->logger->warning('http.erro', [
                'metodo' => strtoupper($requisicao->getMethod()),
                'caminho' => Transporte::caminho($requisicao),
                'status' => $erro->status,
                'code' => $erro->code,
                'correlationId' => $erro->correlationId,
            ]);
            return Create::rejectionFor($erro);
        };
    }
}
