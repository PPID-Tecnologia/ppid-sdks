package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DocumentoResultadoDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Todos os campos obrigatrios do tipo foram lidos.
     */
    private Boolean completo;
    /**
     * Catlogo inteiro de campos (`{ valor, confianca }`), com `null` no que falta ou no se aplica.
     */
    private DocumentoResultadoDtoDados dados;
    /**
     * The documento property
     */
    private DocumentoIdentificadoDto documento;
    /**
     * The estado property
     */
    private DocumentoResultadoDtoEstado estado;
    /**
     * The id property
     */
    private String id;
    /**
     * Campos obrigatrios do tipo que faltaram.
     */
    private java.util.List<DocumentoResultadoDtoObrigatoriosAusentes> obrigatoriosAusentes;
    /**
     * Validao cadastral; `null` sem validao pedida (a validao entra no OCR-05).
     */
    private DocumentoResultadoDtoValidacaoCadastral validacaoCadastral;
    /**
     * Instantiates a new {@link DocumentoResultadoDto} and sets the default values.
     */
    public DocumentoResultadoDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DocumentoResultadoDto}
     */
    @jakarta.annotation.Nonnull
    public static DocumentoResultadoDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DocumentoResultadoDto();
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
     * Gets the completo property value. Todos os campos obrigatrios do tipo foram lidos.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getCompleto() {
        return this.completo;
    }
    /**
     * Gets the dados property value. Catlogo inteiro de campos (`{ valor, confianca }`), com `null` no que falta ou no se aplica.
     * @return a {@link DocumentoResultadoDtoDados}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDados getDados() {
        return this.dados;
    }
    /**
     * Gets the documento property value. The documento property
     * @return a {@link DocumentoIdentificadoDto}
     */
    @jakarta.annotation.Nullable
    public DocumentoIdentificadoDto getDocumento() {
        return this.documento;
    }
    /**
     * Gets the estado property value. The estado property
     * @return a {@link DocumentoResultadoDtoEstado}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoEstado getEstado() {
        return this.estado;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("completo", (n) -> { this.setCompleto(n.getBooleanValue()); });
        deserializerMap.put("dados", (n) -> { this.setDados(n.getObjectValue(DocumentoResultadoDtoDados::createFromDiscriminatorValue)); });
        deserializerMap.put("documento", (n) -> { this.setDocumento(n.getObjectValue(DocumentoIdentificadoDto::createFromDiscriminatorValue)); });
        deserializerMap.put("estado", (n) -> { this.setEstado(n.getEnumValue(DocumentoResultadoDtoEstado::forValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("obrigatoriosAusentes", (n) -> { this.setObrigatoriosAusentes(n.getCollectionOfEnumValues(DocumentoResultadoDtoObrigatoriosAusentes::forValue)); });
        deserializerMap.put("validacaoCadastral", (n) -> { this.setValidacaoCadastral(n.getObjectValue(DocumentoResultadoDtoValidacaoCadastral::createFromDiscriminatorValue)); });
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
     * Gets the obrigatoriosAusentes property value. Campos obrigatrios do tipo que faltaram.
     * @return a {@link java.util.List<DocumentoResultadoDtoObrigatoriosAusentes>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<DocumentoResultadoDtoObrigatoriosAusentes> getObrigatoriosAusentes() {
        return this.obrigatoriosAusentes;
    }
    /**
     * Gets the validacaoCadastral property value. Validao cadastral; `null` sem validao pedida (a validao entra no OCR-05).
     * @return a {@link DocumentoResultadoDtoValidacaoCadastral}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoValidacaoCadastral getValidacaoCadastral() {
        return this.validacaoCadastral;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("completo", this.getCompleto());
        writer.writeObjectValue("dados", this.getDados());
        writer.writeObjectValue("documento", this.getDocumento());
        writer.writeEnumValue("estado", this.getEstado());
        writer.writeStringValue("id", this.getId());
        writer.writeCollectionOfEnumValues("obrigatoriosAusentes", this.getObrigatoriosAusentes());
        writer.writeObjectValue("validacaoCadastral", this.getValidacaoCadastral());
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
     * Sets the completo property value. Todos os campos obrigatrios do tipo foram lidos.
     * @param value Value to set for the completo property.
     */
    public void setCompleto(@jakarta.annotation.Nullable final Boolean value) {
        this.completo = value;
    }
    /**
     * Sets the dados property value. Catlogo inteiro de campos (`{ valor, confianca }`), com `null` no que falta ou no se aplica.
     * @param value Value to set for the dados property.
     */
    public void setDados(@jakarta.annotation.Nullable final DocumentoResultadoDtoDados value) {
        this.dados = value;
    }
    /**
     * Sets the documento property value. The documento property
     * @param value Value to set for the documento property.
     */
    public void setDocumento(@jakarta.annotation.Nullable final DocumentoIdentificadoDto value) {
        this.documento = value;
    }
    /**
     * Sets the estado property value. The estado property
     * @param value Value to set for the estado property.
     */
    public void setEstado(@jakarta.annotation.Nullable final DocumentoResultadoDtoEstado value) {
        this.estado = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the obrigatoriosAusentes property value. Campos obrigatrios do tipo que faltaram.
     * @param value Value to set for the obrigatoriosAusentes property.
     */
    public void setObrigatoriosAusentes(@jakarta.annotation.Nullable final java.util.List<DocumentoResultadoDtoObrigatoriosAusentes> value) {
        this.obrigatoriosAusentes = value;
    }
    /**
     * Sets the validacaoCadastral property value. Validao cadastral; `null` sem validao pedida (a validao entra no OCR-05).
     * @param value Value to set for the validacaoCadastral property.
     */
    public void setValidacaoCadastral(@jakarta.annotation.Nullable final DocumentoResultadoDtoValidacaoCadastral value) {
        this.validacaoCadastral = value;
    }
}
