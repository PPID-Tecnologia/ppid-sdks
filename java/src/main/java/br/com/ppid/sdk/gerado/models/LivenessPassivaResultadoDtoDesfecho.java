package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum LivenessPassivaResultadoDtoDesfecho implements ValuedEnum {
    Aprovada("aprovada"),
    Reprovada("reprovada"),
    Imagem_inadequada("imagem_inadequada"),
    Falha_tecnica("falha_tecnica"),
    Expirada("expirada"),
    OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464("openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464");
    public final String value;
    LivenessPassivaResultadoDtoDesfecho(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static LivenessPassivaResultadoDtoDesfecho forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "aprovada": return Aprovada;
            case "reprovada": return Reprovada;
            case "imagem_inadequada": return Imagem_inadequada;
            case "falha_tecnica": return Falha_tecnica;
            case "expirada": return Expirada;
            case "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464": return OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464;
            default: return null;
        }
    }
}
