<?php

namespace Ppid\Sdk\Gerado\V1\Documentoscopia;

use Microsoft\Kiota\Abstractions\Enum;

class GetEstadoQueryParameterType extends Enum {
    public const AGUARDANDO_ENVIO = "aguardando_envio";
    public const PROCESSANDO = "processando";
    public const CONCLUIDA = "concluida";
}
