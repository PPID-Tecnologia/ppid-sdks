<?php

namespace Ppid\Sdk\Gerado\V1\Documentoscopia;

use Microsoft\Kiota\Abstractions\Enum;

class GetDesfechoQueryParameterType extends Enum {
    public const CONCLUIDA = "concluida";
    public const NAO_IDENTIFICADO = "nao_identificado";
    public const IMAGEM_INADEQUADA = "imagem_inadequada";
    public const FALHA_TECNICA = "falha_tecnica";
    public const EXPIRADA = "expirada";
}
