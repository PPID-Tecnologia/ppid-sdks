<?php

namespace Ppid\Sdk\Gerado\V1\Biometria\Operacoes;

use Microsoft\Kiota\Abstractions\Enum;

class GetDecisaoQueryParameterType extends Enum {
    public const APROVADA = "aprovada";
    public const REPROVADA = "reprovada";
    public const INCONCLUSIVA = "inconclusiva";
    public const EXPIRADA = "expirada";
    public const CANCELADA = "cancelada";
    public const FALHA_TECNICA = "falha_tecnica";
    public const MATCH = "match";
    public const NAO_MATCH = "nao_match";
    public const ENTRADA_INVALIDA = "entrada_invalida";
    public const IMAGEM_INADEQUADA = "imagem_inadequada";
}
