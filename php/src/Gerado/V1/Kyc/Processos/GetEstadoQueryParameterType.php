<?php

namespace Ppid\Sdk\Gerado\V1\Kyc\Processos;

use Microsoft\Kiota\Abstractions\Enum;

class GetEstadoQueryParameterType extends Enum {
    public const ABERTO = "aberto";
    public const ENCERRANDO = "encerrando";
    public const CONCLUIDO = "concluido";
}
