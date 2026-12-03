package br.com.ppid.sdk.gerado.v1.kyc.processos;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetEstadoQueryParameterType implements ValuedEnum {
    Aberto("aberto"),
    Encerrando("encerrando"),
    Concluido("concluido");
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
            case "aberto": return Aberto;
            case "encerrando": return Encerrando;
            case "concluido": return Concluido;
            default: return null;
        }
    }
}
