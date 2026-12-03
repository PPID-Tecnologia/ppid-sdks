package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Categoria da nova tentativa (tambm no esgotamento: `tentativas_esgotadas` e `tentativas_esgotadas_sem_decisao`); `rede` = queda por rede que no consumiu tentativa.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum LivenessAttemptItemDtoCategoria implements ValuedEnum {
    Qualidade("qualidade"),
    Desafio_incompleto("desafio_incompleto"),
    Luz_inconclusiva("luz_inconclusiva"),
    Rede("rede"),
    OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464("openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464");
    public final String value;
    LivenessAttemptItemDtoCategoria(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static LivenessAttemptItemDtoCategoria forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "qualidade": return Qualidade;
            case "desafio_incompleto": return Desafio_incompleto;
            case "luz_inconclusiva": return Luz_inconclusiva;
            case "rede": return Rede;
            case "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464": return OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464;
            default: return null;
        }
    }
}
