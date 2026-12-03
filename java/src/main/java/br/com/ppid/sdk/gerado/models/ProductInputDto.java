package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ProductInputDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The config property
     */
    private Boolean config;
    /**
     * The label property
     */
    private String label;
    /**
     * The multiple property
     */
    private Boolean multiple;
    /**
     * The name property
     */
    private String name;
    /**
     * The options property
     */
    private java.util.List<ProductInputOptionDto> options;
    /**
     * The range property
     */
    private Boolean range;
    /**
     * The required property
     */
    private Boolean required;
    /**
     * Tipo da entrada. A API recebe o valor cannico, sem mscara: CEP com 8 dgitos; placa em maisculas, sem hfen (ABC1234 ou ABC1D23); CNJ com 20 dgitos; EAN s com dgitos (8 ou 13); CPF e CNPJ s com dgitos; UF com a sigla em maisculas (SP).
     */
    private ProductInputDtoType type;
    /**
     * Instantiates a new {@link ProductInputDto} and sets the default values.
     */
    public ProductInputDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ProductInputDto}
     */
    @jakarta.annotation.Nonnull
    public static ProductInputDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ProductInputDto();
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
     * Gets the config property value. The config property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getConfig() {
        return this.config;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("config", (n) -> { this.setConfig(n.getBooleanValue()); });
        deserializerMap.put("label", (n) -> { this.setLabel(n.getStringValue()); });
        deserializerMap.put("multiple", (n) -> { this.setMultiple(n.getBooleanValue()); });
        deserializerMap.put("name", (n) -> { this.setName(n.getStringValue()); });
        deserializerMap.put("options", (n) -> { this.setOptions(n.getCollectionOfObjectValues(ProductInputOptionDto::createFromDiscriminatorValue)); });
        deserializerMap.put("range", (n) -> { this.setRange(n.getBooleanValue()); });
        deserializerMap.put("required", (n) -> { this.setRequired(n.getBooleanValue()); });
        deserializerMap.put("type", (n) -> { this.setType(n.getEnumValue(ProductInputDtoType::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the label property value. The label property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLabel() {
        return this.label;
    }
    /**
     * Gets the multiple property value. The multiple property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getMultiple() {
        return this.multiple;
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
     * Gets the options property value. The options property
     * @return a {@link java.util.List<ProductInputOptionDto>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ProductInputOptionDto> getOptions() {
        return this.options;
    }
    /**
     * Gets the range property value. The range property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getRange() {
        return this.range;
    }
    /**
     * Gets the required property value. The required property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getRequired() {
        return this.required;
    }
    /**
     * Gets the type property value. Tipo da entrada. A API recebe o valor cannico, sem mscara: CEP com 8 dgitos; placa em maisculas, sem hfen (ABC1234 ou ABC1D23); CNJ com 20 dgitos; EAN s com dgitos (8 ou 13); CPF e CNPJ s com dgitos; UF com a sigla em maisculas (SP).
     * @return a {@link ProductInputDtoType}
     */
    @jakarta.annotation.Nullable
    public ProductInputDtoType getType() {
        return this.type;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("config", this.getConfig());
        writer.writeStringValue("label", this.getLabel());
        writer.writeBooleanValue("multiple", this.getMultiple());
        writer.writeStringValue("name", this.getName());
        writer.writeCollectionOfObjectValues("options", this.getOptions());
        writer.writeBooleanValue("range", this.getRange());
        writer.writeBooleanValue("required", this.getRequired());
        writer.writeEnumValue("type", this.getType());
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
     * Sets the config property value. The config property
     * @param value Value to set for the config property.
     */
    public void setConfig(@jakarta.annotation.Nullable final Boolean value) {
        this.config = value;
    }
    /**
     * Sets the label property value. The label property
     * @param value Value to set for the label property.
     */
    public void setLabel(@jakarta.annotation.Nullable final String value) {
        this.label = value;
    }
    /**
     * Sets the multiple property value. The multiple property
     * @param value Value to set for the multiple property.
     */
    public void setMultiple(@jakarta.annotation.Nullable final Boolean value) {
        this.multiple = value;
    }
    /**
     * Sets the name property value. The name property
     * @param value Value to set for the name property.
     */
    public void setName(@jakarta.annotation.Nullable final String value) {
        this.name = value;
    }
    /**
     * Sets the options property value. The options property
     * @param value Value to set for the options property.
     */
    public void setOptions(@jakarta.annotation.Nullable final java.util.List<ProductInputOptionDto> value) {
        this.options = value;
    }
    /**
     * Sets the range property value. The range property
     * @param value Value to set for the range property.
     */
    public void setRange(@jakarta.annotation.Nullable final Boolean value) {
        this.range = value;
    }
    /**
     * Sets the required property value. The required property
     * @param value Value to set for the required property.
     */
    public void setRequired(@jakarta.annotation.Nullable final Boolean value) {
        this.required = value;
    }
    /**
     * Sets the type property value. Tipo da entrada. A API recebe o valor cannico, sem mscara: CEP com 8 dgitos; placa em maisculas, sem hfen (ABC1234 ou ABC1D23); CNJ com 20 dgitos; EAN s com dgitos (8 ou 13); CPF e CNPJ s com dgitos; UF com a sigla em maisculas (SP).
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final ProductInputDtoType value) {
        this.type = value;
    }
}
