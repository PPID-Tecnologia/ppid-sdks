package br.com.ppid.sdk.gerado.v1.liveness.sessoes.item.relatoriopdf;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum GetIncluirEvidenciasQueryParameterType implements ValuedEnum {
    True("true"),
    False("false");
    public final String value;
    GetIncluirEvidenciasQueryParameterType(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static GetIncluirEvidenciasQueryParameterType forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "true": return True;
            case "false": return False;
            default: return null;
        }
    }
}
