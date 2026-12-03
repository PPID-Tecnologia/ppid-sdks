package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

@jakarta.annotation.Generated("com.microsoft.kiota")
public enum DocumentoscopiaResultadoDtoAlertas implements ValuedEnum {
    Informacao_suspeita("informacao_suspeita"),
    Imagem_repetida("imagem_repetida"),
    Baixa_qualidade("baixa_qualidade"),
    Datas_inconsistentes("datas_inconsistentes"),
    Emissao_incompativel("emissao_incompativel"),
    Marca_sem_valor("marca_sem_valor"),
    Outro("outro");
    public final String value;
    DocumentoscopiaResultadoDtoAlertas(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static DocumentoscopiaResultadoDtoAlertas forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "informacao_suspeita": return Informacao_suspeita;
            case "imagem_repetida": return Imagem_repetida;
            case "baixa_qualidade": return Baixa_qualidade;
            case "datas_inconsistentes": return Datas_inconsistentes;
            case "emissao_incompativel": return Emissao_incompativel;
            case "marca_sem_valor": return Marca_sem_valor;
            case "outro": return Outro;
            default: return null;
        }
    }
}
