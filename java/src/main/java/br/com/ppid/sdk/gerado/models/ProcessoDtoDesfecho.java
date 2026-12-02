package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * S com o processo concludo; `null` antes.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ProcessoDtoDesfecho implements ValuedEnum {
    Aprovado("aprovado"),
    Reprovado("reprovado"),
    Expirado("expirado"),
    Cancelado("cancelado"),
    OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464("openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464");
    public final String value;
    ProcessoDtoDesfecho(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ProcessoDtoDesfecho forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "aprovado": return Aprovado;
            case "reprovado": return Reprovado;
            case "expirado": return Expirado;
            case "cancelado": return Cancelado;
            case "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464": return OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464;
            default: return null;
        }
    }
}
