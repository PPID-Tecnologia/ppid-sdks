package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Por que a imagem foi recusada no preparo (`imagem_inadequada`); `null` nos demais.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CasoLeituraDocumentoDtoMotivo implements ValuedEnum {
    Foco("foco"),
    Reflexo("reflexo"),
    Resolucao("resolucao"),
    Corte("corte");
    public final String value;
    CasoLeituraDocumentoDtoMotivo(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CasoLeituraDocumentoDtoMotivo forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "foco": return Foco;
            case "reflexo": return Reflexo;
            case "resolucao": return Resolucao;
            case "corte": return Corte;
            default: return null;
        }
    }
}
