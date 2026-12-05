<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class CasoDocumentoIdentificadoDto_tipo extends Enum {
    public const CNH = "cnh";
    public const CIN = "cin";
    public const RG = "rg";
    public const CERTIDAO_NASCIMENTO = "certidao_nascimento";
    public const RNM = "rnm";
}
