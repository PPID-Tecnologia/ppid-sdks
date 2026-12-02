package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DocumentoResultadoDtoDadosCertidao implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The cartorio property
     */
    private DocumentoResultadoDtoDadosCertidaoCartorio cartorio;
    /**
     * The dataRegistro property
     */
    private DocumentoResultadoDtoDadosCertidaoDataRegistro dataRegistro;
    /**
     * The folha property
     */
    private DocumentoResultadoDtoDadosCertidaoFolha folha;
    /**
     * The gemeo property
     */
    private DocumentoResultadoDtoDadosCertidaoGemeo gemeo;
    /**
     * The horaNascimento property
     */
    private DocumentoResultadoDtoDadosCertidaoHoraNascimento horaNascimento;
    /**
     * The livro property
     */
    private DocumentoResultadoDtoDadosCertidaoLivro livro;
    /**
     * The matricula property
     */
    private DocumentoResultadoDtoDadosCertidaoMatricula matricula;
    /**
     * The termo property
     */
    private DocumentoResultadoDtoDadosCertidaoTermo termo;
    /**
     * Instantiates a new {@link DocumentoResultadoDtoDadosCertidao} and sets the default values.
     */
    public DocumentoResultadoDtoDadosCertidao() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DocumentoResultadoDtoDadosCertidao}
     */
    @jakarta.annotation.Nonnull
    public static DocumentoResultadoDtoDadosCertidao createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DocumentoResultadoDtoDadosCertidao();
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
     * Gets the cartorio property value. The cartorio property
     * @return a {@link DocumentoResultadoDtoDadosCertidaoCartorio}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosCertidaoCartorio getCartorio() {
        return this.cartorio;
    }
    /**
     * Gets the dataRegistro property value. The dataRegistro property
     * @return a {@link DocumentoResultadoDtoDadosCertidaoDataRegistro}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosCertidaoDataRegistro getDataRegistro() {
        return this.dataRegistro;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("cartorio", (n) -> { this.setCartorio(n.getObjectValue(DocumentoResultadoDtoDadosCertidaoCartorio::createFromDiscriminatorValue)); });
        deserializerMap.put("dataRegistro", (n) -> { this.setDataRegistro(n.getObjectValue(DocumentoResultadoDtoDadosCertidaoDataRegistro::createFromDiscriminatorValue)); });
        deserializerMap.put("folha", (n) -> { this.setFolha(n.getObjectValue(DocumentoResultadoDtoDadosCertidaoFolha::createFromDiscriminatorValue)); });
        deserializerMap.put("gemeo", (n) -> { this.setGemeo(n.getObjectValue(DocumentoResultadoDtoDadosCertidaoGemeo::createFromDiscriminatorValue)); });
        deserializerMap.put("horaNascimento", (n) -> { this.setHoraNascimento(n.getObjectValue(DocumentoResultadoDtoDadosCertidaoHoraNascimento::createFromDiscriminatorValue)); });
        deserializerMap.put("livro", (n) -> { this.setLivro(n.getObjectValue(DocumentoResultadoDtoDadosCertidaoLivro::createFromDiscriminatorValue)); });
        deserializerMap.put("matricula", (n) -> { this.setMatricula(n.getObjectValue(DocumentoResultadoDtoDadosCertidaoMatricula::createFromDiscriminatorValue)); });
        deserializerMap.put("termo", (n) -> { this.setTermo(n.getObjectValue(DocumentoResultadoDtoDadosCertidaoTermo::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the folha property value. The folha property
     * @return a {@link DocumentoResultadoDtoDadosCertidaoFolha}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosCertidaoFolha getFolha() {
        return this.folha;
    }
    /**
     * Gets the gemeo property value. The gemeo property
     * @return a {@link DocumentoResultadoDtoDadosCertidaoGemeo}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosCertidaoGemeo getGemeo() {
        return this.gemeo;
    }
    /**
     * Gets the horaNascimento property value. The horaNascimento property
     * @return a {@link DocumentoResultadoDtoDadosCertidaoHoraNascimento}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosCertidaoHoraNascimento getHoraNascimento() {
        return this.horaNascimento;
    }
    /**
     * Gets the livro property value. The livro property
     * @return a {@link DocumentoResultadoDtoDadosCertidaoLivro}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosCertidaoLivro getLivro() {
        return this.livro;
    }
    /**
     * Gets the matricula property value. The matricula property
     * @return a {@link DocumentoResultadoDtoDadosCertidaoMatricula}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosCertidaoMatricula getMatricula() {
        return this.matricula;
    }
    /**
     * Gets the termo property value. The termo property
     * @return a {@link DocumentoResultadoDtoDadosCertidaoTermo}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosCertidaoTermo getTermo() {
        return this.termo;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("cartorio", this.getCartorio());
        writer.writeObjectValue("dataRegistro", this.getDataRegistro());
        writer.writeObjectValue("folha", this.getFolha());
        writer.writeObjectValue("gemeo", this.getGemeo());
        writer.writeObjectValue("horaNascimento", this.getHoraNascimento());
        writer.writeObjectValue("livro", this.getLivro());
        writer.writeObjectValue("matricula", this.getMatricula());
        writer.writeObjectValue("termo", this.getTermo());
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
     * Sets the cartorio property value. The cartorio property
     * @param value Value to set for the cartorio property.
     */
    public void setCartorio(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosCertidaoCartorio value) {
        this.cartorio = value;
    }
    /**
     * Sets the dataRegistro property value. The dataRegistro property
     * @param value Value to set for the dataRegistro property.
     */
    public void setDataRegistro(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosCertidaoDataRegistro value) {
        this.dataRegistro = value;
    }
    /**
     * Sets the folha property value. The folha property
     * @param value Value to set for the folha property.
     */
    public void setFolha(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosCertidaoFolha value) {
        this.folha = value;
    }
    /**
     * Sets the gemeo property value. The gemeo property
     * @param value Value to set for the gemeo property.
     */
    public void setGemeo(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosCertidaoGemeo value) {
        this.gemeo = value;
    }
    /**
     * Sets the horaNascimento property value. The horaNascimento property
     * @param value Value to set for the horaNascimento property.
     */
    public void setHoraNascimento(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosCertidaoHoraNascimento value) {
        this.horaNascimento = value;
    }
    /**
     * Sets the livro property value. The livro property
     * @param value Value to set for the livro property.
     */
    public void setLivro(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosCertidaoLivro value) {
        this.livro = value;
    }
    /**
     * Sets the matricula property value. The matricula property
     * @param value Value to set for the matricula property.
     */
    public void setMatricula(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosCertidaoMatricula value) {
        this.matricula = value;
    }
    /**
     * Sets the termo property value. The termo property
     * @param value Value to set for the termo property.
     */
    public void setTermo(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosCertidaoTermo value) {
        this.termo = value;
    }
}
