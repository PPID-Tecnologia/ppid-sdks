package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoDetalheDto implements AdditionalDataHolder, Parsable {
    /**
     * Aceite do termo da coleta, com a posio quando houve; `null` enquanto a pessoa no aceitou.
     */
    private CasoDetalheDtoAceite aceite;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The ambiente property
     */
    private CasoDetalheDtoAmbiente ambiente;
    /**
     * S com `?evidencias=biometria`: auditoria da Liveness; `null` sem tentativa com resultado.
     */
    private CasoDetalheDtoAuditoriaLiveness auditoriaLiveness;
    /**
     * The coleta property
     */
    private CasoColetaDto coleta;
    /**
     * The concluidoEm property
     */
    private String concluidoEm;
    /**
     * S com `?evidencias=documento`: cada dado informado na abertura contra o lido; `null` sem dados informados.
     */
    private CasoDetalheDtoConferenciaDados conferenciaDados;
    /**
     * The criadoEm property
     */
    private String criadoEm;
    /**
     * S com `?evidencias=documento`: dados extrados do documento; `null` sem documento lido ou com o contedo do caso vencido.
     */
    private CasoDetalheDtoDadosDocumento dadosDocumento;
    /**
     * The decisao property
     */
    private CasoDecisaoDetalheDto decisao;
    /**
     * Fim da reteno do contedo do caso decidido (prazo vencido): a pessoa, o texto do analista e os resultados brutos saram ou esto saindo; a deciso, os estados e o resumo das verificaes ficam. `null` enquanto o contedo vale, inclusive na mesa.
     */
    private String descartadoEm;
    /**
     * The desfecho property
     */
    private CasoDetalheDtoDesfecho desfecho;
    /**
     * S com `?evidencias=`: documento e recorte, ou selfie (os quadros da Liveness vo em `auditoriaLiveness`).
     */
    private java.util.List<CasoEvidenciaDto> evidencias;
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
     * S com `?evidencias=documento`: tudo o que o OCR extraiu do ltimo envio, com qualquer desfecho; `null` sem envio.
     */
    private CasoDetalheDtoLeituraDocumento leituraDocumento;
    /**
     * Em ordem crescente; sem texto do analista.
     */
    private java.util.List<CasoLinhaDoTempoDto> linhaDoTempo;
    /**
     * The liveness property
     */
    private CasoDetalheDtoLiveness liveness;
    /**
     * The mesa property
     */
    private CasoDetalheDtoMesa mesa;
    /**
     * A admisso trouxe a pessoa (CPF, nome, nascimento); os dados nunca saem aqui.
     */
    private Boolean pessoaInformada;
    /**
     * Caso de que este  a reabertura.
     */
    private String reabertoDe;
    /**
     * Caso criado pela reabertura deste.
     */
    private String reabertoPor;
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
     * Tipo, estado e o resumo do resultado; nunca o bruto.
     */
    private java.util.List<CasoVerificacaoDto> verificacoes;
    /**
     * Instantiates a new {@link CasoDetalheDto} and sets the default values.
     */
    public CasoDetalheDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoDetalheDto}
     */
    @jakarta.annotation.Nonnull
    public static CasoDetalheDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoDetalheDto();
    }
    /**
     * Gets the aceite property value. Aceite do termo da coleta, com a posio quando houve; `null` enquanto a pessoa no aceitou.
     * @return a {@link CasoDetalheDtoAceite}
     */
    @jakarta.annotation.Nullable
    public CasoDetalheDtoAceite getAceite() {
        return this.aceite;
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
     * @return a {@link CasoDetalheDtoAmbiente}
     */
    @jakarta.annotation.Nullable
    public CasoDetalheDtoAmbiente getAmbiente() {
        return this.ambiente;
    }
    /**
     * Gets the auditoriaLiveness property value. S com `?evidencias=biometria`: auditoria da Liveness; `null` sem tentativa com resultado.
     * @return a {@link CasoDetalheDtoAuditoriaLiveness}
     */
    @jakarta.annotation.Nullable
    public CasoDetalheDtoAuditoriaLiveness getAuditoriaLiveness() {
        return this.auditoriaLiveness;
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
     * Gets the conferenciaDados property value. S com `?evidencias=documento`: cada dado informado na abertura contra o lido; `null` sem dados informados.
     * @return a {@link CasoDetalheDtoConferenciaDados}
     */
    @jakarta.annotation.Nullable
    public CasoDetalheDtoConferenciaDados getConferenciaDados() {
        return this.conferenciaDados;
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
     * Gets the dadosDocumento property value. S com `?evidencias=documento`: dados extrados do documento; `null` sem documento lido ou com o contedo do caso vencido.
     * @return a {@link CasoDetalheDtoDadosDocumento}
     */
    @jakarta.annotation.Nullable
    public CasoDetalheDtoDadosDocumento getDadosDocumento() {
        return this.dadosDocumento;
    }
    /**
     * Gets the decisao property value. The decisao property
     * @return a {@link CasoDecisaoDetalheDto}
     */
    @jakarta.annotation.Nullable
    public CasoDecisaoDetalheDto getDecisao() {
        return this.decisao;
    }
    /**
     * Gets the descartadoEm property value. Fim da reteno do contedo do caso decidido (prazo vencido): a pessoa, o texto do analista e os resultados brutos saram ou esto saindo; a deciso, os estados e o resumo das verificaes ficam. `null` enquanto o contedo vale, inclusive na mesa.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescartadoEm() {
        return this.descartadoEm;
    }
    /**
     * Gets the desfecho property value. The desfecho property
     * @return a {@link CasoDetalheDtoDesfecho}
     */
    @jakarta.annotation.Nullable
    public CasoDetalheDtoDesfecho getDesfecho() {
        return this.desfecho;
    }
    /**
     * Gets the evidencias property value. S com `?evidencias=`: documento e recorte, ou selfie (os quadros da Liveness vo em `auditoriaLiveness`).
     * @return a {@link java.util.List<CasoEvidenciaDto>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CasoEvidenciaDto> getEvidencias() {
        return this.evidencias;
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(26);
        deserializerMap.put("aceite", (n) -> { this.setAceite(n.getObjectValue(CasoDetalheDtoAceite::createFromDiscriminatorValue)); });
        deserializerMap.put("ambiente", (n) -> { this.setAmbiente(n.getEnumValue(CasoDetalheDtoAmbiente::forValue)); });
        deserializerMap.put("auditoriaLiveness", (n) -> { this.setAuditoriaLiveness(n.getObjectValue(CasoDetalheDtoAuditoriaLiveness::createFromDiscriminatorValue)); });
        deserializerMap.put("coleta", (n) -> { this.setColeta(n.getObjectValue(CasoColetaDto::createFromDiscriminatorValue)); });
        deserializerMap.put("concluidoEm", (n) -> { this.setConcluidoEm(n.getStringValue()); });
        deserializerMap.put("conferenciaDados", (n) -> { this.setConferenciaDados(n.getObjectValue(CasoDetalheDtoConferenciaDados::createFromDiscriminatorValue)); });
        deserializerMap.put("criadoEm", (n) -> { this.setCriadoEm(n.getStringValue()); });
        deserializerMap.put("dadosDocumento", (n) -> { this.setDadosDocumento(n.getObjectValue(CasoDetalheDtoDadosDocumento::createFromDiscriminatorValue)); });
        deserializerMap.put("decisao", (n) -> { this.setDecisao(n.getObjectValue(CasoDecisaoDetalheDto::createFromDiscriminatorValue)); });
        deserializerMap.put("descartadoEm", (n) -> { this.setDescartadoEm(n.getStringValue()); });
        deserializerMap.put("desfecho", (n) -> { this.setDesfecho(n.getEnumValue(CasoDetalheDtoDesfecho::forValue)); });
        deserializerMap.put("evidencias", (n) -> { this.setEvidencias(n.getCollectionOfObjectValues(CasoEvidenciaDto::createFromDiscriminatorValue)); });
        deserializerMap.put("expiraEm", (n) -> { this.setExpiraEm(n.getStringValue()); });
        deserializerMap.put("financeiro", (n) -> { this.setFinanceiro(n.getObjectValue(CasoFinanceiroDto::createFromDiscriminatorValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("leituraDocumento", (n) -> { this.setLeituraDocumento(n.getObjectValue(CasoDetalheDtoLeituraDocumento::createFromDiscriminatorValue)); });
        deserializerMap.put("linhaDoTempo", (n) -> { this.setLinhaDoTempo(n.getCollectionOfObjectValues(CasoLinhaDoTempoDto::createFromDiscriminatorValue)); });
        deserializerMap.put("liveness", (n) -> { this.setLiveness(n.getObjectValue(CasoDetalheDtoLiveness::createFromDiscriminatorValue)); });
        deserializerMap.put("mesa", (n) -> { this.setMesa(n.getObjectValue(CasoDetalheDtoMesa::createFromDiscriminatorValue)); });
        deserializerMap.put("pessoaInformada", (n) -> { this.setPessoaInformada(n.getBooleanValue()); });
        deserializerMap.put("reabertoDe", (n) -> { this.setReabertoDe(n.getStringValue()); });
        deserializerMap.put("reabertoPor", (n) -> { this.setReabertoPor(n.getStringValue()); });
        deserializerMap.put("referenciaExterna", (n) -> { this.setReferenciaExterna(n.getStringValue()); });
        deserializerMap.put("templateId", (n) -> { this.setTemplateId(n.getStringValue()); });
        deserializerMap.put("templateVersao", (n) -> { this.setTemplateVersao(n.getDoubleValue()); });
        deserializerMap.put("verificacoes", (n) -> { this.setVerificacoes(n.getCollectionOfObjectValues(CasoVerificacaoDto::createFromDiscriminatorValue)); });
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
     * Gets the leituraDocumento property value. S com `?evidencias=documento`: tudo o que o OCR extraiu do ltimo envio, com qualquer desfecho; `null` sem envio.
     * @return a {@link CasoDetalheDtoLeituraDocumento}
     */
    @jakarta.annotation.Nullable
    public CasoDetalheDtoLeituraDocumento getLeituraDocumento() {
        return this.leituraDocumento;
    }
    /**
     * Gets the linhaDoTempo property value. Em ordem crescente; sem texto do analista.
     * @return a {@link java.util.List<CasoLinhaDoTempoDto>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CasoLinhaDoTempoDto> getLinhaDoTempo() {
        return this.linhaDoTempo;
    }
    /**
     * Gets the liveness property value. The liveness property
     * @return a {@link CasoDetalheDtoLiveness}
     */
    @jakarta.annotation.Nullable
    public CasoDetalheDtoLiveness getLiveness() {
        return this.liveness;
    }
    /**
     * Gets the mesa property value. The mesa property
     * @return a {@link CasoDetalheDtoMesa}
     */
    @jakarta.annotation.Nullable
    public CasoDetalheDtoMesa getMesa() {
        return this.mesa;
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
     * Gets the reabertoDe property value. Caso de que este  a reabertura.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReabertoDe() {
        return this.reabertoDe;
    }
    /**
     * Gets the reabertoPor property value. Caso criado pela reabertura deste.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReabertoPor() {
        return this.reabertoPor;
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
     * Gets the verificacoes property value. Tipo, estado e o resumo do resultado; nunca o bruto.
     * @return a {@link java.util.List<CasoVerificacaoDto>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CasoVerificacaoDto> getVerificacoes() {
        return this.verificacoes;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("aceite", this.getAceite());
        writer.writeEnumValue("ambiente", this.getAmbiente());
        writer.writeObjectValue("auditoriaLiveness", this.getAuditoriaLiveness());
        writer.writeObjectValue("coleta", this.getColeta());
        writer.writeStringValue("concluidoEm", this.getConcluidoEm());
        writer.writeObjectValue("conferenciaDados", this.getConferenciaDados());
        writer.writeStringValue("criadoEm", this.getCriadoEm());
        writer.writeObjectValue("dadosDocumento", this.getDadosDocumento());
        writer.writeObjectValue("decisao", this.getDecisao());
        writer.writeStringValue("descartadoEm", this.getDescartadoEm());
        writer.writeEnumValue("desfecho", this.getDesfecho());
        writer.writeCollectionOfObjectValues("evidencias", this.getEvidencias());
        writer.writeStringValue("expiraEm", this.getExpiraEm());
        writer.writeObjectValue("financeiro", this.getFinanceiro());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("leituraDocumento", this.getLeituraDocumento());
        writer.writeCollectionOfObjectValues("linhaDoTempo", this.getLinhaDoTempo());
        writer.writeObjectValue("liveness", this.getLiveness());
        writer.writeObjectValue("mesa", this.getMesa());
        writer.writeBooleanValue("pessoaInformada", this.getPessoaInformada());
        writer.writeStringValue("reabertoDe", this.getReabertoDe());
        writer.writeStringValue("reabertoPor", this.getReabertoPor());
        writer.writeStringValue("referenciaExterna", this.getReferenciaExterna());
        writer.writeStringValue("templateId", this.getTemplateId());
        writer.writeDoubleValue("templateVersao", this.getTemplateVersao());
        writer.writeCollectionOfObjectValues("verificacoes", this.getVerificacoes());
        writer.writeAdditionalData(this.getAdditionalData());
    }
    /**
     * Sets the aceite property value. Aceite do termo da coleta, com a posio quando houve; `null` enquanto a pessoa no aceitou.
     * @param value Value to set for the aceite property.
     */
    public void setAceite(@jakarta.annotation.Nullable final CasoDetalheDtoAceite value) {
        this.aceite = value;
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
    public void setAmbiente(@jakarta.annotation.Nullable final CasoDetalheDtoAmbiente value) {
        this.ambiente = value;
    }
    /**
     * Sets the auditoriaLiveness property value. S com `?evidencias=biometria`: auditoria da Liveness; `null` sem tentativa com resultado.
     * @param value Value to set for the auditoriaLiveness property.
     */
    public void setAuditoriaLiveness(@jakarta.annotation.Nullable final CasoDetalheDtoAuditoriaLiveness value) {
        this.auditoriaLiveness = value;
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
     * Sets the conferenciaDados property value. S com `?evidencias=documento`: cada dado informado na abertura contra o lido; `null` sem dados informados.
     * @param value Value to set for the conferenciaDados property.
     */
    public void setConferenciaDados(@jakarta.annotation.Nullable final CasoDetalheDtoConferenciaDados value) {
        this.conferenciaDados = value;
    }
    /**
     * Sets the criadoEm property value. The criadoEm property
     * @param value Value to set for the criadoEm property.
     */
    public void setCriadoEm(@jakarta.annotation.Nullable final String value) {
        this.criadoEm = value;
    }
    /**
     * Sets the dadosDocumento property value. S com `?evidencias=documento`: dados extrados do documento; `null` sem documento lido ou com o contedo do caso vencido.
     * @param value Value to set for the dadosDocumento property.
     */
    public void setDadosDocumento(@jakarta.annotation.Nullable final CasoDetalheDtoDadosDocumento value) {
        this.dadosDocumento = value;
    }
    /**
     * Sets the decisao property value. The decisao property
     * @param value Value to set for the decisao property.
     */
    public void setDecisao(@jakarta.annotation.Nullable final CasoDecisaoDetalheDto value) {
        this.decisao = value;
    }
    /**
     * Sets the descartadoEm property value. Fim da reteno do contedo do caso decidido (prazo vencido): a pessoa, o texto do analista e os resultados brutos saram ou esto saindo; a deciso, os estados e o resumo das verificaes ficam. `null` enquanto o contedo vale, inclusive na mesa.
     * @param value Value to set for the descartadoEm property.
     */
    public void setDescartadoEm(@jakarta.annotation.Nullable final String value) {
        this.descartadoEm = value;
    }
    /**
     * Sets the desfecho property value. The desfecho property
     * @param value Value to set for the desfecho property.
     */
    public void setDesfecho(@jakarta.annotation.Nullable final CasoDetalheDtoDesfecho value) {
        this.desfecho = value;
    }
    /**
     * Sets the evidencias property value. S com `?evidencias=`: documento e recorte, ou selfie (os quadros da Liveness vo em `auditoriaLiveness`).
     * @param value Value to set for the evidencias property.
     */
    public void setEvidencias(@jakarta.annotation.Nullable final java.util.List<CasoEvidenciaDto> value) {
        this.evidencias = value;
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
     * Sets the leituraDocumento property value. S com `?evidencias=documento`: tudo o que o OCR extraiu do ltimo envio, com qualquer desfecho; `null` sem envio.
     * @param value Value to set for the leituraDocumento property.
     */
    public void setLeituraDocumento(@jakarta.annotation.Nullable final CasoDetalheDtoLeituraDocumento value) {
        this.leituraDocumento = value;
    }
    /**
     * Sets the linhaDoTempo property value. Em ordem crescente; sem texto do analista.
     * @param value Value to set for the linhaDoTempo property.
     */
    public void setLinhaDoTempo(@jakarta.annotation.Nullable final java.util.List<CasoLinhaDoTempoDto> value) {
        this.linhaDoTempo = value;
    }
    /**
     * Sets the liveness property value. The liveness property
     * @param value Value to set for the liveness property.
     */
    public void setLiveness(@jakarta.annotation.Nullable final CasoDetalheDtoLiveness value) {
        this.liveness = value;
    }
    /**
     * Sets the mesa property value. The mesa property
     * @param value Value to set for the mesa property.
     */
    public void setMesa(@jakarta.annotation.Nullable final CasoDetalheDtoMesa value) {
        this.mesa = value;
    }
    /**
     * Sets the pessoaInformada property value. A admisso trouxe a pessoa (CPF, nome, nascimento); os dados nunca saem aqui.
     * @param value Value to set for the pessoaInformada property.
     */
    public void setPessoaInformada(@jakarta.annotation.Nullable final Boolean value) {
        this.pessoaInformada = value;
    }
    /**
     * Sets the reabertoDe property value. Caso de que este  a reabertura.
     * @param value Value to set for the reabertoDe property.
     */
    public void setReabertoDe(@jakarta.annotation.Nullable final String value) {
        this.reabertoDe = value;
    }
    /**
     * Sets the reabertoPor property value. Caso criado pela reabertura deste.
     * @param value Value to set for the reabertoPor property.
     */
    public void setReabertoPor(@jakarta.annotation.Nullable final String value) {
        this.reabertoPor = value;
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
    /**
     * Sets the verificacoes property value. Tipo, estado e o resumo do resultado; nunca o bruto.
     * @param value Value to set for the verificacoes property.
     */
    public void setVerificacoes(@jakarta.annotation.Nullable final java.util.List<CasoVerificacaoDto> value) {
        this.verificacoes = value;
    }
}
