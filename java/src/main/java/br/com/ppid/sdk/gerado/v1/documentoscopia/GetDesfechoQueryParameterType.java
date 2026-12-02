package br.com.ppid.sdk.gerado.v1.documentoscopia;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetDesfechoQueryParameterType implements ValuedEnum {
    Concluida("concluida"),
    Nao_identificado("nao_identificado"),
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
            case "concluida": return Concluida;
            case "nao_identificado": return Nao_identificado;
            case "imagem_inadequada": return Imagem_inadequada;
            case "falha_tecnica": return Falha_tecnica;
            case "expirada": return Expirada;
            default: return null;
        }
    }
}
