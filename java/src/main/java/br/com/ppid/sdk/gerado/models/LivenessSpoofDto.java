package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class LivenessSpoofDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Amostras de spoof avaliadas na tentativa final.
     */
    private Double amostras;
    /**
     * Frao de amostras rotuladas `real`.
     */
    private Double fracaoReais;
    /**
     * Limiar: amostras mnimas para decidir.
     */
    private Double limiarAmostras;
    /**
     * Limiar: frao mnima de amostras `real`.
     */
    private Double limiarFracaoReais;
    /**
     * Limiar: mediana mnima do score `real` (0 = desligado).
     */
    private Double limiarMedianaReal;
    /**
     * Mediana do score `real` fundido.
     */
    private Double medianaReal;
    /**
     * Mdia do score `real` fundido.
     */
    private Double mediaReal;
    /**
     * Instantiates a new {@link LivenessSpoofDto} and sets the default values.
     */
    public LivenessSpoofDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link LivenessSpoofDto}
     */
    @jakarta.annotation.Nonnull
    public static LivenessSpoofDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new LivenessSpoofDto();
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
     * Gets the amostras property value. Amostras de spoof avaliadas na tentativa final.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getAmostras() {
        return this.amostras;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("amostras", (n) -> { this.setAmostras(n.getDoubleValue()); });
        deserializerMap.put("fracaoReais", (n) -> { this.setFracaoReais(n.getDoubleValue()); });
        deserializerMap.put("limiarAmostras", (n) -> { this.setLimiarAmostras(n.getDoubleValue()); });
        deserializerMap.put("limiarFracaoReais", (n) -> { this.setLimiarFracaoReais(n.getDoubleValue()); });
        deserializerMap.put("limiarMedianaReal", (n) -> { this.setLimiarMedianaReal(n.getDoubleValue()); });
        deserializerMap.put("medianaReal", (n) -> { this.setMedianaReal(n.getDoubleValue()); });
        deserializerMap.put("mediaReal", (n) -> { this.setMediaReal(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the fracaoReais property value. Frao de amostras rotuladas `real`.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getFracaoReais() {
        return this.fracaoReais;
    }
    /**
     * Gets the limiarAmostras property value. Limiar: amostras mnimas para decidir.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getLimiarAmostras() {
        return this.limiarAmostras;
    }
    /**
     * Gets the limiarFracaoReais property value. Limiar: frao mnima de amostras `real`.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getLimiarFracaoReais() {
        return this.limiarFracaoReais;
    }
    /**
     * Gets the limiarMedianaReal property value. Limiar: mediana mnima do score `real` (0 = desligado).
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getLimiarMedianaReal() {
        return this.limiarMedianaReal;
    }
    /**
     * Gets the medianaReal property value. Mediana do score `real` fundido.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMedianaReal() {
        return this.medianaReal;
    }
    /**
     * Gets the mediaReal property value. Mdia do score `real` fundido.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMediaReal() {
        return this.mediaReal;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("amostras", this.getAmostras());
        writer.writeDoubleValue("fracaoReais", this.getFracaoReais());
        writer.writeDoubleValue("limiarAmostras", this.getLimiarAmostras());
        writer.writeDoubleValue("limiarFracaoReais", this.getLimiarFracaoReais());
        writer.writeDoubleValue("limiarMedianaReal", this.getLimiarMedianaReal());
        writer.writeDoubleValue("medianaReal", this.getMedianaReal());
        writer.writeDoubleValue("mediaReal", this.getMediaReal());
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
     * Sets the amostras property value. Amostras de spoof avaliadas na tentativa final.
     * @param value Value to set for the amostras property.
     */
    public void setAmostras(@jakarta.annotation.Nullable final Double value) {
        this.amostras = value;
    }
    /**
     * Sets the fracaoReais property value. Frao de amostras rotuladas `real`.
     * @param value Value to set for the fracaoReais property.
     */
    public void setFracaoReais(@jakarta.annotation.Nullable final Double value) {
        this.fracaoReais = value;
    }
    /**
     * Sets the limiarAmostras property value. Limiar: amostras mnimas para decidir.
     * @param value Value to set for the limiarAmostras property.
     */
    public void setLimiarAmostras(@jakarta.annotation.Nullable final Double value) {
        this.limiarAmostras = value;
    }
    /**
     * Sets the limiarFracaoReais property value. Limiar: frao mnima de amostras `real`.
     * @param value Value to set for the limiarFracaoReais property.
     */
    public void setLimiarFracaoReais(@jakarta.annotation.Nullable final Double value) {
        this.limiarFracaoReais = value;
    }
    /**
     * Sets the limiarMedianaReal property value. Limiar: mediana mnima do score `real` (0 = desligado).
     * @param value Value to set for the limiarMedianaReal property.
     */
    public void setLimiarMedianaReal(@jakarta.annotation.Nullable final Double value) {
        this.limiarMedianaReal = value;
    }
    /**
     * Sets the medianaReal property value. Mediana do score `real` fundido.
     * @param value Value to set for the medianaReal property.
     */
    public void setMedianaReal(@jakarta.annotation.Nullable final Double value) {
        this.medianaReal = value;
    }
    /**
     * Sets the mediaReal property value. Mdia do score `real` fundido.
     * @param value Value to set for the mediaReal property.
     */
    public void setMediaReal(@jakarta.annotation.Nullable final Double value) {
        this.mediaReal = value;
    }
}
