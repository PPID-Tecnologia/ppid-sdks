package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CasoLuzAuditadaDtoEstado implements ValuedEnum {
    Passed("passed"),
    Parcial("parcial"),
    Failed("failed"),
    Inconclusive("inconclusive"),
    Pulada("pulada");
    public final String value;
    CasoLuzAuditadaDtoEstado(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CasoLuzAuditadaDtoEstado forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "passed": return Passed;
            case "parcial": return Parcial;
            case "failed": return Failed;
            case "inconclusive": return Inconclusive;
            case "pulada": return Pulada;
            default: return null;
        }
    }
}
