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
public class DossierResultDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * S em manifesto `/1`/`/2`
     */
    private java.util.List<ResultBlockDto> blocks;
    /**
     * The composedAt property
     */
    private OffsetDateTime composedAt;
    /**
     * Instante (UTC) em que o contedo foi descartado no prazo de reteno; presente, a resposta no traz blocos, resposta nem campos
     */
    private OffsetDateTime descartadoEm;
    /**
     * S em manifesto `/3`: estado de cada campo
     */
    private java.util.List<ResultFieldStatusDto> fields;
    /**
     * Formato do manifesto executado
     */
    private String format;
    /**
     * The id property
     */
    private String id;
    /**
     * The outcome property
     */
    private DossierResultDtoOutcome outcome;
    /**
     * S em manifesto `/3`: a resposta aninhada, com a forma publicada no produto; `null` em todo campo sem valor
     */
    private DossierResultDtoResponse response;
    /**
     * Instantiates a new {@link DossierResultDto} and sets the default values.
     */
    public DossierResultDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DossierResultDto}
     */
    @jakarta.annotation.Nonnull
    public static DossierResultDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DossierResultDto();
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
     * Gets the blocks property value. S em manifesto `/1`/`/2`
     * @return a {@link java.util.List<ResultBlockDto>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ResultBlockDto> getBlocks() {
        return this.blocks;
    }
    /**
     * Gets the composedAt property value. The composedAt property
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getComposedAt() {
        return this.composedAt;
    }
    /**
     * Gets the descartadoEm property value. Instante (UTC) em que o contedo foi descartado no prazo de reteno; presente, a resposta no traz blocos, resposta nem campos
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getDescartadoEm() {
        return this.descartadoEm;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("blocks", (n) -> { this.setBlocks(n.getCollectionOfObjectValues(ResultBlockDto::createFromDiscriminatorValue)); });
        deserializerMap.put("composedAt", (n) -> { this.setComposedAt(n.getOffsetDateTimeValue()); });
        deserializerMap.put("descartadoEm", (n) -> { this.setDescartadoEm(n.getOffsetDateTimeValue()); });
        deserializerMap.put("fields", (n) -> { this.setFields(n.getCollectionOfObjectValues(ResultFieldStatusDto::createFromDiscriminatorValue)); });
        deserializerMap.put("format", (n) -> { this.setFormat(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("outcome", (n) -> { this.setOutcome(n.getEnumValue(DossierResultDtoOutcome::forValue)); });
        deserializerMap.put("response", (n) -> { this.setResponse(n.getObjectValue(DossierResultDtoResponse::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the fields property value. S em manifesto `/3`: estado de cada campo
     * @return a {@link java.util.List<ResultFieldStatusDto>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ResultFieldStatusDto> getFields() {
        return this.fields;
    }
    /**
     * Gets the format property value. Formato do manifesto executado
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getFormat() {
        return this.format;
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
     * Gets the outcome property value. The outcome property
     * @return a {@link DossierResultDtoOutcome}
     */
    @jakarta.annotation.Nullable
    public DossierResultDtoOutcome getOutcome() {
        return this.outcome;
    }
    /**
     * Gets the response property value. S em manifesto `/3`: a resposta aninhada, com a forma publicada no produto; `null` em todo campo sem valor
     * @return a {@link DossierResultDtoResponse}
     */
    @jakarta.annotation.Nullable
    public DossierResultDtoResponse getResponse() {
        return this.response;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("blocks", this.getBlocks());
        writer.writeOffsetDateTimeValue("composedAt", this.getComposedAt());
        writer.writeOffsetDateTimeValue("descartadoEm", this.getDescartadoEm());
        writer.writeCollectionOfObjectValues("fields", this.getFields());
        writer.writeStringValue("format", this.getFormat());
        writer.writeStringValue("id", this.getId());
        writer.writeEnumValue("outcome", this.getOutcome());
        writer.writeObjectValue("response", this.getResponse());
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
     * Sets the blocks property value. S em manifesto `/1`/`/2`
     * @param value Value to set for the blocks property.
     */
    public void setBlocks(@jakarta.annotation.Nullable final java.util.List<ResultBlockDto> value) {
        this.blocks = value;
    }
    /**
     * Sets the composedAt property value. The composedAt property
     * @param value Value to set for the composedAt property.
     */
    public void setComposedAt(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.composedAt = value;
    }
    /**
     * Sets the descartadoEm property value. Instante (UTC) em que o contedo foi descartado no prazo de reteno; presente, a resposta no traz blocos, resposta nem campos
     * @param value Value to set for the descartadoEm property.
     */
    public void setDescartadoEm(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.descartadoEm = value;
    }
    /**
     * Sets the fields property value. S em manifesto `/3`: estado de cada campo
     * @param value Value to set for the fields property.
     */
    public void setFields(@jakarta.annotation.Nullable final java.util.List<ResultFieldStatusDto> value) {
        this.fields = value;
    }
    /**
     * Sets the format property value. Formato do manifesto executado
     * @param value Value to set for the format property.
     */
    public void setFormat(@jakarta.annotation.Nullable final String value) {
        this.format = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the outcome property value. The outcome property
     * @param value Value to set for the outcome property.
     */
    public void setOutcome(@jakarta.annotation.Nullable final DossierResultDtoOutcome value) {
        this.outcome = value;
    }
    /**
     * Sets the response property value. S em manifesto `/3`: a resposta aninhada, com a forma publicada no produto; `null` em todo campo sem valor
     * @param value Value to set for the response property.
     */
    public void setResponse(@jakarta.annotation.Nullable final DossierResultDtoResponse value) {
        this.response = value;
    }
}
