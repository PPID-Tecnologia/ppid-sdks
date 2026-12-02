package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoMetasDaLuzDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Janela de mdia da linha de base em ms (`baseJanelaMs`); nulo na tentativa de antes das janelas.
     */
    private Double baseJanelaMs;
    /**
     * Janela de mdia da cor em ms (`corJanelaMs`); nulo na tentativa de antes das janelas.
     */
    private Double corJanelaMs;
    /**
     * Direo mnima por cor (`minColorDirectionSimilarity`).
     */
    private Double direcao;
    /**
     * Quadros mnimos por janela (`minAmostrasJanela`); nulo na tentativa de antes das janelas.
     */
    private Double minAmostrasJanela;
    /**
     * `gravadas`: limiares de luz gravados na tentativa (desde a deciso por contagem, com as janelas de mdia). `vigentes`: tentativa antiga, sem os limiares de luz em `liveness_result.limiares` (s spoof e identidade); valem as opes do motor de liveness em vigor no servidor.
     */
    private CasoMetasDaLuzDtoOrigem origem;
    /**
     * Pontuao mnima por cor (`minStepScore`).
     */
    private Double pontuacao;
    /**
     * Reflexo mnimo por cor e mdio da sequncia (`minColorResponseMagnitude`).
     */
    private Double reflexo;
    /**
     * Score mnimo da sequncia (`minColorSequenceScore`; s auditoria).
     */
    private Double sequencia;
    /**
     * Instantiates a new {@link CasoMetasDaLuzDto} and sets the default values.
     */
    public CasoMetasDaLuzDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoMetasDaLuzDto}
     */
    @jakarta.annotation.Nonnull
    public static CasoMetasDaLuzDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoMetasDaLuzDto();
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
     * Gets the baseJanelaMs property value. Janela de mdia da linha de base em ms (`baseJanelaMs`); nulo na tentativa de antes das janelas.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getBaseJanelaMs() {
        return this.baseJanelaMs;
    }
    /**
     * Gets the corJanelaMs property value. Janela de mdia da cor em ms (`corJanelaMs`); nulo na tentativa de antes das janelas.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getCorJanelaMs() {
        return this.corJanelaMs;
    }
    /**
     * Gets the direcao property value. Direo mnima por cor (`minColorDirectionSimilarity`).
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getDirecao() {
        return this.direcao;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("baseJanelaMs", (n) -> { this.setBaseJanelaMs(n.getDoubleValue()); });
        deserializerMap.put("corJanelaMs", (n) -> { this.setCorJanelaMs(n.getDoubleValue()); });
        deserializerMap.put("direcao", (n) -> { this.setDirecao(n.getDoubleValue()); });
        deserializerMap.put("minAmostrasJanela", (n) -> { this.setMinAmostrasJanela(n.getDoubleValue()); });
        deserializerMap.put("origem", (n) -> { this.setOrigem(n.getEnumValue(CasoMetasDaLuzDtoOrigem::forValue)); });
        deserializerMap.put("pontuacao", (n) -> { this.setPontuacao(n.getDoubleValue()); });
        deserializerMap.put("reflexo", (n) -> { this.setReflexo(n.getDoubleValue()); });
        deserializerMap.put("sequencia", (n) -> { this.setSequencia(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the minAmostrasJanela property value. Quadros mnimos por janela (`minAmostrasJanela`); nulo na tentativa de antes das janelas.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMinAmostrasJanela() {
        return this.minAmostrasJanela;
    }
    /**
     * Gets the origem property value. `gravadas`: limiares de luz gravados na tentativa (desde a deciso por contagem, com as janelas de mdia). `vigentes`: tentativa antiga, sem os limiares de luz em `liveness_result.limiares` (s spoof e identidade); valem as opes do motor de liveness em vigor no servidor.
     * @return a {@link CasoMetasDaLuzDtoOrigem}
     */
    @jakarta.annotation.Nullable
    public CasoMetasDaLuzDtoOrigem getOrigem() {
        return this.origem;
    }
    /**
     * Gets the pontuacao property value. Pontuao mnima por cor (`minStepScore`).
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPontuacao() {
        return this.pontuacao;
    }
    /**
     * Gets the reflexo property value. Reflexo mnimo por cor e mdio da sequncia (`minColorResponseMagnitude`).
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getReflexo() {
        return this.reflexo;
    }
    /**
     * Gets the sequencia property value. Score mnimo da sequncia (`minColorSequenceScore`; s auditoria).
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getSequencia() {
        return this.sequencia;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("baseJanelaMs", this.getBaseJanelaMs());
        writer.writeDoubleValue("corJanelaMs", this.getCorJanelaMs());
        writer.writeDoubleValue("direcao", this.getDirecao());
        writer.writeDoubleValue("minAmostrasJanela", this.getMinAmostrasJanela());
        writer.writeEnumValue("origem", this.getOrigem());
        writer.writeDoubleValue("pontuacao", this.getPontuacao());
        writer.writeDoubleValue("reflexo", this.getReflexo());
        writer.writeDoubleValue("sequencia", this.getSequencia());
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
     * Sets the baseJanelaMs property value. Janela de mdia da linha de base em ms (`baseJanelaMs`); nulo na tentativa de antes das janelas.
     * @param value Value to set for the baseJanelaMs property.
     */
    public void setBaseJanelaMs(@jakarta.annotation.Nullable final Double value) {
        this.baseJanelaMs = value;
    }
    /**
     * Sets the corJanelaMs property value. Janela de mdia da cor em ms (`corJanelaMs`); nulo na tentativa de antes das janelas.
     * @param value Value to set for the corJanelaMs property.
     */
    public void setCorJanelaMs(@jakarta.annotation.Nullable final Double value) {
        this.corJanelaMs = value;
    }
    /**
     * Sets the direcao property value. Direo mnima por cor (`minColorDirectionSimilarity`).
     * @param value Value to set for the direcao property.
     */
    public void setDirecao(@jakarta.annotation.Nullable final Double value) {
        this.direcao = value;
    }
    /**
     * Sets the minAmostrasJanela property value. Quadros mnimos por janela (`minAmostrasJanela`); nulo na tentativa de antes das janelas.
     * @param value Value to set for the minAmostrasJanela property.
     */
    public void setMinAmostrasJanela(@jakarta.annotation.Nullable final Double value) {
        this.minAmostrasJanela = value;
    }
    /**
     * Sets the origem property value. `gravadas`: limiares de luz gravados na tentativa (desde a deciso por contagem, com as janelas de mdia). `vigentes`: tentativa antiga, sem os limiares de luz em `liveness_result.limiares` (s spoof e identidade); valem as opes do motor de liveness em vigor no servidor.
     * @param value Value to set for the origem property.
     */
    public void setOrigem(@jakarta.annotation.Nullable final CasoMetasDaLuzDtoOrigem value) {
        this.origem = value;
    }
    /**
     * Sets the pontuacao property value. Pontuao mnima por cor (`minStepScore`).
     * @param value Value to set for the pontuacao property.
     */
    public void setPontuacao(@jakarta.annotation.Nullable final Double value) {
        this.pontuacao = value;
    }
    /**
     * Sets the reflexo property value. Reflexo mnimo por cor e mdio da sequncia (`minColorResponseMagnitude`).
     * @param value Value to set for the reflexo property.
     */
    public void setReflexo(@jakarta.annotation.Nullable final Double value) {
        this.reflexo = value;
    }
    /**
     * Sets the sequencia property value. Score mnimo da sequncia (`minColorSequenceScore`; s auditoria).
     * @param value Value to set for the sequencia property.
     */
    public void setSequencia(@jakarta.annotation.Nullable final Double value) {
        this.sequencia = value;
    }
}
