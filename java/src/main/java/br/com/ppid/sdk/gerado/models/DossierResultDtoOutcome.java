package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum DossierResultDtoOutcome implements ValuedEnum {
    Complete("complete"),
    Valid_empty("valid_empty"),
    Partial("partial"),
    Conflict("conflict"),
    Technical_failure("technical_failure"),
    Unknown("unknown");
    public final String value;
    DossierResultDtoOutcome(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static DossierResultDtoOutcome forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "complete": return Complete;
            case "valid_empty": return Valid_empty;
            case "partial": return Partial;
            case "conflict": return Conflict;
            case "technical_failure": return Technical_failure;
            case "unknown": return Unknown;
            default: return null;
        }
    }
}
