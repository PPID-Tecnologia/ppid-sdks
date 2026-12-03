package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Estado de agora (num replay, no o da primeira resposta).
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum ProcessoAdmitidoDtoEstado implements ValuedEnum {
    Aberto("aberto"),
    Encerrando("encerrando"),
    Concluido("concluido");
    public final String value;
    ProcessoAdmitidoDtoEstado(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static ProcessoAdmitidoDtoEstado forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "aberto": return Aberto;
            case "encerrando": return Encerrando;
            case "concluido": return Concluido;
            default: return null;
        }
    }
}
