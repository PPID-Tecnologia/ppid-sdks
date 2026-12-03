package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum OpenDocumentoscopiaDtoAdicionais implements ValuedEnum {
    Multas("multas"),
    Face("face");
    public final String value;
    OpenDocumentoscopiaDtoAdicionais(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static OpenDocumentoscopiaDtoAdicionais forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "multas": return Multas;
            case "face": return Face;
            default: return null;
        }
    }
}
