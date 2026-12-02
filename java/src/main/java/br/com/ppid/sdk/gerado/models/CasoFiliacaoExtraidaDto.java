package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoFiliacaoExtraidaDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The mae property
     */
    private String mae;
    /**
     * The pai property
     */
    private String pai;
    /**
     * Instantiates a new {@link CasoFiliacaoExtraidaDto} and sets the default values.
     */
    public CasoFiliacaoExtraidaDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoFiliacaoExtraidaDto}
     */
    @jakarta.annotation.Nonnull
    public static CasoFiliacaoExtraidaDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoFiliacaoExtraidaDto();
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
        deserializerMap.put("mae", (n) -> { this.setMae(n.getStringValue()); });
        deserializerMap.put("pai", (n) -> { this.setPai(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the mae property value. The mae property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMae() {
        return this.mae;
    }
    /**
     * Gets the pai property value. The pai property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPai() {
        return this.pai;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("mae", this.getMae());
        writer.writeStringValue("pai", this.getPai());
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
     * Sets the mae property value. The mae property
     * @param value Value to set for the mae property.
     */
    public void setMae(@jakarta.annotation.Nullable final String value) {
        this.mae = value;
    }
    /**
     * Sets the pai property value. The pai property
     * @param value Value to set for the pai property.
     */
    public void setPai(@jakarta.annotation.Nullable final String value) {
        this.pai = value;
    }
}
