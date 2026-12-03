package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DocumentoConsultaDescartadoDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Fim do prazo de descarte (admisso + reteno): os dados do documento no so mais devolvidos.
     */
    private OffsetDateTime descartadoEm;
    /**
     * Desfecho do documento.
     */
    private DocumentoConsultaDescartadoDtoDesfecho desfecho;
    /**
     * S com `incluirDiagnostico=true`, em sandbox: o diagnstico gravado, inteiro (`motivo`, `sandbox.cenario`, `documento` sinttico nos cenrios concludos e `tentativas`).
     */
    private DocumentoConsultaDescartadoDtoDiagnostico diagnostico;
    /**
     * Tipo do documento identificado; `null` sem tipo nico.
     */
    private DocumentoConsultaDescartadoDtoDocumento documento;
    /**
     * The estado property
     */
    private DocumentoConsultaDescartadoDtoEstado estado;
    /**
     * The id property
     */
    private String id;
    /**
     * S com `incluirImagens=true` e fora do sandbox (no sandbox nenhuma imagem  guardada).
     */
    private java.util.List<DocumentoImagemDto> imagens;
    /**
     * Instantiates a new {@link DocumentoConsultaDescartadoDto} and sets the default values.
     */
    public DocumentoConsultaDescartadoDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DocumentoConsultaDescartadoDto}
     */
    @jakarta.annotation.Nonnull
    public static DocumentoConsultaDescartadoDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DocumentoConsultaDescartadoDto();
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
     * Gets the descartadoEm property value. Fim do prazo de descarte (admisso + reteno): os dados do documento no so mais devolvidos.
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getDescartadoEm() {
        return this.descartadoEm;
    }
    /**
     * Gets the desfecho property value. Desfecho do documento.
     * @return a {@link DocumentoConsultaDescartadoDtoDesfecho}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaDescartadoDtoDesfecho getDesfecho() {
        return this.desfecho;
    }
    /**
     * Gets the diagnostico property value. S com `incluirDiagnostico=true`, em sandbox: o diagnstico gravado, inteiro (`motivo`, `sandbox.cenario`, `documento` sinttico nos cenrios concludos e `tentativas`).
     * @return a {@link DocumentoConsultaDescartadoDtoDiagnostico}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaDescartadoDtoDiagnostico getDiagnostico() {
        return this.diagnostico;
    }
    /**
     * Gets the documento property value. Tipo do documento identificado; `null` sem tipo nico.
     * @return a {@link DocumentoConsultaDescartadoDtoDocumento}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaDescartadoDtoDocumento getDocumento() {
        return this.documento;
    }
    /**
     * Gets the estado property value. The estado property
     * @return a {@link DocumentoConsultaDescartadoDtoEstado}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaDescartadoDtoEstado getEstado() {
        return this.estado;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("descartadoEm", (n) -> { this.setDescartadoEm(n.getOffsetDateTimeValue()); });
        deserializerMap.put("desfecho", (n) -> { this.setDesfecho(n.getEnumValue(DocumentoConsultaDescartadoDtoDesfecho::forValue)); });
        deserializerMap.put("diagnostico", (n) -> { this.setDiagnostico(n.getObjectValue(DocumentoConsultaDescartadoDtoDiagnostico::createFromDiscriminatorValue)); });
        deserializerMap.put("documento", (n) -> { this.setDocumento(n.getObjectValue(DocumentoConsultaDescartadoDtoDocumento::createFromDiscriminatorValue)); });
        deserializerMap.put("estado", (n) -> { this.setEstado(n.getEnumValue(DocumentoConsultaDescartadoDtoEstado::forValue)); });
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
        writer.writeOffsetDateTimeValue("descartadoEm", this.getDescartadoEm());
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
     * Sets the descartadoEm property value. Fim do prazo de descarte (admisso + reteno): os dados do documento no so mais devolvidos.
     * @param value Value to set for the descartadoEm property.
     */
    public void setDescartadoEm(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.descartadoEm = value;
    }
    /**
     * Sets the desfecho property value. Desfecho do documento.
     * @param value Value to set for the desfecho property.
     */
    public void setDesfecho(@jakarta.annotation.Nullable final DocumentoConsultaDescartadoDtoDesfecho value) {
        this.desfecho = value;
    }
    /**
     * Sets the diagnostico property value. S com `incluirDiagnostico=true`, em sandbox: o diagnstico gravado, inteiro (`motivo`, `sandbox.cenario`, `documento` sinttico nos cenrios concludos e `tentativas`).
     * @param value Value to set for the diagnostico property.
     */
    public void setDiagnostico(@jakarta.annotation.Nullable final DocumentoConsultaDescartadoDtoDiagnostico value) {
        this.diagnostico = value;
    }
    /**
     * Sets the documento property value. Tipo do documento identificado; `null` sem tipo nico.
     * @param value Value to set for the documento property.
     */
    public void setDocumento(@jakarta.annotation.Nullable final DocumentoConsultaDescartadoDtoDocumento value) {
        this.documento = value;
    }
    /**
     * Sets the estado property value. The estado property
     * @param value Value to set for the estado property.
     */
    public void setEstado(@jakarta.annotation.Nullable final DocumentoConsultaDescartadoDtoEstado value) {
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
