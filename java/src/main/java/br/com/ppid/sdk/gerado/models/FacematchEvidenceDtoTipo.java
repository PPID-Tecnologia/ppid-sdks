package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum FacematchEvidenceDtoTipo implements ValuedEnum {
    Selfie("selfie"),
    Documento("documento"),
    Recorte_selfie("recorte_selfie"),
    Recorte_documento("recorte_documento");
    public final String value;
    FacematchEvidenceDtoTipo(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static FacematchEvidenceDtoTipo forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "selfie": return Selfie;
            case "documento": return Documento;
            case "recorte_selfie": return Recorte_selfie;
            case "recorte_documento": return Recorte_documento;
            default: return null;
        }
    }
}
