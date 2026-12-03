package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Estado atual (num replay, o de agora  no o da primeira resposta).
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum DossierDtoState implements ValuedEnum {
    Admitted("admitted"),
    Dispatched("dispatched"),
    Settled("settled");
    public final String value;
    DossierDtoState(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static DossierDtoState forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "admitted": return Admitted;
            case "dispatched": return Dispatched;
            case "settled": return Settled;
            default: return null;
        }
    }
}
