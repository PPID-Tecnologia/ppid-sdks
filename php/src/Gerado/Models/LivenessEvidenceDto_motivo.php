<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class LivenessEvidenceDto_motivo extends Enum {
    public const FALHA_DESCARTE = "falha_descarte";
    public const AUSENTE = "ausente";
    public const VENCIDA = "vencida";
    public const QUARENTENA = "quarentena";
}
