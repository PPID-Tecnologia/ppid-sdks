package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * S com `indisponivel`: descarte que falhou, evidncia sem registro, prazo de descarte vencido ou evidncia em quarentena (integridade divergente ou objeto ausente no armazenamento; nunca servida).
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum LivenessEvidenceDtoMotivo implements ValuedEnum {
    Falha_descarte("falha_descarte"),
    Ausente("ausente"),
    Vencida("vencida"),
    Quarentena("quarentena");
    public final String value;
    LivenessEvidenceDtoMotivo(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static LivenessEvidenceDtoMotivo forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "falha_descarte": return Falha_descarte;
            case "ausente": return Ausente;
            case "vencida": return Vencida;
            case "quarentena": return Quarentena;
            default: return null;
        }
    }
}
