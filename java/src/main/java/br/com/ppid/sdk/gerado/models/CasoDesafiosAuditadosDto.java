package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoDesafiosAuditadosDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Maior abertura da boca de concluso.
     */
    private Double bocaMax;
    /**
     * The concluidos property
     */
    private Double concluidos;
    /**
     * Do incio do primeiro  concluso do ltimo, em ms.
     */
    private Double duracaoMs;
    /**
     * The itens property
     */
    private java.util.List<CasoDesafioAuditadoDto> itens;
    /**
     * Maior |pitch| de concluso (radianos).
     */
    private Double pitchMax;
    /**
     * Sequncia sorteada pelo servidor.
     */
    private java.util.List<String> sorteados;
    /**
     * Maior |yaw| de concluso (radianos).
     */
    private Double yawMax;
    /**
     * Instantiates a new {@link CasoDesafiosAuditadosDto} and sets the default values.
     */
    public CasoDesafiosAuditadosDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoDesafiosAuditadosDto}
     */
    @jakarta.annotation.Nonnull
    public static CasoDesafiosAuditadosDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoDesafiosAuditadosDto();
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
     * Gets the bocaMax property value. Maior abertura da boca de concluso.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getBocaMax() {
        return this.bocaMax;
    }
    /**
     * Gets the concluidos property value. The concluidos property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getConcluidos() {
        return this.concluidos;
    }
    /**
     * Gets the duracaoMs property value. Do incio do primeiro  concluso do ltimo, em ms.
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
        deserializerMap.put("bocaMax", (n) -> { this.setBocaMax(n.getDoubleValue()); });
        deserializerMap.put("concluidos", (n) -> { this.setConcluidos(n.getDoubleValue()); });
        deserializerMap.put("duracaoMs", (n) -> { this.setDuracaoMs(n.getDoubleValue()); });
        deserializerMap.put("itens", (n) -> { this.setItens(n.getCollectionOfObjectValues(CasoDesafioAuditadoDto::createFromDiscriminatorValue)); });
        deserializerMap.put("pitchMax", (n) -> { this.setPitchMax(n.getDoubleValue()); });
        deserializerMap.put("sorteados", (n) -> { this.setSorteados(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("yawMax", (n) -> { this.setYawMax(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the itens property value. The itens property
     * @return a {@link java.util.List<CasoDesafioAuditadoDto>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CasoDesafioAuditadoDto> getItens() {
        return this.itens;
    }
    /**
     * Gets the pitchMax property value. Maior |pitch| de concluso (radianos).
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPitchMax() {
        return this.pitchMax;
    }
    /**
     * Gets the sorteados property value. Sequncia sorteada pelo servidor.
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getSorteados() {
        return this.sorteados;
    }
    /**
     * Gets the yawMax property value. Maior |yaw| de concluso (radianos).
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getYawMax() {
        return this.yawMax;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("bocaMax", this.getBocaMax());
        writer.writeDoubleValue("concluidos", this.getConcluidos());
        writer.writeDoubleValue("duracaoMs", this.getDuracaoMs());
        writer.writeCollectionOfObjectValues("itens", this.getItens());
        writer.writeDoubleValue("pitchMax", this.getPitchMax());
        writer.writeCollectionOfPrimitiveValues("sorteados", this.getSorteados());
        writer.writeDoubleValue("yawMax", this.getYawMax());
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
     * Sets the bocaMax property value. Maior abertura da boca de concluso.
     * @param value Value to set for the bocaMax property.
     */
    public void setBocaMax(@jakarta.annotation.Nullable final Double value) {
        this.bocaMax = value;
    }
    /**
     * Sets the concluidos property value. The concluidos property
     * @param value Value to set for the concluidos property.
     */
    public void setConcluidos(@jakarta.annotation.Nullable final Double value) {
        this.concluidos = value;
    }
    /**
     * Sets the duracaoMs property value. Do incio do primeiro  concluso do ltimo, em ms.
     * @param value Value to set for the duracaoMs property.
     */
    public void setDuracaoMs(@jakarta.annotation.Nullable final Double value) {
        this.duracaoMs = value;
    }
    /**
     * Sets the itens property value. The itens property
     * @param value Value to set for the itens property.
     */
    public void setItens(@jakarta.annotation.Nullable final java.util.List<CasoDesafioAuditadoDto> value) {
        this.itens = value;
    }
    /**
     * Sets the pitchMax property value. Maior |pitch| de concluso (radianos).
     * @param value Value to set for the pitchMax property.
     */
    public void setPitchMax(@jakarta.annotation.Nullable final Double value) {
        this.pitchMax = value;
    }
    /**
     * Sets the sorteados property value. Sequncia sorteada pelo servidor.
     * @param value Value to set for the sorteados property.
     */
    public void setSorteados(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.sorteados = value;
    }
    /**
     * Sets the yawMax property value. Maior |yaw| de concluso (radianos).
     * @param value Value to set for the yawMax property.
     */
    public void setYawMax(@jakarta.annotation.Nullable final Double value) {
        this.yawMax = value;
    }
}
