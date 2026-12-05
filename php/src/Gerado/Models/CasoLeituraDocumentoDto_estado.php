<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class CasoLeituraDocumentoDto_estado extends Enum {
    public const PROCESSANDO = "processando";
    public const CONCLUIDA = "concluida";
}
