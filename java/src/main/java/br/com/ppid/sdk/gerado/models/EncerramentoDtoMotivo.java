package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum EncerramentoDtoMotivo implements ValuedEnum {
    Processo_cancelado("processo_cancelado"),
    Processo_expirado("processo_expirado"),
    Processo_reprovado("processo_reprovado");
    public final String value;
    EncerramentoDtoMotivo(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static EncerramentoDtoMotivo forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "processo_cancelado": return Processo_cancelado;
            case "processo_expirado": return Processo_expirado;
            case "processo_reprovado": return Processo_reprovado;
            default: return null;
        }
    }
}
