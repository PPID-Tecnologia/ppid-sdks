<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class PosicaoDto_situacao extends Enum {
    public const PENDENTE = "pendente";
    public const APROVADA = "aprovada";
    public const ESGOTADA = "esgotada";
}
