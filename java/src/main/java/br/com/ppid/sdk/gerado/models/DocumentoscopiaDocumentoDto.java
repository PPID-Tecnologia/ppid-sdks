package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DocumentoscopiaDocumentoDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The lado property
     */
    private DocumentoscopiaDocumentoDtoLado lado;
    /**
     * The tipo property
     */
    private DocumentoscopiaDocumentoDtoTipo tipo;
    /**
     * Instantiates a new {@link DocumentoscopiaDocumentoDto} and sets the default values.
     */
    public DocumentoscopiaDocumentoDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DocumentoscopiaDocumentoDto}
     */
    @jakarta.annotation.Nonnull
    public static DocumentoscopiaDocumentoDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DocumentoscopiaDocumentoDto();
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("lado", (n) -> { this.setLado(n.getEnumValue(DocumentoscopiaDocumentoDtoLado::forValue)); });
        deserializerMap.put("tipo", (n) -> { this.setTipo(n.getEnumValue(DocumentoscopiaDocumentoDtoTipo::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the lado property value. The lado property
     * @return a {@link DocumentoscopiaDocumentoDtoLado}
     */
    @jakarta.annotation.Nullable
    public DocumentoscopiaDocumentoDtoLado getLado() {
        return this.lado;
    }
    /**
     * Gets the tipo property value. The tipo property
     * @return a {@link DocumentoscopiaDocumentoDtoTipo}
     */
    @jakarta.annotation.Nullable
    public DocumentoscopiaDocumentoDtoTipo getTipo() {
        return this.tipo;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("lado", this.getLado());
        writer.writeEnumValue("tipo", this.getTipo());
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
     * Sets the lado property value. The lado property
     * @param value Value to set for the lado property.
     */
    public void setLado(@jakarta.annotation.Nullable final DocumentoscopiaDocumentoDtoLado value) {
        this.lado = value;
    }
    /**
     * Sets the tipo property value. The tipo property
     * @param value Value to set for the tipo property.
     */
    public void setTipo(@jakarta.annotation.Nullable final DocumentoscopiaDocumentoDtoTipo value) {
        this.tipo = value;
    }
}
