package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoCorAuditadaDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Cor da paleta do motor de liveness.
     */
    private String cor;
    /**
     * Semelhana da direo de cor observada com a esperada.
     */
    private Double direcao;
    /**
     * Critrios abaixo da meta (vazio na cor aprovada). `pixels` (poucos pixels de pele) s por excluso: o motor no grava a contagem, ento s aparece com a cor reprovada e direo, reflexo e pontuao atingidos.
     */
    private java.util.List<CasoCorAuditadaDtoFalhas> falhas;
    /**
     * Pontuao mnima por cor do motor de liveness.
     */
    private Double meta;
    /**
     * Posio na sequncia sorteada.
     */
    private Double ordem;
    /**
     * The passou property
     */
    private Boolean passou;
    /**
     * Pontuao da cor (0 a 1).
     */
    private Double pontuacao;
    /**
     * Quadro guardado da cor.
     */
    private CasoCorAuditadaDtoQuadro quadro;
    /**
     * Magnitude da resposta da pele  cor.
     */
    private Double resposta;
    /**
     * Instantiates a new {@link CasoCorAuditadaDto} and sets the default values.
     */
    public CasoCorAuditadaDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoCorAuditadaDto}
     */
    @jakarta.annotation.Nonnull
    public static CasoCorAuditadaDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoCorAuditadaDto();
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
     * Gets the cor property value. Cor da paleta do motor de liveness.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCor() {
        return this.cor;
    }
    /**
     * Gets the direcao property value. Semelhana da direo de cor observada com a esperada.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getDirecao() {
        return this.direcao;
    }
    /**
     * Gets the falhas property value. Critrios abaixo da meta (vazio na cor aprovada). `pixels` (poucos pixels de pele) s por excluso: o motor no grava a contagem, ento s aparece com a cor reprovada e direo, reflexo e pontuao atingidos.
     * @return a {@link java.util.List<CasoCorAuditadaDtoFalhas>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CasoCorAuditadaDtoFalhas> getFalhas() {
        return this.falhas;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(9);
        deserializerMap.put("cor", (n) -> { this.setCor(n.getStringValue()); });
        deserializerMap.put("direcao", (n) -> { this.setDirecao(n.getDoubleValue()); });
        deserializerMap.put("falhas", (n) -> { this.setFalhas(n.getCollectionOfEnumValues(CasoCorAuditadaDtoFalhas::forValue)); });
        deserializerMap.put("meta", (n) -> { this.setMeta(n.getDoubleValue()); });
        deserializerMap.put("ordem", (n) -> { this.setOrdem(n.getDoubleValue()); });
        deserializerMap.put("passou", (n) -> { this.setPassou(n.getBooleanValue()); });
        deserializerMap.put("pontuacao", (n) -> { this.setPontuacao(n.getDoubleValue()); });
        deserializerMap.put("quadro", (n) -> { this.setQuadro(n.getObjectValue(CasoCorAuditadaDtoQuadro::createFromDiscriminatorValue)); });
        deserializerMap.put("resposta", (n) -> { this.setResposta(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the meta property value. Pontuao mnima por cor do motor de liveness.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMeta() {
        return this.meta;
    }
    /**
     * Gets the ordem property value. Posio na sequncia sorteada.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getOrdem() {
        return this.ordem;
    }
    /**
     * Gets the passou property value. The passou property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getPassou() {
        return this.passou;
    }
    /**
     * Gets the pontuacao property value. Pontuao da cor (0 a 1).
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPontuacao() {
        return this.pontuacao;
    }
    /**
     * Gets the quadro property value. Quadro guardado da cor.
     * @return a {@link CasoCorAuditadaDtoQuadro}
     */
    @jakarta.annotation.Nullable
    public CasoCorAuditadaDtoQuadro getQuadro() {
        return this.quadro;
    }
    /**
     * Gets the resposta property value. Magnitude da resposta da pele  cor.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getResposta() {
        return this.resposta;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("cor", this.getCor());
        writer.writeDoubleValue("direcao", this.getDirecao());
        writer.writeCollectionOfEnumValues("falhas", this.getFalhas());
        writer.writeDoubleValue("meta", this.getMeta());
        writer.writeDoubleValue("ordem", this.getOrdem());
        writer.writeBooleanValue("passou", this.getPassou());
        writer.writeDoubleValue("pontuacao", this.getPontuacao());
        writer.writeObjectValue("quadro", this.getQuadro());
        writer.writeDoubleValue("resposta", this.getResposta());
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
     * Sets the cor property value. Cor da paleta do motor de liveness.
     * @param value Value to set for the cor property.
     */
    public void setCor(@jakarta.annotation.Nullable final String value) {
        this.cor = value;
    }
    /**
     * Sets the direcao property value. Semelhana da direo de cor observada com a esperada.
     * @param value Value to set for the direcao property.
     */
    public void setDirecao(@jakarta.annotation.Nullable final Double value) {
        this.direcao = value;
    }
    /**
     * Sets the falhas property value. Critrios abaixo da meta (vazio na cor aprovada). `pixels` (poucos pixels de pele) s por excluso: o motor no grava a contagem, ento s aparece com a cor reprovada e direo, reflexo e pontuao atingidos.
     * @param value Value to set for the falhas property.
     */
    public void setFalhas(@jakarta.annotation.Nullable final java.util.List<CasoCorAuditadaDtoFalhas> value) {
        this.falhas = value;
    }
    /**
     * Sets the meta property value. Pontuao mnima por cor do motor de liveness.
     * @param value Value to set for the meta property.
     */
    public void setMeta(@jakarta.annotation.Nullable final Double value) {
        this.meta = value;
    }
    /**
     * Sets the ordem property value. Posio na sequncia sorteada.
     * @param value Value to set for the ordem property.
     */
    public void setOrdem(@jakarta.annotation.Nullable final Double value) {
        this.ordem = value;
    }
    /**
     * Sets the passou property value. The passou property
     * @param value Value to set for the passou property.
     */
    public void setPassou(@jakarta.annotation.Nullable final Boolean value) {
        this.passou = value;
    }
    /**
     * Sets the pontuacao property value. Pontuao da cor (0 a 1).
     * @param value Value to set for the pontuacao property.
     */
    public void setPontuacao(@jakarta.annotation.Nullable final Double value) {
        this.pontuacao = value;
    }
    /**
     * Sets the quadro property value. Quadro guardado da cor.
     * @param value Value to set for the quadro property.
     */
    public void setQuadro(@jakarta.annotation.Nullable final CasoCorAuditadaDtoQuadro value) {
        this.quadro = value;
    }
    /**
     * Sets the resposta property value. Magnitude da resposta da pele  cor.
     * @param value Value to set for the resposta property.
     */
    public void setResposta(@jakarta.annotation.Nullable final Double value) {
        this.resposta = value;
    }
}
