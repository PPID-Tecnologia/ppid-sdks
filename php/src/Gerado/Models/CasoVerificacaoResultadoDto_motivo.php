<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Enum;

class CasoVerificacaoResultadoDto_motivo extends Enum {
    public const LIVENESS_REPROVADA = "liveness_reprovada";
    public const FACEMATCH_ABAIXO_DO_LIMIAR = "facematch_abaixo_do_limiar";
    public const VALIDACAO_BIOMETRICA_ABAIXO_DO_LIMIAR = "validacao_biometrica_abaixo_do_limiar";
    public const VALIDACAO_BIOMETRICA_FACE_RESTRITA = "validacao_biometrica_face_restrita";
    public const VALIDACAO_BIOMETRICA_CERTIFICACAO_NEGATIVA = "validacao_biometrica_certificacao_negativa";
    public const COLETA_NAO_CONCLUIDA = "coleta_nao_concluida";
    public const BIOMETRIA_CONFLITANTE = "biometria_conflitante";
    public const FALHA_TECNICA = "falha_tecnica";
    public const LIVENESS_NAO_APROVADA = "liveness_nao_aprovada";
    public const DOCUMENTO_NAO_CONCLUIDO = "documento_nao_concluido";
    public const DOCUMENTO_TIPO_NAO_ACEITO = "documento_tipo_nao_aceito";
    public const DOCUMENTO_VENCIDO = "documento_vencido";
    public const DOCUMENTO_OBRIGATORIO_AUSENTE = "documento_obrigatorio_ausente";
    public const DOCUMENTO_CONFIANCA_BAIXA = "documento_confianca_baixa";
    public const FACEMATCH_SEM_ROSTO_DOCUMENTO = "facematch_sem_rosto_documento";
    public const FACEMATCH_IMAGEM_INADEQUADA = "facematch_imagem_inadequada";
    public const FACEMATCH_ZONA_CINZENTA = "facematch_zona_cinzenta";
    public const VALIDACAO_BIOMETRICA_SEM_CPF = "validacao_biometrica_sem_cpf";
    public const VALIDACAO_BIOMETRICA_INDISPONIVEL = "validacao_biometrica_indisponivel";
    public const VALIDACAO_BIOMETRICA_INCERTO = "validacao_biometrica_incerto";
    public const VALIDACAO_BIOMETRICA_BIOMETRIA_INDISPONIVEL = "validacao_biometrica_biometria_indisponivel";
    public const VALIDACAO_BIOMETRICA_PROBABILIDADE_BAIXA = "validacao_biometrica_probabilidade_baixa";
    public const VALIDACAO_BIOMETRICA_DIVERGENCIA_DADOS = "validacao_biometrica_divergencia_dados";
    public const VALIDACAO_BIOMETRICA_BASE_CONFLITANTE = "validacao_biometrica_base_conflitante";
    public const VALIDACAO_BIOMETRICA_IMAGEM_RECUSADA = "validacao_biometrica_imagem_recusada";
    public const VALIDACAO_BIOMETRICA_ZONA_CINZENTA = "validacao_biometrica_zona_cinzenta";
    public const DADOS_CPF_DIVERGENTE = "dados_cpf_divergente";
    public const DADOS_NASCIMENTO_DIVERGENTE = "dados_nascimento_divergente";
    public const DADOS_NOME_DIVERGENTE = "dados_nome_divergente";
    public const DADOS_NAO_CONFERIDOS = "dados_nao_conferidos";
    public const POLITICA_APROVADA = "politica_aprovada";
    public const OPENAPI_JSON_NULL_SENTINEL_VALUE2_B_F936000_F_E44250987_A_E5_D_D_B203_E464 = "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464";
}
