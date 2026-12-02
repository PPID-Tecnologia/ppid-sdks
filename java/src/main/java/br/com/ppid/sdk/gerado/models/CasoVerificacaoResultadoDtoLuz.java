package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Etapa de cores da Liveness (`pulada` quando o Cliente a permitiu pular); `null` nas demais.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CasoVerificacaoResultadoDtoLuz implements ValuedEnum {
    Pulada("pulada"),
    Confirmada("confirmada"),
    Reprovada("reprovada"),
    Inconclusiva("inconclusiva"),
    OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464("openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464");
    public final String value;
    CasoVerificacaoResultadoDtoLuz(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CasoVerificacaoResultadoDtoLuz forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "pulada": return Pulada;
            case "confirmada": return Confirmada;
            case "reprovada": return Reprovada;
            case "inconclusiva": return Inconclusiva;
            case "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464": return OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464;
            default: return null;
        }
    }
}
