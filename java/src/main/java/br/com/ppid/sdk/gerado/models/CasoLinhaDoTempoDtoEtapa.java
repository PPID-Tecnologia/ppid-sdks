package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CasoLinhaDoTempoDtoEtapa implements ValuedEnum {
    Documento("documento"),
    Liveness("liveness");
    public final String value;
    CasoLinhaDoTempoDtoEtapa(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CasoLinhaDoTempoDtoEtapa forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "documento": return Documento;
            case "liveness": return Liveness;
            default: return null;
        }
    }
}
