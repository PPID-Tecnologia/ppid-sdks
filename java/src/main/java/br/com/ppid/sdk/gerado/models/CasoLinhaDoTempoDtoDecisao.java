package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CasoLinhaDoTempoDtoDecisao implements ValuedEnum {
    Aprovado("aprovado"),
    Reprovado("reprovado");
    public final String value;
    CasoLinhaDoTempoDtoDecisao(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CasoLinhaDoTempoDtoDecisao forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "aprovado": return Aprovado;
            case "reprovado": return Reprovado;
            default: return null;
        }
    }
}
