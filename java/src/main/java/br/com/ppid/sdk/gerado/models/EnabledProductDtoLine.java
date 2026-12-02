package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum EnabledProductDtoLine implements ValuedEnum {
    Data("data"),
    Biometria("biometria"),
    Documento("documento"),
    Kyc("kyc"),
    Kyc_composto("kyc_composto");
    public final String value;
    EnabledProductDtoLine(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static EnabledProductDtoLine forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "data": return Data;
            case "biometria": return Biometria;
            case "documento": return Documento;
            case "kyc": return Kyc;
            case "kyc_composto": return Kyc_composto;
            default: return null;
        }
    }
}
