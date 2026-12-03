package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DocumentoConsultaPendenteDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * S com `incluirDiagnostico=true`, em sandbox: o diagnstico gravado, inteiro (`motivo`, `sandbox.cenario`, `documento` sinttico nos cenrios concludos e `tentativas`).
     */
    private DocumentoConsultaPendenteDtoDiagnostico diagnostico;
    /**
     * The estado property
     */
    private DocumentoConsultaPendenteDtoEstado estado;
    /**
     * The id property
     */
    private String id;
    /**
     * S com `incluirImagens=true` e fora do sandbox (no sandbox nenhuma imagem  guardada).
     */
    private java.util.List<DocumentoImagemDto> imagens;
    /**
     * Instantiates a new {@link DocumentoConsultaPendenteDto} and sets the default values.
     */
    public DocumentoConsultaPendenteDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DocumentoConsultaPendenteDto}
     */
    @jakarta.annotation.Nonnull
    public static DocumentoConsultaPendenteDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DocumentoConsultaPendenteDto();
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
     * Gets the diagnostico property value. S com `incluirDiagnostico=true`, em sandbox: o diagnstico gravado, inteiro (`motivo`, `sandbox.cenario`, `documento` sinttico nos cenrios concludos e `tentativas`).
     * @return a {@link DocumentoConsultaPendenteDtoDiagnostico}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaPendenteDtoDiagnostico getDiagnostico() {
        return this.diagnostico;
    }
    /**
     * Gets the estado property value. The estado property
     * @return a {@link DocumentoConsultaPendenteDtoEstado}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaPendenteDtoEstado getEstado() {
        return this.estado;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("diagnostico", (n) -> { this.setDiagnostico(n.getObjectValue(DocumentoConsultaPendenteDtoDiagnostico::createFromDiscriminatorValue)); });
        deserializerMap.put("estado", (n) -> { this.setEstado(n.getEnumValue(DocumentoConsultaPendenteDtoEstado::forValue)); });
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
        writer.writeObjectValue("diagnostico", this.getDiagnostico());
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
     * Sets the diagnostico property value. S com `incluirDiagnostico=true`, em sandbox: o diagnstico gravado, inteiro (`motivo`, `sandbox.cenario`, `documento` sinttico nos cenrios concludos e `tentativas`).
     * @param value Value to set for the diagnostico property.
     */
    public void setDiagnostico(@jakarta.annotation.Nullable final DocumentoConsultaPendenteDtoDiagnostico value) {
        this.diagnostico = value;
    }
    /**
     * Sets the estado property value. The estado property
     * @param value Value to set for the estado property.
     */
    public void setEstado(@jakarta.annotation.Nullable final DocumentoConsultaPendenteDtoEstado value) {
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
