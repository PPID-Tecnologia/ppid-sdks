<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class DocumentoConsultaDesfechoDto_desfecho extends Enum {
    public const NAO_IDENTIFICADO = "nao_identificado";
    public const IMAGEM_INADEQUADA = "imagem_inadequada";
    public const IMAGENS_DIVERGENTES = "imagens_divergentes";
    public const MULTIPLOS_DOCUMENTOS = "multiplos_documentos";
    public const FALHA_TECNICA = "falha_tecnica";
    public const EXPIRADA = "expirada";
}
