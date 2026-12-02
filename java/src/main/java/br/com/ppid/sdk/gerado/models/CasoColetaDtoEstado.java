package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CasoColetaDtoEstado implements ValuedEnum {
    Aguardando("aguardando"),
    Em_coleta("em_coleta"),
    Coleta_concluida("coleta_concluida"),
    Expirada("expirada");
    public final String value;
    CasoColetaDtoEstado(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CasoColetaDtoEstado forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "aguardando": return Aguardando;
            case "em_coleta": return Em_coleta;
            case "coleta_concluida": return Coleta_concluida;
            case "expirada": return Expirada;
            default: return null;
        }
    }
}
