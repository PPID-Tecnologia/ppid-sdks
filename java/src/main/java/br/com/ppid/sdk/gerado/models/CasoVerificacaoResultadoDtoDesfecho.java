package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Desfecho categrico da verificao (documento, Liveness, FaceMatch, consulta  base governamental ou `confere|diverge|nao_conferido` dos dados informados).
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CasoVerificacaoResultadoDtoDesfecho implements ValuedEnum {
    Concluida("concluida"),
    Nao_identificado("nao_identificado"),
    Imagem_inadequada("imagem_inadequada"),
    Imagens_divergentes("imagens_divergentes"),
    Multiplos_documentos("multiplos_documentos"),
    Falha_tecnica("falha_tecnica"),
    Expirada("expirada"),
    Aprovada("aprovada"),
    Reprovada("reprovada"),
    Cancelada("cancelada"),
    Match("match"),
    Nao_match("nao_match"),
    Sem_rosto_documento("sem_rosto_documento"),
    Dispensada_documento_sem_foto("dispensada_documento_sem_foto"),
    Respondida("respondida"),
    Indisponivel("indisponivel"),
    Incerta("incerta"),
    Sem_cpf("sem_cpf"),
    Nao_executada("nao_executada"),
    Dispensada("dispensada"),
    Confere("confere"),
    Diverge("diverge"),
    Nao_conferido("nao_conferido");
    public final String value;
    CasoVerificacaoResultadoDtoDesfecho(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CasoVerificacaoResultadoDtoDesfecho forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "concluida": return Concluida;
            case "nao_identificado": return Nao_identificado;
            case "imagem_inadequada": return Imagem_inadequada;
            case "imagens_divergentes": return Imagens_divergentes;
            case "multiplos_documentos": return Multiplos_documentos;
            case "falha_tecnica": return Falha_tecnica;
            case "expirada": return Expirada;
            case "aprovada": return Aprovada;
            case "reprovada": return Reprovada;
            case "cancelada": return Cancelada;
            case "match": return Match;
            case "nao_match": return Nao_match;
            case "sem_rosto_documento": return Sem_rosto_documento;
            case "dispensada_documento_sem_foto": return Dispensada_documento_sem_foto;
            case "respondida": return Respondida;
            case "indisponivel": return Indisponivel;
            case "incerta": return Incerta;
            case "sem_cpf": return Sem_cpf;
            case "nao_executada": return Nao_executada;
            case "dispensada": return Dispensada;
            case "confere": return Confere;
            case "diverge": return Diverge;
            case "nao_conferido": return Nao_conferido;
            default: return null;
        }
    }
}
