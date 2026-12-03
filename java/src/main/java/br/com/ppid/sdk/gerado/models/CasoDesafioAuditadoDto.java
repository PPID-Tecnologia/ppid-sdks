package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoDesafioAuditadoDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Abertura da boca na concluso (razo).
     */
    private Double boca;
    /**
     * The desafio property
     */
    private String desafio;
    /**
     * Do incio  concluso, em ms.
     */
    private Double duracaoMs;
    /**
     * The ordem property
     */
    private Double ordem;
    /**
     * Pitch na concluso (radianos).
     */
    private Double pitch;
    /**
     * Quadro de concluso do desafio.
     */
    private CasoDesafioAuditadoDtoQuadro quadro;
    /**
     * Yaw na concluso (radianos).
     */
    private Double yaw;
    /**
     * Instantiates a new {@link CasoDesafioAuditadoDto} and sets the default values.
     */
    public CasoDesafioAuditadoDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoDesafioAuditadoDto}
     */
    @jakarta.annotation.Nonnull
    public static CasoDesafioAuditadoDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoDesafioAuditadoDto();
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
     * Gets the boca property value. Abertura da boca na concluso (razo).
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getBoca() {
        return this.boca;
    }
    /**
     * Gets the desafio property value. The desafio property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDesafio() {
        return this.desafio;
    }
    /**
     * Gets the duracaoMs property value. Do incio  concluso, em ms.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getDuracaoMs() {
        return this.duracaoMs;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("boca", (n) -> { this.setBoca(n.getDoubleValue()); });
        deserializerMap.put("desafio", (n) -> { this.setDesafio(n.getStringValue()); });
        deserializerMap.put("duracaoMs", (n) -> { this.setDuracaoMs(n.getDoubleValue()); });
        deserializerMap.put("ordem", (n) -> { this.setOrdem(n.getDoubleValue()); });
        deserializerMap.put("pitch", (n) -> { this.setPitch(n.getDoubleValue()); });
        deserializerMap.put("quadro", (n) -> { this.setQuadro(n.getObjectValue(CasoDesafioAuditadoDtoQuadro::createFromDiscriminatorValue)); });
        deserializerMap.put("yaw", (n) -> { this.setYaw(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the ordem property value. The ordem property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getOrdem() {
        return this.ordem;
    }
    /**
     * Gets the pitch property value. Pitch na concluso (radianos).
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPitch() {
        return this.pitch;
    }
    /**
     * Gets the quadro property value. Quadro de concluso do desafio.
     * @return a {@link CasoDesafioAuditadoDtoQuadro}
     */
    @jakarta.annotation.Nullable
    public CasoDesafioAuditadoDtoQuadro getQuadro() {
        return this.quadro;
    }
    /**
     * Gets the yaw property value. Yaw na concluso (radianos).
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
        writer.writeDoubleValue("boca", this.getBoca());
        writer.writeStringValue("desafio", this.getDesafio());
        writer.writeDoubleValue("duracaoMs", this.getDuracaoMs());
        writer.writeDoubleValue("ordem", this.getOrdem());
        writer.writeDoubleValue("pitch", this.getPitch());
        writer.writeObjectValue("quadro", this.getQuadro());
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
     * Sets the boca property value. Abertura da boca na concluso (razo).
     * @param value Value to set for the boca property.
     */
    public void setBoca(@jakarta.annotation.Nullable final Double value) {
        this.boca = value;
    }
    /**
     * Sets the desafio property value. The desafio property
     * @param value Value to set for the desafio property.
     */
    public void setDesafio(@jakarta.annotation.Nullable final String value) {
        this.desafio = value;
    }
    /**
     * Sets the duracaoMs property value. Do incio  concluso, em ms.
     * @param value Value to set for the duracaoMs property.
     */
    public void setDuracaoMs(@jakarta.annotation.Nullable final Double value) {
        this.duracaoMs = value;
    }
    /**
     * Sets the ordem property value. The ordem property
     * @param value Value to set for the ordem property.
     */
    public void setOrdem(@jakarta.annotation.Nullable final Double value) {
        this.ordem = value;
    }
    /**
     * Sets the pitch property value. Pitch na concluso (radianos).
     * @param value Value to set for the pitch property.
     */
    public void setPitch(@jakarta.annotation.Nullable final Double value) {
        this.pitch = value;
    }
    /**
     * Sets the quadro property value. Quadro de concluso do desafio.
     * @param value Value to set for the quadro property.
     */
    public void setQuadro(@jakarta.annotation.Nullable final CasoDesafioAuditadoDtoQuadro value) {
        this.quadro = value;
    }
    /**
     * Sets the yaw property value. Yaw na concluso (radianos).
     * @param value Value to set for the yaw property.
     */
    public void setYaw(@jakarta.annotation.Nullable final Double value) {
        this.yaw = value;
    }
}
