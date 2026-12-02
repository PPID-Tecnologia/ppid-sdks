package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum DocumentoConsultaPendenteDtoEstado implements ValuedEnum {
    Aguardando_envio("aguardando_envio"),
    Processando("processando");
    public final String value;
    DocumentoConsultaPendenteDtoEstado(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static DocumentoConsultaPendenteDtoEstado forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "aguardando_envio": return Aguardando_envio;
            case "processando": return Processando;
            default: return null;
        }
    }
}
