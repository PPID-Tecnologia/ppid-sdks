<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class DocumentoEnvioDto_modo extends Enum {
    public const SINCRONO = "sincrono";
    public const ASSINCRONO = "assincrono";
}
