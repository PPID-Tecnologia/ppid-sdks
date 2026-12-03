package br.com.ppid.sdk.gerado.v1.kyc.casos.item;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetEvidenciasQueryParameterType implements ValuedEnum {
    Documento("documento"),
    Biometria("biometria");
    public final String value;
    GetEvidenciasQueryParameterType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetEvidenciasQueryParameterType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "documento": return Documento;
            case "biometria": return Biometria;
            default: return null;
        }
    }
}
