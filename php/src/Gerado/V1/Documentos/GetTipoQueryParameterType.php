<?php

namespace Ppid\Sdk\Gerado\V1\Documentos;

use Microsoft\Kiota\Abstractions\Enum;

class GetTipoQueryParameterType extends Enum {
    public const CNH = "cnh";
    public const CIN = "cin";
    public const RG = "rg";
    public const CERTIDAO_NASCIMENTO = "certidao_nascimento";
    public const RNM = "rnm";
}
