package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum BiometricOperationListItemDtoProduto implements ValuedEnum {
    Liveness("liveness"),
    Facematch("facematch");
    public final String value;
    BiometricOperationListItemDtoProduto(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static BiometricOperationListItemDtoProduto forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "liveness": return Liveness;
            case "facematch": return Facematch;
            default: return null;
        }
    }
}
