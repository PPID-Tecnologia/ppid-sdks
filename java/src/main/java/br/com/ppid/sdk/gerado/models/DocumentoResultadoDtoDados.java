package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DocumentoResultadoDtoDados implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The certidao property
     */
    private DocumentoResultadoDtoDadosCertidao certidao;
    /**
     * The cin property
     */
    private DocumentoResultadoDtoDadosCin cin;
    /**
     * The cnh property
     */
    private DocumentoResultadoDtoDadosCnh cnh;
    /**
     * The cns property
     */
    private DocumentoResultadoDtoDadosCns cns;
    /**
     * The cpf property
     */
    private DocumentoResultadoDtoDadosCpf cpf;
    /**
     * The ctps property
     */
    private DocumentoResultadoDtoDadosCtps ctps;
    /**
     * The dataNascimento property
     */
    private DocumentoResultadoDtoDadosDataNascimento dataNascimento;
    /**
     * The emissao property
     */
    private DocumentoResultadoDtoDadosEmissao emissao;
    /**
     * The estrangeiro property
     */
    private DocumentoResultadoDtoDadosEstrangeiro estrangeiro;
    /**
     * The filiacao property
     */
    private DocumentoResultadoDtoDadosFiliacao filiacao;
    /**
     * The nacionalidade property
     */
    private DocumentoResultadoDtoDadosNacionalidade nacionalidade;
    /**
     * The naturalidade property
     */
    private DocumentoResultadoDtoDadosNaturalidade naturalidade;
    /**
     * The nome property
     */
    private DocumentoResultadoDtoDadosNome nome;
    /**
     * The nomeSocial property
     */
    private DocumentoResultadoDtoDadosNomeSocial nomeSocial;
    /**
     * The pisPasepNit property
     */
    private DocumentoResultadoDtoDadosPisPasepNit pisPasepNit;
    /**
     * The rg property
     */
    private DocumentoResultadoDtoDadosRg rg;
    /**
     * The sexo property
     */
    private DocumentoResultadoDtoDadosSexo sexo;
    /**
     * The tituloEleitor property
     */
    private DocumentoResultadoDtoDadosTituloEleitor tituloEleitor;
    /**
     * Instantiates a new {@link DocumentoResultadoDtoDados} and sets the default values.
     */
    public DocumentoResultadoDtoDados() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DocumentoResultadoDtoDados}
     */
    @jakarta.annotation.Nonnull
    public static DocumentoResultadoDtoDados createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DocumentoResultadoDtoDados();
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
     * @return a {@link DocumentoResultadoDtoDadosCertidao}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosCertidao getCertidao() {
        return this.certidao;
    }
    /**
     * Gets the cin property value. The cin property
     * @return a {@link DocumentoResultadoDtoDadosCin}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosCin getCin() {
        return this.cin;
    }
    /**
     * Gets the cnh property value. The cnh property
     * @return a {@link DocumentoResultadoDtoDadosCnh}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosCnh getCnh() {
        return this.cnh;
    }
    /**
     * Gets the cns property value. The cns property
     * @return a {@link DocumentoResultadoDtoDadosCns}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosCns getCns() {
        return this.cns;
    }
    /**
     * Gets the cpf property value. The cpf property
     * @return a {@link DocumentoResultadoDtoDadosCpf}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosCpf getCpf() {
        return this.cpf;
    }
    /**
     * Gets the ctps property value. The ctps property
     * @return a {@link DocumentoResultadoDtoDadosCtps}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosCtps getCtps() {
        return this.ctps;
    }
    /**
     * Gets the dataNascimento property value. The dataNascimento property
     * @return a {@link DocumentoResultadoDtoDadosDataNascimento}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosDataNascimento getDataNascimento() {
        return this.dataNascimento;
    }
    /**
     * Gets the emissao property value. The emissao property
     * @return a {@link DocumentoResultadoDtoDadosEmissao}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosEmissao getEmissao() {
        return this.emissao;
    }
    /**
     * Gets the estrangeiro property value. The estrangeiro property
     * @return a {@link DocumentoResultadoDtoDadosEstrangeiro}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosEstrangeiro getEstrangeiro() {
        return this.estrangeiro;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(18);
        deserializerMap.put("certidao", (n) -> { this.setCertidao(n.getObjectValue(DocumentoResultadoDtoDadosCertidao::createFromDiscriminatorValue)); });
        deserializerMap.put("cin", (n) -> { this.setCin(n.getObjectValue(DocumentoResultadoDtoDadosCin::createFromDiscriminatorValue)); });
        deserializerMap.put("cnh", (n) -> { this.setCnh(n.getObjectValue(DocumentoResultadoDtoDadosCnh::createFromDiscriminatorValue)); });
        deserializerMap.put("cns", (n) -> { this.setCns(n.getObjectValue(DocumentoResultadoDtoDadosCns::createFromDiscriminatorValue)); });
        deserializerMap.put("cpf", (n) -> { this.setCpf(n.getObjectValue(DocumentoResultadoDtoDadosCpf::createFromDiscriminatorValue)); });
        deserializerMap.put("ctps", (n) -> { this.setCtps(n.getObjectValue(DocumentoResultadoDtoDadosCtps::createFromDiscriminatorValue)); });
        deserializerMap.put("dataNascimento", (n) -> { this.setDataNascimento(n.getObjectValue(DocumentoResultadoDtoDadosDataNascimento::createFromDiscriminatorValue)); });
        deserializerMap.put("emissao", (n) -> { this.setEmissao(n.getObjectValue(DocumentoResultadoDtoDadosEmissao::createFromDiscriminatorValue)); });
        deserializerMap.put("estrangeiro", (n) -> { this.setEstrangeiro(n.getObjectValue(DocumentoResultadoDtoDadosEstrangeiro::createFromDiscriminatorValue)); });
        deserializerMap.put("filiacao", (n) -> { this.setFiliacao(n.getObjectValue(DocumentoResultadoDtoDadosFiliacao::createFromDiscriminatorValue)); });
        deserializerMap.put("nacionalidade", (n) -> { this.setNacionalidade(n.getObjectValue(DocumentoResultadoDtoDadosNacionalidade::createFromDiscriminatorValue)); });
        deserializerMap.put("naturalidade", (n) -> { this.setNaturalidade(n.getObjectValue(DocumentoResultadoDtoDadosNaturalidade::createFromDiscriminatorValue)); });
        deserializerMap.put("nome", (n) -> { this.setNome(n.getObjectValue(DocumentoResultadoDtoDadosNome::createFromDiscriminatorValue)); });
        deserializerMap.put("nomeSocial", (n) -> { this.setNomeSocial(n.getObjectValue(DocumentoResultadoDtoDadosNomeSocial::createFromDiscriminatorValue)); });
        deserializerMap.put("pisPasepNit", (n) -> { this.setPisPasepNit(n.getObjectValue(DocumentoResultadoDtoDadosPisPasepNit::createFromDiscriminatorValue)); });
        deserializerMap.put("rg", (n) -> { this.setRg(n.getObjectValue(DocumentoResultadoDtoDadosRg::createFromDiscriminatorValue)); });
        deserializerMap.put("sexo", (n) -> { this.setSexo(n.getObjectValue(DocumentoResultadoDtoDadosSexo::createFromDiscriminatorValue)); });
        deserializerMap.put("tituloEleitor", (n) -> { this.setTituloEleitor(n.getObjectValue(DocumentoResultadoDtoDadosTituloEleitor::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the filiacao property value. The filiacao property
     * @return a {@link DocumentoResultadoDtoDadosFiliacao}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosFiliacao getFiliacao() {
        return this.filiacao;
    }
    /**
     * Gets the nacionalidade property value. The nacionalidade property
     * @return a {@link DocumentoResultadoDtoDadosNacionalidade}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosNacionalidade getNacionalidade() {
        return this.nacionalidade;
    }
    /**
     * Gets the naturalidade property value. The naturalidade property
     * @return a {@link DocumentoResultadoDtoDadosNaturalidade}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosNaturalidade getNaturalidade() {
        return this.naturalidade;
    }
    /**
     * Gets the nome property value. The nome property
     * @return a {@link DocumentoResultadoDtoDadosNome}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosNome getNome() {
        return this.nome;
    }
    /**
     * Gets the nomeSocial property value. The nomeSocial property
     * @return a {@link DocumentoResultadoDtoDadosNomeSocial}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosNomeSocial getNomeSocial() {
        return this.nomeSocial;
    }
    /**
     * Gets the pisPasepNit property value. The pisPasepNit property
     * @return a {@link DocumentoResultadoDtoDadosPisPasepNit}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosPisPasepNit getPisPasepNit() {
        return this.pisPasepNit;
    }
    /**
     * Gets the rg property value. The rg property
     * @return a {@link DocumentoResultadoDtoDadosRg}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosRg getRg() {
        return this.rg;
    }
    /**
     * Gets the sexo property value. The sexo property
     * @return a {@link DocumentoResultadoDtoDadosSexo}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosSexo getSexo() {
        return this.sexo;
    }
    /**
     * Gets the tituloEleitor property value. The tituloEleitor property
     * @return a {@link DocumentoResultadoDtoDadosTituloEleitor}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosTituloEleitor getTituloEleitor() {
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
    public void setCertidao(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosCertidao value) {
        this.certidao = value;
    }
    /**
     * Sets the cin property value. The cin property
     * @param value Value to set for the cin property.
     */
    public void setCin(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosCin value) {
        this.cin = value;
    }
    /**
     * Sets the cnh property value. The cnh property
     * @param value Value to set for the cnh property.
     */
    public void setCnh(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosCnh value) {
        this.cnh = value;
    }
    /**
     * Sets the cns property value. The cns property
     * @param value Value to set for the cns property.
     */
    public void setCns(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosCns value) {
        this.cns = value;
    }
    /**
     * Sets the cpf property value. The cpf property
     * @param value Value to set for the cpf property.
     */
    public void setCpf(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosCpf value) {
        this.cpf = value;
    }
    /**
     * Sets the ctps property value. The ctps property
     * @param value Value to set for the ctps property.
     */
    public void setCtps(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosCtps value) {
        this.ctps = value;
    }
    /**
     * Sets the dataNascimento property value. The dataNascimento property
     * @param value Value to set for the dataNascimento property.
     */
    public void setDataNascimento(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosDataNascimento value) {
        this.dataNascimento = value;
    }
    /**
     * Sets the emissao property value. The emissao property
     * @param value Value to set for the emissao property.
     */
    public void setEmissao(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosEmissao value) {
        this.emissao = value;
    }
    /**
     * Sets the estrangeiro property value. The estrangeiro property
     * @param value Value to set for the estrangeiro property.
     */
    public void setEstrangeiro(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosEstrangeiro value) {
        this.estrangeiro = value;
    }
    /**
     * Sets the filiacao property value. The filiacao property
     * @param value Value to set for the filiacao property.
     */
    public void setFiliacao(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosFiliacao value) {
        this.filiacao = value;
    }
    /**
     * Sets the nacionalidade property value. The nacionalidade property
     * @param value Value to set for the nacionalidade property.
     */
    public void setNacionalidade(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosNacionalidade value) {
        this.nacionalidade = value;
    }
    /**
     * Sets the naturalidade property value. The naturalidade property
     * @param value Value to set for the naturalidade property.
     */
    public void setNaturalidade(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosNaturalidade value) {
        this.naturalidade = value;
    }
    /**
     * Sets the nome property value. The nome property
     * @param value Value to set for the nome property.
     */
    public void setNome(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosNome value) {
        this.nome = value;
    }
    /**
     * Sets the nomeSocial property value. The nomeSocial property
     * @param value Value to set for the nomeSocial property.
     */
    public void setNomeSocial(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosNomeSocial value) {
        this.nomeSocial = value;
    }
    /**
     * Sets the pisPasepNit property value. The pisPasepNit property
     * @param value Value to set for the pisPasepNit property.
     */
    public void setPisPasepNit(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosPisPasepNit value) {
        this.pisPasepNit = value;
    }
    /**
     * Sets the rg property value. The rg property
     * @param value Value to set for the rg property.
     */
    public void setRg(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosRg value) {
        this.rg = value;
    }
    /**
     * Sets the sexo property value. The sexo property
     * @param value Value to set for the sexo property.
     */
    public void setSexo(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosSexo value) {
        this.sexo = value;
    }
    /**
     * Sets the tituloEleitor property value. The tituloEleitor property
     * @param value Value to set for the tituloEleitor property.
     */
    public void setTituloEleitor(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosTituloEleitor value) {
        this.tituloEleitor = value;
    }
}
