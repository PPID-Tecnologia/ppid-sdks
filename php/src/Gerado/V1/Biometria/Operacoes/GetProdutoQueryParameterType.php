<?php

namespace Ppid\Sdk\Gerado\V1\Biometria\Operacoes;

use Microsoft\Kiota\Abstractions\Enum;

class GetProdutoQueryParameterType extends Enum {
    public const LIVENESS = "liveness";
    public const FACEMATCH = "facematch";
}
