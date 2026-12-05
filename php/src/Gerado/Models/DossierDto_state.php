<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class DossierDto_state extends Enum {
    public const ADMITTED = "admitted";
    public const DISPATCHED = "dispatched";
    public const SETTLED = "settled";
}
