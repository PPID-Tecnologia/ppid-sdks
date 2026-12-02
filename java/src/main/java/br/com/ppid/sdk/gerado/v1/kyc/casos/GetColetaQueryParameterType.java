package br.com.ppid.sdk.gerado.v1.kyc.casos;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetColetaQueryParameterType implements ValuedEnum {
    Aguardando("aguardando"),
    Em_coleta("em_coleta"),
    Coleta_concluida("coleta_concluida"),
    Expirada("expirada");
    public final String value;
    GetColetaQueryParameterType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetColetaQueryParameterType forValue(@jakarta.annotation.Nonnull final String searchValue) {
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
