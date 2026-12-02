package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DocumentoConsultaConcluidaDtoDadosTituloEleitor implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The numero property
     */
    private DocumentoConsultaConcluidaDtoDadosTituloEleitorNumero numero;
    /**
     * The secao property
     */
    private DocumentoConsultaConcluidaDtoDadosTituloEleitorSecao secao;
    /**
     * The zona property
     */
    private DocumentoConsultaConcluidaDtoDadosTituloEleitorZona zona;
    /**
     * Instantiates a new {@link DocumentoConsultaConcluidaDtoDadosTituloEleitor} and sets the default values.
     */
    public DocumentoConsultaConcluidaDtoDadosTituloEleitor() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DocumentoConsultaConcluidaDtoDadosTituloEleitor}
     */
    @jakarta.annotation.Nonnull
    public static DocumentoConsultaConcluidaDtoDadosTituloEleitor createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DocumentoConsultaConcluidaDtoDadosTituloEleitor();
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("numero", (n) -> { this.setNumero(n.getObjectValue(DocumentoConsultaConcluidaDtoDadosTituloEleitorNumero::createFromDiscriminatorValue)); });
        deserializerMap.put("secao", (n) -> { this.setSecao(n.getObjectValue(DocumentoConsultaConcluidaDtoDadosTituloEleitorSecao::createFromDiscriminatorValue)); });
        deserializerMap.put("zona", (n) -> { this.setZona(n.getObjectValue(DocumentoConsultaConcluidaDtoDadosTituloEleitorZona::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the numero property value. The numero property
     * @return a {@link DocumentoConsultaConcluidaDtoDadosTituloEleitorNumero}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaConcluidaDtoDadosTituloEleitorNumero getNumero() {
        return this.numero;
    }
    /**
     * Gets the secao property value. The secao property
     * @return a {@link DocumentoConsultaConcluidaDtoDadosTituloEleitorSecao}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaConcluidaDtoDadosTituloEleitorSecao getSecao() {
        return this.secao;
    }
    /**
     * Gets the zona property value. The zona property
     * @return a {@link DocumentoConsultaConcluidaDtoDadosTituloEleitorZona}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaConcluidaDtoDadosTituloEleitorZona getZona() {
        return this.zona;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("numero", this.getNumero());
        writer.writeObjectValue("secao", this.getSecao());
        writer.writeObjectValue("zona", this.getZona());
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
     * Sets the numero property value. The numero property
     * @param value Value to set for the numero property.
     */
    public void setNumero(@jakarta.annotation.Nullable final DocumentoConsultaConcluidaDtoDadosTituloEleitorNumero value) {
        this.numero = value;
    }
    /**
     * Sets the secao property value. The secao property
     * @param value Value to set for the secao property.
     */
    public void setSecao(@jakarta.annotation.Nullable final DocumentoConsultaConcluidaDtoDadosTituloEleitorSecao value) {
        this.secao = value;
    }
    /**
     * Sets the zona property value. The zona property
     * @param value Value to set for the zona property.
     */
    public void setZona(@jakarta.annotation.Nullable final DocumentoConsultaConcluidaDtoDadosTituloEleitorZona value) {
        this.zona = value;
    }
}
