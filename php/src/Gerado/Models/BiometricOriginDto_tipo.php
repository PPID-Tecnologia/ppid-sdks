<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class BiometricOriginDto_tipo extends Enum {
    public const PORTAL = "portal";
    public const API = "api";
    public const BACKOFFICE = "backoffice";
}
