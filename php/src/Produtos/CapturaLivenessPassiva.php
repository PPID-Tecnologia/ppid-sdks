<?php

declare(strict_types=1);

namespace Ppid\Sdk\Produtos;

/**
 * Liveness passiva aberta para a página hospedada: a pessoa abre `captureUrl` (no navegador ou no SDK de captura) e a
 * página envia as imagens. O `uploadToken` e o token de captura nunca saem do SDK (não há campo para eles).
 */
final class CapturaLivenessPassiva implements \JsonSerializable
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
