package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoRgExtraidoDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The numero property
     */
    private String numero;
    /**
     * The orgaoEmissor property
     */
    private String orgaoEmissor;
    /**
     * The uf property
     */
    private String uf;
    /**
     * Instantiates a new {@link CasoRgExtraidoDto} and sets the default values.
     */
    public CasoRgExtraidoDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoRgExtraidoDto}
     */
    @jakarta.annotation.Nonnull
    public static CasoRgExtraidoDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoRgExtraidoDto();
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
        deserializerMap.put("numero", (n) -> { this.setNumero(n.getStringValue()); });
        deserializerMap.put("orgaoEmissor", (n) -> { this.setOrgaoEmissor(n.getStringValue()); });
        deserializerMap.put("uf", (n) -> { this.setUf(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the numero property value. The numero property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNumero() {
        return this.numero;
    }
    /**
     * Gets the orgaoEmissor property value. The orgaoEmissor property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getOrgaoEmissor() {
        return this.orgaoEmissor;
    }
    /**
     * Gets the uf property value. The uf property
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
        writer.writeStringValue("numero", this.getNumero());
        writer.writeStringValue("orgaoEmissor", this.getOrgaoEmissor());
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
     * Sets the numero property value. The numero property
     * @param value Value to set for the numero property.
     */
    public void setNumero(@jakarta.annotation.Nullable final String value) {
        this.numero = value;
    }
    /**
     * Sets the orgaoEmissor property value. The orgaoEmissor property
     * @param value Value to set for the orgaoEmissor property.
     */
    public void setOrgaoEmissor(@jakarta.annotation.Nullable final String value) {
        this.orgaoEmissor = value;
    }
    /**
     * Sets the uf property value. The uf property
     * @param value Value to set for the uf property.
     */
    public void setUf(@jakarta.annotation.Nullable final String value) {
        this.uf = value;
    }
}
