package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum CasoLinhaDoTempoDtoEvento implements ValuedEnum {
    Admitido("admitido"),
    Em_revisao("em_revisao"),
    Atribuido("atribuido"),
    Liberado("liberado"),
    Assumido("assumido"),
    Nova_coleta("nova_coleta"),
    Alerta_fila("alerta_fila"),
    Retencao_vencida("retencao_vencida"),
    Decidido("decidido"),
    Concluido("concluido");
    public final String value;
    CasoLinhaDoTempoDtoEvento(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static CasoLinhaDoTempoDtoEvento forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "admitido": return Admitido;
            case "em_revisao": return Em_revisao;
            case "atribuido": return Atribuido;
            case "liberado": return Liberado;
            case "assumido": return Assumido;
            case "nova_coleta": return Nova_coleta;
            case "alerta_fila": return Alerta_fila;
            case "retencao_vencida": return Retencao_vencida;
            case "decidido": return Decidido;
            case "concluido": return Concluido;
            default: return null;
        }
    }
}
