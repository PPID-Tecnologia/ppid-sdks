<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class CasoLinhaDoTempoDto_evento extends Enum {
    public const ADMITIDO = "admitido";
    public const EM_REVISAO = "em_revisao";
    public const ATRIBUIDO = "atribuido";
    public const LIBERADO = "liberado";
    public const ASSUMIDO = "assumido";
    public const NOVA_COLETA = "nova_coleta";
    public const ALERTA_FILA = "alerta_fila";
    public const RETENCAO_VENCIDA = "retencao_vencida";
    public const DECIDIDO = "decidido";
    public const CONCLUIDO = "concluido";
}
