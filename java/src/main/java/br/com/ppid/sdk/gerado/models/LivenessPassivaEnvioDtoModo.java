package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Modo do envio (entra na identidade do envio; ausente = sincrono). `sincrono`: 200 com o resultado se o desfecho sai dentro da espera, seno 202 e o processamento continua; `assincrono`: 202.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum LivenessPassivaEnvioDtoModo implements ValuedEnum {
    Sincrono("sincrono"),
    Assincrono("assincrono");
    public final String value;
    LivenessPassivaEnvioDtoModo(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static LivenessPassivaEnvioDtoModo forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "sincrono": return Sincrono;
            case "assincrono": return Assincrono;
            default: return null;
        }
    }
}
