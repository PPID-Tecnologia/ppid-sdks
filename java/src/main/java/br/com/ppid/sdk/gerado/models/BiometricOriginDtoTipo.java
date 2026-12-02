package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum BiometricOriginDtoTipo implements ValuedEnum {
    Portal("portal"),
    Api("api"),
    Backoffice("backoffice");
    public final String value;
    BiometricOriginDtoTipo(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static BiometricOriginDtoTipo forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "portal": return Portal;
            case "api": return Api;
            case "backoffice": return Backoffice;
            default: return null;
        }
    }
}
