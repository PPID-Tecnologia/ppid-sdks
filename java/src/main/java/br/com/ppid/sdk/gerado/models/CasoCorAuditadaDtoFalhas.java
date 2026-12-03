package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CasoCorAuditadaDtoFalhas implements ValuedEnum {
    Direcao("direcao"),
    Reflexo("reflexo"),
    Pontuacao("pontuacao"),
    Pixels("pixels");
    public final String value;
    CasoCorAuditadaDtoFalhas(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CasoCorAuditadaDtoFalhas forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "direcao": return Direcao;
            case "reflexo": return Reflexo;
            case "pontuacao": return Pontuacao;
            case "pixels": return Pixels;
            default: return null;
        }
    }
}
