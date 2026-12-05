<?php

namespace Ppid\Sdk\Gerado\V1\LivenessPassiva;

use Microsoft\Kiota\Abstractions\Enum;

class GetDesfechoQueryParameterType extends Enum {
    public const APROVADA = "aprovada";
    public const REPROVADA = "reprovada";
    public const IMAGEM_INADEQUADA = "imagem_inadequada";
    public const FALHA_TECNICA = "falha_tecnica";
    public const EXPIRADA = "expirada";
}
