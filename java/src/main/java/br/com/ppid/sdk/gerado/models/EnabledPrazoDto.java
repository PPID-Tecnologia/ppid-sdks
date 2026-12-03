package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class EnabledPrazoDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The maximoDias property
     */
    private Double maximoDias;
    /**
     * The padraoDias property
     */
    private Double padraoDias;
    /**
     * Instantiates a new {@link EnabledPrazoDto} and sets the default values.
     */
    public EnabledPrazoDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link EnabledPrazoDto}
     */
    @jakarta.annotation.Nonnull
    public static EnabledPrazoDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new EnabledPrazoDto();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("maximoDias", (n) -> { this.setMaximoDias(n.getDoubleValue()); });
        deserializerMap.put("padraoDias", (n) -> { this.setPadraoDias(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the maximoDias property value. The maximoDias property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMaximoDias() {
        return this.maximoDias;
    }
    /**
     * Gets the padraoDias property value. The padraoDias property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPadraoDias() {
        return this.padraoDias;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("maximoDias", this.getMaximoDias());
        writer.writeDoubleValue("padraoDias", this.getPadraoDias());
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
     * Sets the maximoDias property value. The maximoDias property
     * @param value Value to set for the maximoDias property.
     */
    public void setMaximoDias(@jakarta.annotation.Nullable final Double value) {
        this.maximoDias = value;
    }
    /**
     * Sets the padraoDias property value. The padraoDias property
     * @param value Value to set for the padraoDias property.
     */
    public void setPadraoDias(@jakarta.annotation.Nullable final Double value) {
        this.padraoDias = value;
    }
}
