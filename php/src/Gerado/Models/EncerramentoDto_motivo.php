<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class EncerramentoDto_motivo extends Enum {
    public const PROCESSO_CANCELADO = "processo_cancelado";
    public const PROCESSO_EXPIRADO = "processo_expirado";
    public const PROCESSO_REPROVADO = "processo_reprovado";
}
