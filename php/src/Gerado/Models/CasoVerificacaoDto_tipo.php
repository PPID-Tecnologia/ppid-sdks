<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class CasoVerificacaoDto_tipo extends Enum {
    public const DOCUMENTO = "documento";
    public const LIVENESS = "liveness";
    public const FACEMATCH = "facematch";
    public const VALIDACAO_BIOMETRICA = "validacao_biometrica";
    public const DADOS_INFORMADOS = "dados_informados";
}
