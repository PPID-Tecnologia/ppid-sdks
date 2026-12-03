package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CasoLinhaDoTempoDtoDecididoPor implements ValuedEnum {
    Politica("politica"),
    Mesa("mesa");
    public final String value;
    CasoLinhaDoTempoDtoDecididoPor(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CasoLinhaDoTempoDtoDecididoPor forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "politica": return Politica;
            case "mesa": return Mesa;
            default: return null;
        }
    }
}
