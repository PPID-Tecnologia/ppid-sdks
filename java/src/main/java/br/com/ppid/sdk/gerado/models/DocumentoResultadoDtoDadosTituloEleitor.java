package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DocumentoResultadoDtoDadosTituloEleitor implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The numero property
     */
    private DocumentoResultadoDtoDadosTituloEleitorNumero numero;
    /**
     * The secao property
     */
    private DocumentoResultadoDtoDadosTituloEleitorSecao secao;
    /**
     * The zona property
     */
    private DocumentoResultadoDtoDadosTituloEleitorZona zona;
    /**
     * Instantiates a new {@link DocumentoResultadoDtoDadosTituloEleitor} and sets the default values.
     */
    public DocumentoResultadoDtoDadosTituloEleitor() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DocumentoResultadoDtoDadosTituloEleitor}
     */
    @jakarta.annotation.Nonnull
    public static DocumentoResultadoDtoDadosTituloEleitor createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DocumentoResultadoDtoDadosTituloEleitor();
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
        deserializerMap.put("numero", (n) -> { this.setNumero(n.getObjectValue(DocumentoResultadoDtoDadosTituloEleitorNumero::createFromDiscriminatorValue)); });
        deserializerMap.put("secao", (n) -> { this.setSecao(n.getObjectValue(DocumentoResultadoDtoDadosTituloEleitorSecao::createFromDiscriminatorValue)); });
        deserializerMap.put("zona", (n) -> { this.setZona(n.getObjectValue(DocumentoResultadoDtoDadosTituloEleitorZona::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the numero property value. The numero property
     * @return a {@link DocumentoResultadoDtoDadosTituloEleitorNumero}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosTituloEleitorNumero getNumero() {
        return this.numero;
    }
    /**
     * Gets the secao property value. The secao property
     * @return a {@link DocumentoResultadoDtoDadosTituloEleitorSecao}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosTituloEleitorSecao getSecao() {
        return this.secao;
    }
    /**
     * Gets the zona property value. The zona property
     * @return a {@link DocumentoResultadoDtoDadosTituloEleitorZona}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosTituloEleitorZona getZona() {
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
    public void setNumero(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosTituloEleitorNumero value) {
        this.numero = value;
    }
    /**
     * Sets the secao property value. The secao property
     * @param value Value to set for the secao property.
     */
    public void setSecao(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosTituloEleitorSecao value) {
        this.secao = value;
    }
    /**
     * Sets the zona property value. The zona property
     * @param value Value to set for the zona property.
     */
    public void setZona(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosTituloEleitorZona value) {
        this.zona = value;
    }
}
