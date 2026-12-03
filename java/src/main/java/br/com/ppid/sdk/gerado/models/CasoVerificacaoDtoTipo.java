package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CasoVerificacaoDtoTipo implements ValuedEnum {
    Documento("documento"),
    Liveness("liveness"),
    Facematch("facematch"),
    Validacao_biometrica("validacao_biometrica"),
    Dados_informados("dados_informados");
    public final String value;
    CasoVerificacaoDtoTipo(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CasoVerificacaoDtoTipo forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "documento": return Documento;
            case "liveness": return Liveness;
            case "facematch": return Facematch;
            case "validacao_biometrica": return Validacao_biometrica;
            case "dados_informados": return Dados_informados;
            default: return null;
        }
    }
}
