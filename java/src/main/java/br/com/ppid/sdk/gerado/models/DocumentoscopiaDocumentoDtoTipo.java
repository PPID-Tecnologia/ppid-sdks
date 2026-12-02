package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum DocumentoscopiaDocumentoDtoTipo implements ValuedEnum {
    Rg("rg"),
    Cnh("cnh"),
    Cin("cin");
    public final String value;
    DocumentoscopiaDocumentoDtoTipo(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static DocumentoscopiaDocumentoDtoTipo forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "rg": return Rg;
            case "cnh": return Cnh;
            case "cin": return Cin;
            default: return null;
        }
    }
}
