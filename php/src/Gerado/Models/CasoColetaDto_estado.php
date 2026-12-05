<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class CasoColetaDto_estado extends Enum {
    public const AGUARDANDO = "aguardando";
    public const EM_COLETA = "em_coleta";
    public const COLETA_CONCLUIDA = "coleta_concluida";
    public const EXPIRADA = "expirada";
}
