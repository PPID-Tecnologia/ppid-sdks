package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AbrirSessaoDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Estilo da pgina de captura (cor principal e logo) criado pela empresa no portal (pgina Estilos da captura); vale a verso vigente na criao, mesmo que o estilo mude depois. Removido, inexistente ou de outra empresa  422 `CAPTURE_STYLE_NOT_FOUND`. Ausente: o estilo padro da empresa (sem padro, o visual da PPID).
     */
    private String estiloId;
    /**
     * Dados da pessoa (ao menos um). CPF obrigatrio na vaga que o exige (seno 422 `KYC_CPF_OBRIGATORIO`); com a pessoa j vinculada  posio, outro CPF  409 `KYC_POSICAO_PESSOA_DIVERGENTE`.
     */
    private KycPersonDto pessoa;
    /**
     * Prazo do link em horas, s se o template KYC da vaga autoriza o ajuste e dentro do limite dele; seno 422. Ausente: o padro do template. O link nunca termina depois do prazo do processo.
     */
    private Double prazoLinkHoras;
    /**
     * Para onde a pgina de captura volta ao fim; mesmas regras do caso avulso (lista de URLs de retorno da empresa no ambiente; seno 422 `RETURN_URL_NOT_ALLOWED`).
     */
    private String returnUrl;
    /**
     * Instantiates a new {@link AbrirSessaoDto} and sets the default values.
     */
    public AbrirSessaoDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AbrirSessaoDto}
     */
    @jakarta.annotation.Nonnull
    public static AbrirSessaoDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AbrirSessaoDto();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("estiloId", (n) -> { this.setEstiloId(n.getStringValue()); });
        deserializerMap.put("pessoa", (n) -> { this.setPessoa(n.getObjectValue(KycPersonDto::createFromDiscriminatorValue)); });
        deserializerMap.put("prazoLinkHoras", (n) -> { this.setPrazoLinkHoras(n.getDoubleValue()); });
        deserializerMap.put("returnUrl", (n) -> { this.setReturnUrl(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the pessoa property value. Dados da pessoa (ao menos um). CPF obrigatrio na vaga que o exige (seno 422 `KYC_CPF_OBRIGATORIO`); com a pessoa j vinculada  posio, outro CPF  409 `KYC_POSICAO_PESSOA_DIVERGENTE`.
     * @return a {@link KycPersonDto}
     */
    @jakarta.annotation.Nullable
    public KycPersonDto getPessoa() {
        return this.pessoa;
    }
    /**
     * Gets the prazoLinkHoras property value. Prazo do link em horas, s se o template KYC da vaga autoriza o ajuste e dentro do limite dele; seno 422. Ausente: o padro do template. O link nunca termina depois do prazo do processo.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPrazoLinkHoras() {
        return this.prazoLinkHoras;
    }
    /**
     * Gets the returnUrl property value. Para onde a pgina de captura volta ao fim; mesmas regras do caso avulso (lista de URLs de retorno da empresa no ambiente; seno 422 `RETURN_URL_NOT_ALLOWED`).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReturnUrl() {
        return this.returnUrl;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("estiloId", this.getEstiloId());
        writer.writeObjectValue("pessoa", this.getPessoa());
        writer.writeDoubleValue("prazoLinkHoras", this.getPrazoLinkHoras());
        writer.writeStringValue("returnUrl", this.getReturnUrl());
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
     * Sets the pessoa property value. Dados da pessoa (ao menos um). CPF obrigatrio na vaga que o exige (seno 422 `KYC_CPF_OBRIGATORIO`); com a pessoa j vinculada  posio, outro CPF  409 `KYC_POSICAO_PESSOA_DIVERGENTE`.
     * @param value Value to set for the pessoa property.
     */
    public void setPessoa(@jakarta.annotation.Nullable final KycPersonDto value) {
        this.pessoa = value;
    }
    /**
     * Sets the prazoLinkHoras property value. Prazo do link em horas, s se o template KYC da vaga autoriza o ajuste e dentro do limite dele; seno 422. Ausente: o padro do template. O link nunca termina depois do prazo do processo.
     * @param value Value to set for the prazoLinkHoras property.
     */
    public void setPrazoLinkHoras(@jakarta.annotation.Nullable final Double value) {
        this.prazoLinkHoras = value;
    }
    /**
     * Sets the returnUrl property value. Para onde a pgina de captura volta ao fim; mesmas regras do caso avulso (lista de URLs de retorno da empresa no ambiente; seno 422 `RETURN_URL_NOT_ALLOWED`).
     * @param value Value to set for the returnUrl property.
     */
    public void setReturnUrl(@jakarta.annotation.Nullable final String value) {
        this.returnUrl = value;
    }
}
