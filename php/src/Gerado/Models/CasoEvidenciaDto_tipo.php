<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class CasoEvidenciaDto_tipo extends Enum {
    public const DOCUMENTO = "documento";
    public const RECORTE = "recorte";
    public const SELFIE = "selfie";
    public const FRAME = "frame";
}
