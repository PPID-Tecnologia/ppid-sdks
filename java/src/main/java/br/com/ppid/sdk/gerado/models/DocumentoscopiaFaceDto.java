package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DocumentoscopiaFaceDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Face encontrada nas bases de referncia.
     */
    private Boolean encontrada;
    /**
     * Similaridade da face encontrada (texto decimal de 4 casas, 01).
     */
    private String similaridade;
    /**
     * Instantiates a new {@link DocumentoscopiaFaceDto} and sets the default values.
     */
    public DocumentoscopiaFaceDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DocumentoscopiaFaceDto}
     */
    @jakarta.annotation.Nonnull
    public static DocumentoscopiaFaceDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DocumentoscopiaFaceDto();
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
     * Gets the encontrada property value. Face encontrada nas bases de referncia.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getEncontrada() {
        return this.encontrada;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("encontrada", (n) -> { this.setEncontrada(n.getBooleanValue()); });
        deserializerMap.put("similaridade", (n) -> { this.setSimilaridade(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the similaridade property value. Similaridade da face encontrada (texto decimal de 4 casas, 01).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSimilaridade() {
        return this.similaridade;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("encontrada", this.getEncontrada());
        writer.writeStringValue("similaridade", this.getSimilaridade());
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
     * Sets the encontrada property value. Face encontrada nas bases de referncia.
     * @param value Value to set for the encontrada property.
     */
    public void setEncontrada(@jakarta.annotation.Nullable final Boolean value) {
        this.encontrada = value;
    }
    /**
     * Sets the similaridade property value. Similaridade da face encontrada (texto decimal de 4 casas, 01).
     * @param value Value to set for the similaridade property.
     */
    public void setSimilaridade(@jakarta.annotation.Nullable final String value) {
        this.similaridade = value;
    }
}
