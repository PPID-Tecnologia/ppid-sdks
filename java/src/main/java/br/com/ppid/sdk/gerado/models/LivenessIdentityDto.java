package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class LivenessIdentityDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Limiar de similaridade.
     */
    private Double limiar;
    /**
     * Rostos detectados em cada quadro-chave (o frontal primeiro).
     */
    private java.util.List<Double> rostosChave;
    /**
     * Similaridade de cada quadro-chave com o frontal.
     */
    private java.util.List<Double> similaridades;
    /**
     * Instantiates a new {@link LivenessIdentityDto} and sets the default values.
     */
    public LivenessIdentityDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link LivenessIdentityDto}
     */
    @jakarta.annotation.Nonnull
    public static LivenessIdentityDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new LivenessIdentityDto();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("limiar", (n) -> { this.setLimiar(n.getDoubleValue()); });
        deserializerMap.put("rostosChave", (n) -> { this.setRostosChave(n.getCollectionOfPrimitiveValues(Double.class)); });
        deserializerMap.put("similaridades", (n) -> { this.setSimilaridades(n.getCollectionOfPrimitiveValues(Double.class)); });
        return deserializerMap;
    }
    /**
     * Gets the limiar property value. Limiar de similaridade.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getLimiar() {
        return this.limiar;
    }
    /**
     * Gets the rostosChave property value. Rostos detectados em cada quadro-chave (o frontal primeiro).
     * @return a {@link java.util.List<Double>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Double> getRostosChave() {
        return this.rostosChave;
    }
    /**
     * Gets the similaridades property value. Similaridade de cada quadro-chave com o frontal.
     * @return a {@link java.util.List<Double>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<Double> getSimilaridades() {
        return this.similaridades;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("limiar", this.getLimiar());
        writer.writeCollectionOfPrimitiveValues("rostosChave", this.getRostosChave());
        writer.writeCollectionOfPrimitiveValues("similaridades", this.getSimilaridades());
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
     * Sets the limiar property value. Limiar de similaridade.
     * @param value Value to set for the limiar property.
     */
    public void setLimiar(@jakarta.annotation.Nullable final Double value) {
        this.limiar = value;
    }
    /**
     * Sets the rostosChave property value. Rostos detectados em cada quadro-chave (o frontal primeiro).
     * @param value Value to set for the rostosChave property.
     */
    public void setRostosChave(@jakarta.annotation.Nullable final java.util.List<Double> value) {
        this.rostosChave = value;
    }
    /**
     * Sets the similaridades property value. Similaridade de cada quadro-chave com o frontal.
     * @param value Value to set for the similaridades property.
     */
    public void setSimilaridades(@jakarta.annotation.Nullable final java.util.List<Double> value) {
        this.similaridades = value;
    }
}
