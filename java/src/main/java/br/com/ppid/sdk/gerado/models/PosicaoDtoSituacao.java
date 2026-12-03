package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum PosicaoDtoSituacao implements ValuedEnum {
    Pendente("pendente"),
    Aprovada("aprovada"),
    Esgotada("esgotada");
    public final String value;
    PosicaoDtoSituacao(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static PosicaoDtoSituacao forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "pendente": return Pendente;
            case "aprovada": return Aprovada;
            case "esgotada": return Esgotada;
            default: return null;
        }
    }
}
