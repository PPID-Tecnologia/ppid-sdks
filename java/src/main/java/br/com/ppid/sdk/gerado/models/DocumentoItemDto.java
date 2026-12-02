package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DocumentoItemDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The admitidoEm property
     */
    private String admitidoEm;
    /**
     * The concluidoEm property
     */
    private String concluidoEm;
    /**
     * The desfecho property
     */
    private DocumentoItemDtoDesfecho desfecho;
    /**
     * The estado property
     */
    private DocumentoItemDtoEstado estado;
    /**
     * The id property
     */
    private String id;
    /**
     * The tipo property
     */
    private DocumentoItemDtoTipo tipo;
    /**
     * Instantiates a new {@link DocumentoItemDto} and sets the default values.
     */
    public DocumentoItemDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DocumentoItemDto}
     */
    @jakarta.annotation.Nonnull
    public static DocumentoItemDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DocumentoItemDto();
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
     * Gets the admitidoEm property value. The admitidoEm property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAdmitidoEm() {
        return this.admitidoEm;
    }
    /**
     * Gets the concluidoEm property value. The concluidoEm property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getConcluidoEm() {
        return this.concluidoEm;
    }
    /**
     * Gets the desfecho property value. The desfecho property
     * @return a {@link DocumentoItemDtoDesfecho}
     */
    @jakarta.annotation.Nullable
    public DocumentoItemDtoDesfecho getDesfecho() {
        return this.desfecho;
    }
    /**
     * Gets the estado property value. The estado property
     * @return a {@link DocumentoItemDtoEstado}
     */
    @jakarta.annotation.Nullable
    public DocumentoItemDtoEstado getEstado() {
        return this.estado;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("admitidoEm", (n) -> { this.setAdmitidoEm(n.getStringValue()); });
        deserializerMap.put("concluidoEm", (n) -> { this.setConcluidoEm(n.getStringValue()); });
        deserializerMap.put("desfecho", (n) -> { this.setDesfecho(n.getEnumValue(DocumentoItemDtoDesfecho::forValue)); });
        deserializerMap.put("estado", (n) -> { this.setEstado(n.getEnumValue(DocumentoItemDtoEstado::forValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("tipo", (n) -> { this.setTipo(n.getEnumValue(DocumentoItemDtoTipo::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the id property value. The id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the tipo property value. The tipo property
     * @return a {@link DocumentoItemDtoTipo}
     */
    @jakarta.annotation.Nullable
    public DocumentoItemDtoTipo getTipo() {
        return this.tipo;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("admitidoEm", this.getAdmitidoEm());
        writer.writeStringValue("concluidoEm", this.getConcluidoEm());
        writer.writeEnumValue("desfecho", this.getDesfecho());
        writer.writeEnumValue("estado", this.getEstado());
        writer.writeStringValue("id", this.getId());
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
     * Sets the admitidoEm property value. The admitidoEm property
     * @param value Value to set for the admitidoEm property.
     */
    public void setAdmitidoEm(@jakarta.annotation.Nullable final String value) {
        this.admitidoEm = value;
    }
    /**
     * Sets the concluidoEm property value. The concluidoEm property
     * @param value Value to set for the concluidoEm property.
     */
    public void setConcluidoEm(@jakarta.annotation.Nullable final String value) {
        this.concluidoEm = value;
    }
    /**
     * Sets the desfecho property value. The desfecho property
     * @param value Value to set for the desfecho property.
     */
    public void setDesfecho(@jakarta.annotation.Nullable final DocumentoItemDtoDesfecho value) {
        this.desfecho = value;
    }
    /**
     * Sets the estado property value. The estado property
     * @param value Value to set for the estado property.
     */
    public void setEstado(@jakarta.annotation.Nullable final DocumentoItemDtoEstado value) {
        this.estado = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the tipo property value. The tipo property
     * @param value Value to set for the tipo property.
     */
    public void setTipo(@jakarta.annotation.Nullable final DocumentoItemDtoTipo value) {
        this.tipo = value;
    }
}
