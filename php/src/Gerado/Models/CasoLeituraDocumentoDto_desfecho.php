<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class CasoLeituraDocumentoDto_desfecho extends Enum {
    public const CONCLUIDA = "concluida";
    public const NAO_IDENTIFICADO = "nao_identificado";
    public const IMAGEM_INADEQUADA = "imagem_inadequada";
    public const IMAGENS_DIVERGENTES = "imagens_divergentes";
    public const MULTIPLOS_DOCUMENTOS = "multiplos_documentos";
    public const FALHA_TECNICA = "falha_tecnica";
    public const EXPIRADA = "expirada";
    public const OPENAPI_JSON_NULL_SENTINEL_VALUE2_B_F936000_F_E44250987_A_E5_D_D_B203_E464 = "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464";
}
