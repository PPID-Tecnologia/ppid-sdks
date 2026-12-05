<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class FacematchEvidenceDto_tipo extends Enum {
    public const SELFIE = "selfie";
    public const DOCUMENTO = "documento";
    public const RECORTE_SELFIE = "recorte_selfie";
    public const RECORTE_DOCUMENTO = "recorte_documento";
}
