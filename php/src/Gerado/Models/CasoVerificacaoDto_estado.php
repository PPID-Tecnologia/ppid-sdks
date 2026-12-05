<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class CasoVerificacaoDto_estado extends Enum {
    public const PENDENTE = "pendente";
    public const EM_ANDAMENTO = "em_andamento";
    public const CONCLUIDA = "concluida";
}
