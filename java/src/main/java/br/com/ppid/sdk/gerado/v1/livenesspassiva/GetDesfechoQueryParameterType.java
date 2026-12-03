package br.com.ppid.sdk.gerado.v1.livenesspassiva;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetDesfechoQueryParameterType implements ValuedEnum {
    Aprovada("aprovada"),
    Reprovada("reprovada"),
    Imagem_inadequada("imagem_inadequada"),
    Falha_tecnica("falha_tecnica"),
    Expirada("expirada");
    public final String value;
    GetDesfechoQueryParameterType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetDesfechoQueryParameterType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "aprovada": return Aprovada;
            case "reprovada": return Reprovada;
            case "imagem_inadequada": return Imagem_inadequada;
            case "falha_tecnica": return Falha_tecnica;
            case "expirada": return Expirada;
            default: return null;
        }
    }
}
