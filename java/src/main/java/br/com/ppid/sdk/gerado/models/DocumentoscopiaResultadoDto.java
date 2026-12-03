package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DocumentoscopiaResultadoDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Cada adicional pedido: respondido com o resultado na forma do adicional, ou indisponvel.
     */
    private DocumentoscopiaResultadoDtoAdicionais adicionais;
    /**
     * The alertas property
     */
    private java.util.List<DocumentoscopiaResultadoDtoAlertas> alertas;
    /**
     * The baseOficial property
     */
    private DocumentoscopiaResultadoDtoBaseOficial baseOficial;
    /**
     * The concluidoEm property
     */
    private String concluidoEm;
    /**
     * Resultado por campo enviado em `conferir`.
     */
    private DocumentoscopiaResultadoDtoConferencia conferencia;
    /**
     * The criadoEm property
     */
    private String criadoEm;
    /**
     * Campos extrados do documento (caminhos do catlogo do Documento).
     */
    private DocumentoscopiaResultadoDtoDados dados;
    /**
     * Prazo de descarte vencido: dados de pessoa no saem mais.
     */
    private String descartadoEm;
    /**
     * The desfecho property
     */
    private DocumentoscopiaResultadoDtoDesfecho desfecho;
    /**
     * The documento property
     */
    private DocumentoscopiaResultadoDtoDocumento documento;
    /**
     * The estado property
     */
    private DocumentoscopiaResultadoDtoEstado estado;
    /**
     * The id property
     */
    private String id;
    /**
     * The risco property
     */
    private DocumentoscopiaResultadoDtoRisco risco;
    /**
     * Instantiates a new {@link DocumentoscopiaResultadoDto} and sets the default values.
     */
    public DocumentoscopiaResultadoDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DocumentoscopiaResultadoDto}
     */
    @jakarta.annotation.Nonnull
    public static DocumentoscopiaResultadoDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DocumentoscopiaResultadoDto();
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
     * Gets the adicionais property value. Cada adicional pedido: respondido com o resultado na forma do adicional, ou indisponvel.
     * @return a {@link DocumentoscopiaResultadoDtoAdicionais}
     */
    @jakarta.annotation.Nullable
    public DocumentoscopiaResultadoDtoAdicionais getAdicionais() {
        return this.adicionais;
    }
    /**
     * Gets the alertas property value. The alertas property
     * @return a {@link java.util.List<DocumentoscopiaResultadoDtoAlertas>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<DocumentoscopiaResultadoDtoAlertas> getAlertas() {
        return this.alertas;
    }
    /**
     * Gets the baseOficial property value. The baseOficial property
     * @return a {@link DocumentoscopiaResultadoDtoBaseOficial}
     */
    @jakarta.annotation.Nullable
    public DocumentoscopiaResultadoDtoBaseOficial getBaseOficial() {
        return this.baseOficial;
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
     * Gets the conferencia property value. Resultado por campo enviado em `conferir`.
     * @return a {@link DocumentoscopiaResultadoDtoConferencia}
     */
    @jakarta.annotation.Nullable
    public DocumentoscopiaResultadoDtoConferencia getConferencia() {
        return this.conferencia;
    }
    /**
     * Gets the criadoEm property value. The criadoEm property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCriadoEm() {
        return this.criadoEm;
    }
    /**
     * Gets the dados property value. Campos extrados do documento (caminhos do catlogo do Documento).
     * @return a {@link DocumentoscopiaResultadoDtoDados}
     */
    @jakarta.annotation.Nullable
    public DocumentoscopiaResultadoDtoDados getDados() {
        return this.dados;
    }
    /**
     * Gets the descartadoEm property value. Prazo de descarte vencido: dados de pessoa no saem mais.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescartadoEm() {
        return this.descartadoEm;
    }
    /**
     * Gets the desfecho property value. The desfecho property
     * @return a {@link DocumentoscopiaResultadoDtoDesfecho}
     */
    @jakarta.annotation.Nullable
    public DocumentoscopiaResultadoDtoDesfecho getDesfecho() {
        return this.desfecho;
    }
    /**
     * Gets the documento property value. The documento property
     * @return a {@link DocumentoscopiaResultadoDtoDocumento}
     */
    @jakarta.annotation.Nullable
    public DocumentoscopiaResultadoDtoDocumento getDocumento() {
        return this.documento;
    }
    /**
     * Gets the estado property value. The estado property
     * @return a {@link DocumentoscopiaResultadoDtoEstado}
     */
    @jakarta.annotation.Nullable
    public DocumentoscopiaResultadoDtoEstado getEstado() {
        return this.estado;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(13);
        deserializerMap.put("adicionais", (n) -> { this.setAdicionais(n.getObjectValue(DocumentoscopiaResultadoDtoAdicionais::createFromDiscriminatorValue)); });
        deserializerMap.put("alertas", (n) -> { this.setAlertas(n.getCollectionOfEnumValues(DocumentoscopiaResultadoDtoAlertas::forValue)); });
        deserializerMap.put("baseOficial", (n) -> { this.setBaseOficial(n.getObjectValue(DocumentoscopiaResultadoDtoBaseOficial::createFromDiscriminatorValue)); });
        deserializerMap.put("concluidoEm", (n) -> { this.setConcluidoEm(n.getStringValue()); });
        deserializerMap.put("conferencia", (n) -> { this.setConferencia(n.getObjectValue(DocumentoscopiaResultadoDtoConferencia::createFromDiscriminatorValue)); });
        deserializerMap.put("criadoEm", (n) -> { this.setCriadoEm(n.getStringValue()); });
        deserializerMap.put("dados", (n) -> { this.setDados(n.getObjectValue(DocumentoscopiaResultadoDtoDados::createFromDiscriminatorValue)); });
        deserializerMap.put("descartadoEm", (n) -> { this.setDescartadoEm(n.getStringValue()); });
        deserializerMap.put("desfecho", (n) -> { this.setDesfecho(n.getEnumValue(DocumentoscopiaResultadoDtoDesfecho::forValue)); });
        deserializerMap.put("documento", (n) -> { this.setDocumento(n.getObjectValue(DocumentoscopiaResultadoDtoDocumento::createFromDiscriminatorValue)); });
        deserializerMap.put("estado", (n) -> { this.setEstado(n.getEnumValue(DocumentoscopiaResultadoDtoEstado::forValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("risco", (n) -> { this.setRisco(n.getEnumValue(DocumentoscopiaResultadoDtoRisco::forValue)); });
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
     * Gets the risco property value. The risco property
     * @return a {@link DocumentoscopiaResultadoDtoRisco}
     */
    @jakarta.annotation.Nullable
    public DocumentoscopiaResultadoDtoRisco getRisco() {
        return this.risco;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("adicionais", this.getAdicionais());
        writer.writeCollectionOfEnumValues("alertas", this.getAlertas());
        writer.writeObjectValue("baseOficial", this.getBaseOficial());
        writer.writeStringValue("concluidoEm", this.getConcluidoEm());
        writer.writeObjectValue("conferencia", this.getConferencia());
        writer.writeStringValue("criadoEm", this.getCriadoEm());
        writer.writeObjectValue("dados", this.getDados());
        writer.writeStringValue("descartadoEm", this.getDescartadoEm());
        writer.writeEnumValue("desfecho", this.getDesfecho());
        writer.writeObjectValue("documento", this.getDocumento());
        writer.writeEnumValue("estado", this.getEstado());
        writer.writeStringValue("id", this.getId());
        writer.writeEnumValue("risco", this.getRisco());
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
     * Sets the adicionais property value. Cada adicional pedido: respondido com o resultado na forma do adicional, ou indisponvel.
     * @param value Value to set for the adicionais property.
     */
    public void setAdicionais(@jakarta.annotation.Nullable final DocumentoscopiaResultadoDtoAdicionais value) {
        this.adicionais = value;
    }
    /**
     * Sets the alertas property value. The alertas property
     * @param value Value to set for the alertas property.
     */
    public void setAlertas(@jakarta.annotation.Nullable final java.util.List<DocumentoscopiaResultadoDtoAlertas> value) {
        this.alertas = value;
    }
    /**
     * Sets the baseOficial property value. The baseOficial property
     * @param value Value to set for the baseOficial property.
     */
    public void setBaseOficial(@jakarta.annotation.Nullable final DocumentoscopiaResultadoDtoBaseOficial value) {
        this.baseOficial = value;
    }
    /**
     * Sets the concluidoEm property value. The concluidoEm property
     * @param value Value to set for the concluidoEm property.
     */
    public void setConcluidoEm(@jakarta.annotation.Nullable final String value) {
        this.concluidoEm = value;
    }
    /**
     * Sets the conferencia property value. Resultado por campo enviado em `conferir`.
     * @param value Value to set for the conferencia property.
     */
    public void setConferencia(@jakarta.annotation.Nullable final DocumentoscopiaResultadoDtoConferencia value) {
        this.conferencia = value;
    }
    /**
     * Sets the criadoEm property value. The criadoEm property
     * @param value Value to set for the criadoEm property.
     */
    public void setCriadoEm(@jakarta.annotation.Nullable final String value) {
        this.criadoEm = value;
    }
    /**
     * Sets the dados property value. Campos extrados do documento (caminhos do catlogo do Documento).
     * @param value Value to set for the dados property.
     */
    public void setDados(@jakarta.annotation.Nullable final DocumentoscopiaResultadoDtoDados value) {
        this.dados = value;
    }
    /**
     * Sets the descartadoEm property value. Prazo de descarte vencido: dados de pessoa no saem mais.
     * @param value Value to set for the descartadoEm property.
     */
    public void setDescartadoEm(@jakarta.annotation.Nullable final String value) {
        this.descartadoEm = value;
    }
    /**
     * Sets the desfecho property value. The desfecho property
     * @param value Value to set for the desfecho property.
     */
    public void setDesfecho(@jakarta.annotation.Nullable final DocumentoscopiaResultadoDtoDesfecho value) {
        this.desfecho = value;
    }
    /**
     * Sets the documento property value. The documento property
     * @param value Value to set for the documento property.
     */
    public void setDocumento(@jakarta.annotation.Nullable final DocumentoscopiaResultadoDtoDocumento value) {
        this.documento = value;
    }
    /**
     * Sets the estado property value. The estado property
     * @param value Value to set for the estado property.
     */
    public void setEstado(@jakarta.annotation.Nullable final DocumentoscopiaResultadoDtoEstado value) {
        this.estado = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the risco property value. The risco property
     * @param value Value to set for the risco property.
     */
    public void setRisco(@jakarta.annotation.Nullable final DocumentoscopiaResultadoDtoRisco value) {
        this.risco = value;
    }
}
