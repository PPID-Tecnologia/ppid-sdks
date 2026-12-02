package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class BiometricOriginDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Nome da credencial de API; s em `api`.
     */
    private String credencial;
    /**
     * The tipo property
     */
    private BiometricOriginDtoTipo tipo;
    /**
     * Instantiates a new {@link BiometricOriginDto} and sets the default values.
     */
    public BiometricOriginDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link BiometricOriginDto}
     */
    @jakarta.annotation.Nonnull
    public static BiometricOriginDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new BiometricOriginDto();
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
     * Gets the credencial property value. Nome da credencial de API; s em `api`.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCredencial() {
        return this.credencial;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("credencial", (n) -> { this.setCredencial(n.getStringValue()); });
        deserializerMap.put("tipo", (n) -> { this.setTipo(n.getEnumValue(BiometricOriginDtoTipo::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the tipo property value. The tipo property
     * @return a {@link BiometricOriginDtoTipo}
     */
    @jakarta.annotation.Nullable
    public BiometricOriginDtoTipo getTipo() {
        return this.tipo;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("credencial", this.getCredencial());
        writer.writeEnumValue("tipo", this.getTipo());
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
     * Sets the credencial property value. Nome da credencial de API; s em `api`.
     * @param value Value to set for the credencial property.
     */
    public void setCredencial(@jakarta.annotation.Nullable final String value) {
        this.credencial = value;
    }
    /**
     * Sets the tipo property value. The tipo property
     * @param value Value to set for the tipo property.
     */
    public void setTipo(@jakarta.annotation.Nullable final BiometricOriginDtoTipo value) {
        this.tipo = value;
    }
}
