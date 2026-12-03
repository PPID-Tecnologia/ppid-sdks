package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class FieldErrorDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The code property
     */
    private String code;
    /**
     * The detail property
     */
    private String detail;
    /**
     * Parmetro de query ou path
     */
    private String parameter;
    /**
     * JSON Pointer (RFC 6901) no corpo
     */
    private String pointer;
    /**
     * Instantiates a new {@link FieldErrorDto} and sets the default values.
     */
    public FieldErrorDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link FieldErrorDto}
     */
    @jakarta.annotation.Nonnull
    public static FieldErrorDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new FieldErrorDto();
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
     * Gets the code property value. The code property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCode() {
        return this.code;
    }
    /**
     * Gets the detail property value. The detail property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDetail() {
        return this.detail;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("code", (n) -> { this.setCode(n.getStringValue()); });
        deserializerMap.put("detail", (n) -> { this.setDetail(n.getStringValue()); });
        deserializerMap.put("parameter", (n) -> { this.setParameter(n.getStringValue()); });
        deserializerMap.put("pointer", (n) -> { this.setPointer(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the parameter property value. Parmetro de query ou path
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getParameter() {
        return this.parameter;
    }
    /**
     * Gets the pointer property value. JSON Pointer (RFC 6901) no corpo
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPointer() {
        return this.pointer;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("code", this.getCode());
        writer.writeStringValue("detail", this.getDetail());
        writer.writeStringValue("parameter", this.getParameter());
        writer.writeStringValue("pointer", this.getPointer());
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
     * Sets the code property value. The code property
     * @param value Value to set for the code property.
     */
    public void setCode(@jakarta.annotation.Nullable final String value) {
        this.code = value;
    }
    /**
     * Sets the detail property value. The detail property
     * @param value Value to set for the detail property.
     */
    public void setDetail(@jakarta.annotation.Nullable final String value) {
        this.detail = value;
    }
    /**
     * Sets the parameter property value. Parmetro de query ou path
     * @param value Value to set for the parameter property.
     */
    public void setParameter(@jakarta.annotation.Nullable final String value) {
        this.parameter = value;
    }
    /**
     * Sets the pointer property value. JSON Pointer (RFC 6901) no corpo
     * @param value Value to set for the pointer property.
     */
    public void setPointer(@jakarta.annotation.Nullable final String value) {
        this.pointer = value;
    }
}
