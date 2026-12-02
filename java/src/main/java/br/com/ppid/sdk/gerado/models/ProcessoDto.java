package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ProcessoDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The admitidoEm property
     */
    private String admitidoEm;
    /**
     * The cobranca property
     */
    private CobrancaDto cobranca;
    /**
     * The concluidoEm property
     */
    private String concluidoEm;
    /**
     * S com o processo concludo; `null` antes.
     */
    private ProcessoDtoDesfecho desfecho;
    /**
     * Pedido de encerramento (cancelamento, expirao ou reprovao antecipada).
     */
    private ProcessoDtoEncerramento encerramento;
    /**
     * The estado property
     */
    private ProcessoDtoEstado estado;
    /**
     * The expiraEm property
     */
    private String expiraEm;
    /**
     * The id property
     */
    private String id;
    /**
     * Na ordem declarada; sem dado da pessoa.
     */
    private java.util.List<PosicaoDto> posicoes;
    /**
     * Chave do produto.
     */
    private String produto;
    /**
     * The referenciaExterna property
     */
    private String referenciaExterna;
    /**
     * Preo provisrio (`true`) ou definitivo (`false`) da oferta fixada.
     */
    private Boolean sintetico;
    /**
     * Instantiates a new {@link ProcessoDto} and sets the default values.
     */
    public ProcessoDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ProcessoDto}
     */
    @jakarta.annotation.Nonnull
    public static ProcessoDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ProcessoDto();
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
     * Gets the admitidoEm property value. The admitidoEm property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAdmitidoEm() {
        return this.admitidoEm;
    }
    /**
     * Gets the cobranca property value. The cobranca property
     * @return a {@link CobrancaDto}
     */
    @jakarta.annotation.Nullable
    public CobrancaDto getCobranca() {
        return this.cobranca;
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
     * Gets the desfecho property value. S com o processo concludo; `null` antes.
     * @return a {@link ProcessoDtoDesfecho}
     */
    @jakarta.annotation.Nullable
    public ProcessoDtoDesfecho getDesfecho() {
        return this.desfecho;
    }
    /**
     * Gets the encerramento property value. Pedido de encerramento (cancelamento, expirao ou reprovao antecipada).
     * @return a {@link ProcessoDtoEncerramento}
     */
    @jakarta.annotation.Nullable
    public ProcessoDtoEncerramento getEncerramento() {
        return this.encerramento;
    }
    /**
     * Gets the estado property value. The estado property
     * @return a {@link ProcessoDtoEstado}
     */
    @jakarta.annotation.Nullable
    public ProcessoDtoEstado getEstado() {
        return this.estado;
    }
    /**
     * Gets the expiraEm property value. The expiraEm property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getExpiraEm() {
        return this.expiraEm;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(12);
        deserializerMap.put("admitidoEm", (n) -> { this.setAdmitidoEm(n.getStringValue()); });
        deserializerMap.put("cobranca", (n) -> { this.setCobranca(n.getObjectValue(CobrancaDto::createFromDiscriminatorValue)); });
        deserializerMap.put("concluidoEm", (n) -> { this.setConcluidoEm(n.getStringValue()); });
        deserializerMap.put("desfecho", (n) -> { this.setDesfecho(n.getEnumValue(ProcessoDtoDesfecho::forValue)); });
        deserializerMap.put("encerramento", (n) -> { this.setEncerramento(n.getObjectValue(ProcessoDtoEncerramento::createFromDiscriminatorValue)); });
        deserializerMap.put("estado", (n) -> { this.setEstado(n.getEnumValue(ProcessoDtoEstado::forValue)); });
        deserializerMap.put("expiraEm", (n) -> { this.setExpiraEm(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("posicoes", (n) -> { this.setPosicoes(n.getCollectionOfObjectValues(PosicaoDto::createFromDiscriminatorValue)); });
        deserializerMap.put("produto", (n) -> { this.setProduto(n.getStringValue()); });
        deserializerMap.put("referenciaExterna", (n) -> { this.setReferenciaExterna(n.getStringValue()); });
        deserializerMap.put("sintetico", (n) -> { this.setSintetico(n.getBooleanValue()); });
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
     * Gets the posicoes property value. Na ordem declarada; sem dado da pessoa.
     * @return a {@link java.util.List<PosicaoDto>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PosicaoDto> getPosicoes() {
        return this.posicoes;
    }
    /**
     * Gets the produto property value. Chave do produto.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getProduto() {
        return this.produto;
    }
    /**
     * Gets the referenciaExterna property value. The referenciaExterna property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReferenciaExterna() {
        return this.referenciaExterna;
    }
    /**
     * Gets the sintetico property value. Preo provisrio (`true`) ou definitivo (`false`) da oferta fixada.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getSintetico() {
        return this.sintetico;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("admitidoEm", this.getAdmitidoEm());
        writer.writeObjectValue("cobranca", this.getCobranca());
        writer.writeStringValue("concluidoEm", this.getConcluidoEm());
        writer.writeEnumValue("desfecho", this.getDesfecho());
        writer.writeObjectValue("encerramento", this.getEncerramento());
        writer.writeEnumValue("estado", this.getEstado());
        writer.writeStringValue("expiraEm", this.getExpiraEm());
        writer.writeStringValue("id", this.getId());
        writer.writeCollectionOfObjectValues("posicoes", this.getPosicoes());
        writer.writeStringValue("produto", this.getProduto());
        writer.writeStringValue("referenciaExterna", this.getReferenciaExterna());
        writer.writeBooleanValue("sintetico", this.getSintetico());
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
     * Sets the admitidoEm property value. The admitidoEm property
     * @param value Value to set for the admitidoEm property.
     */
    public void setAdmitidoEm(@jakarta.annotation.Nullable final String value) {
        this.admitidoEm = value;
    }
    /**
     * Sets the cobranca property value. The cobranca property
     * @param value Value to set for the cobranca property.
     */
    public void setCobranca(@jakarta.annotation.Nullable final CobrancaDto value) {
        this.cobranca = value;
    }
    /**
     * Sets the concluidoEm property value. The concluidoEm property
     * @param value Value to set for the concluidoEm property.
     */
    public void setConcluidoEm(@jakarta.annotation.Nullable final String value) {
        this.concluidoEm = value;
    }
    /**
     * Sets the desfecho property value. S com o processo concludo; `null` antes.
     * @param value Value to set for the desfecho property.
     */
    public void setDesfecho(@jakarta.annotation.Nullable final ProcessoDtoDesfecho value) {
        this.desfecho = value;
    }
    /**
     * Sets the encerramento property value. Pedido de encerramento (cancelamento, expirao ou reprovao antecipada).
     * @param value Value to set for the encerramento property.
     */
    public void setEncerramento(@jakarta.annotation.Nullable final ProcessoDtoEncerramento value) {
        this.encerramento = value;
    }
    /**
     * Sets the estado property value. The estado property
     * @param value Value to set for the estado property.
     */
    public void setEstado(@jakarta.annotation.Nullable final ProcessoDtoEstado value) {
        this.estado = value;
    }
    /**
     * Sets the expiraEm property value. The expiraEm property
     * @param value Value to set for the expiraEm property.
     */
    public void setExpiraEm(@jakarta.annotation.Nullable final String value) {
        this.expiraEm = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the posicoes property value. Na ordem declarada; sem dado da pessoa.
     * @param value Value to set for the posicoes property.
     */
    public void setPosicoes(@jakarta.annotation.Nullable final java.util.List<PosicaoDto> value) {
        this.posicoes = value;
    }
    /**
     * Sets the produto property value. Chave do produto.
     * @param value Value to set for the produto property.
     */
    public void setProduto(@jakarta.annotation.Nullable final String value) {
        this.produto = value;
    }
    /**
     * Sets the referenciaExterna property value. The referenciaExterna property
     * @param value Value to set for the referenciaExterna property.
     */
    public void setReferenciaExterna(@jakarta.annotation.Nullable final String value) {
        this.referenciaExterna = value;
    }
    /**
     * Sets the sintetico property value. Preo provisrio (`true`) ou definitivo (`false`) da oferta fixada.
     * @param value Value to set for the sintetico property.
     */
    public void setSintetico(@jakarta.annotation.Nullable final Boolean value) {
        this.sintetico = value;
    }
}
