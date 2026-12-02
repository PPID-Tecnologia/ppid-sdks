package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class EnabledProductDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The inputs property
     */
    private java.util.List<ProductInputDto> inputs;
    /**
     * The key property
     */
    private String key;
    /**
     * The line property
     */
    private EnabledProductDtoLine line;
    /**
     * The name property
     */
    private String name;
    /**
     * The offer property
     */
    private EnabledOfferDto offer;
    /**
     * The processo property
     */
    private EnabledProductDtoProcesso processo;
    /**
     * The productId property
     */
    private String productId;
    /**
     * The response property
     */
    private java.util.List<EnabledProductDtoResponse> response;
    /**
     * The version property
     */
    private Double version;
    /**
     * Instantiates a new {@link EnabledProductDto} and sets the default values.
     */
    public EnabledProductDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link EnabledProductDto}
     */
    @jakarta.annotation.Nonnull
    public static EnabledProductDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new EnabledProductDto();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(9);
        deserializerMap.put("inputs", (n) -> { this.setInputs(n.getCollectionOfObjectValues(ProductInputDto::createFromDiscriminatorValue)); });
        deserializerMap.put("key", (n) -> { this.setKey(n.getStringValue()); });
        deserializerMap.put("line", (n) -> { this.setLine(n.getEnumValue(EnabledProductDtoLine::forValue)); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("offer", (n) -> { this.setOffer(n.getObjectValue(EnabledOfferDto::createFromDiscriminatorValue)); });
        deserializerMap.put("processo", (n) -> { this.setProcesso(n.getObjectValue(EnabledProductDtoProcesso::createFromDiscriminatorValue)); });
        deserializerMap.put("productId", (n) -> { this.setProductId(n.getStringValue()); });
        deserializerMap.put("response", (n) -> { this.setResponse(n.getCollectionOfObjectValues(EnabledProductDtoResponse::createFromDiscriminatorValue)); });
        deserializerMap.put("version", (n) -> { this.setVersion(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the inputs property value. The inputs property
     * @return a {@link java.util.List<ProductInputDto>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ProductInputDto> getInputs() {
        return this.inputs;
    }
    /**
     * Gets the key property value. The key property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getKey() {
        return this.key;
    }
    /**
     * Gets the line property value. The line property
     * @return a {@link EnabledProductDtoLine}
     */
    @jakarta.annotation.Nullable
    public EnabledProductDtoLine getLine() {
        return this.line;
    }
    /**
     * Gets the name property value. The name property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getName() {
        return this.name;
    }
    /**
     * Gets the offer property value. The offer property
     * @return a {@link EnabledOfferDto}
     */
    @jakarta.annotation.Nullable
    public EnabledOfferDto getOffer() {
        return this.offer;
    }
    /**
     * Gets the processo property value. The processo property
     * @return a {@link EnabledProductDtoProcesso}
     */
    @jakarta.annotation.Nullable
    public EnabledProductDtoProcesso getProcesso() {
        return this.processo;
    }
    /**
     * Gets the productId property value. The productId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getProductId() {
        return this.productId;
    }
    /**
     * Gets the response property value. The response property
     * @return a {@link java.util.List<EnabledProductDtoResponse>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<EnabledProductDtoResponse> getResponse() {
        return this.response;
    }
    /**
     * Gets the version property value. The version property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getVersion() {
        return this.version;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("inputs", this.getInputs());
        writer.writeStringValue("key", this.getKey());
        writer.writeEnumValue("line", this.getLine());
        writer.writeStringValue("name", this.getName());
        writer.writeObjectValue("offer", this.getOffer());
        writer.writeObjectValue("processo", this.getProcesso());
        writer.writeStringValue("productId", this.getProductId());
        writer.writeCollectionOfObjectValues("response", this.getResponse());
        writer.writeDoubleValue("version", this.getVersion());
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
     * Sets the inputs property value. The inputs property
     * @param value Value to set for the inputs property.
     */
    public void setInputs(@jakarta.annotation.Nullable final java.util.List<ProductInputDto> value) {
        this.inputs = value;
    }
    /**
     * Sets the key property value. The key property
     * @param value Value to set for the key property.
     */
    public void setKey(@jakarta.annotation.Nullable final String value) {
        this.key = value;
    }
    /**
     * Sets the line property value. The line property
     * @param value Value to set for the line property.
     */
    public void setLine(@jakarta.annotation.Nullable final EnabledProductDtoLine value) {
        this.line = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the offer property value. The offer property
     * @param value Value to set for the offer property.
     */
    public void setOffer(@jakarta.annotation.Nullable final EnabledOfferDto value) {
        this.offer = value;
    }
    /**
     * Sets the processo property value. The processo property
     * @param value Value to set for the processo property.
     */
    public void setProcesso(@jakarta.annotation.Nullable final EnabledProductDtoProcesso value) {
        this.processo = value;
    }
    /**
     * Sets the productId property value. The productId property
     * @param value Value to set for the productId property.
     */
    public void setProductId(@jakarta.annotation.Nullable final String value) {
        this.productId = value;
    }
    /**
     * Sets the response property value. The response property
     * @param value Value to set for the response property.
     */
    public void setResponse(@jakarta.annotation.Nullable final java.util.List<EnabledProductDtoResponse> value) {
        this.response = value;
    }
    /**
     * Sets the version property value. The version property
     * @param value Value to set for the version property.
     */
    public void setVersion(@jakarta.annotation.Nullable final Double value) {
        this.version = value;
    }
}
