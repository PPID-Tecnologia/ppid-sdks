package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class FacematchQualityPairDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The documento property
     */
    private FacematchQualityPairDtoDocumento documento;
    /**
     * The selfie property
     */
    private FacematchQualityPairDtoSelfie selfie;
    /**
     * Instantiates a new {@link FacematchQualityPairDto} and sets the default values.
     */
    public FacematchQualityPairDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link FacematchQualityPairDto}
     */
    @jakarta.annotation.Nonnull
    public static FacematchQualityPairDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new FacematchQualityPairDto();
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
     * Gets the documento property value. The documento property
     * @return a {@link FacematchQualityPairDtoDocumento}
     */
    @jakarta.annotation.Nullable
    public FacematchQualityPairDtoDocumento getDocumento() {
        return this.documento;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("documento", (n) -> { this.setDocumento(n.getObjectValue(FacematchQualityPairDtoDocumento::createFromDiscriminatorValue)); });
        deserializerMap.put("selfie", (n) -> { this.setSelfie(n.getObjectValue(FacematchQualityPairDtoSelfie::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the selfie property value. The selfie property
     * @return a {@link FacematchQualityPairDtoSelfie}
     */
    @jakarta.annotation.Nullable
    public FacematchQualityPairDtoSelfie getSelfie() {
        return this.selfie;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("documento", this.getDocumento());
        writer.writeObjectValue("selfie", this.getSelfie());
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
     * Sets the documento property value. The documento property
     * @param value Value to set for the documento property.
     */
    public void setDocumento(@jakarta.annotation.Nullable final FacematchQualityPairDtoDocumento value) {
        this.documento = value;
    }
    /**
     * Sets the selfie property value. The selfie property
     * @param value Value to set for the selfie property.
     */
    public void setSelfie(@jakarta.annotation.Nullable final FacematchQualityPairDtoSelfie value) {
        this.selfie = value;
    }
}
