<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class BiometricOperationListItemDto_estado extends Enum {
    public const ABERTA = "aberta";
    public const PROCESSANDO = "processando";
    public const CONCLUIDA = "concluida";
}
