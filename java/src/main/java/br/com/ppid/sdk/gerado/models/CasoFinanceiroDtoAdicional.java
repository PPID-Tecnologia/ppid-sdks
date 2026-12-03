package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Adicional da validao facial na base governamental; `null` no template que no o usa.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CasoFinanceiroDtoAdicional implements ValuedEnum {
    Reservado("reservado"),
    Cobrado("cobrado"),
    Liberado("liberado"),
    OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464("openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464");
    public final String value;
    CasoFinanceiroDtoAdicional(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CasoFinanceiroDtoAdicional forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "reservado": return Reservado;
            case "cobrado": return Cobrado;
            case "liberado": return Liberado;
            case "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464": return OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464;
            default: return null;
        }
    }
}
