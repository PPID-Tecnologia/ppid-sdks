<?php

declare(strict_types=1);

namespace Ppid\Sdk\Produtos;

use Ppid\Sdk\Gerado\Models\DossierDto;
use Ppid\Sdk\Gerado\Models\DossierResultDto;

/** Retorno de `Dossies::criarEAguardarResultado()`: o dossiê assentado e o resultado dele. */
final class DossieEResultado
{
    public function __construct(public readonly DossierDto $dossie, public readonly DossierResultDto $resultado)
    {
    }
}
