<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class CasoVerificacaoResultadoDto_desfecho extends Enum {
    public const CONCLUIDA = "concluida";
    public const NAO_IDENTIFICADO = "nao_identificado";
    public const IMAGEM_INADEQUADA = "imagem_inadequada";
    public const IMAGENS_DIVERGENTES = "imagens_divergentes";
    public const MULTIPLOS_DOCUMENTOS = "multiplos_documentos";
    public const FALHA_TECNICA = "falha_tecnica";
    public const EXPIRADA = "expirada";
    public const APROVADA = "aprovada";
    public const REPROVADA = "reprovada";
    public const CANCELADA = "cancelada";
    public const MATCH = "match";
    public const NAO_MATCH = "nao_match";
    public const SEM_ROSTO_DOCUMENTO = "sem_rosto_documento";
    public const DISPENSADA_DOCUMENTO_SEM_FOTO = "dispensada_documento_sem_foto";
    public const RESPONDIDA = "respondida";
    public const INDISPONIVEL = "indisponivel";
    public const INCERTA = "incerta";
    public const SEM_CPF = "sem_cpf";
    public const NAO_EXECUTADA = "nao_executada";
    public const DISPENSADA = "dispensada";
    public const CONFERE = "confere";
    public const DIVERGE = "diverge";
    public const NAO_CONFERIDO = "nao_conferido";
}
