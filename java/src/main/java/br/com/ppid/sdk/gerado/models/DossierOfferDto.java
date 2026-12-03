package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DossierOfferDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The id property
     */
    private String id;
    /**
     * Preo da verso de oferta fixada na admisso.
     */
    private DossierPriceDto price;
    /**
     * Preo provisrio (`true`) ou definitivo (`false`), copiado da verso de oferta fixada na admisso.
     */
    private Boolean synthetic;
    /**
     * The version property
     */
    private Double version;
    /**
     * Instantiates a new {@link DossierOfferDto} and sets the default values.
     */
    public DossierOfferDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DossierOfferDto}
     */
    @jakarta.annotation.Nonnull
    public static DossierOfferDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DossierOfferDto();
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
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("price", (n) -> { this.setPrice(n.getObjectValue(DossierPriceDto::createFromDiscriminatorValue)); });
        deserializerMap.put("synthetic", (n) -> { this.setSynthetic(n.getBooleanValue()); });
        deserializerMap.put("version", (n) -> { this.setVersion(n.getDoubleValue()); });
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
     * Gets the price property value. Preo da verso de oferta fixada na admisso.
     * @return a {@link DossierPriceDto}
     */
    @jakarta.annotation.Nullable
    public DossierPriceDto getPrice() {
        return this.price;
    }
    /**
     * Gets the synthetic property value. Preo provisrio (`true`) ou definitivo (`false`), copiado da verso de oferta fixada na admisso.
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
        writer.writeStringValue("id", this.getId());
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
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the price property value. Preo da verso de oferta fixada na admisso.
     * @param value Value to set for the price property.
     */
    public void setPrice(@jakarta.annotation.Nullable final DossierPriceDto value) {
        this.price = value;
    }
    /**
     * Sets the synthetic property value. Preo provisrio (`true`) ou definitivo (`false`), copiado da verso de oferta fixada na admisso.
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
