package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DocumentoConsultaConcluidaDtoDadosCtps implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The numero property
     */
    private DocumentoConsultaConcluidaDtoDadosCtpsNumero numero;
    /**
     * The serie property
     */
    private DocumentoConsultaConcluidaDtoDadosCtpsSerie serie;
    /**
     * The uf property
     */
    private DocumentoConsultaConcluidaDtoDadosCtpsUf uf;
    /**
     * Instantiates a new {@link DocumentoConsultaConcluidaDtoDadosCtps} and sets the default values.
     */
    public DocumentoConsultaConcluidaDtoDadosCtps() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DocumentoConsultaConcluidaDtoDadosCtps}
     */
    @jakarta.annotation.Nonnull
    public static DocumentoConsultaConcluidaDtoDadosCtps createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DocumentoConsultaConcluidaDtoDadosCtps();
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
        deserializerMap.put("numero", (n) -> { this.setNumero(n.getObjectValue(DocumentoConsultaConcluidaDtoDadosCtpsNumero::createFromDiscriminatorValue)); });
        deserializerMap.put("serie", (n) -> { this.setSerie(n.getObjectValue(DocumentoConsultaConcluidaDtoDadosCtpsSerie::createFromDiscriminatorValue)); });
        deserializerMap.put("uf", (n) -> { this.setUf(n.getObjectValue(DocumentoConsultaConcluidaDtoDadosCtpsUf::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the numero property value. The numero property
     * @return a {@link DocumentoConsultaConcluidaDtoDadosCtpsNumero}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaConcluidaDtoDadosCtpsNumero getNumero() {
        return this.numero;
    }
    /**
     * Gets the serie property value. The serie property
     * @return a {@link DocumentoConsultaConcluidaDtoDadosCtpsSerie}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaConcluidaDtoDadosCtpsSerie getSerie() {
        return this.serie;
    }
    /**
     * Gets the uf property value. The uf property
     * @return a {@link DocumentoConsultaConcluidaDtoDadosCtpsUf}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaConcluidaDtoDadosCtpsUf getUf() {
        return this.uf;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("numero", this.getNumero());
        writer.writeObjectValue("serie", this.getSerie());
        writer.writeObjectValue("uf", this.getUf());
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
    public void setNumero(@jakarta.annotation.Nullable final DocumentoConsultaConcluidaDtoDadosCtpsNumero value) {
        this.numero = value;
    }
    /**
     * Sets the serie property value. The serie property
     * @param value Value to set for the serie property.
     */
    public void setSerie(@jakarta.annotation.Nullable final DocumentoConsultaConcluidaDtoDadosCtpsSerie value) {
        this.serie = value;
    }
    /**
     * Sets the uf property value. The uf property
     * @param value Value to set for the uf property.
     */
    public void setUf(@jakarta.annotation.Nullable final DocumentoConsultaConcluidaDtoDadosCtpsUf value) {
        this.uf = value;
    }
}
