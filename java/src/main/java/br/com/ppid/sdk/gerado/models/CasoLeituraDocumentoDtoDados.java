package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoLeituraDocumentoDtoDados implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The certidao property
     */
    private CasoLeituraDocumentoDtoDadosCertidao certidao;
    /**
     * The cin property
     */
    private CasoLeituraDocumentoDtoDadosCin cin;
    /**
     * The cnh property
     */
    private CasoLeituraDocumentoDtoDadosCnh cnh;
    /**
     * The cns property
     */
    private CasoLeituraDocumentoDtoDadosCns cns;
    /**
     * The cpf property
     */
    private CasoLeituraDocumentoDtoDadosCpf cpf;
    /**
     * The ctps property
     */
    private CasoLeituraDocumentoDtoDadosCtps ctps;
    /**
     * The dataNascimento property
     */
    private CasoLeituraDocumentoDtoDadosDataNascimento dataNascimento;
    /**
     * The emissao property
     */
    private CasoLeituraDocumentoDtoDadosEmissao emissao;
    /**
     * The estrangeiro property
     */
    private CasoLeituraDocumentoDtoDadosEstrangeiro estrangeiro;
    /**
     * The filiacao property
     */
    private CasoLeituraDocumentoDtoDadosFiliacao filiacao;
    /**
     * The nacionalidade property
     */
    private CasoLeituraDocumentoDtoDadosNacionalidade nacionalidade;
    /**
     * The naturalidade property
     */
    private CasoLeituraDocumentoDtoDadosNaturalidade naturalidade;
    /**
     * The nome property
     */
    private CasoLeituraDocumentoDtoDadosNome nome;
    /**
     * The nomeSocial property
     */
    private CasoLeituraDocumentoDtoDadosNomeSocial nomeSocial;
    /**
     * The pisPasepNit property
     */
    private CasoLeituraDocumentoDtoDadosPisPasepNit pisPasepNit;
    /**
     * The rg property
     */
    private CasoLeituraDocumentoDtoDadosRg rg;
    /**
     * The sexo property
     */
    private CasoLeituraDocumentoDtoDadosSexo sexo;
    /**
     * The tituloEleitor property
     */
    private CasoLeituraDocumentoDtoDadosTituloEleitor tituloEleitor;
    /**
     * Instantiates a new {@link CasoLeituraDocumentoDtoDados} and sets the default values.
     */
    public CasoLeituraDocumentoDtoDados() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoLeituraDocumentoDtoDados}
     */
    @jakarta.annotation.Nonnull
    public static CasoLeituraDocumentoDtoDados createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoLeituraDocumentoDtoDados();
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
     * @return a {@link CasoLeituraDocumentoDtoDadosCertidao}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDadosCertidao getCertidao() {
        return this.certidao;
    }
    /**
     * Gets the cin property value. The cin property
     * @return a {@link CasoLeituraDocumentoDtoDadosCin}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDadosCin getCin() {
        return this.cin;
    }
    /**
     * Gets the cnh property value. The cnh property
     * @return a {@link CasoLeituraDocumentoDtoDadosCnh}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDadosCnh getCnh() {
        return this.cnh;
    }
    /**
     * Gets the cns property value. The cns property
     * @return a {@link CasoLeituraDocumentoDtoDadosCns}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDadosCns getCns() {
        return this.cns;
    }
    /**
     * Gets the cpf property value. The cpf property
     * @return a {@link CasoLeituraDocumentoDtoDadosCpf}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDadosCpf getCpf() {
        return this.cpf;
    }
    /**
     * Gets the ctps property value. The ctps property
     * @return a {@link CasoLeituraDocumentoDtoDadosCtps}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDadosCtps getCtps() {
        return this.ctps;
    }
    /**
     * Gets the dataNascimento property value. The dataNascimento property
     * @return a {@link CasoLeituraDocumentoDtoDadosDataNascimento}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDadosDataNascimento getDataNascimento() {
        return this.dataNascimento;
    }
    /**
     * Gets the emissao property value. The emissao property
     * @return a {@link CasoLeituraDocumentoDtoDadosEmissao}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDadosEmissao getEmissao() {
        return this.emissao;
    }
    /**
     * Gets the estrangeiro property value. The estrangeiro property
     * @return a {@link CasoLeituraDocumentoDtoDadosEstrangeiro}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDadosEstrangeiro getEstrangeiro() {
        return this.estrangeiro;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(18);
        deserializerMap.put("certidao", (n) -> { this.setCertidao(n.getObjectValue(CasoLeituraDocumentoDtoDadosCertidao::createFromDiscriminatorValue)); });
        deserializerMap.put("cin", (n) -> { this.setCin(n.getObjectValue(CasoLeituraDocumentoDtoDadosCin::createFromDiscriminatorValue)); });
        deserializerMap.put("cnh", (n) -> { this.setCnh(n.getObjectValue(CasoLeituraDocumentoDtoDadosCnh::createFromDiscriminatorValue)); });
        deserializerMap.put("cns", (n) -> { this.setCns(n.getObjectValue(CasoLeituraDocumentoDtoDadosCns::createFromDiscriminatorValue)); });
        deserializerMap.put("cpf", (n) -> { this.setCpf(n.getObjectValue(CasoLeituraDocumentoDtoDadosCpf::createFromDiscriminatorValue)); });
        deserializerMap.put("ctps", (n) -> { this.setCtps(n.getObjectValue(CasoLeituraDocumentoDtoDadosCtps::createFromDiscriminatorValue)); });
        deserializerMap.put("dataNascimento", (n) -> { this.setDataNascimento(n.getObjectValue(CasoLeituraDocumentoDtoDadosDataNascimento::createFromDiscriminatorValue)); });
        deserializerMap.put("emissao", (n) -> { this.setEmissao(n.getObjectValue(CasoLeituraDocumentoDtoDadosEmissao::createFromDiscriminatorValue)); });
        deserializerMap.put("estrangeiro", (n) -> { this.setEstrangeiro(n.getObjectValue(CasoLeituraDocumentoDtoDadosEstrangeiro::createFromDiscriminatorValue)); });
        deserializerMap.put("filiacao", (n) -> { this.setFiliacao(n.getObjectValue(CasoLeituraDocumentoDtoDadosFiliacao::createFromDiscriminatorValue)); });
        deserializerMap.put("nacionalidade", (n) -> { this.setNacionalidade(n.getObjectValue(CasoLeituraDocumentoDtoDadosNacionalidade::createFromDiscriminatorValue)); });
        deserializerMap.put("naturalidade", (n) -> { this.setNaturalidade(n.getObjectValue(CasoLeituraDocumentoDtoDadosNaturalidade::createFromDiscriminatorValue)); });
        deserializerMap.put("nome", (n) -> { this.setNome(n.getObjectValue(CasoLeituraDocumentoDtoDadosNome::createFromDiscriminatorValue)); });
        deserializerMap.put("nomeSocial", (n) -> { this.setNomeSocial(n.getObjectValue(CasoLeituraDocumentoDtoDadosNomeSocial::createFromDiscriminatorValue)); });
        deserializerMap.put("pisPasepNit", (n) -> { this.setPisPasepNit(n.getObjectValue(CasoLeituraDocumentoDtoDadosPisPasepNit::createFromDiscriminatorValue)); });
        deserializerMap.put("rg", (n) -> { this.setRg(n.getObjectValue(CasoLeituraDocumentoDtoDadosRg::createFromDiscriminatorValue)); });
        deserializerMap.put("sexo", (n) -> { this.setSexo(n.getObjectValue(CasoLeituraDocumentoDtoDadosSexo::createFromDiscriminatorValue)); });
        deserializerMap.put("tituloEleitor", (n) -> { this.setTituloEleitor(n.getObjectValue(CasoLeituraDocumentoDtoDadosTituloEleitor::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the filiacao property value. The filiacao property
     * @return a {@link CasoLeituraDocumentoDtoDadosFiliacao}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDadosFiliacao getFiliacao() {
        return this.filiacao;
    }
    /**
     * Gets the nacionalidade property value. The nacionalidade property
     * @return a {@link CasoLeituraDocumentoDtoDadosNacionalidade}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDadosNacionalidade getNacionalidade() {
        return this.nacionalidade;
    }
    /**
     * Gets the naturalidade property value. The naturalidade property
     * @return a {@link CasoLeituraDocumentoDtoDadosNaturalidade}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDadosNaturalidade getNaturalidade() {
        return this.naturalidade;
    }
    /**
     * Gets the nome property value. The nome property
     * @return a {@link CasoLeituraDocumentoDtoDadosNome}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDadosNome getNome() {
        return this.nome;
    }
    /**
     * Gets the nomeSocial property value. The nomeSocial property
     * @return a {@link CasoLeituraDocumentoDtoDadosNomeSocial}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDadosNomeSocial getNomeSocial() {
        return this.nomeSocial;
    }
    /**
     * Gets the pisPasepNit property value. The pisPasepNit property
     * @return a {@link CasoLeituraDocumentoDtoDadosPisPasepNit}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDadosPisPasepNit getPisPasepNit() {
        return this.pisPasepNit;
    }
    /**
     * Gets the rg property value. The rg property
     * @return a {@link CasoLeituraDocumentoDtoDadosRg}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDadosRg getRg() {
        return this.rg;
    }
    /**
     * Gets the sexo property value. The sexo property
     * @return a {@link CasoLeituraDocumentoDtoDadosSexo}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDadosSexo getSexo() {
        return this.sexo;
    }
    /**
     * Gets the tituloEleitor property value. The tituloEleitor property
     * @return a {@link CasoLeituraDocumentoDtoDadosTituloEleitor}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDadosTituloEleitor getTituloEleitor() {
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
    public void setCertidao(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDadosCertidao value) {
        this.certidao = value;
    }
    /**
     * Sets the cin property value. The cin property
     * @param value Value to set for the cin property.
     */
    public void setCin(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDadosCin value) {
        this.cin = value;
    }
    /**
     * Sets the cnh property value. The cnh property
     * @param value Value to set for the cnh property.
     */
    public void setCnh(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDadosCnh value) {
        this.cnh = value;
    }
    /**
     * Sets the cns property value. The cns property
     * @param value Value to set for the cns property.
     */
    public void setCns(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDadosCns value) {
        this.cns = value;
    }
    /**
     * Sets the cpf property value. The cpf property
     * @param value Value to set for the cpf property.
     */
    public void setCpf(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDadosCpf value) {
        this.cpf = value;
    }
    /**
     * Sets the ctps property value. The ctps property
     * @param value Value to set for the ctps property.
     */
    public void setCtps(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDadosCtps value) {
        this.ctps = value;
    }
    /**
     * Sets the dataNascimento property value. The dataNascimento property
     * @param value Value to set for the dataNascimento property.
     */
    public void setDataNascimento(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDadosDataNascimento value) {
        this.dataNascimento = value;
    }
    /**
     * Sets the emissao property value. The emissao property
     * @param value Value to set for the emissao property.
     */
    public void setEmissao(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDadosEmissao value) {
        this.emissao = value;
    }
    /**
     * Sets the estrangeiro property value. The estrangeiro property
     * @param value Value to set for the estrangeiro property.
     */
    public void setEstrangeiro(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDadosEstrangeiro value) {
        this.estrangeiro = value;
    }
    /**
     * Sets the filiacao property value. The filiacao property
     * @param value Value to set for the filiacao property.
     */
    public void setFiliacao(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDadosFiliacao value) {
        this.filiacao = value;
    }
    /**
     * Sets the nacionalidade property value. The nacionalidade property
     * @param value Value to set for the nacionalidade property.
     */
    public void setNacionalidade(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDadosNacionalidade value) {
        this.nacionalidade = value;
    }
    /**
     * Sets the naturalidade property value. The naturalidade property
     * @param value Value to set for the naturalidade property.
     */
    public void setNaturalidade(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDadosNaturalidade value) {
        this.naturalidade = value;
    }
    /**
     * Sets the nome property value. The nome property
     * @param value Value to set for the nome property.
     */
    public void setNome(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDadosNome value) {
        this.nome = value;
    }
    /**
     * Sets the nomeSocial property value. The nomeSocial property
     * @param value Value to set for the nomeSocial property.
     */
    public void setNomeSocial(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDadosNomeSocial value) {
        this.nomeSocial = value;
    }
    /**
     * Sets the pisPasepNit property value. The pisPasepNit property
     * @param value Value to set for the pisPasepNit property.
     */
    public void setPisPasepNit(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDadosPisPasepNit value) {
        this.pisPasepNit = value;
    }
    /**
     * Sets the rg property value. The rg property
     * @param value Value to set for the rg property.
     */
    public void setRg(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDadosRg value) {
        this.rg = value;
    }
    /**
     * Sets the sexo property value. The sexo property
     * @param value Value to set for the sexo property.
     */
    public void setSexo(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDadosSexo value) {
        this.sexo = value;
    }
    /**
     * Sets the tituloEleitor property value. The tituloEleitor property
     * @param value Value to set for the tituloEleitor property.
     */
    public void setTituloEleitor(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDadosTituloEleitor value) {
        this.tituloEleitor = value;
    }
}
