package br.com.ppid.sdk.gerado.v1.biometria.operacoes;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetEstadoQueryParameterType implements ValuedEnum {
    Aberta("aberta"),
    Processando("processando"),
    Concluida("concluida");
    public final String value;
    GetEstadoQueryParameterType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetEstadoQueryParameterType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "aberta": return Aberta;
            case "processando": return Processando;
            case "concluida": return Concluida;
            default: return null;
        }
    }
}
