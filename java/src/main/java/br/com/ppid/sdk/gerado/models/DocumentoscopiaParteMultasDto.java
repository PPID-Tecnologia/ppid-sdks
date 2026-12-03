package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DocumentoscopiaParteMultasDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * `indisponivel`: no respondido (no cobrado).
     */
    private DocumentoscopiaParteMultasDtoEstado estado;
    /**
     * S quando `respondido`.
     */
    private DocumentoscopiaMultasDto resultado;
    /**
     * Instantiates a new {@link DocumentoscopiaParteMultasDto} and sets the default values.
     */
    public DocumentoscopiaParteMultasDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DocumentoscopiaParteMultasDto}
     */
    @jakarta.annotation.Nonnull
    public static DocumentoscopiaParteMultasDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DocumentoscopiaParteMultasDto();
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
     * Gets the estado property value. `indisponivel`: no respondido (no cobrado).
     * @return a {@link DocumentoscopiaParteMultasDtoEstado}
     */
    @jakarta.annotation.Nullable
    public DocumentoscopiaParteMultasDtoEstado getEstado() {
        return this.estado;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("estado", (n) -> { this.setEstado(n.getEnumValue(DocumentoscopiaParteMultasDtoEstado::forValue)); });
        deserializerMap.put("resultado", (n) -> { this.setResultado(n.getObjectValue(DocumentoscopiaMultasDto::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the resultado property value. S quando `respondido`.
     * @return a {@link DocumentoscopiaMultasDto}
     */
    @jakarta.annotation.Nullable
    public DocumentoscopiaMultasDto getResultado() {
        return this.resultado;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("estado", this.getEstado());
        writer.writeObjectValue("resultado", this.getResultado());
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
     * Sets the estado property value. `indisponivel`: no respondido (no cobrado).
     * @param value Value to set for the estado property.
     */
    public void setEstado(@jakarta.annotation.Nullable final DocumentoscopiaParteMultasDtoEstado value) {
        this.estado = value;
    }
    /**
     * Sets the resultado property value. S quando `respondido`.
     * @param value Value to set for the resultado property.
     */
    public void setResultado(@jakarta.annotation.Nullable final DocumentoscopiaMultasDto value) {
        this.resultado = value;
    }
}
