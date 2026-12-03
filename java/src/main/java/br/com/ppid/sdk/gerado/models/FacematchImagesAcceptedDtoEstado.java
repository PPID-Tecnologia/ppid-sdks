package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Imagens recebidas; o resultado sai pelo GET da operao.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum FacematchImagesAcceptedDtoEstado implements ValuedEnum {
    Processando("processando");
    public final String value;
    FacematchImagesAcceptedDtoEstado(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static FacematchImagesAcceptedDtoEstado forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "processando": return Processando;
            default: return null;
        }
    }
}
