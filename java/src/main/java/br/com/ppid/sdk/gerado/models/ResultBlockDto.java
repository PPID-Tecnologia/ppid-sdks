package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ResultBlockDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The block property
     */
    private String block;
    /**
     * The coverage property
     */
    private ResultBlockDtoCoverage coverage;
    /**
     * The fields property
     */
    private java.util.List<ResultFieldDto> fields;
    /**
     * The revision property
     */
    private Double revision;
    /**
     * Instantiates a new {@link ResultBlockDto} and sets the default values.
     */
    public ResultBlockDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ResultBlockDto}
     */
    @jakarta.annotation.Nonnull
    public static ResultBlockDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ResultBlockDto();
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
     * Gets the block property value. The block property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getBlock() {
        return this.block;
    }
    /**
     * Gets the coverage property value. The coverage property
     * @return a {@link ResultBlockDtoCoverage}
     */
    @jakarta.annotation.Nullable
    public ResultBlockDtoCoverage getCoverage() {
        return this.coverage;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("block", (n) -> { this.setBlock(n.getStringValue()); });
        deserializerMap.put("coverage", (n) -> { this.setCoverage(n.getEnumValue(ResultBlockDtoCoverage::forValue)); });
        deserializerMap.put("fields", (n) -> { this.setFields(n.getCollectionOfObjectValues(ResultFieldDto::createFromDiscriminatorValue)); });
        deserializerMap.put("revision", (n) -> { this.setRevision(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the fields property value. The fields property
     * @return a {@link java.util.List<ResultFieldDto>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ResultFieldDto> getFields() {
        return this.fields;
    }
    /**
     * Gets the revision property value. The revision property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getRevision() {
        return this.revision;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("block", this.getBlock());
        writer.writeEnumValue("coverage", this.getCoverage());
        writer.writeCollectionOfObjectValues("fields", this.getFields());
        writer.writeDoubleValue("revision", this.getRevision());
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
     * Sets the block property value. The block property
     * @param value Value to set for the block property.
     */
    public void setBlock(@jakarta.annotation.Nullable final String value) {
        this.block = value;
    }
    /**
     * Sets the coverage property value. The coverage property
     * @param value Value to set for the coverage property.
     */
    public void setCoverage(@jakarta.annotation.Nullable final ResultBlockDtoCoverage value) {
        this.coverage = value;
    }
    /**
     * Sets the fields property value. The fields property
     * @param value Value to set for the fields property.
     */
    public void setFields(@jakarta.annotation.Nullable final java.util.List<ResultFieldDto> value) {
        this.fields = value;
    }
    /**
     * Sets the revision property value. The revision property
     * @param value Value to set for the revision property.
     */
    public void setRevision(@jakarta.annotation.Nullable final Double value) {
        this.revision = value;
    }
}
