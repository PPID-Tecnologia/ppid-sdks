package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.ValuedEnum;
import java.util.Objects;

/**
 * Imagem enviada ou recorte do rosto do documento.
 */
@jakarta.annotation.Generated("com.microsoft.kiota")
public enum DocumentoImagemDtoTipo implements ValuedEnum {
    Documento("documento"),
    Recorte("recorte");
    public final String value;
    DocumentoImagemDtoTipo(final String value) {
        this.value = value;
    }
    @jakarta.annotation.Nonnull
    public String getValue() { return this.value; }
    @jakarta.annotation.Nullable
    public static DocumentoImagemDtoTipo forValue(@jakarta.annotation.Nonnull final String searchValue) {
        Objects.requireNonNull(searchValue);
        switch(searchValue) {
            case "documento": return Documento;
            case "recorte": return Recorte;
            default: return null;
        }
    }
}
