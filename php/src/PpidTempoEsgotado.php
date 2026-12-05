<?php

declare(strict_types=1);

namespace Ppid\Sdk;

/** O prazo de espera de uma operação acabou antes do resultado final. */
class PpidTempoEsgotado extends \RuntimeException
{
    public readonly string $operacaoId;

    public function __construct(string $operacaoId, int $prazoMs)
    {
        parent::__construct("O prazo de $prazoMs ms acabou antes do resultado final da operação $operacaoId.");
        $this->operacaoId = $operacaoId;
        RastroSemArgumentos::limpar($this);
    }
}
