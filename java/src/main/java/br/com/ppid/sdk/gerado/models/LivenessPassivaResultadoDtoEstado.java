package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum LivenessPassivaResultadoDtoEstado implements ValuedEnum {
    Aguardando_envio("aguardando_envio"),
    Processando("processando"),
    Concluida("concluida");
    public final String value;
    LivenessPassivaResultadoDtoEstado(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static LivenessPassivaResultadoDtoEstado forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "aguardando_envio": return Aguardando_envio;
            case "processando": return Processando;
            case "concluida": return Concluida;
            default: return null;
        }
    }
}
