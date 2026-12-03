package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CasoLeituraDocumentoDtoEstado implements ValuedEnum {
    Processando("processando"),
    Concluida("concluida");
    public final String value;
    CasoLeituraDocumentoDtoEstado(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CasoLeituraDocumentoDtoEstado forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "processando": return Processando;
            case "concluida": return Concluida;
            default: return null;
        }
    }
}
