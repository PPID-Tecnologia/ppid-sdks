package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoVerificacaoResultadoDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Cdigo da prpria verificao; `null` nas demais. Liveness: o motivo do resultado  na reprovao, `ataque_spoof`, `identidade_divergente`, `luz_reprovada`, `luz_parcial`, `tentativas_esgotadas` ou, na Liveness passiva, `fornecedor_reprovou` (o fornecedor da anlise reprovou; conclusivo como os demais); no sandbox, sem mtricas, tambm vem a causa da reprovao. Documento: o motivo do preparo (ex.: `resolucao`).
     */
    private String causa;
    /**
     * Desfecho categrico da verificao (documento, Liveness, FaceMatch, consulta  base governamental ou `confere|diverge|nao_conferido` dos dados informados).
     */
    private CasoVerificacaoResultadoDtoDesfecho desfecho;
    /**
     * Etapa de cores da Liveness (`pulada` quando o Cliente a permitiu pular); `null` nas demais.
     */
    private CasoVerificacaoResultadoDtoLuz luz;
    /**
     * Pontuaes contra a meta da ltima tentativa concluda; vazio quando no h (ex.: sandbox).
     */
    private java.util.List<CasoMetricaDto> metricas;
    /**
     * Motivo da poltica ligado a esta verificao; `null` se nenhum.
     */
    private CasoVerificacaoResultadoDtoMotivo motivo;
    /**
     * Score do FaceMatch ou similaridade da validao facial na base governamental, em texto com 4 casas; `null` nas demais.
     */
    private String pontuacao;
    /**
     * Instantiates a new {@link CasoVerificacaoResultadoDto} and sets the default values.
     */
    public CasoVerificacaoResultadoDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoVerificacaoResultadoDto}
     */
    @jakarta.annotation.Nonnull
    public static CasoVerificacaoResultadoDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoVerificacaoResultadoDto();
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
     * Gets the causa property value. Cdigo da prpria verificao; `null` nas demais. Liveness: o motivo do resultado  na reprovao, `ataque_spoof`, `identidade_divergente`, `luz_reprovada`, `luz_parcial`, `tentativas_esgotadas` ou, na Liveness passiva, `fornecedor_reprovou` (o fornecedor da anlise reprovou; conclusivo como os demais); no sandbox, sem mtricas, tambm vem a causa da reprovao. Documento: o motivo do preparo (ex.: `resolucao`).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCausa() {
        return this.causa;
    }
    /**
     * Gets the desfecho property value. Desfecho categrico da verificao (documento, Liveness, FaceMatch, consulta  base governamental ou `confere|diverge|nao_conferido` dos dados informados).
     * @return a {@link CasoVerificacaoResultadoDtoDesfecho}
     */
    @jakarta.annotation.Nullable
    public CasoVerificacaoResultadoDtoDesfecho getDesfecho() {
        return this.desfecho;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("causa", (n) -> { this.setCausa(n.getStringValue()); });
        deserializerMap.put("desfecho", (n) -> { this.setDesfecho(n.getEnumValue(CasoVerificacaoResultadoDtoDesfecho::forValue)); });
        deserializerMap.put("luz", (n) -> { this.setLuz(n.getEnumValue(CasoVerificacaoResultadoDtoLuz::forValue)); });
        deserializerMap.put("metricas", (n) -> { this.setMetricas(n.getCollectionOfObjectValues(CasoMetricaDto::createFromDiscriminatorValue)); });
        deserializerMap.put("motivo", (n) -> { this.setMotivo(n.getEnumValue(CasoVerificacaoResultadoDtoMotivo::forValue)); });
        deserializerMap.put("pontuacao", (n) -> { this.setPontuacao(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the luz property value. Etapa de cores da Liveness (`pulada` quando o Cliente a permitiu pular); `null` nas demais.
     * @return a {@link CasoVerificacaoResultadoDtoLuz}
     */
    @jakarta.annotation.Nullable
    public CasoVerificacaoResultadoDtoLuz getLuz() {
        return this.luz;
    }
    /**
     * Gets the metricas property value. Pontuaes contra a meta da ltima tentativa concluda; vazio quando no h (ex.: sandbox).
     * @return a {@link java.util.List<CasoMetricaDto>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CasoMetricaDto> getMetricas() {
        return this.metricas;
    }
    /**
     * Gets the motivo property value. Motivo da poltica ligado a esta verificao; `null` se nenhum.
     * @return a {@link CasoVerificacaoResultadoDtoMotivo}
     */
    @jakarta.annotation.Nullable
    public CasoVerificacaoResultadoDtoMotivo getMotivo() {
        return this.motivo;
    }
    /**
     * Gets the pontuacao property value. Score do FaceMatch ou similaridade da validao facial na base governamental, em texto com 4 casas; `null` nas demais.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPontuacao() {
        return this.pontuacao;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("causa", this.getCausa());
        writer.writeEnumValue("desfecho", this.getDesfecho());
        writer.writeEnumValue("luz", this.getLuz());
        writer.writeCollectionOfObjectValues("metricas", this.getMetricas());
        writer.writeEnumValue("motivo", this.getMotivo());
        writer.writeStringValue("pontuacao", this.getPontuacao());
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
     * Sets the causa property value. Cdigo da prpria verificao; `null` nas demais. Liveness: o motivo do resultado  na reprovao, `ataque_spoof`, `identidade_divergente`, `luz_reprovada`, `luz_parcial`, `tentativas_esgotadas` ou, na Liveness passiva, `fornecedor_reprovou` (o fornecedor da anlise reprovou; conclusivo como os demais); no sandbox, sem mtricas, tambm vem a causa da reprovao. Documento: o motivo do preparo (ex.: `resolucao`).
     * @param value Value to set for the causa property.
     */
    public void setCausa(@jakarta.annotation.Nullable final String value) {
        this.causa = value;
    }
    /**
     * Sets the desfecho property value. Desfecho categrico da verificao (documento, Liveness, FaceMatch, consulta  base governamental ou `confere|diverge|nao_conferido` dos dados informados).
     * @param value Value to set for the desfecho property.
     */
    public void setDesfecho(@jakarta.annotation.Nullable final CasoVerificacaoResultadoDtoDesfecho value) {
        this.desfecho = value;
    }
    /**
     * Sets the luz property value. Etapa de cores da Liveness (`pulada` quando o Cliente a permitiu pular); `null` nas demais.
     * @param value Value to set for the luz property.
     */
    public void setLuz(@jakarta.annotation.Nullable final CasoVerificacaoResultadoDtoLuz value) {
        this.luz = value;
    }
    /**
     * Sets the metricas property value. Pontuaes contra a meta da ltima tentativa concluda; vazio quando no h (ex.: sandbox).
     * @param value Value to set for the metricas property.
     */
    public void setMetricas(@jakarta.annotation.Nullable final java.util.List<CasoMetricaDto> value) {
        this.metricas = value;
    }
    /**
     * Sets the motivo property value. Motivo da poltica ligado a esta verificao; `null` se nenhum.
     * @param value Value to set for the motivo property.
     */
    public void setMotivo(@jakarta.annotation.Nullable final CasoVerificacaoResultadoDtoMotivo value) {
        this.motivo = value;
    }
    /**
     * Sets the pontuacao property value. Score do FaceMatch ou similaridade da validao facial na base governamental, em texto com 4 casas; `null` nas demais.
     * @param value Value to set for the pontuacao property.
     */
    public void setPontuacao(@jakarta.annotation.Nullable final String value) {
        this.pontuacao = value;
    }
}
