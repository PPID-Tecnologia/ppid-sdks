package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class EnabledOfferDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The offerId property
     */
    private String offerId;
    /**
     * The price property
     */
    private MoneyDto price;
    /**
     * The synthetic property
     */
    private Boolean synthetic;
    /**
     * The version property
     */
    private Double version;
    /**
     * Instantiates a new {@link EnabledOfferDto} and sets the default values.
     */
    public EnabledOfferDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link EnabledOfferDto}
     */
    @jakarta.annotation.Nonnull
    public static EnabledOfferDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new EnabledOfferDto();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("offerId", (n) -> { this.setOfferId(n.getStringValue()); });
        deserializerMap.put("price", (n) -> { this.setPrice(n.getObjectValue(MoneyDto::createFromDiscriminatorValue)); });
        deserializerMap.put("synthetic", (n) -> { this.setSynthetic(n.getBooleanValue()); });
        deserializerMap.put("version", (n) -> { this.setVersion(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the offerId property value. The offerId property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOfferId() {
        return this.offerId;
    }
    /**
     * Gets the price property value. The price property
     * @return a {@link MoneyDto}
     */
    @jakarta.annotation.Nullable
    public MoneyDto getPrice() {
        return this.price;
    }
    /**
     * Gets the synthetic property value. The synthetic property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSynthetic() {
        return this.synthetic;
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
        writer.writeStringValue("offerId", this.getOfferId());
        writer.writeObjectValue("price", this.getPrice());
        writer.writeBooleanValue("synthetic", this.getSynthetic());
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
     * Sets the offerId property value. The offerId property
     * @param value Value to set for the offerId property.
     */
    public void setOfferId(@jakarta.annotation.Nullable final String value) {
        this.offerId = value;
    }
    /**
     * Sets the price property value. The price property
     * @param value Value to set for the price property.
     */
    public void setPrice(@jakarta.annotation.Nullable final MoneyDto value) {
        this.price = value;
    }
    /**
     * Sets the synthetic property value. The synthetic property
     * @param value Value to set for the synthetic property.
     */
    public void setSynthetic(@jakarta.annotation.Nullable final Boolean value) {
        this.synthetic = value;
    }
    /**
     * Sets the version property value. The version property
     * @param value Value to set for the version property.
     */
    public void setVersion(@jakarta.annotation.Nullable final Double value) {
        this.version = value;
    }
}
