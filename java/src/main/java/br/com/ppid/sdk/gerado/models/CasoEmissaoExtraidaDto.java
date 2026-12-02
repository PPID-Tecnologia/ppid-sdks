package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoEmissaoExtraidaDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Data civil `AAAA-MM-DD`, sem zona.
     */
    private String data;
    /**
     * The local property
     */
    private String local;
    /**
     * rgo emissor, quando o documento  o prprio RG.
     */
    private String orgao;
    /**
     * UF emissora do documento.
     */
    private String uf;
    /**
     * Instantiates a new {@link CasoEmissaoExtraidaDto} and sets the default values.
     */
    public CasoEmissaoExtraidaDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoEmissaoExtraidaDto}
     */
    @jakarta.annotation.Nonnull
    public static CasoEmissaoExtraidaDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoEmissaoExtraidaDto();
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
     * Gets the data property value. Data civil `AAAA-MM-DD`, sem zona.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getData() {
        return this.data;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("data", (n) -> { this.setData(n.getStringValue()); });
        deserializerMap.put("local", (n) -> { this.setLocal(n.getStringValue()); });
        deserializerMap.put("orgao", (n) -> { this.setOrgao(n.getStringValue()); });
        deserializerMap.put("uf", (n) -> { this.setUf(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the local property value. The local property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLocal() {
        return this.local;
    }
    /**
     * Gets the orgao property value. rgo emissor, quando o documento  o prprio RG.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOrgao() {
        return this.orgao;
    }
    /**
     * Gets the uf property value. UF emissora do documento.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUf() {
        return this.uf;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("data", this.getData());
        writer.writeStringValue("local", this.getLocal());
        writer.writeStringValue("orgao", this.getOrgao());
        writer.writeStringValue("uf", this.getUf());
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
     * Sets the data property value. Data civil `AAAA-MM-DD`, sem zona.
     * @param value Value to set for the data property.
     */
    public void setData(@jakarta.annotation.Nullable final String value) {
        this.data = value;
    }
    /**
     * Sets the local property value. The local property
     * @param value Value to set for the local property.
     */
    public void setLocal(@jakarta.annotation.Nullable final String value) {
        this.local = value;
    }
    /**
     * Sets the orgao property value. rgo emissor, quando o documento  o prprio RG.
     * @param value Value to set for the orgao property.
     */
    public void setOrgao(@jakarta.annotation.Nullable final String value) {
        this.orgao = value;
    }
    /**
     * Sets the uf property value. UF emissora do documento.
     * @param value Value to set for the uf property.
     */
    public void setUf(@jakarta.annotation.Nullable final String value) {
        this.uf = value;
    }
}
