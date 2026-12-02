package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CasoLuzAuditadaDtoFalhas implements ValuedEnum {
    Cores("cores"),
    Score("score"),
    Reflexo("reflexo");
    public final String value;
    CasoLuzAuditadaDtoFalhas(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CasoLuzAuditadaDtoFalhas forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "cores": return Cores;
            case "score": return Score;
            case "reflexo": return Reflexo;
            default: return null;
        }
    }
}
