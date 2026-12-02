package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * `indisponivel`: no respondido (no cobrado).
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum DocumentoscopiaParteMultasDtoEstado implements ValuedEnum {
    Respondido("respondido"),
    Indisponivel("indisponivel");
    public final String value;
    DocumentoscopiaParteMultasDtoEstado(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static DocumentoscopiaParteMultasDtoEstado forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "respondido": return Respondido;
            case "indisponivel": return Indisponivel;
            default: return null;
        }
    }
}
