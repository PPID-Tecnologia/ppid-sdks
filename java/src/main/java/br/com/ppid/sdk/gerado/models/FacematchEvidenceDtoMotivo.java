package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * S com `disponivel: false`.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum FacematchEvidenceDtoMotivo implements ValuedEnum {
    Descartada("descartada"),
    Indisponivel("indisponivel"),
    Vencida("vencida");
    public final String value;
    FacematchEvidenceDtoMotivo(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static FacematchEvidenceDtoMotivo forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "descartada": return Descartada;
            case "indisponivel": return Indisponivel;
            case "vencida": return Vencida;
            default: return null;
        }
    }
}
