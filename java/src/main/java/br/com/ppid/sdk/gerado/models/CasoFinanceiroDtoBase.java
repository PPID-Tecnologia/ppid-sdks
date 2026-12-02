package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CasoFinanceiroDtoBase implements ValuedEnum {
    Reservado("reservado"),
    Cobrado("cobrado"),
    Liberado("liberado");
    public final String value;
    CasoFinanceiroDtoBase(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CasoFinanceiroDtoBase forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "reservado": return Reservado;
            case "cobrado": return Cobrado;
            case "liberado": return Liberado;
            default: return null;
        }
    }
}
