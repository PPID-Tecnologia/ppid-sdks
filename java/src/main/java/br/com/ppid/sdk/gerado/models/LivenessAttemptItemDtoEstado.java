package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum LivenessAttemptItemDtoEstado implements ValuedEnum {
    Em_captura("em_captura"),
    Processando("processando"),
    Concluida("concluida");
    public final String value;
    LivenessAttemptItemDtoEstado(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static LivenessAttemptItemDtoEstado forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "em_captura": return Em_captura;
            case "processando": return Processando;
            case "concluida": return Concluida;
            default: return null;
        }
    }
}
