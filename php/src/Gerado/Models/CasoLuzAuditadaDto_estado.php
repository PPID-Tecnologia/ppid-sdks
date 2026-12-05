<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class CasoLuzAuditadaDto_estado extends Enum {
    public const PASSED = "passed";
    public const PARCIAL = "parcial";
    public const FAILED = "failed";
    public const INCONCLUSIVE = "inconclusive";
    public const PULADA = "pulada";
}
