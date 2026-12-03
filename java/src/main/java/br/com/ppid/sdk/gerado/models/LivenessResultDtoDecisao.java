package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Desfecho; nulo enquanto a sesso no conclui. `inconclusiva` quando o Cliente escolheu concluir assim a falha da luz (`luz_reprovada`) ou dos desafios (`tentativas_esgotadas`), e sempre na luz parcial (`luz_parcial`).
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum LivenessResultDtoDecisao implements ValuedEnum {
    Aprovada("aprovada"),
    Reprovada("reprovada"),
    Inconclusiva("inconclusiva"),
    Expirada("expirada"),
    Cancelada("cancelada"),
    Falha_tecnica("falha_tecnica"),
    OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464("openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464");
    public final String value;
    LivenessResultDtoDecisao(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static LivenessResultDtoDecisao forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "aprovada": return Aprovada;
            case "reprovada": return Reprovada;
            case "inconclusiva": return Inconclusiva;
            case "expirada": return Expirada;
            case "cancelada": return Cancelada;
            case "falha_tecnica": return Falha_tecnica;
            case "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464": return OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464;
            default: return null;
        }
    }
}
