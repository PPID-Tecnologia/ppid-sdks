package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoLeituraDocumentoDtoDadosRg implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The dataExpedicao property
     */
    private CasoLeituraDocumentoDtoDadosRgDataExpedicao dataExpedicao;
    /**
     * The numero property
     */
    private CasoLeituraDocumentoDtoDadosRgNumero numero;
    /**
     * The orgaoEmissor property
     */
    private CasoLeituraDocumentoDtoDadosRgOrgaoEmissor orgaoEmissor;
    /**
     * The uf property
     */
    private CasoLeituraDocumentoDtoDadosRgUf uf;
    /**
     * Instantiates a new {@link CasoLeituraDocumentoDtoDadosRg} and sets the default values.
     */
    public CasoLeituraDocumentoDtoDadosRg() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoLeituraDocumentoDtoDadosRg}
     */
    @jakarta.annotation.Nonnull
    public static CasoLeituraDocumentoDtoDadosRg createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoLeituraDocumentoDtoDadosRg();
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
     * Gets the dataExpedicao property value. The dataExpedicao property
     * @return a {@link CasoLeituraDocumentoDtoDadosRgDataExpedicao}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDadosRgDataExpedicao getDataExpedicao() {
        return this.dataExpedicao;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("dataExpedicao", (n) -> { this.setDataExpedicao(n.getObjectValue(CasoLeituraDocumentoDtoDadosRgDataExpedicao::createFromDiscriminatorValue)); });
        deserializerMap.put("numero", (n) -> { this.setNumero(n.getObjectValue(CasoLeituraDocumentoDtoDadosRgNumero::createFromDiscriminatorValue)); });
        deserializerMap.put("orgaoEmissor", (n) -> { this.setOrgaoEmissor(n.getObjectValue(CasoLeituraDocumentoDtoDadosRgOrgaoEmissor::createFromDiscriminatorValue)); });
        deserializerMap.put("uf", (n) -> { this.setUf(n.getObjectValue(CasoLeituraDocumentoDtoDadosRgUf::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the numero property value. The numero property
     * @return a {@link CasoLeituraDocumentoDtoDadosRgNumero}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDadosRgNumero getNumero() {
        return this.numero;
    }
    /**
     * Gets the orgaoEmissor property value. The orgaoEmissor property
     * @return a {@link CasoLeituraDocumentoDtoDadosRgOrgaoEmissor}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDadosRgOrgaoEmissor getOrgaoEmissor() {
        return this.orgaoEmissor;
    }
    /**
     * Gets the uf property value. The uf property
     * @return a {@link CasoLeituraDocumentoDtoDadosRgUf}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDadosRgUf getUf() {
        return this.uf;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("dataExpedicao", this.getDataExpedicao());
        writer.writeObjectValue("numero", this.getNumero());
        writer.writeObjectValue("orgaoEmissor", this.getOrgaoEmissor());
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
     * Sets the dataExpedicao property value. The dataExpedicao property
     * @param value Value to set for the dataExpedicao property.
     */
    public void setDataExpedicao(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDadosRgDataExpedicao value) {
        this.dataExpedicao = value;
    }
    /**
     * Sets the numero property value. The numero property
     * @param value Value to set for the numero property.
     */
    public void setNumero(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDadosRgNumero value) {
        this.numero = value;
    }
    /**
     * Sets the orgaoEmissor property value. The orgaoEmissor property
     * @param value Value to set for the orgaoEmissor property.
     */
    public void setOrgaoEmissor(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDadosRgOrgaoEmissor value) {
        this.orgaoEmissor = value;
    }
    /**
     * Sets the uf property value. The uf property
     * @param value Value to set for the uf property.
     */
    public void setUf(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDadosRgUf value) {
        this.uf = value;
    }
}
