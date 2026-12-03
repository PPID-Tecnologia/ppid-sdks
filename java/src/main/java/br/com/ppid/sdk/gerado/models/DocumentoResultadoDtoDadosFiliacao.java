package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DocumentoResultadoDtoDadosFiliacao implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The avosMaternos property
     */
    private DocumentoResultadoDtoDadosFiliacaoAvosMaternos avosMaternos;
    /**
     * The avosPaternos property
     */
    private DocumentoResultadoDtoDadosFiliacaoAvosPaternos avosPaternos;
    /**
     * The mae property
     */
    private DocumentoResultadoDtoDadosFiliacaoMae mae;
    /**
     * The pai property
     */
    private DocumentoResultadoDtoDadosFiliacaoPai pai;
    /**
     * Instantiates a new {@link DocumentoResultadoDtoDadosFiliacao} and sets the default values.
     */
    public DocumentoResultadoDtoDadosFiliacao() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DocumentoResultadoDtoDadosFiliacao}
     */
    @jakarta.annotation.Nonnull
    public static DocumentoResultadoDtoDadosFiliacao createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DocumentoResultadoDtoDadosFiliacao();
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
     * @return a {@link DocumentoResultadoDtoDadosFiliacaoAvosMaternos}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosFiliacaoAvosMaternos getAvosMaternos() {
        return this.avosMaternos;
    }
    /**
     * Gets the avosPaternos property value. The avosPaternos property
     * @return a {@link DocumentoResultadoDtoDadosFiliacaoAvosPaternos}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosFiliacaoAvosPaternos getAvosPaternos() {
        return this.avosPaternos;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("avosMaternos", (n) -> { this.setAvosMaternos(n.getObjectValue(DocumentoResultadoDtoDadosFiliacaoAvosMaternos::createFromDiscriminatorValue)); });
        deserializerMap.put("avosPaternos", (n) -> { this.setAvosPaternos(n.getObjectValue(DocumentoResultadoDtoDadosFiliacaoAvosPaternos::createFromDiscriminatorValue)); });
        deserializerMap.put("mae", (n) -> { this.setMae(n.getObjectValue(DocumentoResultadoDtoDadosFiliacaoMae::createFromDiscriminatorValue)); });
        deserializerMap.put("pai", (n) -> { this.setPai(n.getObjectValue(DocumentoResultadoDtoDadosFiliacaoPai::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the mae property value. The mae property
     * @return a {@link DocumentoResultadoDtoDadosFiliacaoMae}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosFiliacaoMae getMae() {
        return this.mae;
    }
    /**
     * Gets the pai property value. The pai property
     * @return a {@link DocumentoResultadoDtoDadosFiliacaoPai}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosFiliacaoPai getPai() {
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
    public void setAvosMaternos(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosFiliacaoAvosMaternos value) {
        this.avosMaternos = value;
    }
    /**
     * Sets the avosPaternos property value. The avosPaternos property
     * @param value Value to set for the avosPaternos property.
     */
    public void setAvosPaternos(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosFiliacaoAvosPaternos value) {
        this.avosPaternos = value;
    }
    /**
     * Sets the mae property value. The mae property
     * @param value Value to set for the mae property.
     */
    public void setMae(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosFiliacaoMae value) {
        this.mae = value;
    }
    /**
     * Sets the pai property value. The pai property
     * @param value Value to set for the pai property.
     */
    public void setPai(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosFiliacaoPai value) {
        this.pai = value;
    }
}
