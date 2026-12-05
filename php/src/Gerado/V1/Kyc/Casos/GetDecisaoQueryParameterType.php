<?php

namespace Ppid\Sdk\Gerado\V1\Kyc\Casos;

use Microsoft\Kiota\Abstractions\Enum;

class GetDecisaoQueryParameterType extends Enum {
    public const PENDENTE = "pendente";
    public const APROVADO = "aprovado";
    public const REPROVADO = "reprovado";
    public const EM_REVISAO = "em_revisao";
    public const ATRIBUIDO = "atribuido";
}
