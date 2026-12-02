package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CobrancaDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The base property
     */
    private CobrancaBaseDto base;
    /**
     * The retentativas property
     */
    private java.util.List<CobrancaRetentativaDto> retentativas;
    /**
     * Instantiates a new {@link CobrancaDto} and sets the default values.
     */
    public CobrancaDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CobrancaDto}
     */
    @jakarta.annotation.Nonnull
    public static CobrancaDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CobrancaDto();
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
     * Gets the base property value. The base property
     * @return a {@link CobrancaBaseDto}
     */
    @jakarta.annotation.Nullable
    public CobrancaBaseDto getBase() {
        return this.base;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("base", (n) -> { this.setBase(n.getObjectValue(CobrancaBaseDto::createFromDiscriminatorValue)); });
        deserializerMap.put("retentativas", (n) -> { this.setRetentativas(n.getCollectionOfObjectValues(CobrancaRetentativaDto::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the retentativas property value. The retentativas property
     * @return a {@link java.util.List<CobrancaRetentativaDto>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CobrancaRetentativaDto> getRetentativas() {
        return this.retentativas;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("base", this.getBase());
        writer.writeCollectionOfObjectValues("retentativas", this.getRetentativas());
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
     * Sets the base property value. The base property
     * @param value Value to set for the base property.
     */
    public void setBase(@jakarta.annotation.Nullable final CobrancaBaseDto value) {
        this.base = value;
    }
    /**
     * Sets the retentativas property value. The retentativas property
     * @param value Value to set for the retentativas property.
     */
    public void setRetentativas(@jakarta.annotation.Nullable final java.util.List<CobrancaRetentativaDto> value) {
        this.retentativas = value;
    }
}
