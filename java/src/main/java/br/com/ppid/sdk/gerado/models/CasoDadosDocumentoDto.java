package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoDadosDocumentoDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Categoria da CNH.
     */
    private String categoria;
    /**
     * Confiana do tipo do documento (0 a 1).
     */
    private Double confianca;
    /**
     * Como a produo do documento o normalizou (s dgitos).
     */
    private String cpf;
    /**
     * Data civil `AAAA-MM-DD`, sem zona.
     */
    private String dataNascimento;
    /**
     * The emissao property
     */
    private CasoEmissaoExtraidaDto emissao;
    /**
     * Filiao lida no documento.
     */
    private CasoFiliacaoExtraidaDto filiacao;
    /**
     * The modelo property
     */
    private String modelo;
    /**
     * The nome property
     */
    private String nome;
    /**
     * Nmero ou registro pelo tipo: registro da CNH, nmero do RG, CIN, RNM ou matrcula da certido.
     */
    private String numero;
    /**
     * Campos obrigatrios do tipo que o documento no trouxe (caminhos do catlogo).
     */
    private java.util.List<String> obrigatoriosAusentes;
    /**
     * Primeira habilitao (CNH), data civil.
     */
    private String primeiraHabilitacao;
    /**
     * RG citado em outro documento (ex.: na CNH).
     */
    private CasoRgExtraidoDto rg;
    /**
     * The tipo property
     */
    private CasoDadosDocumentoDtoTipo tipo;
    /**
     * Validade, data civil `AAAA-MM-DD`, sem zona.
     */
    private String validade;
    /**
     * S com `validade`: a data civil j passou em America/Sao_Paulo (a regra `documento_vencido`).
     */
    private Boolean vencido;
    /**
     * Instantiates a new {@link CasoDadosDocumentoDto} and sets the default values.
     */
    public CasoDadosDocumentoDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoDadosDocumentoDto}
     */
    @jakarta.annotation.Nonnull
    public static CasoDadosDocumentoDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoDadosDocumentoDto();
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
     * Gets the categoria property value. Categoria da CNH.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCategoria() {
        return this.categoria;
    }
    /**
     * Gets the confianca property value. Confiana do tipo do documento (0 a 1).
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getConfianca() {
        return this.confianca;
    }
    /**
     * Gets the cpf property value. Como a produo do documento o normalizou (s dgitos).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCpf() {
        return this.cpf;
    }
    /**
     * Gets the dataNascimento property value. Data civil `AAAA-MM-DD`, sem zona.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDataNascimento() {
        return this.dataNascimento;
    }
    /**
     * Gets the emissao property value. The emissao property
     * @return a {@link CasoEmissaoExtraidaDto}
     */
    @jakarta.annotation.Nullable
    public CasoEmissaoExtraidaDto getEmissao() {
        return this.emissao;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(15);
        deserializerMap.put("categoria", (n) -> { this.setCategoria(n.getStringValue()); });
        deserializerMap.put("confianca", (n) -> { this.setConfianca(n.getDoubleValue()); });
        deserializerMap.put("cpf", (n) -> { this.setCpf(n.getStringValue()); });
        deserializerMap.put("dataNascimento", (n) -> { this.setDataNascimento(n.getStringValue()); });
        deserializerMap.put("emissao", (n) -> { this.setEmissao(n.getObjectValue(CasoEmissaoExtraidaDto::createFromDiscriminatorValue)); });
        deserializerMap.put("filiacao", (n) -> { this.setFiliacao(n.getObjectValue(CasoFiliacaoExtraidaDto::createFromDiscriminatorValue)); });
        deserializerMap.put("modelo", (n) -> { this.setModelo(n.getStringValue()); });
        deserializerMap.put("nome", (n) -> { this.setNome(n.getStringValue()); });
        deserializerMap.put("numero", (n) -> { this.setNumero(n.getStringValue()); });
        deserializerMap.put("obrigatoriosAusentes", (n) -> { this.setObrigatoriosAusentes(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("primeiraHabilitacao", (n) -> { this.setPrimeiraHabilitacao(n.getStringValue()); });
        deserializerMap.put("rg", (n) -> { this.setRg(n.getObjectValue(CasoRgExtraidoDto::createFromDiscriminatorValue)); });
        deserializerMap.put("tipo", (n) -> { this.setTipo(n.getEnumValue(CasoDadosDocumentoDtoTipo::forValue)); });
        deserializerMap.put("validade", (n) -> { this.setValidade(n.getStringValue()); });
        deserializerMap.put("vencido", (n) -> { this.setVencido(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the filiacao property value. Filiao lida no documento.
     * @return a {@link CasoFiliacaoExtraidaDto}
     */
    @jakarta.annotation.Nullable
    public CasoFiliacaoExtraidaDto getFiliacao() {
        return this.filiacao;
    }
    /**
     * Gets the modelo property value. The modelo property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getModelo() {
        return this.modelo;
    }
    /**
     * Gets the nome property value. The nome property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNome() {
        return this.nome;
    }
    /**
     * Gets the numero property value. Nmero ou registro pelo tipo: registro da CNH, nmero do RG, CIN, RNM ou matrcula da certido.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNumero() {
        return this.numero;
    }
    /**
     * Gets the obrigatoriosAusentes property value. Campos obrigatrios do tipo que o documento no trouxe (caminhos do catlogo).
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getObrigatoriosAusentes() {
        return this.obrigatoriosAusentes;
    }
    /**
     * Gets the primeiraHabilitacao property value. Primeira habilitao (CNH), data civil.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPrimeiraHabilitacao() {
        return this.primeiraHabilitacao;
    }
    /**
     * Gets the rg property value. RG citado em outro documento (ex.: na CNH).
     * @return a {@link CasoRgExtraidoDto}
     */
    @jakarta.annotation.Nullable
    public CasoRgExtraidoDto getRg() {
        return this.rg;
    }
    /**
     * Gets the tipo property value. The tipo property
     * @return a {@link CasoDadosDocumentoDtoTipo}
     */
    @jakarta.annotation.Nullable
    public CasoDadosDocumentoDtoTipo getTipo() {
        return this.tipo;
    }
    /**
     * Gets the validade property value. Validade, data civil `AAAA-MM-DD`, sem zona.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getValidade() {
        return this.validade;
    }
    /**
     * Gets the vencido property value. S com `validade`: a data civil j passou em America/Sao_Paulo (a regra `documento_vencido`).
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getVencido() {
        return this.vencido;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("categoria", this.getCategoria());
        writer.writeDoubleValue("confianca", this.getConfianca());
        writer.writeStringValue("cpf", this.getCpf());
        writer.writeStringValue("dataNascimento", this.getDataNascimento());
        writer.writeObjectValue("emissao", this.getEmissao());
        writer.writeObjectValue("filiacao", this.getFiliacao());
        writer.writeStringValue("modelo", this.getModelo());
        writer.writeStringValue("nome", this.getNome());
        writer.writeStringValue("numero", this.getNumero());
        writer.writeCollectionOfPrimitiveValues("obrigatoriosAusentes", this.getObrigatoriosAusentes());
        writer.writeStringValue("primeiraHabilitacao", this.getPrimeiraHabilitacao());
        writer.writeObjectValue("rg", this.getRg());
        writer.writeEnumValue("tipo", this.getTipo());
        writer.writeStringValue("validade", this.getValidade());
        writer.writeBooleanValue("vencido", this.getVencido());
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
     * Sets the categoria property value. Categoria da CNH.
     * @param value Value to set for the categoria property.
     */
    public void setCategoria(@jakarta.annotation.Nullable final String value) {
        this.categoria = value;
    }
    /**
     * Sets the confianca property value. Confiana do tipo do documento (0 a 1).
     * @param value Value to set for the confianca property.
     */
    public void setConfianca(@jakarta.annotation.Nullable final Double value) {
        this.confianca = value;
    }
    /**
     * Sets the cpf property value. Como a produo do documento o normalizou (s dgitos).
     * @param value Value to set for the cpf property.
     */
    public void setCpf(@jakarta.annotation.Nullable final String value) {
        this.cpf = value;
    }
    /**
     * Sets the dataNascimento property value. Data civil `AAAA-MM-DD`, sem zona.
     * @param value Value to set for the dataNascimento property.
     */
    public void setDataNascimento(@jakarta.annotation.Nullable final String value) {
        this.dataNascimento = value;
    }
    /**
     * Sets the emissao property value. The emissao property
     * @param value Value to set for the emissao property.
     */
    public void setEmissao(@jakarta.annotation.Nullable final CasoEmissaoExtraidaDto value) {
        this.emissao = value;
    }
    /**
     * Sets the filiacao property value. Filiao lida no documento.
     * @param value Value to set for the filiacao property.
     */
    public void setFiliacao(@jakarta.annotation.Nullable final CasoFiliacaoExtraidaDto value) {
        this.filiacao = value;
    }
    /**
     * Sets the modelo property value. The modelo property
     * @param value Value to set for the modelo property.
     */
    public void setModelo(@jakarta.annotation.Nullable final String value) {
        this.modelo = value;
    }
    /**
     * Sets the nome property value. The nome property
     * @param value Value to set for the nome property.
     */
    public void setNome(@jakarta.annotation.Nullable final String value) {
        this.nome = value;
    }
    /**
     * Sets the numero property value. Nmero ou registro pelo tipo: registro da CNH, nmero do RG, CIN, RNM ou matrcula da certido.
     * @param value Value to set for the numero property.
     */
    public void setNumero(@jakarta.annotation.Nullable final String value) {
        this.numero = value;
    }
    /**
     * Sets the obrigatoriosAusentes property value. Campos obrigatrios do tipo que o documento no trouxe (caminhos do catlogo).
     * @param value Value to set for the obrigatoriosAusentes property.
     */
    public void setObrigatoriosAusentes(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.obrigatoriosAusentes = value;
    }
    /**
     * Sets the primeiraHabilitacao property value. Primeira habilitao (CNH), data civil.
     * @param value Value to set for the primeiraHabilitacao property.
     */
    public void setPrimeiraHabilitacao(@jakarta.annotation.Nullable final String value) {
        this.primeiraHabilitacao = value;
    }
    /**
     * Sets the rg property value. RG citado em outro documento (ex.: na CNH).
     * @param value Value to set for the rg property.
     */
    public void setRg(@jakarta.annotation.Nullable final CasoRgExtraidoDto value) {
        this.rg = value;
    }
    /**
     * Sets the tipo property value. The tipo property
     * @param value Value to set for the tipo property.
     */
    public void setTipo(@jakarta.annotation.Nullable final CasoDadosDocumentoDtoTipo value) {
        this.tipo = value;
    }
    /**
     * Sets the validade property value. Validade, data civil `AAAA-MM-DD`, sem zona.
     * @param value Value to set for the validade property.
     */
    public void setValidade(@jakarta.annotation.Nullable final String value) {
        this.validade = value;
    }
    /**
     * Sets the vencido property value. S com `validade`: a data civil j passou em America/Sao_Paulo (a regra `documento_vencido`).
     * @param value Value to set for the vencido property.
     */
    public void setVencido(@jakarta.annotation.Nullable final Boolean value) {
        this.vencido = value;
    }
}
