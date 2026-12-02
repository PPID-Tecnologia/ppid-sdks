package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DocumentoConsultaConcluidaDtoDadosFiliacao implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The avosMaternos property
     */
    private DocumentoConsultaConcluidaDtoDadosFiliacaoAvosMaternos avosMaternos;
    /**
     * The avosPaternos property
     */
    private DocumentoConsultaConcluidaDtoDadosFiliacaoAvosPaternos avosPaternos;
    /**
     * The mae property
     */
    private DocumentoConsultaConcluidaDtoDadosFiliacaoMae mae;
    /**
     * The pai property
     */
    private DocumentoConsultaConcluidaDtoDadosFiliacaoPai pai;
    /**
     * Instantiates a new {@link DocumentoConsultaConcluidaDtoDadosFiliacao} and sets the default values.
     */
    public DocumentoConsultaConcluidaDtoDadosFiliacao() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DocumentoConsultaConcluidaDtoDadosFiliacao}
     */
    @jakarta.annotation.Nonnull
    public static DocumentoConsultaConcluidaDtoDadosFiliacao createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DocumentoConsultaConcluidaDtoDadosFiliacao();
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
     * Gets the avosMaternos property value. The avosMaternos property
     * @return a {@link DocumentoConsultaConcluidaDtoDadosFiliacaoAvosMaternos}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaConcluidaDtoDadosFiliacaoAvosMaternos getAvosMaternos() {
        return this.avosMaternos;
    }
    /**
     * Gets the avosPaternos property value. The avosPaternos property
     * @return a {@link DocumentoConsultaConcluidaDtoDadosFiliacaoAvosPaternos}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaConcluidaDtoDadosFiliacaoAvosPaternos getAvosPaternos() {
        return this.avosPaternos;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("avosMaternos", (n) -> { this.setAvosMaternos(n.getObjectValue(DocumentoConsultaConcluidaDtoDadosFiliacaoAvosMaternos::createFromDiscriminatorValue)); });
        deserializerMap.put("avosPaternos", (n) -> { this.setAvosPaternos(n.getObjectValue(DocumentoConsultaConcluidaDtoDadosFiliacaoAvosPaternos::createFromDiscriminatorValue)); });
        deserializerMap.put("mae", (n) -> { this.setMae(n.getObjectValue(DocumentoConsultaConcluidaDtoDadosFiliacaoMae::createFromDiscriminatorValue)); });
        deserializerMap.put("pai", (n) -> { this.setPai(n.getObjectValue(DocumentoConsultaConcluidaDtoDadosFiliacaoPai::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the mae property value. The mae property
     * @return a {@link DocumentoConsultaConcluidaDtoDadosFiliacaoMae}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaConcluidaDtoDadosFiliacaoMae getMae() {
        return this.mae;
    }
    /**
     * Gets the pai property value. The pai property
     * @return a {@link DocumentoConsultaConcluidaDtoDadosFiliacaoPai}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaConcluidaDtoDadosFiliacaoPai getPai() {
        return this.pai;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("avosMaternos", this.getAvosMaternos());
        writer.writeObjectValue("avosPaternos", this.getAvosPaternos());
        writer.writeObjectValue("mae", this.getMae());
        writer.writeObjectValue("pai", this.getPai());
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
     * Sets the avosMaternos property value. The avosMaternos property
     * @param value Value to set for the avosMaternos property.
     */
    public void setAvosMaternos(@jakarta.annotation.Nullable final DocumentoConsultaConcluidaDtoDadosFiliacaoAvosMaternos value) {
        this.avosMaternos = value;
    }
    /**
     * Sets the avosPaternos property value. The avosPaternos property
     * @param value Value to set for the avosPaternos property.
     */
    public void setAvosPaternos(@jakarta.annotation.Nullable final DocumentoConsultaConcluidaDtoDadosFiliacaoAvosPaternos value) {
        this.avosPaternos = value;
    }
    /**
     * Sets the mae property value. The mae property
     * @param value Value to set for the mae property.
     */
    public void setMae(@jakarta.annotation.Nullable final DocumentoConsultaConcluidaDtoDadosFiliacaoMae value) {
        this.mae = value;
    }
    /**
     * Sets the pai property value. The pai property
     * @param value Value to set for the pai property.
     */
    public void setPai(@jakarta.annotation.Nullable final DocumentoConsultaConcluidaDtoDadosFiliacaoPai value) {
        this.pai = value;
    }
}
