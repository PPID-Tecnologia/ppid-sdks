<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class ProcessoAdmitidoDto_estado extends Enum {
    public const ABERTO = "aberto";
    public const ENCERRANDO = "encerrando";
    public const CONCLUIDO = "concluido";
}
