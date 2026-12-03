package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoLeituraDocumentoDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Todos os obrigatrios do tipo lidos; s na concluda.
     */
    private Boolean completo;
    /**
     * Catlogo inteiro de campos (`{ valor, confianca }`, `null` no que falta); s na leitura concluda.
     */
    private CasoLeituraDocumentoDtoDados dados;
    /**
     * Contedo do documento descartado ou do caso vencido: nenhum dado extrado.
     */
    private Boolean descartado;
    /**
     * `null` enquanto a leitura no terminou.
     */
    private CasoLeituraDocumentoDtoDesfecho desfecho;
    /**
     * S na leitura concluda.
     */
    private CasoLeituraDocumentoDtoDocumento documento;
    /**
     * The estado property
     */
    private CasoLeituraDocumentoDtoEstado estado;
    /**
     * Por que a imagem foi recusada no preparo (`imagem_inadequada`); `null` nos demais.
     */
    private CasoLeituraDocumentoDtoMotivo motivo;
    /**
     * Campos obrigatrios do tipo que faltaram.
     */
    private java.util.List<CasoLeituraDocumentoDtoObrigatoriosAusentes> obrigatoriosAusentes;
    /**
     * Tipo do documento, quando identificado.
     */
    private CasoLeituraDocumentoDtoTipo tipo;
    /**
     * Instantiates a new {@link CasoLeituraDocumentoDto} and sets the default values.
     */
    public CasoLeituraDocumentoDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoLeituraDocumentoDto}
     */
    @jakarta.annotation.Nonnull
    public static CasoLeituraDocumentoDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoLeituraDocumentoDto();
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
     * Gets the completo property value. Todos os obrigatrios do tipo lidos; s na concluda.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getCompleto() {
        return this.completo;
    }
    /**
     * Gets the dados property value. Catlogo inteiro de campos (`{ valor, confianca }`, `null` no que falta); s na leitura concluda.
     * @return a {@link CasoLeituraDocumentoDtoDados}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDados getDados() {
        return this.dados;
    }
    /**
     * Gets the descartado property value. Contedo do documento descartado ou do caso vencido: nenhum dado extrado.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getDescartado() {
        return this.descartado;
    }
    /**
     * Gets the desfecho property value. `null` enquanto a leitura no terminou.
     * @return a {@link CasoLeituraDocumentoDtoDesfecho}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDesfecho getDesfecho() {
        return this.desfecho;
    }
    /**
     * Gets the documento property value. S na leitura concluda.
     * @return a {@link CasoLeituraDocumentoDtoDocumento}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDocumento getDocumento() {
        return this.documento;
    }
    /**
     * Gets the estado property value. The estado property
     * @return a {@link CasoLeituraDocumentoDtoEstado}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoEstado getEstado() {
        return this.estado;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(9);
        deserializerMap.put("completo", (n) -> { this.setCompleto(n.getBooleanValue()); });
        deserializerMap.put("dados", (n) -> { this.setDados(n.getObjectValue(CasoLeituraDocumentoDtoDados::createFromDiscriminatorValue)); });
        deserializerMap.put("descartado", (n) -> { this.setDescartado(n.getBooleanValue()); });
        deserializerMap.put("desfecho", (n) -> { this.setDesfecho(n.getEnumValue(CasoLeituraDocumentoDtoDesfecho::forValue)); });
        deserializerMap.put("documento", (n) -> { this.setDocumento(n.getObjectValue(CasoLeituraDocumentoDtoDocumento::createFromDiscriminatorValue)); });
        deserializerMap.put("estado", (n) -> { this.setEstado(n.getEnumValue(CasoLeituraDocumentoDtoEstado::forValue)); });
        deserializerMap.put("motivo", (n) -> { this.setMotivo(n.getEnumValue(CasoLeituraDocumentoDtoMotivo::forValue)); });
        deserializerMap.put("obrigatoriosAusentes", (n) -> { this.setObrigatoriosAusentes(n.getCollectionOfEnumValues(CasoLeituraDocumentoDtoObrigatoriosAusentes::forValue)); });
        deserializerMap.put("tipo", (n) -> { this.setTipo(n.getEnumValue(CasoLeituraDocumentoDtoTipo::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the motivo property value. Por que a imagem foi recusada no preparo (`imagem_inadequada`); `null` nos demais.
     * @return a {@link CasoLeituraDocumentoDtoMotivo}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoMotivo getMotivo() {
        return this.motivo;
    }
    /**
     * Gets the obrigatoriosAusentes property value. Campos obrigatrios do tipo que faltaram.
     * @return a {@link java.util.List<CasoLeituraDocumentoDtoObrigatoriosAusentes>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CasoLeituraDocumentoDtoObrigatoriosAusentes> getObrigatoriosAusentes() {
        return this.obrigatoriosAusentes;
    }
    /**
     * Gets the tipo property value. Tipo do documento, quando identificado.
     * @return a {@link CasoLeituraDocumentoDtoTipo}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoTipo getTipo() {
        return this.tipo;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("completo", this.getCompleto());
        writer.writeObjectValue("dados", this.getDados());
        writer.writeBooleanValue("descartado", this.getDescartado());
        writer.writeEnumValue("desfecho", this.getDesfecho());
        writer.writeObjectValue("documento", this.getDocumento());
        writer.writeEnumValue("estado", this.getEstado());
        writer.writeEnumValue("motivo", this.getMotivo());
        writer.writeCollectionOfEnumValues("obrigatoriosAusentes", this.getObrigatoriosAusentes());
        writer.writeEnumValue("tipo", this.getTipo());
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
     * Sets the completo property value. Todos os obrigatrios do tipo lidos; s na concluda.
     * @param value Value to set for the completo property.
     */
    public void setCompleto(@jakarta.annotation.Nullable final Boolean value) {
        this.completo = value;
    }
    /**
     * Sets the dados property value. Catlogo inteiro de campos (`{ valor, confianca }`, `null` no que falta); s na leitura concluda.
     * @param value Value to set for the dados property.
     */
    public void setDados(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDados value) {
        this.dados = value;
    }
    /**
     * Sets the descartado property value. Contedo do documento descartado ou do caso vencido: nenhum dado extrado.
     * @param value Value to set for the descartado property.
     */
    public void setDescartado(@jakarta.annotation.Nullable final Boolean value) {
        this.descartado = value;
    }
    /**
     * Sets the desfecho property value. `null` enquanto a leitura no terminou.
     * @param value Value to set for the desfecho property.
     */
    public void setDesfecho(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDesfecho value) {
        this.desfecho = value;
    }
    /**
     * Sets the documento property value. S na leitura concluda.
     * @param value Value to set for the documento property.
     */
    public void setDocumento(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDocumento value) {
        this.documento = value;
    }
    /**
     * Sets the estado property value. The estado property
     * @param value Value to set for the estado property.
     */
    public void setEstado(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoEstado value) {
        this.estado = value;
    }
    /**
     * Sets the motivo property value. Por que a imagem foi recusada no preparo (`imagem_inadequada`); `null` nos demais.
     * @param value Value to set for the motivo property.
     */
    public void setMotivo(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoMotivo value) {
        this.motivo = value;
    }
    /**
     * Sets the obrigatoriosAusentes property value. Campos obrigatrios do tipo que faltaram.
     * @param value Value to set for the obrigatoriosAusentes property.
     */
    public void setObrigatoriosAusentes(@jakarta.annotation.Nullable final java.util.List<CasoLeituraDocumentoDtoObrigatoriosAusentes> value) {
        this.obrigatoriosAusentes = value;
    }
    /**
     * Sets the tipo property value. Tipo do documento, quando identificado.
     * @param value Value to set for the tipo property.
     */
    public void setTipo(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoTipo value) {
        this.tipo = value;
    }
}
