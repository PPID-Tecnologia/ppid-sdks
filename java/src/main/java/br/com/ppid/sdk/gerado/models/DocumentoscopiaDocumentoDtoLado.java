package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum DocumentoscopiaDocumentoDtoLado implements ValuedEnum {
    Frente("frente"),
    Verso("verso"),
    Aberto("aberto"),
    OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464("openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464");
    public final String value;
    DocumentoscopiaDocumentoDtoLado(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static DocumentoscopiaDocumentoDtoLado forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "frente": return Frente;
            case "verso": return Verso;
            case "aberto": return Aberto;
            case "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464": return OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464;
            default: return null;
        }
    }
}
