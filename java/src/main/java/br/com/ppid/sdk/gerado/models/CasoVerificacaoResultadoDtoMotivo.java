package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Motivo da poltica ligado a esta verificao; `null` se nenhum.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CasoVerificacaoResultadoDtoMotivo implements ValuedEnum {
    Liveness_reprovada("liveness_reprovada"),
    Facematch_abaixo_do_limiar("facematch_abaixo_do_limiar"),
    Validacao_biometrica_abaixo_do_limiar("validacao_biometrica_abaixo_do_limiar"),
    Validacao_biometrica_face_restrita("validacao_biometrica_face_restrita"),
    Validacao_biometrica_certificacao_negativa("validacao_biometrica_certificacao_negativa"),
    Coleta_nao_concluida("coleta_nao_concluida"),
    Biometria_conflitante("biometria_conflitante"),
    Falha_tecnica("falha_tecnica"),
    Liveness_nao_aprovada("liveness_nao_aprovada"),
    Documento_nao_concluido("documento_nao_concluido"),
    Documento_tipo_nao_aceito("documento_tipo_nao_aceito"),
    Documento_vencido("documento_vencido"),
    Documento_obrigatorio_ausente("documento_obrigatorio_ausente"),
    Documento_confianca_baixa("documento_confianca_baixa"),
    Facematch_sem_rosto_documento("facematch_sem_rosto_documento"),
    Facematch_imagem_inadequada("facematch_imagem_inadequada"),
    Facematch_zona_cinzenta("facematch_zona_cinzenta"),
    Validacao_biometrica_sem_cpf("validacao_biometrica_sem_cpf"),
    Validacao_biometrica_indisponivel("validacao_biometrica_indisponivel"),
    Validacao_biometrica_incerto("validacao_biometrica_incerto"),
    Validacao_biometrica_biometria_indisponivel("validacao_biometrica_biometria_indisponivel"),
    Validacao_biometrica_probabilidade_baixa("validacao_biometrica_probabilidade_baixa"),
    Validacao_biometrica_divergencia_dados("validacao_biometrica_divergencia_dados"),
    Validacao_biometrica_base_conflitante("validacao_biometrica_base_conflitante"),
    Validacao_biometrica_imagem_recusada("validacao_biometrica_imagem_recusada"),
    Validacao_biometrica_zona_cinzenta("validacao_biometrica_zona_cinzenta"),
    Dados_cpf_divergente("dados_cpf_divergente"),
    Dados_nascimento_divergente("dados_nascimento_divergente"),
    Dados_nome_divergente("dados_nome_divergente"),
    Dados_nao_conferidos("dados_nao_conferidos"),
    Politica_aprovada("politica_aprovada"),
    OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464("openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464");
    public final String value;
    CasoVerificacaoResultadoDtoMotivo(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CasoVerificacaoResultadoDtoMotivo forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "liveness_reprovada": return Liveness_reprovada;
            case "facematch_abaixo_do_limiar": return Facematch_abaixo_do_limiar;
            case "validacao_biometrica_abaixo_do_limiar": return Validacao_biometrica_abaixo_do_limiar;
            case "validacao_biometrica_face_restrita": return Validacao_biometrica_face_restrita;
            case "validacao_biometrica_certificacao_negativa": return Validacao_biometrica_certificacao_negativa;
            case "coleta_nao_concluida": return Coleta_nao_concluida;
            case "biometria_conflitante": return Biometria_conflitante;
            case "falha_tecnica": return Falha_tecnica;
            case "liveness_nao_aprovada": return Liveness_nao_aprovada;
            case "documento_nao_concluido": return Documento_nao_concluido;
            case "documento_tipo_nao_aceito": return Documento_tipo_nao_aceito;
            case "documento_vencido": return Documento_vencido;
            case "documento_obrigatorio_ausente": return Documento_obrigatorio_ausente;
            case "documento_confianca_baixa": return Documento_confianca_baixa;
            case "facematch_sem_rosto_documento": return Facematch_sem_rosto_documento;
            case "facematch_imagem_inadequada": return Facematch_imagem_inadequada;
            case "facematch_zona_cinzenta": return Facematch_zona_cinzenta;
            case "validacao_biometrica_sem_cpf": return Validacao_biometrica_sem_cpf;
            case "validacao_biometrica_indisponivel": return Validacao_biometrica_indisponivel;
            case "validacao_biometrica_incerto": return Validacao_biometrica_incerto;
            case "validacao_biometrica_biometria_indisponivel": return Validacao_biometrica_biometria_indisponivel;
            case "validacao_biometrica_probabilidade_baixa": return Validacao_biometrica_probabilidade_baixa;
            case "validacao_biometrica_divergencia_dados": return Validacao_biometrica_divergencia_dados;
            case "validacao_biometrica_base_conflitante": return Validacao_biometrica_base_conflitante;
            case "validacao_biometrica_imagem_recusada": return Validacao_biometrica_imagem_recusada;
            case "validacao_biometrica_zona_cinzenta": return Validacao_biometrica_zona_cinzenta;
            case "dados_cpf_divergente": return Dados_cpf_divergente;
            case "dados_nascimento_divergente": return Dados_nascimento_divergente;
            case "dados_nome_divergente": return Dados_nome_divergente;
            case "dados_nao_conferidos": return Dados_nao_conferidos;
            case "politica_aprovada": return Politica_aprovada;
            case "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464": return OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464;
            default: return null;
        }
    }
}
