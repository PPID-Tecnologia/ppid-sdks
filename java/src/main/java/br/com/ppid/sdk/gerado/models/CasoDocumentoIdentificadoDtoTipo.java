package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CasoDocumentoIdentificadoDtoTipo implements ValuedEnum {
    Cnh("cnh"),
    Cin("cin"),
    Rg("rg"),
    Certidao_nascimento("certidao_nascimento"),
    Rnm("rnm");
    public final String value;
    CasoDocumentoIdentificadoDtoTipo(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CasoDocumentoIdentificadoDtoTipo forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "cnh": return Cnh;
            case "cin": return Cin;
            case "rg": return Rg;
            case "certidao_nascimento": return Certidao_nascimento;
            case "rnm": return Rnm;
            default: return null;
        }
    }
}
