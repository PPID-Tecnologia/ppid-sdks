package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CasoResumoDtoAmbiente implements ValuedEnum {
    Sandbox("sandbox"),
    Production("production");
    public final String value;
    CasoResumoDtoAmbiente(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CasoResumoDtoAmbiente forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "sandbox": return Sandbox;
            case "production": return Production;
            default: return null;
        }
    }
}
