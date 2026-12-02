package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class EnabledVagaDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The chave property
     */
    private String chave;
    /**
     * The cpfObrigatorio property
     */
    private Boolean cpfObrigatorio;
    /**
     * The max property
     */
    private Double max;
    /**
     * The min property
     */
    private Double min;
    /**
     * The rotulo property
     */
    private String rotulo;
    /**
     * Instantiates a new {@link EnabledVagaDto} and sets the default values.
     */
    public EnabledVagaDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link EnabledVagaDto}
     */
    @jakarta.annotation.Nonnull
    public static EnabledVagaDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new EnabledVagaDto();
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
     * Gets the chave property value. The chave property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getChave() {
        return this.chave;
    }
    /**
     * Gets the cpfObrigatorio property value. The cpfObrigatorio property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getCpfObrigatorio() {
        return this.cpfObrigatorio;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("chave", (n) -> { this.setChave(n.getStringValue()); });
        deserializerMap.put("cpfObrigatorio", (n) -> { this.setCpfObrigatorio(n.getBooleanValue()); });
        deserializerMap.put("max", (n) -> { this.setMax(n.getDoubleValue()); });
        deserializerMap.put("min", (n) -> { this.setMin(n.getDoubleValue()); });
        deserializerMap.put("rotulo", (n) -> { this.setRotulo(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the max property value. The max property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMax() {
        return this.max;
    }
    /**
     * Gets the min property value. The min property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMin() {
        return this.min;
    }
    /**
     * Gets the rotulo property value. The rotulo property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRotulo() {
        return this.rotulo;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("chave", this.getChave());
        writer.writeBooleanValue("cpfObrigatorio", this.getCpfObrigatorio());
        writer.writeDoubleValue("max", this.getMax());
        writer.writeDoubleValue("min", this.getMin());
        writer.writeStringValue("rotulo", this.getRotulo());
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
     * Sets the chave property value. The chave property
     * @param value Value to set for the chave property.
     */
    public void setChave(@jakarta.annotation.Nullable final String value) {
        this.chave = value;
    }
    /**
     * Sets the cpfObrigatorio property value. The cpfObrigatorio property
     * @param value Value to set for the cpfObrigatorio property.
     */
    public void setCpfObrigatorio(@jakarta.annotation.Nullable final Boolean value) {
        this.cpfObrigatorio = value;
    }
    /**
     * Sets the max property value. The max property
     * @param value Value to set for the max property.
     */
    public void setMax(@jakarta.annotation.Nullable final Double value) {
        this.max = value;
    }
    /**
     * Sets the min property value. The min property
     * @param value Value to set for the min property.
     */
    public void setMin(@jakarta.annotation.Nullable final Double value) {
        this.min = value;
    }
    /**
     * Sets the rotulo property value. The rotulo property
     * @param value Value to set for the rotulo property.
     */
    public void setRotulo(@jakarta.annotation.Nullable final String value) {
        this.rotulo = value;
    }
}
