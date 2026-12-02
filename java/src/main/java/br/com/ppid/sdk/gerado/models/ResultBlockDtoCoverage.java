package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ResultBlockDtoCoverage implements ValuedEnum {
    Complete("complete"),
    Partial("partial"),
    Absent("absent");
    public final String value;
    ResultBlockDtoCoverage(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ResultBlockDtoCoverage forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "complete": return Complete;
            case "partial": return Partial;
            case "absent": return Absent;
            default: return null;
        }
    }
}
