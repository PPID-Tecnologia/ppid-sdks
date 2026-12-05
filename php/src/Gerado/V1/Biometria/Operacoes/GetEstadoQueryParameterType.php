<?php

namespace Ppid\Sdk\Gerado\V1\Biometria\Operacoes;

use Microsoft\Kiota\Abstractions\Enum;

class GetEstadoQueryParameterType extends Enum {
    public const ABERTA = "aberta";
    public const PROCESSANDO = "processando";
    public const CONCLUIDA = "concluida";
}
