<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class FacematchResultDto_estado extends Enum {
    public const ABERTA = "aberta";
    public const PROCESSANDO = "processando";
    public const CONCLUIDA = "concluida";
}
