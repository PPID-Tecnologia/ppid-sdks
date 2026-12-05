<?php

declare(strict_types=1);

namespace Ppid\Sdk\Produtos;

/**
 * Sessão de Liveness ativa aberta: a pessoa abre `captureUrl` para fazer a captura. O token de captura nunca sai do
 * SDK (não há campo para ele).
 */
final class SessaoLiveness implements \JsonSerializable
{
    public function __construct(
        public readonly string $id,
        public readonly string $captureUrl,
        public readonly \DateTimeImmutable $expiraEm,
    ) {
    }

    /** @return array{id: string, captureUrl: string, expiraEm: string} */
    public function jsonSerialize(): array
    {
        return ['id' => $this->id, 'captureUrl' => $this->captureUrl, 'expiraEm' => $this->expiraEm->format('Y-m-d\TH:i:s.v\Z')];
    }
}
