package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoSpoofAuditadoDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The amostras property
     */
    private Double amostras;
    /**
     * Frao de quadros rotulados reais.
     */
    private Double fracaoReais;
    /**
     * The limiarAmostras property
     */
    private Double limiarAmostras;
    /**
     * The limiarFracaoReais property
     */
    private Double limiarFracaoReais;
    /**
     * 0 = desligado.
     */
    private Double limiarMedianaReal;
    /**
     * The medianaReal property
     */
    private Double medianaReal;
    /**
     * The mediaReal property
     */
    private Double mediaReal;
    /**
     * Instantiates a new {@link CasoSpoofAuditadoDto} and sets the default values.
     */
    public CasoSpoofAuditadoDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoSpoofAuditadoDto}
     */
    @jakarta.annotation.Nonnull
    public static CasoSpoofAuditadoDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoSpoofAuditadoDto();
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
     * Gets the amostras property value. The amostras property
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
     * Gets the fracaoReais property value. Frao de quadros rotulados reais.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getFracaoReais() {
        return this.fracaoReais;
    }
    /**
     * Gets the limiarAmostras property value. The limiarAmostras property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getLimiarAmostras() {
        return this.limiarAmostras;
    }
    /**
     * Gets the limiarFracaoReais property value. The limiarFracaoReais property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getLimiarFracaoReais() {
        return this.limiarFracaoReais;
    }
    /**
     * Gets the limiarMedianaReal property value. 0 = desligado.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getLimiarMedianaReal() {
        return this.limiarMedianaReal;
    }
    /**
     * Gets the medianaReal property value. The medianaReal property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMedianaReal() {
        return this.medianaReal;
    }
    /**
     * Gets the mediaReal property value. The mediaReal property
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
     * Sets the amostras property value. The amostras property
     * @param value Value to set for the amostras property.
     */
    public void setAmostras(@jakarta.annotation.Nullable final Double value) {
        this.amostras = value;
    }
    /**
     * Sets the fracaoReais property value. Frao de quadros rotulados reais.
     * @param value Value to set for the fracaoReais property.
     */
    public void setFracaoReais(@jakarta.annotation.Nullable final Double value) {
        this.fracaoReais = value;
    }
    /**
     * Sets the limiarAmostras property value. The limiarAmostras property
     * @param value Value to set for the limiarAmostras property.
     */
    public void setLimiarAmostras(@jakarta.annotation.Nullable final Double value) {
        this.limiarAmostras = value;
    }
    /**
     * Sets the limiarFracaoReais property value. The limiarFracaoReais property
     * @param value Value to set for the limiarFracaoReais property.
     */
    public void setLimiarFracaoReais(@jakarta.annotation.Nullable final Double value) {
        this.limiarFracaoReais = value;
    }
    /**
     * Sets the limiarMedianaReal property value. 0 = desligado.
     * @param value Value to set for the limiarMedianaReal property.
     */
    public void setLimiarMedianaReal(@jakarta.annotation.Nullable final Double value) {
        this.limiarMedianaReal = value;
    }
    /**
     * Sets the medianaReal property value. The medianaReal property
     * @param value Value to set for the medianaReal property.
     */
    public void setMedianaReal(@jakarta.annotation.Nullable final Double value) {
        this.medianaReal = value;
    }
    /**
     * Sets the mediaReal property value. The mediaReal property
     * @param value Value to set for the mediaReal property.
     */
    public void setMediaReal(@jakarta.annotation.Nullable final Double value) {
        this.mediaReal = value;
    }
}
