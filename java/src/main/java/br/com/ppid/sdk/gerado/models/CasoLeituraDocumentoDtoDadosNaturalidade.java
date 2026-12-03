package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoLeituraDocumentoDtoDadosNaturalidade implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The municipio property
     */
    private CasoLeituraDocumentoDtoDadosNaturalidadeMunicipio municipio;
    /**
     * The uf property
     */
    private CasoLeituraDocumentoDtoDadosNaturalidadeUf uf;
    /**
     * Instantiates a new {@link CasoLeituraDocumentoDtoDadosNaturalidade} and sets the default values.
     */
    public CasoLeituraDocumentoDtoDadosNaturalidade() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoLeituraDocumentoDtoDadosNaturalidade}
     */
    @jakarta.annotation.Nonnull
    public static CasoLeituraDocumentoDtoDadosNaturalidade createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoLeituraDocumentoDtoDadosNaturalidade();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("municipio", (n) -> { this.setMunicipio(n.getObjectValue(CasoLeituraDocumentoDtoDadosNaturalidadeMunicipio::createFromDiscriminatorValue)); });
        deserializerMap.put("uf", (n) -> { this.setUf(n.getObjectValue(CasoLeituraDocumentoDtoDadosNaturalidadeUf::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the municipio property value. The municipio property
     * @return a {@link CasoLeituraDocumentoDtoDadosNaturalidadeMunicipio}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDadosNaturalidadeMunicipio getMunicipio() {
        return this.municipio;
    }
    /**
     * Gets the uf property value. The uf property
     * @return a {@link CasoLeituraDocumentoDtoDadosNaturalidadeUf}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDadosNaturalidadeUf getUf() {
        return this.uf;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("municipio", this.getMunicipio());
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
     * Sets the municipio property value. The municipio property
     * @param value Value to set for the municipio property.
     */
    public void setMunicipio(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDadosNaturalidadeMunicipio value) {
        this.municipio = value;
    }
    /**
     * Sets the uf property value. The uf property
     * @param value Value to set for the uf property.
     */
    public void setUf(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDadosNaturalidadeUf value) {
        this.uf = value;
    }
}
