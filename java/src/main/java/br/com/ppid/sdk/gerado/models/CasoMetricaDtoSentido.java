package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * `minimo`: valor  meta; `maximo`: valor  meta.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CasoMetricaDtoSentido implements ValuedEnum {
    Minimo("minimo"),
    Maximo("maximo");
    public final String value;
    CasoMetricaDtoSentido(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CasoMetricaDtoSentido forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "minimo": return Minimo;
            case "maximo": return Maximo;
            default: return null;
        }
    }
}
