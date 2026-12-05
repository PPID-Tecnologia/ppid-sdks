<?php

namespace Ppid\Sdk\Gerado\V1\Kyc\Casos;

use Microsoft\Kiota\Abstractions\Enum;

class GetColetaQueryParameterType extends Enum {
    public const AGUARDANDO = "aguardando";
    public const EM_COLETA = "em_coleta";
    public const COLETA_CONCLUIDA = "coleta_concluida";
    public const EXPIRADA = "expirada";
}
