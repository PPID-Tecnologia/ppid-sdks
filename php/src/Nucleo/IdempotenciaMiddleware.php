<?php

declare(strict_types=1);

namespace Ppid\Sdk\Nucleo;

use Psr\Http\Message\RequestInterface;

/**
 * Middleware Guzzle: `Idempotency-Key` (UUID v4) nos POST idempotentes que ainda não têm. Fica antes da retentativa,
 * então a mesma chave vale para todas as tentativas; chave informada pelo chamador é respeitada.
 */
final class IdempotenciaMiddleware
{
    public function __invoke(callable $proximo): callable
    {
        return function (RequestInterface $requisicao, array $opcoes) use ($proximo) {
            if (
                strtoupper($requisicao->getMethod()) === 'POST'
                && !$requisicao->hasHeader('Idempotency-Key')
                && Operacoes::idempotente('POST', Transporte::caminho($requisicao))
            ) {
                $requisicao = $requisicao->withHeader('Idempotency-Key', self::uuidV4());
            }
            return $proximo($requisicao, $opcoes);
        };
    }

    public static function uuidV4(): string
    {
        $b = random_bytes(16);
        $b[6] = chr((ord($b[6]) & 0x0f) | 0x40);
        $b[8] = chr((ord($b[8]) & 0x3f) | 0x80);
        return vsprintf('%s%s-%s-%s-%s-%s%s%s', str_split(bin2hex($b), 4));
    }
}
