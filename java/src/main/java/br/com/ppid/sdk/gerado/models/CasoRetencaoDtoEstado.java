package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * `vencida` a partir de `venceEm` (o contedo fica retido at a deciso); `proxima` dentro da antecedncia configurada (168 h provisrio); seno `em_dia`.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CasoRetencaoDtoEstado implements ValuedEnum {
    Em_dia("em_dia"),
    Proxima("proxima"),
    Vencida("vencida");
    public final String value;
    CasoRetencaoDtoEstado(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CasoRetencaoDtoEstado forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "em_dia": return Em_dia;
            case "proxima": return Proxima;
            case "vencida": return Vencida;
            default: return null;
        }
    }
}
