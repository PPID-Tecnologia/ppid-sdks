<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class DocumentoItemDto_estado extends Enum {
    public const AGUARDANDO_ENVIO = "aguardando_envio";
    public const PROCESSANDO = "processando";
    public const CONCLUIDA = "concluida";
}
