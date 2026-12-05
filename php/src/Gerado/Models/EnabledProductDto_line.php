<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class EnabledProductDto_line extends Enum {
    public const DATA = "data";
    public const BIOMETRIA = "biometria";
    public const DOCUMENTO = "documento";
    public const KYC = "kyc";
    public const KYC_COMPOSTO = "kyc_composto";
}
