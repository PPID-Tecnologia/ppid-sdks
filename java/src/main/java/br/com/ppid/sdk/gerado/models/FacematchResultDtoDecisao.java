package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Desfecho; nulo enquanto a operao no conclui.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum FacematchResultDtoDecisao implements ValuedEnum {
    Match("match"),
    Nao_match("nao_match"),
    Entrada_invalida("entrada_invalida"),
    Imagem_inadequada("imagem_inadequada"),
    Expirada("expirada"),
    Falha_tecnica("falha_tecnica"),
    OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464("openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464");
    public final String value;
    FacematchResultDtoDecisao(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static FacematchResultDtoDecisao forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "match": return Match;
            case "nao_match": return Nao_match;
            case "entrada_invalida": return Entrada_invalida;
            case "imagem_inadequada": return Imagem_inadequada;
            case "expirada": return Expirada;
            case "falha_tecnica": return Falha_tecnica;
            case "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464": return OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464;
            default: return null;
        }
    }
}
