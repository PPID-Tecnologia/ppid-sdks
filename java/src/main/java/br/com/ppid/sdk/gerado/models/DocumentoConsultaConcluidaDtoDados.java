package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DocumentoConsultaConcluidaDtoDados implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The certidao property
     */
    private DocumentoConsultaConcluidaDtoDadosCertidao certidao;
    /**
     * The cin property
     */
    private DocumentoConsultaConcluidaDtoDadosCin cin;
    /**
     * The cnh property
     */
    private DocumentoConsultaConcluidaDtoDadosCnh cnh;
    /**
     * The cns property
     */
    private DocumentoConsultaConcluidaDtoDadosCns cns;
    /**
     * The cpf property
     */
    private DocumentoConsultaConcluidaDtoDadosCpf cpf;
    /**
     * The ctps property
     */
    private DocumentoConsultaConcluidaDtoDadosCtps ctps;
    /**
     * The dataNascimento property
     */
    private DocumentoConsultaConcluidaDtoDadosDataNascimento dataNascimento;
    /**
     * The emissao property
     */
    private DocumentoConsultaConcluidaDtoDadosEmissao emissao;
    /**
     * The estrangeiro property
     */
    private DocumentoConsultaConcluidaDtoDadosEstrangeiro estrangeiro;
    /**
     * The filiacao property
     */
    private DocumentoConsultaConcluidaDtoDadosFiliacao filiacao;
    /**
     * The nacionalidade property
     */
    private DocumentoConsultaConcluidaDtoDadosNacionalidade nacionalidade;
    /**
     * The naturalidade property
     */
    private DocumentoConsultaConcluidaDtoDadosNaturalidade naturalidade;
    /**
     * The nome property
     */
    private DocumentoConsultaConcluidaDtoDadosNome nome;
    /**
     * The nomeSocial property
     */
    private DocumentoConsultaConcluidaDtoDadosNomeSocial nomeSocial;
    /**
     * The pisPasepNit property
     */
    private DocumentoConsultaConcluidaDtoDadosPisPasepNit pisPasepNit;
    /**
     * The rg property
     */
    private DocumentoConsultaConcluidaDtoDadosRg rg;
    /**
     * The sexo property
     */
    private DocumentoConsultaConcluidaDtoDadosSexo sexo;
    /**
     * The tituloEleitor property
     */
    private DocumentoConsultaConcluidaDtoDadosTituloEleitor tituloEleitor;
    /**
     * Instantiates a new {@link DocumentoConsultaConcluidaDtoDados} and sets the default values.
     */
    public DocumentoConsultaConcluidaDtoDados() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DocumentoConsultaConcluidaDtoDados}
     */
    @jakarta.annotation.Nonnull
    public static DocumentoConsultaConcluidaDtoDados createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DocumentoConsultaConcluidaDtoDados();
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
     * Gets the certidao property value. The certidao property
     * @return a {@link DocumentoConsultaConcluidaDtoDadosCertidao}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaConcluidaDtoDadosCertidao getCertidao() {
        return this.certidao;
    }
    /**
     * Gets the cin property value. The cin property
     * @return a {@link DocumentoConsultaConcluidaDtoDadosCin}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaConcluidaDtoDadosCin getCin() {
        return this.cin;
    }
    /**
     * Gets the cnh property value. The cnh property
     * @return a {@link DocumentoConsultaConcluidaDtoDadosCnh}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaConcluidaDtoDadosCnh getCnh() {
        return this.cnh;
    }
    /**
     * Gets the cns property value. The cns property
     * @return a {@link DocumentoConsultaConcluidaDtoDadosCns}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaConcluidaDtoDadosCns getCns() {
        return this.cns;
    }
    /**
     * Gets the cpf property value. The cpf property
     * @return a {@link DocumentoConsultaConcluidaDtoDadosCpf}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaConcluidaDtoDadosCpf getCpf() {
        return this.cpf;
    }
    /**
     * Gets the ctps property value. The ctps property
     * @return a {@link DocumentoConsultaConcluidaDtoDadosCtps}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaConcluidaDtoDadosCtps getCtps() {
        return this.ctps;
    }
    /**
     * Gets the dataNascimento property value. The dataNascimento property
     * @return a {@link DocumentoConsultaConcluidaDtoDadosDataNascimento}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaConcluidaDtoDadosDataNascimento getDataNascimento() {
        return this.dataNascimento;
    }
    /**
     * Gets the emissao property value. The emissao property
     * @return a {@link DocumentoConsultaConcluidaDtoDadosEmissao}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaConcluidaDtoDadosEmissao getEmissao() {
        return this.emissao;
    }
    /**
     * Gets the estrangeiro property value. The estrangeiro property
     * @return a {@link DocumentoConsultaConcluidaDtoDadosEstrangeiro}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaConcluidaDtoDadosEstrangeiro getEstrangeiro() {
        return this.estrangeiro;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(18);
        deserializerMap.put("certidao", (n) -> { this.setCertidao(n.getObjectValue(DocumentoConsultaConcluidaDtoDadosCertidao::createFromDiscriminatorValue)); });
        deserializerMap.put("cin", (n) -> { this.setCin(n.getObjectValue(DocumentoConsultaConcluidaDtoDadosCin::createFromDiscriminatorValue)); });
        deserializerMap.put("cnh", (n) -> { this.setCnh(n.getObjectValue(DocumentoConsultaConcluidaDtoDadosCnh::createFromDiscriminatorValue)); });
        deserializerMap.put("cns", (n) -> { this.setCns(n.getObjectValue(DocumentoConsultaConcluidaDtoDadosCns::createFromDiscriminatorValue)); });
        deserializerMap.put("cpf", (n) -> { this.setCpf(n.getObjectValue(DocumentoConsultaConcluidaDtoDadosCpf::createFromDiscriminatorValue)); });
        deserializerMap.put("ctps", (n) -> { this.setCtps(n.getObjectValue(DocumentoConsultaConcluidaDtoDadosCtps::createFromDiscriminatorValue)); });
        deserializerMap.put("dataNascimento", (n) -> { this.setDataNascimento(n.getObjectValue(DocumentoConsultaConcluidaDtoDadosDataNascimento::createFromDiscriminatorValue)); });
        deserializerMap.put("emissao", (n) -> { this.setEmissao(n.getObjectValue(DocumentoConsultaConcluidaDtoDadosEmissao::createFromDiscriminatorValue)); });
        deserializerMap.put("estrangeiro", (n) -> { this.setEstrangeiro(n.getObjectValue(DocumentoConsultaConcluidaDtoDadosEstrangeiro::createFromDiscriminatorValue)); });
        deserializerMap.put("filiacao", (n) -> { this.setFiliacao(n.getObjectValue(DocumentoConsultaConcluidaDtoDadosFiliacao::createFromDiscriminatorValue)); });
        deserializerMap.put("nacionalidade", (n) -> { this.setNacionalidade(n.getObjectValue(DocumentoConsultaConcluidaDtoDadosNacionalidade::createFromDiscriminatorValue)); });
        deserializerMap.put("naturalidade", (n) -> { this.setNaturalidade(n.getObjectValue(DocumentoConsultaConcluidaDtoDadosNaturalidade::createFromDiscriminatorValue)); });
        deserializerMap.put("nome", (n) -> { this.setNome(n.getObjectValue(DocumentoConsultaConcluidaDtoDadosNome::createFromDiscriminatorValue)); });
        deserializerMap.put("nomeSocial", (n) -> { this.setNomeSocial(n.getObjectValue(DocumentoConsultaConcluidaDtoDadosNomeSocial::createFromDiscriminatorValue)); });
        deserializerMap.put("pisPasepNit", (n) -> { this.setPisPasepNit(n.getObjectValue(DocumentoConsultaConcluidaDtoDadosPisPasepNit::createFromDiscriminatorValue)); });
        deserializerMap.put("rg", (n) -> { this.setRg(n.getObjectValue(DocumentoConsultaConcluidaDtoDadosRg::createFromDiscriminatorValue)); });
        deserializerMap.put("sexo", (n) -> { this.setSexo(n.getObjectValue(DocumentoConsultaConcluidaDtoDadosSexo::createFromDiscriminatorValue)); });
        deserializerMap.put("tituloEleitor", (n) -> { this.setTituloEleitor(n.getObjectValue(DocumentoConsultaConcluidaDtoDadosTituloEleitor::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the filiacao property value. The filiacao property
     * @return a {@link DocumentoConsultaConcluidaDtoDadosFiliacao}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaConcluidaDtoDadosFiliacao getFiliacao() {
        return this.filiacao;
    }
    /**
     * Gets the nacionalidade property value. The nacionalidade property
     * @return a {@link DocumentoConsultaConcluidaDtoDadosNacionalidade}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaConcluidaDtoDadosNacionalidade getNacionalidade() {
        return this.nacionalidade;
    }
    /**
     * Gets the naturalidade property value. The naturalidade property
     * @return a {@link DocumentoConsultaConcluidaDtoDadosNaturalidade}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaConcluidaDtoDadosNaturalidade getNaturalidade() {
        return this.naturalidade;
    }
    /**
     * Gets the nome property value. The nome property
     * @return a {@link DocumentoConsultaConcluidaDtoDadosNome}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaConcluidaDtoDadosNome getNome() {
        return this.nome;
    }
    /**
     * Gets the nomeSocial property value. The nomeSocial property
     * @return a {@link DocumentoConsultaConcluidaDtoDadosNomeSocial}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaConcluidaDtoDadosNomeSocial getNomeSocial() {
        return this.nomeSocial;
    }
    /**
     * Gets the pisPasepNit property value. The pisPasepNit property
     * @return a {@link DocumentoConsultaConcluidaDtoDadosPisPasepNit}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaConcluidaDtoDadosPisPasepNit getPisPasepNit() {
        return this.pisPasepNit;
    }
    /**
     * Gets the rg property value. The rg property
     * @return a {@link DocumentoConsultaConcluidaDtoDadosRg}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaConcluidaDtoDadosRg getRg() {
        return this.rg;
    }
    /**
     * Gets the sexo property value. The sexo property
     * @return a {@link DocumentoConsultaConcluidaDtoDadosSexo}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaConcluidaDtoDadosSexo getSexo() {
        return this.sexo;
    }
    /**
     * Gets the tituloEleitor property value. The tituloEleitor property
     * @return a {@link DocumentoConsultaConcluidaDtoDadosTituloEleitor}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaConcluidaDtoDadosTituloEleitor getTituloEleitor() {
        return this.tituloEleitor;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("certidao", this.getCertidao());
        writer.writeObjectValue("cin", this.getCin());
        writer.writeObjectValue("cnh", this.getCnh());
        writer.writeObjectValue("cns", this.getCns());
        writer.writeObjectValue("cpf", this.getCpf());
        writer.writeObjectValue("ctps", this.getCtps());
        writer.writeObjectValue("dataNascimento", this.getDataNascimento());
        writer.writeObjectValue("emissao", this.getEmissao());
        writer.writeObjectValue("estrangeiro", this.getEstrangeiro());
        writer.writeObjectValue("filiacao", this.getFiliacao());
        writer.writeObjectValue("nacionalidade", this.getNacionalidade());
        writer.writeObjectValue("naturalidade", this.getNaturalidade());
        writer.writeObjectValue("nome", this.getNome());
        writer.writeObjectValue("nomeSocial", this.getNomeSocial());
        writer.writeObjectValue("pisPasepNit", this.getPisPasepNit());
        writer.writeObjectValue("rg", this.getRg());
        writer.writeObjectValue("sexo", this.getSexo());
        writer.writeObjectValue("tituloEleitor", this.getTituloEleitor());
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
     * Sets the certidao property value. The certidao property
     * @param value Value to set for the certidao property.
     */
    public void setCertidao(@jakarta.annotation.Nullable final DocumentoConsultaConcluidaDtoDadosCertidao value) {
        this.certidao = value;
    }
    /**
     * Sets the cin property value. The cin property
     * @param value Value to set for the cin property.
     */
    public void setCin(@jakarta.annotation.Nullable final DocumentoConsultaConcluidaDtoDadosCin value) {
        this.cin = value;
    }
    /**
     * Sets the cnh property value. The cnh property
     * @param value Value to set for the cnh property.
     */
    public void setCnh(@jakarta.annotation.Nullable final DocumentoConsultaConcluidaDtoDadosCnh value) {
        this.cnh = value;
    }
    /**
     * Sets the cns property value. The cns property
     * @param value Value to set for the cns property.
     */
    public void setCns(@jakarta.annotation.Nullable final DocumentoConsultaConcluidaDtoDadosCns value) {
        this.cns = value;
    }
    /**
     * Sets the cpf property value. The cpf property
     * @param value Value to set for the cpf property.
     */
    public void setCpf(@jakarta.annotation.Nullable final DocumentoConsultaConcluidaDtoDadosCpf value) {
        this.cpf = value;
    }
    /**
     * Sets the ctps property value. The ctps property
     * @param value Value to set for the ctps property.
     */
    public void setCtps(@jakarta.annotation.Nullable final DocumentoConsultaConcluidaDtoDadosCtps value) {
        this.ctps = value;
    }
    /**
     * Sets the dataNascimento property value. The dataNascimento property
     * @param value Value to set for the dataNascimento property.
     */
    public void setDataNascimento(@jakarta.annotation.Nullable final DocumentoConsultaConcluidaDtoDadosDataNascimento value) {
        this.dataNascimento = value;
    }
    /**
     * Sets the emissao property value. The emissao property
     * @param value Value to set for the emissao property.
     */
    public void setEmissao(@jakarta.annotation.Nullable final DocumentoConsultaConcluidaDtoDadosEmissao value) {
        this.emissao = value;
    }
    /**
     * Sets the estrangeiro property value. The estrangeiro property
     * @param value Value to set for the estrangeiro property.
     */
    public void setEstrangeiro(@jakarta.annotation.Nullable final DocumentoConsultaConcluidaDtoDadosEstrangeiro value) {
        this.estrangeiro = value;
    }
    /**
     * Sets the filiacao property value. The filiacao property
     * @param value Value to set for the filiacao property.
     */
    public void setFiliacao(@jakarta.annotation.Nullable final DocumentoConsultaConcluidaDtoDadosFiliacao value) {
        this.filiacao = value;
    }
    /**
     * Sets the nacionalidade property value. The nacionalidade property
     * @param value Value to set for the nacionalidade property.
     */
    public void setNacionalidade(@jakarta.annotation.Nullable final DocumentoConsultaConcluidaDtoDadosNacionalidade value) {
        this.nacionalidade = value;
    }
    /**
     * Sets the naturalidade property value. The naturalidade property
     * @param value Value to set for the naturalidade property.
     */
    public void setNaturalidade(@jakarta.annotation.Nullable final DocumentoConsultaConcluidaDtoDadosNaturalidade value) {
        this.naturalidade = value;
    }
    /**
     * Sets the nome property value. The nome property
     * @param value Value to set for the nome property.
     */
    public void setNome(@jakarta.annotation.Nullable final DocumentoConsultaConcluidaDtoDadosNome value) {
        this.nome = value;
    }
    /**
     * Sets the nomeSocial property value. The nomeSocial property
     * @param value Value to set for the nomeSocial property.
     */
    public void setNomeSocial(@jakarta.annotation.Nullable final DocumentoConsultaConcluidaDtoDadosNomeSocial value) {
        this.nomeSocial = value;
    }
    /**
     * Sets the pisPasepNit property value. The pisPasepNit property
     * @param value Value to set for the pisPasepNit property.
     */
    public void setPisPasepNit(@jakarta.annotation.Nullable final DocumentoConsultaConcluidaDtoDadosPisPasepNit value) {
        this.pisPasepNit = value;
    }
    /**
     * Sets the rg property value. The rg property
     * @param value Value to set for the rg property.
     */
    public void setRg(@jakarta.annotation.Nullable final DocumentoConsultaConcluidaDtoDadosRg value) {
        this.rg = value;
    }
    /**
     * Sets the sexo property value. The sexo property
     * @param value Value to set for the sexo property.
     */
    public void setSexo(@jakarta.annotation.Nullable final DocumentoConsultaConcluidaDtoDadosSexo value) {
        this.sexo = value;
    }
    /**
     * Sets the tituloEleitor property value. The tituloEleitor property
     * @param value Value to set for the tituloEleitor property.
     */
    public void setTituloEleitor(@jakarta.annotation.Nullable final DocumentoConsultaConcluidaDtoDadosTituloEleitor value) {
        this.tituloEleitor = value;
    }
}
