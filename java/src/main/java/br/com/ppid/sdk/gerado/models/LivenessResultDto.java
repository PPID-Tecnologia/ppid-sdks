package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class LivenessResultDto implements AdditionalDataHolder, Parsable {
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
     * Desfecho; nulo enquanto a sesso no conclui. `inconclusiva` quando o Cliente escolheu concluir assim a falha da luz (`luz_reprovada`) ou dos desafios (`tentativas_esgotadas`), e sempre na luz parcial (`luz_parcial`).
     */
    private LivenessResultDtoDecisao decisao;
    /**
     * Telemetria dos desafios.
     */
    private java.util.List<LivenessChallengeTelemetryDto> desafios;
    /**
     * `em_captura` s com uma tentativa em captura; a sesso aberta sem tentativa em captura (nenhuma ainda, ou reaberta para nova tentativa)  `criada`.
     */
    private LivenessResultDtoEstado estado;
    /**
     * S com `incluirEvidencias=true`.
     */
    private java.util.List<LivenessEvidenceDto> evidencias;
    /**
     * The id property
     */
    private String id;
    /**
     * The identidade property
     */
    private LivenessResultDtoIdentidade identidade;
    /**
     * The luz property
     */
    private LivenessResultDtoLuz luz;
    /**
     * Motivo da reprovao, da inconcluso, da expirao ou da falha (`ataque_spoof`, `identidade_divergente`, `luz_reprovada`, `luz_parcial`  menos cores boas que o mnimo na ltima tentativa , `tentativas_esgotadas`, `tentativas_esgotadas_sem_decisao`  ltima tentativa sem deciso biomtrica, sem cobrana , `sessao_expirada`, ).
     */
    private String motivo;
    /**
     * Origem da sesso (portal, API com o nome da credencial, backoffice); `null` se desconhecida.
     */
    private LivenessResultDtoOrigem origem;
    /**
     * A tentativa final foi feita sem o teste de luz.
     */
    private Boolean semLuz;
    /**
     * The spoof property
     */
    private LivenessResultDtoSpoof spoof;
    /**
     * The tentativas property
     */
    private LivenessAttemptsDto tentativas;
    /**
     * The versoes property
     */
    private LivenessResultDtoVersoes versoes;
    /**
     * Instantiates a new {@link LivenessResultDto} and sets the default values.
     */
    public LivenessResultDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link LivenessResultDto}
     */
    @jakarta.annotation.Nonnull
    public static LivenessResultDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new LivenessResultDto();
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
     * Gets the decisao property value. Desfecho; nulo enquanto a sesso no conclui. `inconclusiva` quando o Cliente escolheu concluir assim a falha da luz (`luz_reprovada`) ou dos desafios (`tentativas_esgotadas`), e sempre na luz parcial (`luz_parcial`).
     * @return a {@link LivenessResultDtoDecisao}
     */
    @jakarta.annotation.Nullable
    public LivenessResultDtoDecisao getDecisao() {
        return this.decisao;
    }
    /**
     * Gets the desafios property value. Telemetria dos desafios.
     * @return a {@link java.util.List<LivenessChallengeTelemetryDto>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<LivenessChallengeTelemetryDto> getDesafios() {
        return this.desafios;
    }
    /**
     * Gets the estado property value. `em_captura` s com uma tentativa em captura; a sesso aberta sem tentativa em captura (nenhuma ainda, ou reaberta para nova tentativa)  `criada`.
     * @return a {@link LivenessResultDtoEstado}
     */
    @jakarta.annotation.Nullable
    public LivenessResultDtoEstado getEstado() {
        return this.estado;
    }
    /**
     * Gets the evidencias property value. S com `incluirEvidencias=true`.
     * @return a {@link java.util.List<LivenessEvidenceDto>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<LivenessEvidenceDto> getEvidencias() {
        return this.evidencias;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(15);
        deserializerMap.put("cenario", (n) -> { this.setCenario(n.getStringValue()); });
        deserializerMap.put("concluidoEm", (n) -> { this.setConcluidoEm(n.getStringValue()); });
        deserializerMap.put("decisao", (n) -> { this.setDecisao(n.getEnumValue(LivenessResultDtoDecisao::forValue)); });
        deserializerMap.put("desafios", (n) -> { this.setDesafios(n.getCollectionOfObjectValues(LivenessChallengeTelemetryDto::createFromDiscriminatorValue)); });
        deserializerMap.put("estado", (n) -> { this.setEstado(n.getEnumValue(LivenessResultDtoEstado::forValue)); });
        deserializerMap.put("evidencias", (n) -> { this.setEvidencias(n.getCollectionOfObjectValues(LivenessEvidenceDto::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("identidade", (n) -> { this.setIdentidade(n.getObjectValue(LivenessResultDtoIdentidade::createFromDiscriminatorValue)); });
        deserializerMap.put("luz", (n) -> { this.setLuz(n.getObjectValue(LivenessResultDtoLuz::createFromDiscriminatorValue)); });
        deserializerMap.put("motivo", (n) -> { this.setMotivo(n.getStringValue()); });
        deserializerMap.put("origem", (n) -> { this.setOrigem(n.getObjectValue(LivenessResultDtoOrigem::createFromDiscriminatorValue)); });
        deserializerMap.put("semLuz", (n) -> { this.setSemLuz(n.getBooleanValue()); });
        deserializerMap.put("spoof", (n) -> { this.setSpoof(n.getObjectValue(LivenessResultDtoSpoof::createFromDiscriminatorValue)); });
        deserializerMap.put("tentativas", (n) -> { this.setTentativas(n.getObjectValue(LivenessAttemptsDto::createFromDiscriminatorValue)); });
        deserializerMap.put("versoes", (n) -> { this.setVersoes(n.getObjectValue(LivenessResultDtoVersoes::createFromDiscriminatorValue)); });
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
     * Gets the identidade property value. The identidade property
     * @return a {@link LivenessResultDtoIdentidade}
     */
    @jakarta.annotation.Nullable
    public LivenessResultDtoIdentidade getIdentidade() {
        return this.identidade;
    }
    /**
     * Gets the luz property value. The luz property
     * @return a {@link LivenessResultDtoLuz}
     */
    @jakarta.annotation.Nullable
    public LivenessResultDtoLuz getLuz() {
        return this.luz;
    }
    /**
     * Gets the motivo property value. Motivo da reprovao, da inconcluso, da expirao ou da falha (`ataque_spoof`, `identidade_divergente`, `luz_reprovada`, `luz_parcial`  menos cores boas que o mnimo na ltima tentativa , `tentativas_esgotadas`, `tentativas_esgotadas_sem_decisao`  ltima tentativa sem deciso biomtrica, sem cobrana , `sessao_expirada`, ).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMotivo() {
        return this.motivo;
    }
    /**
     * Gets the origem property value. Origem da sesso (portal, API com o nome da credencial, backoffice); `null` se desconhecida.
     * @return a {@link LivenessResultDtoOrigem}
     */
    @jakarta.annotation.Nullable
    public LivenessResultDtoOrigem getOrigem() {
        return this.origem;
    }
    /**
     * Gets the semLuz property value. A tentativa final foi feita sem o teste de luz.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSemLuz() {
        return this.semLuz;
    }
    /**
     * Gets the spoof property value. The spoof property
     * @return a {@link LivenessResultDtoSpoof}
     */
    @jakarta.annotation.Nullable
    public LivenessResultDtoSpoof getSpoof() {
        return this.spoof;
    }
    /**
     * Gets the tentativas property value. The tentativas property
     * @return a {@link LivenessAttemptsDto}
     */
    @jakarta.annotation.Nullable
    public LivenessAttemptsDto getTentativas() {
        return this.tentativas;
    }
    /**
     * Gets the versoes property value. The versoes property
     * @return a {@link LivenessResultDtoVersoes}
     */
    @jakarta.annotation.Nullable
    public LivenessResultDtoVersoes getVersoes() {
        return this.versoes;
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
        writer.writeCollectionOfObjectValues("desafios", this.getDesafios());
        writer.writeEnumValue("estado", this.getEstado());
        writer.writeCollectionOfObjectValues("evidencias", this.getEvidencias());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("identidade", this.getIdentidade());
        writer.writeObjectValue("luz", this.getLuz());
        writer.writeStringValue("motivo", this.getMotivo());
        writer.writeObjectValue("origem", this.getOrigem());
        writer.writeBooleanValue("semLuz", this.getSemLuz());
        writer.writeObjectValue("spoof", this.getSpoof());
        writer.writeObjectValue("tentativas", this.getTentativas());
        writer.writeObjectValue("versoes", this.getVersoes());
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
     * Sets the decisao property value. Desfecho; nulo enquanto a sesso no conclui. `inconclusiva` quando o Cliente escolheu concluir assim a falha da luz (`luz_reprovada`) ou dos desafios (`tentativas_esgotadas`), e sempre na luz parcial (`luz_parcial`).
     * @param value Value to set for the decisao property.
     */
    public void setDecisao(@jakarta.annotation.Nullable final LivenessResultDtoDecisao value) {
        this.decisao = value;
    }
    /**
     * Sets the desafios property value. Telemetria dos desafios.
     * @param value Value to set for the desafios property.
     */
    public void setDesafios(@jakarta.annotation.Nullable final java.util.List<LivenessChallengeTelemetryDto> value) {
        this.desafios = value;
    }
    /**
     * Sets the estado property value. `em_captura` s com uma tentativa em captura; a sesso aberta sem tentativa em captura (nenhuma ainda, ou reaberta para nova tentativa)  `criada`.
     * @param value Value to set for the estado property.
     */
    public void setEstado(@jakarta.annotation.Nullable final LivenessResultDtoEstado value) {
        this.estado = value;
    }
    /**
     * Sets the evidencias property value. S com `incluirEvidencias=true`.
     * @param value Value to set for the evidencias property.
     */
    public void setEvidencias(@jakarta.annotation.Nullable final java.util.List<LivenessEvidenceDto> value) {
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
     * Sets the identidade property value. The identidade property
     * @param value Value to set for the identidade property.
     */
    public void setIdentidade(@jakarta.annotation.Nullable final LivenessResultDtoIdentidade value) {
        this.identidade = value;
    }
    /**
     * Sets the luz property value. The luz property
     * @param value Value to set for the luz property.
     */
    public void setLuz(@jakarta.annotation.Nullable final LivenessResultDtoLuz value) {
        this.luz = value;
    }
    /**
     * Sets the motivo property value. Motivo da reprovao, da inconcluso, da expirao ou da falha (`ataque_spoof`, `identidade_divergente`, `luz_reprovada`, `luz_parcial`  menos cores boas que o mnimo na ltima tentativa , `tentativas_esgotadas`, `tentativas_esgotadas_sem_decisao`  ltima tentativa sem deciso biomtrica, sem cobrana , `sessao_expirada`, ).
     * @param value Value to set for the motivo property.
     */
    public void setMotivo(@jakarta.annotation.Nullable final String value) {
        this.motivo = value;
    }
    /**
     * Sets the origem property value. Origem da sesso (portal, API com o nome da credencial, backoffice); `null` se desconhecida.
     * @param value Value to set for the origem property.
     */
    public void setOrigem(@jakarta.annotation.Nullable final LivenessResultDtoOrigem value) {
        this.origem = value;
    }
    /**
     * Sets the semLuz property value. A tentativa final foi feita sem o teste de luz.
     * @param value Value to set for the semLuz property.
     */
    public void setSemLuz(@jakarta.annotation.Nullable final Boolean value) {
        this.semLuz = value;
    }
    /**
     * Sets the spoof property value. The spoof property
     * @param value Value to set for the spoof property.
     */
    public void setSpoof(@jakarta.annotation.Nullable final LivenessResultDtoSpoof value) {
        this.spoof = value;
    }
    /**
     * Sets the tentativas property value. The tentativas property
     * @param value Value to set for the tentativas property.
     */
    public void setTentativas(@jakarta.annotation.Nullable final LivenessAttemptsDto value) {
        this.tentativas = value;
    }
    /**
     * Sets the versoes property value. The versoes property
     * @param value Value to set for the versoes property.
     */
    public void setVersoes(@jakarta.annotation.Nullable final LivenessResultDtoVersoes value) {
        this.versoes = value;
    }
}
