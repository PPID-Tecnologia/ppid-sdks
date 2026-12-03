package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Quadro-chave.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum LivenessEvidenceDtoTipo implements ValuedEnum {
    Frontal("frontal"),
    Desafio("desafio"),
    Luz("luz");
    public final String value;
    LivenessEvidenceDtoTipo(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static LivenessEvidenceDtoTipo forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "frontal": return Frontal;
            case "desafio": return Desafio;
            case "luz": return Luz;
            default: return null;
        }
    }
}
