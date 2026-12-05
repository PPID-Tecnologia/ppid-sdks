<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class LivenessAttemptItemDto_estado extends Enum {
    public const EM_CAPTURA = "em_captura";
    public const PROCESSANDO = "processando";
    public const CONCLUIDA = "concluida";
}
