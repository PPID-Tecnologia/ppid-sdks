package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class FacematchQualityDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Nitidez (escala do modelo).
     */
    private Double nitidez;
    /**
     * Inclinao vertical do rosto, em graus.
     */
    private Double pitch;
    /**
     * rea do rosto relativa  imagem (0 a 1).
     */
    private Double proporcaoRosto;
    /**
     * Rotao no plano da imagem, em graus.
     */
    private Double roll;
    /**
     * Guinada do rosto, em graus.
     */
    private Double yaw;
    /**
     * Instantiates a new {@link FacematchQualityDto} and sets the default values.
     */
    public FacematchQualityDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link FacematchQualityDto}
     */
    @jakarta.annotation.Nonnull
    public static FacematchQualityDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new FacematchQualityDto();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("nitidez", (n) -> { this.setNitidez(n.getDoubleValue()); });
        deserializerMap.put("pitch", (n) -> { this.setPitch(n.getDoubleValue()); });
        deserializerMap.put("proporcaoRosto", (n) -> { this.setProporcaoRosto(n.getDoubleValue()); });
        deserializerMap.put("roll", (n) -> { this.setRoll(n.getDoubleValue()); });
        deserializerMap.put("yaw", (n) -> { this.setYaw(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the nitidez property value. Nitidez (escala do modelo).
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getNitidez() {
        return this.nitidez;
    }
    /**
     * Gets the pitch property value. Inclinao vertical do rosto, em graus.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPitch() {
        return this.pitch;
    }
    /**
     * Gets the proporcaoRosto property value. rea do rosto relativa  imagem (0 a 1).
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getProporcaoRosto() {
        return this.proporcaoRosto;
    }
    /**
     * Gets the roll property value. Rotao no plano da imagem, em graus.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getRoll() {
        return this.roll;
    }
    /**
     * Gets the yaw property value. Guinada do rosto, em graus.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getYaw() {
        return this.yaw;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("nitidez", this.getNitidez());
        writer.writeDoubleValue("pitch", this.getPitch());
        writer.writeDoubleValue("proporcaoRosto", this.getProporcaoRosto());
        writer.writeDoubleValue("roll", this.getRoll());
        writer.writeDoubleValue("yaw", this.getYaw());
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
     * Sets the nitidez property value. Nitidez (escala do modelo).
     * @param value Value to set for the nitidez property.
     */
    public void setNitidez(@jakarta.annotation.Nullable final Double value) {
        this.nitidez = value;
    }
    /**
     * Sets the pitch property value. Inclinao vertical do rosto, em graus.
     * @param value Value to set for the pitch property.
     */
    public void setPitch(@jakarta.annotation.Nullable final Double value) {
        this.pitch = value;
    }
    /**
     * Sets the proporcaoRosto property value. rea do rosto relativa  imagem (0 a 1).
     * @param value Value to set for the proporcaoRosto property.
     */
    public void setProporcaoRosto(@jakarta.annotation.Nullable final Double value) {
        this.proporcaoRosto = value;
    }
    /**
     * Sets the roll property value. Rotao no plano da imagem, em graus.
     * @param value Value to set for the roll property.
     */
    public void setRoll(@jakarta.annotation.Nullable final Double value) {
        this.roll = value;
    }
    /**
     * Sets the yaw property value. Guinada do rosto, em graus.
     * @param value Value to set for the yaw property.
     */
    public void setYaw(@jakarta.annotation.Nullable final Double value) {
        this.yaw = value;
    }
}
