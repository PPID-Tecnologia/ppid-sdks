<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class CasoDecisaoDto_estado extends Enum {
    public const PENDENTE = "pendente";
    public const APROVADO = "aprovado";
    public const REPROVADO = "reprovado";
    public const EM_REVISAO = "em_revisao";
    public const ATRIBUIDO = "atribuido";
}
