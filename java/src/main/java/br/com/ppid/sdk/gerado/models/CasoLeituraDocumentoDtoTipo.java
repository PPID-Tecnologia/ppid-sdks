package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Tipo do documento, quando identificado.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CasoLeituraDocumentoDtoTipo implements ValuedEnum {
    Cnh("cnh"),
    Cin("cin"),
    Rg("rg"),
    Certidao_nascimento("certidao_nascimento"),
    Rnm("rnm"),
    OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464("openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464");
    public final String value;
    CasoLeituraDocumentoDtoTipo(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CasoLeituraDocumentoDtoTipo forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "cnh": return Cnh;
            case "cin": return Cin;
            case "rg": return Rg;
            case "certidao_nascimento": return Certidao_nascimento;
            case "rnm": return Rnm;
            case "openapi-json-null-sentinel-value-2BF93600-0FE4-4250-987A-E5DDB203E464": return OpenapiJsonNullSentinelValue2BF936000FE44250987AE5DDB203E464;
            default: return null;
        }
    }
}
