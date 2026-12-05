<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class CasoFinanceiroDto_base extends Enum {
    public const RESERVADO = "reservado";
    public const COBRADO = "cobrado";
    public const LIBERADO = "liberado";
}
