package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoLeituraDocumentoDtoDadosCtps implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The numero property
     */
    private CasoLeituraDocumentoDtoDadosCtpsNumero numero;
    /**
     * The serie property
     */
    private CasoLeituraDocumentoDtoDadosCtpsSerie serie;
    /**
     * The uf property
     */
    private CasoLeituraDocumentoDtoDadosCtpsUf uf;
    /**
     * Instantiates a new {@link CasoLeituraDocumentoDtoDadosCtps} and sets the default values.
     */
    public CasoLeituraDocumentoDtoDadosCtps() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoLeituraDocumentoDtoDadosCtps}
     */
    @jakarta.annotation.Nonnull
    public static CasoLeituraDocumentoDtoDadosCtps createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoLeituraDocumentoDtoDadosCtps();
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
        deserializerMap.put("numero", (n) -> { this.setNumero(n.getObjectValue(CasoLeituraDocumentoDtoDadosCtpsNumero::createFromDiscriminatorValue)); });
        deserializerMap.put("serie", (n) -> { this.setSerie(n.getObjectValue(CasoLeituraDocumentoDtoDadosCtpsSerie::createFromDiscriminatorValue)); });
        deserializerMap.put("uf", (n) -> { this.setUf(n.getObjectValue(CasoLeituraDocumentoDtoDadosCtpsUf::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the numero property value. The numero property
     * @return a {@link CasoLeituraDocumentoDtoDadosCtpsNumero}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDadosCtpsNumero getNumero() {
        return this.numero;
    }
    /**
     * Gets the serie property value. The serie property
     * @return a {@link CasoLeituraDocumentoDtoDadosCtpsSerie}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDadosCtpsSerie getSerie() {
        return this.serie;
    }
    /**
     * Gets the uf property value. The uf property
     * @return a {@link CasoLeituraDocumentoDtoDadosCtpsUf}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDadosCtpsUf getUf() {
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
    public void setNumero(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDadosCtpsNumero value) {
        this.numero = value;
    }
    /**
     * Sets the serie property value. The serie property
     * @param value Value to set for the serie property.
     */
    public void setSerie(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDadosCtpsSerie value) {
        this.serie = value;
    }
    /**
     * Sets the uf property value. The uf property
     * @param value Value to set for the uf property.
     */
    public void setUf(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDadosCtpsUf value) {
        this.uf = value;
    }
}
