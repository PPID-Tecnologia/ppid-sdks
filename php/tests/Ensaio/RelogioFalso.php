<?php

declare(strict_types=1);

namespace Ppid\Sdk\Testes\Ensaio;

use Ppid\Sdk\Nucleo\Relogio;

/** Relógio de mentira: `dormir` só avança o tempo e anota a espera. Começa num segundo redondo. */
final class RelogioFalso implements Relogio
{
    /** @var list<int> */
    public array $esperas = [];

    public function __construct(public int $instante = 1_796_212_800_000) // 2026-12-02T12:00:00Z
    {
    }

    public function agora(): int
    {
        return $this->instante;
    }

    public function dormir(int $ms): void
    {
        $this->esperas[] = $ms;
        $this->instante += $ms;
    }

    public function avancar(int $ms): void
    {
        $this->instante += $ms;
    }
}
