package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DocumentoDescartadoDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Fim do prazo de descarte (admisso + reteno): os dados do documento no so mais devolvidos.
     */
    private OffsetDateTime descartadoEm;
    /**
     * Desfecho do documento.
     */
    private DocumentoDescartadoDtoDesfecho desfecho;
    /**
     * Tipo do documento identificado; `null` sem tipo nico.
     */
    private DocumentoDescartadoDtoDocumento documento;
    /**
     * The estado property
     */
    private DocumentoDescartadoDtoEstado estado;
    /**
     * The id property
     */
    private String id;
    /**
     * Instantiates a new {@link DocumentoDescartadoDto} and sets the default values.
     */
    public DocumentoDescartadoDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DocumentoDescartadoDto}
     */
    @jakarta.annotation.Nonnull
    public static DocumentoDescartadoDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DocumentoDescartadoDto();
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
     * Gets the descartadoEm property value. Fim do prazo de descarte (admisso + reteno): os dados do documento no so mais devolvidos.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getDescartadoEm() {
        return this.descartadoEm;
    }
    /**
     * Gets the desfecho property value. Desfecho do documento.
     * @return a {@link DocumentoDescartadoDtoDesfecho}
     */
    @jakarta.annotation.Nullable
    public DocumentoDescartadoDtoDesfecho getDesfecho() {
        return this.desfecho;
    }
    /**
     * Gets the documento property value. Tipo do documento identificado; `null` sem tipo nico.
     * @return a {@link DocumentoDescartadoDtoDocumento}
     */
    @jakarta.annotation.Nullable
    public DocumentoDescartadoDtoDocumento getDocumento() {
        return this.documento;
    }
    /**
     * Gets the estado property value. The estado property
     * @return a {@link DocumentoDescartadoDtoEstado}
     */
    @jakarta.annotation.Nullable
    public DocumentoDescartadoDtoEstado getEstado() {
        return this.estado;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("descartadoEm", (n) -> { this.setDescartadoEm(n.getOffsetDateTimeValue()); });
        deserializerMap.put("desfecho", (n) -> { this.setDesfecho(n.getEnumValue(DocumentoDescartadoDtoDesfecho::forValue)); });
        deserializerMap.put("documento", (n) -> { this.setDocumento(n.getObjectValue(DocumentoDescartadoDtoDocumento::createFromDiscriminatorValue)); });
        deserializerMap.put("estado", (n) -> { this.setEstado(n.getEnumValue(DocumentoDescartadoDtoEstado::forValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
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
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("descartadoEm", this.getDescartadoEm());
        writer.writeEnumValue("desfecho", this.getDesfecho());
        writer.writeObjectValue("documento", this.getDocumento());
        writer.writeEnumValue("estado", this.getEstado());
        writer.writeStringValue("id", this.getId());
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
     * Sets the descartadoEm property value. Fim do prazo de descarte (admisso + reteno): os dados do documento no so mais devolvidos.
     * @param value Value to set for the descartadoEm property.
     */
    public void setDescartadoEm(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.descartadoEm = value;
    }
    /**
     * Sets the desfecho property value. Desfecho do documento.
     * @param value Value to set for the desfecho property.
     */
    public void setDesfecho(@jakarta.annotation.Nullable final DocumentoDescartadoDtoDesfecho value) {
        this.desfecho = value;
    }
    /**
     * Sets the documento property value. Tipo do documento identificado; `null` sem tipo nico.
     * @param value Value to set for the documento property.
     */
    public void setDocumento(@jakarta.annotation.Nullable final DocumentoDescartadoDtoDocumento value) {
        this.documento = value;
    }
    /**
     * Sets the estado property value. The estado property
     * @param value Value to set for the estado property.
     */
    public void setEstado(@jakarta.annotation.Nullable final DocumentoDescartadoDtoEstado value) {
        this.estado = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
}
