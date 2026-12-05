<?php

declare(strict_types=1);

namespace Ppid\Sdk\Nucleo;

/** Relógio injetável: permite testar a renovação do token e as esperas sem dormir de verdade. */
interface Relogio
{
    /** Instante atual, em milissegundos desde a época Unix. */
    public function agora(): int;

    /** Espera `$ms` milissegundos (zero ou negativo: não espera). */
    public function dormir(int $ms): void;
}
