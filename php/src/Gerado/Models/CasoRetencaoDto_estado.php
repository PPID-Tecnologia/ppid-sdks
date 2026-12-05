<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class CasoRetencaoDto_estado extends Enum {
    public const EM_DIA = "em_dia";
    public const PROXIMA = "proxima";
    public const VENCIDA = "vencida";
}
