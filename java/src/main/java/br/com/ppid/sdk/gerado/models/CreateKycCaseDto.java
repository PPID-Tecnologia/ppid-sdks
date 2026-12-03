package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CreateKycCaseDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Estilo da pgina de captura (cor principal e logo) criado pela empresa no portal (pgina Estilos da captura); vale a verso vigente na criao, mesmo que o estilo mude depois. Removido, inexistente ou de outra empresa  422 `CAPTURE_STYLE_NOT_FOUND`. Ausente: o estilo padro da empresa (sem padro, o visual da PPID).
     */
    private String estiloId;
    /**
     * Permite que a pessoa pule a etapa de cores; ausente  a configurao do ambiente
     */
    private Boolean permitirPularCores;
    /**
     * Dados da pessoa conhecidos pela empresa (ao menos um).
     */
    private KycPersonDto pessoa;
    /**
     * Prazo do link em horas, s se o template autoriza o ajuste e dentro do limite dele; seno 422. Ausente: o padro do template.
     */
    private Double prazoLinkHoras;
    /**
     * Referncia da empresa.
     */
    private String referenciaExterna;
    /**
     * Para onde a pgina de captura volta ao fim. Depois de normalizada, precisa ser igual a uma entrada da lista de URLs de retorno do Cliente no ambiente da credencial ou comear por uma entrada terminada em `/`; seno 422 `RETURN_URL_NOT_ALLOWED`. Ausente: volta para a entrada padro da lista (sem padro, sem retorno).
     */
    private String returnUrl;
    /**
     * Template do caso (a chave do produto `kyc` habilitado).
     */
    private String templateId;
    /**
     * Instantiates a new {@link CreateKycCaseDto} and sets the default values.
     */
    public CreateKycCaseDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CreateKycCaseDto}
     */
    @jakarta.annotation.Nonnull
    public static CreateKycCaseDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CreateKycCaseDto();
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
     * Gets the estiloId property value. Estilo da pgina de captura (cor principal e logo) criado pela empresa no portal (pgina Estilos da captura); vale a verso vigente na criao, mesmo que o estilo mude depois. Removido, inexistente ou de outra empresa  422 `CAPTURE_STYLE_NOT_FOUND`. Ausente: o estilo padro da empresa (sem padro, o visual da PPID).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEstiloId() {
        return this.estiloId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("estiloId", (n) -> { this.setEstiloId(n.getStringValue()); });
        deserializerMap.put("permitirPularCores", (n) -> { this.setPermitirPularCores(n.getBooleanValue()); });
        deserializerMap.put("pessoa", (n) -> { this.setPessoa(n.getObjectValue(KycPersonDto::createFromDiscriminatorValue)); });
        deserializerMap.put("prazoLinkHoras", (n) -> { this.setPrazoLinkHoras(n.getDoubleValue()); });
        deserializerMap.put("referenciaExterna", (n) -> { this.setReferenciaExterna(n.getStringValue()); });
        deserializerMap.put("returnUrl", (n) -> { this.setReturnUrl(n.getStringValue()); });
        deserializerMap.put("templateId", (n) -> { this.setTemplateId(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the permitirPularCores property value. Permite que a pessoa pule a etapa de cores; ausente  a configurao do ambiente
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getPermitirPularCores() {
        return this.permitirPularCores;
    }
    /**
     * Gets the pessoa property value. Dados da pessoa conhecidos pela empresa (ao menos um).
     * @return a {@link KycPersonDto}
     */
    @jakarta.annotation.Nullable
    public KycPersonDto getPessoa() {
        return this.pessoa;
    }
    /**
     * Gets the prazoLinkHoras property value. Prazo do link em horas, s se o template autoriza o ajuste e dentro do limite dele; seno 422. Ausente: o padro do template.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPrazoLinkHoras() {
        return this.prazoLinkHoras;
    }
    /**
     * Gets the referenciaExterna property value. Referncia da empresa.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReferenciaExterna() {
        return this.referenciaExterna;
    }
    /**
     * Gets the returnUrl property value. Para onde a pgina de captura volta ao fim. Depois de normalizada, precisa ser igual a uma entrada da lista de URLs de retorno do Cliente no ambiente da credencial ou comear por uma entrada terminada em `/`; seno 422 `RETURN_URL_NOT_ALLOWED`. Ausente: volta para a entrada padro da lista (sem padro, sem retorno).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReturnUrl() {
        return this.returnUrl;
    }
    /**
     * Gets the templateId property value. Template do caso (a chave do produto `kyc` habilitado).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTemplateId() {
        return this.templateId;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("estiloId", this.getEstiloId());
        writer.writeBooleanValue("permitirPularCores", this.getPermitirPularCores());
        writer.writeObjectValue("pessoa", this.getPessoa());
        writer.writeDoubleValue("prazoLinkHoras", this.getPrazoLinkHoras());
        writer.writeStringValue("referenciaExterna", this.getReferenciaExterna());
        writer.writeStringValue("returnUrl", this.getReturnUrl());
        writer.writeStringValue("templateId", this.getTemplateId());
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
     * Sets the estiloId property value. Estilo da pgina de captura (cor principal e logo) criado pela empresa no portal (pgina Estilos da captura); vale a verso vigente na criao, mesmo que o estilo mude depois. Removido, inexistente ou de outra empresa  422 `CAPTURE_STYLE_NOT_FOUND`. Ausente: o estilo padro da empresa (sem padro, o visual da PPID).
     * @param value Value to set for the estiloId property.
     */
    public void setEstiloId(@jakarta.annotation.Nullable final String value) {
        this.estiloId = value;
    }
    /**
     * Sets the permitirPularCores property value. Permite que a pessoa pule a etapa de cores; ausente  a configurao do ambiente
     * @param value Value to set for the permitirPularCores property.
     */
    public void setPermitirPularCores(@jakarta.annotation.Nullable final Boolean value) {
        this.permitirPularCores = value;
    }
    /**
     * Sets the pessoa property value. Dados da pessoa conhecidos pela empresa (ao menos um).
     * @param value Value to set for the pessoa property.
     */
    public void setPessoa(@jakarta.annotation.Nullable final KycPersonDto value) {
        this.pessoa = value;
    }
    /**
     * Sets the prazoLinkHoras property value. Prazo do link em horas, s se o template autoriza o ajuste e dentro do limite dele; seno 422. Ausente: o padro do template.
     * @param value Value to set for the prazoLinkHoras property.
     */
    public void setPrazoLinkHoras(@jakarta.annotation.Nullable final Double value) {
        this.prazoLinkHoras = value;
    }
    /**
     * Sets the referenciaExterna property value. Referncia da empresa.
     * @param value Value to set for the referenciaExterna property.
     */
    public void setReferenciaExterna(@jakarta.annotation.Nullable final String value) {
        this.referenciaExterna = value;
    }
    /**
     * Sets the returnUrl property value. Para onde a pgina de captura volta ao fim. Depois de normalizada, precisa ser igual a uma entrada da lista de URLs de retorno do Cliente no ambiente da credencial ou comear por uma entrada terminada em `/`; seno 422 `RETURN_URL_NOT_ALLOWED`. Ausente: volta para a entrada padro da lista (sem padro, sem retorno).
     * @param value Value to set for the returnUrl property.
     */
    public void setReturnUrl(@jakarta.annotation.Nullable final String value) {
        this.returnUrl = value;
    }
    /**
     * Sets the templateId property value. Template do caso (a chave do produto `kyc` habilitado).
     * @param value Value to set for the templateId property.
     */
    public void setTemplateId(@jakarta.annotation.Nullable final String value) {
        this.templateId = value;
    }
}
