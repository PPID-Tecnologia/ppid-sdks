<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class FacematchResultDto_decisao extends Enum {
    public const MATCH = "match";
    public const NAO_MATCH = "nao_match";
    public const ENTRADA_INVALIDA = "entrada_invalida";
    public const IMAGEM_INADEQUADA = "imagem_inadequada";
    public const EXPIRADA = "expirada";
    public const FALHA_TECNICA = "falha_tecnica";
    public const OPENAPI_JSON_NULL_SENTINEL_VALUE2_B_F936000_F_E44250987_A_E5_D_D_B203_E464 = "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464";
}
