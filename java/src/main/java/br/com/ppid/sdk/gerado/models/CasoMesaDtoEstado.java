package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Estado da deciso do caso; `em_revisao` ou `atribuido` na fila.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CasoMesaDtoEstado implements ValuedEnum {
    Pendente("pendente"),
    Aprovado("aprovado"),
    Reprovado("reprovado"),
    Em_revisao("em_revisao"),
    Atribuido("atribuido");
    public final String value;
    CasoMesaDtoEstado(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CasoMesaDtoEstado forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "pendente": return Pendente;
            case "aprovado": return Aprovado;
            case "reprovado": return Reprovado;
            case "em_revisao": return Em_revisao;
            case "atribuido": return Atribuido;
            default: return null;
        }
    }
}
