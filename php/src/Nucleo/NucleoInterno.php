<?php

declare(strict_types=1);

namespace Ppid\Sdk\Nucleo;

use GuzzleHttp\ClientInterface;
use Psr\Log\LoggerInterface;

/**
 * Partes do núcleo que as fachadas de produto reaproveitam. Não faz parte da API estável.
 *
 * @internal
 */
final class NucleoInterno
{
    public function __construct(
        public readonly string $urlBase,
        public readonly int $timeoutMs,
        public readonly int $maxRetentativas,
        public readonly Relogio $relogio,
        public readonly LoggerInterface $logger,
        public readonly ProvedorToken $provedorToken,
        /** Cliente Guzzle com a cadeia completa (erro, idempotência, retentativa, token); ex.: PDFs em stream. */
        public readonly ClientInterface $http,
    ) {
    }

    /** @return array<string, mixed> */
    public function __debugInfo(): array
    {
        return ['urlBase' => $this->urlBase, 'timeoutMs' => $this->timeoutMs, 'maxRetentativas' => $this->maxRetentativas];
    }
}
