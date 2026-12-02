package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Desfecho com a resposta de produo.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum DocumentoConsultaConcluidaDtoDesfecho implements ValuedEnum {
    Concluida("concluida");
    public final String value;
    DocumentoConsultaConcluidaDtoDesfecho(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static DocumentoConsultaConcluidaDtoDesfecho forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "concluida": return Concluida;
            default: return null;
        }
    }
}
