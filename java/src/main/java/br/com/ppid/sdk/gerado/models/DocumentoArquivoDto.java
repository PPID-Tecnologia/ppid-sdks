package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DocumentoArquivoDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Arquivo em base64 (JPEG, PNG, WebP ou PDF, pelos magic bytes). Limites de bytes e de pixels.
     */
    private byte[] conteudo;
    /**
     * Tipo declarado; informativo (vale o contedo).
     */
    private String tipoMidia;
    /**
     * Instantiates a new {@link DocumentoArquivoDto} and sets the default values.
     */
    public DocumentoArquivoDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DocumentoArquivoDto}
     */
    @jakarta.annotation.Nonnull
    public static DocumentoArquivoDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DocumentoArquivoDto();
    }
    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return a {@link Map<String, Object>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, Object> getAdditionalData() {
        return this.additionalData;
    }
    /**
     * Gets the conteudo property value. Arquivo em base64 (JPEG, PNG, WebP ou PDF, pelos magic bytes). Limites de bytes e de pixels.
     * @return a {@link byte[]}
     */
    @jakarta.annotation.Nullable
    public byte[] getConteudo() {
        return this.conteudo;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("conteudo", (n) -> { this.setConteudo(n.getByteArrayValue()); });
        deserializerMap.put("tipoMidia", (n) -> { this.setTipoMidia(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the tipoMidia property value. Tipo declarado; informativo (vale o contedo).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTipoMidia() {
        return this.tipoMidia;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeByteArrayValue("conteudo", this.getConteudo());
        writer.writeStringValue("tipoMidia", this.getTipoMidia());
        writer.writeAdditionalData(this.getAdditionalData());
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the conteudo property value. Arquivo em base64 (JPEG, PNG, WebP ou PDF, pelos magic bytes). Limites de bytes e de pixels.
     * @param value Value to set for the conteudo property.
     */
    public void setConteudo(@jakarta.annotation.Nullable final byte[] value) {
        this.conteudo = value;
    }
    /**
     * Sets the tipoMidia property value. Tipo declarado; informativo (vale o contedo).
     * @param value Value to set for the tipoMidia property.
     */
    public void setTipoMidia(@jakarta.annotation.Nullable final String value) {
        this.tipoMidia = value;
    }
}
