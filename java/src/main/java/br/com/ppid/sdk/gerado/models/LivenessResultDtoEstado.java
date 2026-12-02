package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * `em_captura` s com uma tentativa em captura; a sesso aberta sem tentativa em captura (nenhuma ainda, ou reaberta para nova tentativa)  `criada`.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum LivenessResultDtoEstado implements ValuedEnum {
    Criada("criada"),
    Em_captura("em_captura"),
    Processando("processando"),
    Aprovada("aprovada"),
    Reprovada("reprovada"),
    Inconclusiva("inconclusiva"),
    Expirada("expirada"),
    Cancelada("cancelada"),
    Falha_tecnica("falha_tecnica");
    public final String value;
    LivenessResultDtoEstado(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static LivenessResultDtoEstado forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "criada": return Criada;
            case "em_captura": return Em_captura;
            case "processando": return Processando;
            case "aprovada": return Aprovada;
            case "reprovada": return Reprovada;
            case "inconclusiva": return Inconclusiva;
            case "expirada": return Expirada;
            case "cancelada": return Cancelada;
            case "falha_tecnica": return Falha_tecnica;
            default: return null;
        }
    }
}
