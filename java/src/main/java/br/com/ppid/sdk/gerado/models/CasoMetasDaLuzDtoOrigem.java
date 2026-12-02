package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * `gravadas`: limiares de luz gravados na tentativa (desde a deciso por contagem, com as janelas de mdia). `vigentes`: tentativa antiga, sem os limiares de luz em `liveness_result.limiares` (s spoof e identidade); valem as opes do motor de liveness em vigor no servidor.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CasoMetasDaLuzDtoOrigem implements ValuedEnum {
    Gravadas("gravadas"),
    Vigentes("vigentes");
    public final String value;
    CasoMetasDaLuzDtoOrigem(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CasoMetasDaLuzDtoOrigem forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "gravadas": return Gravadas;
            case "vigentes": return Vigentes;
            default: return null;
        }
    }
}
