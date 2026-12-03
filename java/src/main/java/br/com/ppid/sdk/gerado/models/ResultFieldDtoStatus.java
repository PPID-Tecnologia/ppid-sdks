package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ResultFieldDtoStatus implements ValuedEnum {
    Present("present"),
    Absent("absent"),
    NotConsulted("not-consulted"),
    Unavailable("unavailable"),
    Conflicting("conflicting");
    public final String value;
    ResultFieldDtoStatus(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ResultFieldDtoStatus forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "present": return Present;
            case "absent": return Absent;
            case "not-consulted": return NotConsulted;
            case "unavailable": return Unavailable;
            case "conflicting": return Conflicting;
            default: return null;
        }
    }
}
