package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CasoMetricaDtoChave implements ValuedEnum {
    Quadros_reais("quadros_reais"),
    Mediana_real("mediana_real"),
    Identidade("identidade"),
    Amostras("amostras"),
    Similaridade("similaridade"),
    Resolucao("resolucao"),
    Foco("foco"),
    Reflexo("reflexo");
    public final String value;
    CasoMetricaDtoChave(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CasoMetricaDtoChave forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "quadros_reais": return Quadros_reais;
            case "mediana_real": return Mediana_real;
            case "identidade": return Identidade;
            case "amostras": return Amostras;
            case "similaridade": return Similaridade;
            case "resolucao": return Resolucao;
            case "foco": return Foco;
            case "reflexo": return Reflexo;
            default: return null;
        }
    }
}
