package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoAceiteAproximadaPorIpDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The cidade property
     */
    private String cidade;
    /**
     * The latitude property
     */
    private Double latitude;
    /**
     * The longitude property
     */
    private Double longitude;
    /**
     * The pais property
     */
    private String pais;
    /**
     * The regiao property
     */
    private String regiao;
    /**
     * Instantiates a new {@link CasoAceiteAproximadaPorIpDto} and sets the default values.
     */
    public CasoAceiteAproximadaPorIpDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoAceiteAproximadaPorIpDto}
     */
    @jakarta.annotation.Nonnull
    public static CasoAceiteAproximadaPorIpDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoAceiteAproximadaPorIpDto();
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
     * Gets the cidade property value. The cidade property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCidade() {
        return this.cidade;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("cidade", (n) -> { this.setCidade(n.getStringValue()); });
        deserializerMap.put("latitude", (n) -> { this.setLatitude(n.getDoubleValue()); });
        deserializerMap.put("longitude", (n) -> { this.setLongitude(n.getDoubleValue()); });
        deserializerMap.put("pais", (n) -> { this.setPais(n.getStringValue()); });
        deserializerMap.put("regiao", (n) -> { this.setRegiao(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the latitude property value. The latitude property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getLatitude() {
        return this.latitude;
    }
    /**
     * Gets the longitude property value. The longitude property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getLongitude() {
        return this.longitude;
    }
    /**
     * Gets the pais property value. The pais property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPais() {
        return this.pais;
    }
    /**
     * Gets the regiao property value. The regiao property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getRegiao() {
        return this.regiao;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("cidade", this.getCidade());
        writer.writeDoubleValue("latitude", this.getLatitude());
        writer.writeDoubleValue("longitude", this.getLongitude());
        writer.writeStringValue("pais", this.getPais());
        writer.writeStringValue("regiao", this.getRegiao());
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
     * Sets the cidade property value. The cidade property
     * @param value Value to set for the cidade property.
     */
    public void setCidade(@jakarta.annotation.Nullable final String value) {
        this.cidade = value;
    }
    /**
     * Sets the latitude property value. The latitude property
     * @param value Value to set for the latitude property.
     */
    public void setLatitude(@jakarta.annotation.Nullable final Double value) {
        this.latitude = value;
    }
    /**
     * Sets the longitude property value. The longitude property
     * @param value Value to set for the longitude property.
     */
    public void setLongitude(@jakarta.annotation.Nullable final Double value) {
        this.longitude = value;
    }
    /**
     * Sets the pais property value. The pais property
     * @param value Value to set for the pais property.
     */
    public void setPais(@jakarta.annotation.Nullable final String value) {
        this.pais = value;
    }
    /**
     * Sets the regiao property value. The regiao property
     * @param value Value to set for the regiao property.
     */
    public void setRegiao(@jakarta.annotation.Nullable final String value) {
        this.regiao = value;
    }
}
