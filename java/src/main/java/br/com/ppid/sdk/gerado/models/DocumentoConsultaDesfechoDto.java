package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DocumentoConsultaDesfechoDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Desfecho sem dados do documento.
     */
    private DocumentoConsultaDesfechoDtoDesfecho desfecho;
    /**
     * S com `incluirDiagnostico=true`, em sandbox: o diagnstico gravado, inteiro (`motivo`, `sandbox.cenario`, `documento` sinttico nos cenrios concludos e `tentativas`).
     */
    private DocumentoConsultaDesfechoDtoDiagnostico diagnostico;
    /**
     * Tipo do documento identificado; `null` sem tipo nico.
     */
    private DocumentoConsultaDesfechoDtoDocumento documento;
    /**
     * The estado property
     */
    private DocumentoConsultaDesfechoDtoEstado estado;
    /**
     * The id property
     */
    private String id;
    /**
     * S com `incluirImagens=true` e fora do sandbox (no sandbox nenhuma imagem  guardada).
     */
    private java.util.List<DocumentoImagemDto> imagens;
    /**
     * Instantiates a new {@link DocumentoConsultaDesfechoDto} and sets the default values.
     */
    public DocumentoConsultaDesfechoDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DocumentoConsultaDesfechoDto}
     */
    @jakarta.annotation.Nonnull
    public static DocumentoConsultaDesfechoDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DocumentoConsultaDesfechoDto();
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
     * Gets the desfecho property value. Desfecho sem dados do documento.
     * @return a {@link DocumentoConsultaDesfechoDtoDesfecho}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaDesfechoDtoDesfecho getDesfecho() {
        return this.desfecho;
    }
    /**
     * Gets the diagnostico property value. S com `incluirDiagnostico=true`, em sandbox: o diagnstico gravado, inteiro (`motivo`, `sandbox.cenario`, `documento` sinttico nos cenrios concludos e `tentativas`).
     * @return a {@link DocumentoConsultaDesfechoDtoDiagnostico}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaDesfechoDtoDiagnostico getDiagnostico() {
        return this.diagnostico;
    }
    /**
     * Gets the documento property value. Tipo do documento identificado; `null` sem tipo nico.
     * @return a {@link DocumentoConsultaDesfechoDtoDocumento}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaDesfechoDtoDocumento getDocumento() {
        return this.documento;
    }
    /**
     * Gets the estado property value. The estado property
     * @return a {@link DocumentoConsultaDesfechoDtoEstado}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaDesfechoDtoEstado getEstado() {
        return this.estado;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("desfecho", (n) -> { this.setDesfecho(n.getEnumValue(DocumentoConsultaDesfechoDtoDesfecho::forValue)); });
        deserializerMap.put("diagnostico", (n) -> { this.setDiagnostico(n.getObjectValue(DocumentoConsultaDesfechoDtoDiagnostico::createFromDiscriminatorValue)); });
        deserializerMap.put("documento", (n) -> { this.setDocumento(n.getObjectValue(DocumentoConsultaDesfechoDtoDocumento::createFromDiscriminatorValue)); });
        deserializerMap.put("estado", (n) -> { this.setEstado(n.getEnumValue(DocumentoConsultaDesfechoDtoEstado::forValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("imagens", (n) -> { this.setImagens(n.getCollectionOfObjectValues(DocumentoImagemDto::createFromDiscriminatorValue)); });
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
     * Gets the imagens property value. S com `incluirImagens=true` e fora do sandbox (no sandbox nenhuma imagem  guardada).
     * @return a {@link java.util.List<DocumentoImagemDto>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<DocumentoImagemDto> getImagens() {
        return this.imagens;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("desfecho", this.getDesfecho());
        writer.writeObjectValue("diagnostico", this.getDiagnostico());
        writer.writeObjectValue("documento", this.getDocumento());
        writer.writeEnumValue("estado", this.getEstado());
        writer.writeStringValue("id", this.getId());
        writer.writeCollectionOfObjectValues("imagens", this.getImagens());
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
     * Sets the desfecho property value. Desfecho sem dados do documento.
     * @param value Value to set for the desfecho property.
     */
    public void setDesfecho(@jakarta.annotation.Nullable final DocumentoConsultaDesfechoDtoDesfecho value) {
        this.desfecho = value;
    }
    /**
     * Sets the diagnostico property value. S com `incluirDiagnostico=true`, em sandbox: o diagnstico gravado, inteiro (`motivo`, `sandbox.cenario`, `documento` sinttico nos cenrios concludos e `tentativas`).
     * @param value Value to set for the diagnostico property.
     */
    public void setDiagnostico(@jakarta.annotation.Nullable final DocumentoConsultaDesfechoDtoDiagnostico value) {
        this.diagnostico = value;
    }
    /**
     * Sets the documento property value. Tipo do documento identificado; `null` sem tipo nico.
     * @param value Value to set for the documento property.
     */
    public void setDocumento(@jakarta.annotation.Nullable final DocumentoConsultaDesfechoDtoDocumento value) {
        this.documento = value;
    }
    /**
     * Sets the estado property value. The estado property
     * @param value Value to set for the estado property.
     */
    public void setEstado(@jakarta.annotation.Nullable final DocumentoConsultaDesfechoDtoEstado value) {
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
     * Sets the imagens property value. S com `incluirImagens=true` e fora do sandbox (no sandbox nenhuma imagem  guardada).
     * @param value Value to set for the imagens property.
     */
    public void setImagens(@jakarta.annotation.Nullable final java.util.List<DocumentoImagemDto> value) {
        this.imagens = value;
    }
}
