<?php

declare(strict_types=1);

namespace Ppid\Sdk\Nucleo;

/** Relógio de verdade (`microtime` e `usleep`). */
final class RelogioSistema implements Relogio
{
    public function agora(): int
    {
        return (int) floor(microtime(true) * 1000);
    }

    public function dormir(int $ms): void
    {
        if ($ms > 0) {
            usleep($ms * 1000);
        }
    }
}
