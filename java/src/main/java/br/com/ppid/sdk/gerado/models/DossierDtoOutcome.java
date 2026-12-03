package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Desfecho assentado pelo DataCore; `null` enquanto no assentada.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum DossierDtoOutcome implements ValuedEnum {
    Complete("complete"),
    Valid_empty("valid_empty"),
    Partial("partial"),
    Conflict("conflict"),
    Technical_failure("technical_failure"),
    Unknown("unknown"),
    Cancelled_before_dispatch("cancelled_before_dispatch"),
    Cancelled_after_dispatch("cancelled_after_dispatch"),
    OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464("openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464");
    public final String value;
    DossierDtoOutcome(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static DossierDtoOutcome forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "complete": return Complete;
            case "valid_empty": return Valid_empty;
            case "partial": return Partial;
            case "conflict": return Conflict;
            case "technical_failure": return Technical_failure;
            case "unknown": return Unknown;
            case "cancelled_before_dispatch": return Cancelled_before_dispatch;
            case "cancelled_after_dispatch": return Cancelled_after_dispatch;
            case "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464": return OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464;
            default: return null;
        }
    }
}
