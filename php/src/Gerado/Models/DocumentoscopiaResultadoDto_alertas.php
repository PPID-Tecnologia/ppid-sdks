<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class DocumentoscopiaResultadoDto_alertas extends Enum {
    public const INFORMACAO_SUSPEITA = "informacao_suspeita";
    public const IMAGEM_REPETIDA = "imagem_repetida";
    public const BAIXA_QUALIDADE = "baixa_qualidade";
    public const DATAS_INCONSISTENTES = "datas_inconsistentes";
    public const EMISSAO_INCOMPATIVEL = "emissao_incompativel";
    public const MARCA_SEM_VALOR = "marca_sem_valor";
    public const OUTRO = "outro";
}
