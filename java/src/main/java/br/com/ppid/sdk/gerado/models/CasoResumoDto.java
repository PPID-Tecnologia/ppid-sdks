package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoResumoDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The ambiente property
     */
    private CasoResumoDtoAmbiente ambiente;
    /**
     * The coleta property
     */
    private CasoColetaDto coleta;
    /**
     * The concluidoEm property
     */
    private String concluidoEm;
    /**
     * The criadoEm property
     */
    private String criadoEm;
    /**
     * The decisao property
     */
    private CasoDecisaoDto decisao;
    /**
     * The desfecho property
     */
    private CasoResumoDtoDesfecho desfecho;
    /**
     * Fim do link de captura vigente.
     */
    private String expiraEm;
    /**
     * The financeiro property
     */
    private CasoFinanceiroDto financeiro;
    /**
     * The id property
     */
    private String id;
    /**
     * A admisso trouxe a pessoa (CPF, nome, nascimento); os dados nunca saem aqui.
     */
    private Boolean pessoaInformada;
    /**
     * The referenciaExterna property
     */
    private String referenciaExterna;
    /**
     * Chave do template fixado no caso.
     */
    private String templateId;
    /**
     * The templateVersao property
     */
    private Double templateVersao;
    /**
     * Instantiates a new {@link CasoResumoDto} and sets the default values.
     */
    public CasoResumoDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoResumoDto}
     */
    @jakarta.annotation.Nonnull
    public static CasoResumoDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoResumoDto();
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
     * Gets the ambiente property value. The ambiente property
     * @return a {@link CasoResumoDtoAmbiente}
     */
    @jakarta.annotation.Nullable
    public CasoResumoDtoAmbiente getAmbiente() {
        return this.ambiente;
    }
    /**
     * Gets the coleta property value. The coleta property
     * @return a {@link CasoColetaDto}
     */
    @jakarta.annotation.Nullable
    public CasoColetaDto getColeta() {
        return this.coleta;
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
     * Gets the criadoEm property value. The criadoEm property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCriadoEm() {
        return this.criadoEm;
    }
    /**
     * Gets the decisao property value. The decisao property
     * @return a {@link CasoDecisaoDto}
     */
    @jakarta.annotation.Nullable
    public CasoDecisaoDto getDecisao() {
        return this.decisao;
    }
    /**
     * Gets the desfecho property value. The desfecho property
     * @return a {@link CasoResumoDtoDesfecho}
     */
    @jakarta.annotation.Nullable
    public CasoResumoDtoDesfecho getDesfecho() {
        return this.desfecho;
    }
    /**
     * Gets the expiraEm property value. Fim do link de captura vigente.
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(13);
        deserializerMap.put("ambiente", (n) -> { this.setAmbiente(n.getEnumValue(CasoResumoDtoAmbiente::forValue)); });
        deserializerMap.put("coleta", (n) -> { this.setColeta(n.getObjectValue(CasoColetaDto::createFromDiscriminatorValue)); });
        deserializerMap.put("concluidoEm", (n) -> { this.setConcluidoEm(n.getStringValue()); });
        deserializerMap.put("criadoEm", (n) -> { this.setCriadoEm(n.getStringValue()); });
        deserializerMap.put("decisao", (n) -> { this.setDecisao(n.getObjectValue(CasoDecisaoDto::createFromDiscriminatorValue)); });
        deserializerMap.put("desfecho", (n) -> { this.setDesfecho(n.getEnumValue(CasoResumoDtoDesfecho::forValue)); });
        deserializerMap.put("expiraEm", (n) -> { this.setExpiraEm(n.getStringValue()); });
        deserializerMap.put("financeiro", (n) -> { this.setFinanceiro(n.getObjectValue(CasoFinanceiroDto::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("pessoaInformada", (n) -> { this.setPessoaInformada(n.getBooleanValue()); });
        deserializerMap.put("referenciaExterna", (n) -> { this.setReferenciaExterna(n.getStringValue()); });
        deserializerMap.put("templateId", (n) -> { this.setTemplateId(n.getStringValue()); });
        deserializerMap.put("templateVersao", (n) -> { this.setTemplateVersao(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the financeiro property value. The financeiro property
     * @return a {@link CasoFinanceiroDto}
     */
    @jakarta.annotation.Nullable
    public CasoFinanceiroDto getFinanceiro() {
        return this.financeiro;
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
     * Gets the pessoaInformada property value. A admisso trouxe a pessoa (CPF, nome, nascimento); os dados nunca saem aqui.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getPessoaInformada() {
        return this.pessoaInformada;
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
     * Gets the templateId property value. Chave do template fixado no caso.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTemplateId() {
        return this.templateId;
    }
    /**
     * Gets the templateVersao property value. The templateVersao property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTemplateVersao() {
        return this.templateVersao;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("ambiente", this.getAmbiente());
        writer.writeObjectValue("coleta", this.getColeta());
        writer.writeStringValue("concluidoEm", this.getConcluidoEm());
        writer.writeStringValue("criadoEm", this.getCriadoEm());
        writer.writeObjectValue("decisao", this.getDecisao());
        writer.writeEnumValue("desfecho", this.getDesfecho());
        writer.writeStringValue("expiraEm", this.getExpiraEm());
        writer.writeObjectValue("financeiro", this.getFinanceiro());
        writer.writeStringValue("id", this.getId());
        writer.writeBooleanValue("pessoaInformada", this.getPessoaInformada());
        writer.writeStringValue("referenciaExterna", this.getReferenciaExterna());
        writer.writeStringValue("templateId", this.getTemplateId());
        writer.writeDoubleValue("templateVersao", this.getTemplateVersao());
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
     * Sets the ambiente property value. The ambiente property
     * @param value Value to set for the ambiente property.
     */
    public void setAmbiente(@jakarta.annotation.Nullable final CasoResumoDtoAmbiente value) {
        this.ambiente = value;
    }
    /**
     * Sets the coleta property value. The coleta property
     * @param value Value to set for the coleta property.
     */
    public void setColeta(@jakarta.annotation.Nullable final CasoColetaDto value) {
        this.coleta = value;
    }
    /**
     * Sets the concluidoEm property value. The concluidoEm property
     * @param value Value to set for the concluidoEm property.
     */
    public void setConcluidoEm(@jakarta.annotation.Nullable final String value) {
        this.concluidoEm = value;
    }
    /**
     * Sets the criadoEm property value. The criadoEm property
     * @param value Value to set for the criadoEm property.
     */
    public void setCriadoEm(@jakarta.annotation.Nullable final String value) {
        this.criadoEm = value;
    }
    /**
     * Sets the decisao property value. The decisao property
     * @param value Value to set for the decisao property.
     */
    public void setDecisao(@jakarta.annotation.Nullable final CasoDecisaoDto value) {
        this.decisao = value;
    }
    /**
     * Sets the desfecho property value. The desfecho property
     * @param value Value to set for the desfecho property.
     */
    public void setDesfecho(@jakarta.annotation.Nullable final CasoResumoDtoDesfecho value) {
        this.desfecho = value;
    }
    /**
     * Sets the expiraEm property value. Fim do link de captura vigente.
     * @param value Value to set for the expiraEm property.
     */
    public void setExpiraEm(@jakarta.annotation.Nullable final String value) {
        this.expiraEm = value;
    }
    /**
     * Sets the financeiro property value. The financeiro property
     * @param value Value to set for the financeiro property.
     */
    public void setFinanceiro(@jakarta.annotation.Nullable final CasoFinanceiroDto value) {
        this.financeiro = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the pessoaInformada property value. A admisso trouxe a pessoa (CPF, nome, nascimento); os dados nunca saem aqui.
     * @param value Value to set for the pessoaInformada property.
     */
    public void setPessoaInformada(@jakarta.annotation.Nullable final Boolean value) {
        this.pessoaInformada = value;
    }
    /**
     * Sets the referenciaExterna property value. The referenciaExterna property
     * @param value Value to set for the referenciaExterna property.
     */
    public void setReferenciaExterna(@jakarta.annotation.Nullable final String value) {
        this.referenciaExterna = value;
    }
    /**
     * Sets the templateId property value. Chave do template fixado no caso.
     * @param value Value to set for the templateId property.
     */
    public void setTemplateId(@jakarta.annotation.Nullable final String value) {
        this.templateId = value;
    }
    /**
     * Sets the templateVersao property value. The templateVersao property
     * @param value Value to set for the templateVersao property.
     */
    public void setTemplateVersao(@jakarta.annotation.Nullable final Double value) {
        this.templateVersao = value;
    }
}
