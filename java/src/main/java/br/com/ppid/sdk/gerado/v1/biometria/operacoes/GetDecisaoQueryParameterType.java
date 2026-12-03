package br.com.ppid.sdk.gerado.v1.biometria.operacoes;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetDecisaoQueryParameterType implements ValuedEnum {
    Aprovada("aprovada"),
    Reprovada("reprovada"),
    Inconclusiva("inconclusiva"),
    Expirada("expirada"),
    Cancelada("cancelada"),
    Falha_tecnica("falha_tecnica"),
    Match("match"),
    Nao_match("nao_match"),
    Entrada_invalida("entrada_invalida"),
    Imagem_inadequada("imagem_inadequada");
    public final String value;
    GetDecisaoQueryParameterType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetDecisaoQueryParameterType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "aprovada": return Aprovada;
            case "reprovada": return Reprovada;
            case "inconclusiva": return Inconclusiva;
            case "expirada": return Expirada;
            case "cancelada": return Cancelada;
            case "falha_tecnica": return Falha_tecnica;
            case "match": return Match;
            case "nao_match": return Nao_match;
            case "entrada_invalida": return Entrada_invalida;
            case "imagem_inadequada": return Imagem_inadequada;
            default: return null;
        }
    }
}
