package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class LivenessChallengeTelemetryDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The desafio property
     */
    private String desafio;
    /**
     * Instante (ms) em que o desafio foi concludo.
     */
    private Double fim;
    /**
     * Instante (ms desde o incio da tentativa) em que o desafio ficou ativo.
     */
    private Double inicio;
    /**
     * Pose ao concluir.
     */
    private LivenessChallengeTelemetryDtoPoseFinal poseFinal;
    /**
     * Pose ao ativar.
     */
    private LivenessChallengeTelemetryDtoPoseInicial poseInicial;
    /**
     * Instantiates a new {@link LivenessChallengeTelemetryDto} and sets the default values.
     */
    public LivenessChallengeTelemetryDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link LivenessChallengeTelemetryDto}
     */
    @jakarta.annotation.Nonnull
    public static LivenessChallengeTelemetryDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new LivenessChallengeTelemetryDto();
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
     * Gets the desafio property value. The desafio property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDesafio() {
        return this.desafio;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("desafio", (n) -> { this.setDesafio(n.getStringValue()); });
        deserializerMap.put("fim", (n) -> { this.setFim(n.getDoubleValue()); });
        deserializerMap.put("inicio", (n) -> { this.setInicio(n.getDoubleValue()); });
        deserializerMap.put("poseFinal", (n) -> { this.setPoseFinal(n.getObjectValue(LivenessChallengeTelemetryDtoPoseFinal::createFromDiscriminatorValue)); });
        deserializerMap.put("poseInicial", (n) -> { this.setPoseInicial(n.getObjectValue(LivenessChallengeTelemetryDtoPoseInicial::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the fim property value. Instante (ms) em que o desafio foi concludo.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getFim() {
        return this.fim;
    }
    /**
     * Gets the inicio property value. Instante (ms desde o incio da tentativa) em que o desafio ficou ativo.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getInicio() {
        return this.inicio;
    }
    /**
     * Gets the poseFinal property value. Pose ao concluir.
     * @return a {@link LivenessChallengeTelemetryDtoPoseFinal}
     */
    @jakarta.annotation.Nullable
    public LivenessChallengeTelemetryDtoPoseFinal getPoseFinal() {
        return this.poseFinal;
    }
    /**
     * Gets the poseInicial property value. Pose ao ativar.
     * @return a {@link LivenessChallengeTelemetryDtoPoseInicial}
     */
    @jakarta.annotation.Nullable
    public LivenessChallengeTelemetryDtoPoseInicial getPoseInicial() {
        return this.poseInicial;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("desafio", this.getDesafio());
        writer.writeDoubleValue("fim", this.getFim());
        writer.writeDoubleValue("inicio", this.getInicio());
        writer.writeObjectValue("poseFinal", this.getPoseFinal());
        writer.writeObjectValue("poseInicial", this.getPoseInicial());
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
     * Sets the desafio property value. The desafio property
     * @param value Value to set for the desafio property.
     */
    public void setDesafio(@jakarta.annotation.Nullable final String value) {
        this.desafio = value;
    }
    /**
     * Sets the fim property value. Instante (ms) em que o desafio foi concludo.
     * @param value Value to set for the fim property.
     */
    public void setFim(@jakarta.annotation.Nullable final Double value) {
        this.fim = value;
    }
    /**
     * Sets the inicio property value. Instante (ms desde o incio da tentativa) em que o desafio ficou ativo.
     * @param value Value to set for the inicio property.
     */
    public void setInicio(@jakarta.annotation.Nullable final Double value) {
        this.inicio = value;
    }
    /**
     * Sets the poseFinal property value. Pose ao concluir.
     * @param value Value to set for the poseFinal property.
     */
    public void setPoseFinal(@jakarta.annotation.Nullable final LivenessChallengeTelemetryDtoPoseFinal value) {
        this.poseFinal = value;
    }
    /**
     * Sets the poseInicial property value. Pose ao ativar.
     * @param value Value to set for the poseInicial property.
     */
    public void setPoseInicial(@jakarta.annotation.Nullable final LivenessChallengeTelemetryDtoPoseInicial value) {
        this.poseInicial = value;
    }
}
