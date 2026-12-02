package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * S se o nascimento foi informado (data civil).
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CasoConferenciaDadosDtoDataNascimento implements ValuedEnum {
    Confere("confere"),
    Diverge("diverge"),
    Nao_lido("nao_lido");
    public final String value;
    CasoConferenciaDadosDtoDataNascimento(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CasoConferenciaDadosDtoDataNascimento forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "confere": return Confere;
            case "diverge": return Diverge;
            case "nao_lido": return Nao_lido;
            default: return null;
        }
    }
}
