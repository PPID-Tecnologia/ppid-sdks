<?php

declare(strict_types=1);

namespace Ppid\Sdk\Nucleo;

use Microsoft\Kiota\Abstractions\RequestOption;

/**
 * Prazo absoluto de uma leitura (instante do {@see Relogio}, em ms), para os `aguardar` das fachadas. Com ela, a
 * {@see RetentativaMiddleware} limita cada tentativa ao que resta do prazo e não repete depois dele; o prazo vencido
 * fica marcado aqui ({@see esgotado()}), para o `aguardar` devolver `PpidTempoEsgotado` em vez do erro de tempo.
 *
 * O Kiota repassa as opções da requisição ao Guzzle com o nome da classe como chave.
 *
 * @internal
 */
final class PrazoOption implements RequestOption
{
    private bool $esgotado = false;

    public function __construct(public readonly int $limite)
    {
    }

    public function marcarEsgotado(): void
    {
        $this->esgotado = true;
    }

    public function esgotado(): bool
    {
        return $this->esgotado;
    }
}
