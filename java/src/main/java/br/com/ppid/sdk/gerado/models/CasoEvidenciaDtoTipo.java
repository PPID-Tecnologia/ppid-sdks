package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CasoEvidenciaDtoTipo implements ValuedEnum {
    Documento("documento"),
    Recorte("recorte"),
    Selfie("selfie"),
    Frame("frame");
    public final String value;
    CasoEvidenciaDtoTipo(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CasoEvidenciaDtoTipo forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "documento": return Documento;
            case "recorte": return Recorte;
            case "selfie": return Selfie;
            case "frame": return Frame;
            default: return null;
        }
    }
}
