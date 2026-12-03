package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * `fracao` (0 a 1), `px`, `pontuacao` (score ou foco) ou `quantidade` (amostras).
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CasoMetricaDtoUnidade implements ValuedEnum {
    Fracao("fracao"),
    Px("px"),
    Pontuacao("pontuacao"),
    Quantidade("quantidade");
    public final String value;
    CasoMetricaDtoUnidade(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CasoMetricaDtoUnidade forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "fracao": return Fracao;
            case "px": return Px;
            case "pontuacao": return Pontuacao;
            case "quantidade": return Quantidade;
            default: return null;
        }
    }
}
