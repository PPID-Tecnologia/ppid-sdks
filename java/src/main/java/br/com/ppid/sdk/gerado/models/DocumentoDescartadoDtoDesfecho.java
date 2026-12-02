package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Desfecho do documento.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum DocumentoDescartadoDtoDesfecho implements ValuedEnum {
    Concluida("concluida"),
    Nao_identificado("nao_identificado"),
    Imagem_inadequada("imagem_inadequada"),
    Imagens_divergentes("imagens_divergentes"),
    Multiplos_documentos("multiplos_documentos"),
    Falha_tecnica("falha_tecnica");
    public final String value;
    DocumentoDescartadoDtoDesfecho(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static DocumentoDescartadoDtoDesfecho forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "concluida": return Concluida;
            case "nao_identificado": return Nao_identificado;
            case "imagem_inadequada": return Imagem_inadequada;
            case "imagens_divergentes": return Imagens_divergentes;
            case "multiplos_documentos": return Multiplos_documentos;
            case "falha_tecnica": return Falha_tecnica;
            default: return null;
        }
    }
}
