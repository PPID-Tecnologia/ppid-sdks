<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class LivenessResultDto_estado extends Enum {
    public const CRIADA = "criada";
    public const EM_CAPTURA = "em_captura";
    public const PROCESSANDO = "processando";
    public const APROVADA = "aprovada";
    public const REPROVADA = "reprovada";
    public const INCONCLUSIVA = "inconclusiva";
    public const EXPIRADA = "expirada";
    public const CANCELADA = "cancelada";
    public const FALHA_TECNICA = "falha_tecnica";
}
