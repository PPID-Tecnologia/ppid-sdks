package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class FacematchResultDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Cenrio do sandbox; s em sandbox.
     */
    private String cenario;
    /**
     * The concluidoEm property
     */
    private String concluidoEm;
    /**
     * Desfecho; nulo enquanto a operao no conclui.
     */
    private FacematchResultDtoDecisao decisao;
    /**
     * The estado property
     */
    private FacematchResultDtoEstado estado;
    /**
     * S com `incluirEvidencias=true`.
     */
    private java.util.List<FacematchEvidenceDto> evidencias;
    /**
     * The id property
     */
    private String id;
    /**
     * The limiar property
     */
    private Double limiar;
    /**
     * Liveness de referncia cujo quadro frontal foi a selfie; `null` quando a selfie foi enviada.
     */
    private String livenessSessionId;
    /**
     * Motivo da entrada invlida, imagem inadequada ou falha.
     */
    private String motivo;
    /**
     * Origem da operao (portal, API com o nome da credencial, backoffice); `null` se desconhecida.
     */
    private FacematchResultDtoOrigem origem;
    /**
     * The qualidade property
     */
    private FacematchResultDtoQualidade qualidade;
    /**
     * The score property
     */
    private Double score;
    /**
     * Tentativas de envio de imagens recebidas na operao.
     */
    private Double tentativas;
    /**
     * Instantiates a new {@link FacematchResultDto} and sets the default values.
     */
    public FacematchResultDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link FacematchResultDto}
     */
    @jakarta.annotation.Nonnull
    public static FacematchResultDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new FacematchResultDto();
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
     * Gets the cenario property value. Cenrio do sandbox; s em sandbox.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCenario() {
        return this.cenario;
    }
    /**
     * Gets the concluidoEm property value. The concluidoEm property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getConcluidoEm() {
        return this.concluidoEm;
    }
    /**
     * Gets the decisao property value. Desfecho; nulo enquanto a operao no conclui.
     * @return a {@link FacematchResultDtoDecisao}
     */
    @jakarta.annotation.Nullable
    public FacematchResultDtoDecisao getDecisao() {
        return this.decisao;
    }
    /**
     * Gets the estado property value. The estado property
     * @return a {@link FacematchResultDtoEstado}
     */
    @jakarta.annotation.Nullable
    public FacematchResultDtoEstado getEstado() {
        return this.estado;
    }
    /**
     * Gets the evidencias property value. S com `incluirEvidencias=true`.
     * @return a {@link java.util.List<FacematchEvidenceDto>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<FacematchEvidenceDto> getEvidencias() {
        return this.evidencias;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(13);
        deserializerMap.put("cenario", (n) -> { this.setCenario(n.getStringValue()); });
        deserializerMap.put("concluidoEm", (n) -> { this.setConcluidoEm(n.getStringValue()); });
        deserializerMap.put("decisao", (n) -> { this.setDecisao(n.getEnumValue(FacematchResultDtoDecisao::forValue)); });
        deserializerMap.put("estado", (n) -> { this.setEstado(n.getEnumValue(FacematchResultDtoEstado::forValue)); });
        deserializerMap.put("evidencias", (n) -> { this.setEvidencias(n.getCollectionOfObjectValues(FacematchEvidenceDto::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("limiar", (n) -> { this.setLimiar(n.getDoubleValue()); });
        deserializerMap.put("livenessSessionId", (n) -> { this.setLivenessSessionId(n.getStringValue()); });
        deserializerMap.put("motivo", (n) -> { this.setMotivo(n.getStringValue()); });
        deserializerMap.put("origem", (n) -> { this.setOrigem(n.getObjectValue(FacematchResultDtoOrigem::createFromDiscriminatorValue)); });
        deserializerMap.put("qualidade", (n) -> { this.setQualidade(n.getObjectValue(FacematchResultDtoQualidade::createFromDiscriminatorValue)); });
        deserializerMap.put("score", (n) -> { this.setScore(n.getDoubleValue()); });
        deserializerMap.put("tentativas", (n) -> { this.setTentativas(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the id property value. The id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the limiar property value. The limiar property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getLimiar() {
        return this.limiar;
    }
    /**
     * Gets the livenessSessionId property value. Liveness de referncia cujo quadro frontal foi a selfie; `null` quando a selfie foi enviada.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLivenessSessionId() {
        return this.livenessSessionId;
    }
    /**
     * Gets the motivo property value. Motivo da entrada invlida, imagem inadequada ou falha.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMotivo() {
        return this.motivo;
    }
    /**
     * Gets the origem property value. Origem da operao (portal, API com o nome da credencial, backoffice); `null` se desconhecida.
     * @return a {@link FacematchResultDtoOrigem}
     */
    @jakarta.annotation.Nullable
    public FacematchResultDtoOrigem getOrigem() {
        return this.origem;
    }
    /**
     * Gets the qualidade property value. The qualidade property
     * @return a {@link FacematchResultDtoQualidade}
     */
    @jakarta.annotation.Nullable
    public FacematchResultDtoQualidade getQualidade() {
        return this.qualidade;
    }
    /**
     * Gets the score property value. The score property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getScore() {
        return this.score;
    }
    /**
     * Gets the tentativas property value. Tentativas de envio de imagens recebidas na operao.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTentativas() {
        return this.tentativas;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("cenario", this.getCenario());
        writer.writeStringValue("concluidoEm", this.getConcluidoEm());
        writer.writeEnumValue("decisao", this.getDecisao());
        writer.writeEnumValue("estado", this.getEstado());
        writer.writeCollectionOfObjectValues("evidencias", this.getEvidencias());
        writer.writeStringValue("id", this.getId());
        writer.writeDoubleValue("limiar", this.getLimiar());
        writer.writeStringValue("livenessSessionId", this.getLivenessSessionId());
        writer.writeStringValue("motivo", this.getMotivo());
        writer.writeObjectValue("origem", this.getOrigem());
        writer.writeObjectValue("qualidade", this.getQualidade());
        writer.writeDoubleValue("score", this.getScore());
        writer.writeDoubleValue("tentativas", this.getTentativas());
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
     * Sets the cenario property value. Cenrio do sandbox; s em sandbox.
     * @param value Value to set for the cenario property.
     */
    public void setCenario(@jakarta.annotation.Nullable final String value) {
        this.cenario = value;
    }
    /**
     * Sets the concluidoEm property value. The concluidoEm property
     * @param value Value to set for the concluidoEm property.
     */
    public void setConcluidoEm(@jakarta.annotation.Nullable final String value) {
        this.concluidoEm = value;
    }
    /**
     * Sets the decisao property value. Desfecho; nulo enquanto a operao no conclui.
     * @param value Value to set for the decisao property.
     */
    public void setDecisao(@jakarta.annotation.Nullable final FacematchResultDtoDecisao value) {
        this.decisao = value;
    }
    /**
     * Sets the estado property value. The estado property
     * @param value Value to set for the estado property.
     */
    public void setEstado(@jakarta.annotation.Nullable final FacematchResultDtoEstado value) {
        this.estado = value;
    }
    /**
     * Sets the evidencias property value. S com `incluirEvidencias=true`.
     * @param value Value to set for the evidencias property.
     */
    public void setEvidencias(@jakarta.annotation.Nullable final java.util.List<FacematchEvidenceDto> value) {
        this.evidencias = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the limiar property value. The limiar property
     * @param value Value to set for the limiar property.
     */
    public void setLimiar(@jakarta.annotation.Nullable final Double value) {
        this.limiar = value;
    }
    /**
     * Sets the livenessSessionId property value. Liveness de referncia cujo quadro frontal foi a selfie; `null` quando a selfie foi enviada.
     * @param value Value to set for the livenessSessionId property.
     */
    public void setLivenessSessionId(@jakarta.annotation.Nullable final String value) {
        this.livenessSessionId = value;
    }
    /**
     * Sets the motivo property value. Motivo da entrada invlida, imagem inadequada ou falha.
     * @param value Value to set for the motivo property.
     */
    public void setMotivo(@jakarta.annotation.Nullable final String value) {
        this.motivo = value;
    }
    /**
     * Sets the origem property value. Origem da operao (portal, API com o nome da credencial, backoffice); `null` se desconhecida.
     * @param value Value to set for the origem property.
     */
    public void setOrigem(@jakarta.annotation.Nullable final FacematchResultDtoOrigem value) {
        this.origem = value;
    }
    /**
     * Sets the qualidade property value. The qualidade property
     * @param value Value to set for the qualidade property.
     */
    public void setQualidade(@jakarta.annotation.Nullable final FacematchResultDtoQualidade value) {
        this.qualidade = value;
    }
    /**
     * Sets the score property value. The score property
     * @param value Value to set for the score property.
     */
    public void setScore(@jakarta.annotation.Nullable final Double value) {
        this.score = value;
    }
    /**
     * Sets the tentativas property value. Tentativas de envio de imagens recebidas na operao.
     * @param value Value to set for the tentativas property.
     */
    public void setTentativas(@jakarta.annotation.Nullable final Double value) {
        this.tentativas = value;
    }
}
