package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.ApiException;
import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ValidationProblemDto extends ApiException implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Cdigo estvel (enumerao aberta)
     */
    private String code;
    /**
     * Mesmo valor do cabealho x-correlation-id
     */
    private String correlationId;
    /**
     * Texto seguro e legvel, sem dado interno; pode variar. O que  fixo  o `title`
     */
    private String detail;
    /**
     * The errors property
     */
    private java.util.List<FieldErrorDto> errors;
    /**
     * Identificador pblico do recurso, quando aplicvel
     */
    private String instance;
    /**
     * Repetir a mesma requisio  seguro
     */
    private Boolean retryable;
    /**
     * The status property
     */
    private Double status;
    /**
     * Fixo por cdigo
     */
    private String title;
    /**
     * Presente quando a lista de erros foi limitada
     */
    private Boolean truncated;
    /**
     * The type property
     */
    private String type;
    /**
     * Instantiates a new {@link ValidationProblemDto} and sets the default values.
     */
    public ValidationProblemDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ValidationProblemDto}
     */
    @jakarta.annotation.Nonnull
    public static ValidationProblemDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ValidationProblemDto();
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
     * Gets the code property value. Cdigo estvel (enumerao aberta)
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCode() {
        return this.code;
    }
    /**
     * Gets the correlationId property value. Mesmo valor do cabealho x-correlation-id
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCorrelationId() {
        return this.correlationId;
    }
    /**
     * Gets the detail property value. Texto seguro e legvel, sem dado interno; pode variar. O que  fixo  o `title`
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDetail() {
        return this.detail;
    }
    /**
     * Gets the errors property value. The errors property
     * @return a {@link java.util.List<FieldErrorDto>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<FieldErrorDto> getErrors() {
        return this.errors;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(10);
        deserializerMap.put("code", (n) -> { this.setCode(n.getStringValue()); });
        deserializerMap.put("correlationId", (n) -> { this.setCorrelationId(n.getStringValue()); });
        deserializerMap.put("detail", (n) -> { this.setDetail(n.getStringValue()); });
        deserializerMap.put("errors", (n) -> { this.setErrors(n.getCollectionOfObjectValues(FieldErrorDto::createFromDiscriminatorValue)); });
        deserializerMap.put("instance", (n) -> { this.setInstance(n.getStringValue()); });
        deserializerMap.put("retryable", (n) -> { this.setRetryable(n.getBooleanValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getDoubleValue()); });
        deserializerMap.put("title", (n) -> { this.setTitle(n.getStringValue()); });
        deserializerMap.put("truncated", (n) -> { this.setTruncated(n.getBooleanValue()); });
        deserializerMap.put("type", (n) -> { this.setType(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the instance property value. Identificador pblico do recurso, quando aplicvel
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getInstance() {
        return this.instance;
    }
    /**
     * The primary error message.
     * @return a {@link String}
     */
    @jakarta.annotation.Nonnull
    @Override
    public String getMessage() {
        return super.getMessage();
    }
    /**
     * Gets the retryable property value. Repetir a mesma requisio  seguro
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getRetryable() {
        return this.retryable;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getStatus() {
        return this.status;
    }
    /**
     * Gets the title property value. Fixo por cdigo
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTitle() {
        return this.title;
    }
    /**
     * Gets the truncated property value. Presente quando a lista de erros foi limitada
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getTruncated() {
        return this.truncated;
    }
    /**
     * Gets the type property value. The type property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getType() {
        return this.type;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("code", this.getCode());
        writer.writeStringValue("correlationId", this.getCorrelationId());
        writer.writeStringValue("detail", this.getDetail());
        writer.writeCollectionOfObjectValues("errors", this.getErrors());
        writer.writeStringValue("instance", this.getInstance());
        writer.writeBooleanValue("retryable", this.getRetryable());
        writer.writeDoubleValue("status", this.getStatus());
        writer.writeStringValue("title", this.getTitle());
        writer.writeBooleanValue("truncated", this.getTruncated());
        writer.writeStringValue("type", this.getType());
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
     * Sets the code property value. Cdigo estvel (enumerao aberta)
     * @param value Value to set for the code property.
     */
    public void setCode(@jakarta.annotation.Nullable final String value) {
        this.code = value;
    }
    /**
     * Sets the correlationId property value. Mesmo valor do cabealho x-correlation-id
     * @param value Value to set for the correlationId property.
     */
    public void setCorrelationId(@jakarta.annotation.Nullable final String value) {
        this.correlationId = value;
    }
    /**
     * Sets the detail property value. Texto seguro e legvel, sem dado interno; pode variar. O que  fixo  o `title`
     * @param value Value to set for the detail property.
     */
    public void setDetail(@jakarta.annotation.Nullable final String value) {
        this.detail = value;
    }
    /**
     * Sets the errors property value. The errors property
     * @param value Value to set for the errors property.
     */
    public void setErrors(@jakarta.annotation.Nullable final java.util.List<FieldErrorDto> value) {
        this.errors = value;
    }
    /**
     * Sets the instance property value. Identificador pblico do recurso, quando aplicvel
     * @param value Value to set for the instance property.
     */
    public void setInstance(@jakarta.annotation.Nullable final String value) {
        this.instance = value;
    }
    /**
     * Sets the retryable property value. Repetir a mesma requisio  seguro
     * @param value Value to set for the retryable property.
     */
    public void setRetryable(@jakarta.annotation.Nullable final Boolean value) {
        this.retryable = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final Double value) {
        this.status = value;
    }
    /**
     * Sets the title property value. Fixo por cdigo
     * @param value Value to set for the title property.
     */
    public void setTitle(@jakarta.annotation.Nullable final String value) {
        this.title = value;
    }
    /**
     * Sets the truncated property value. Presente quando a lista de erros foi limitada
     * @param value Value to set for the truncated property.
     */
    public void setTruncated(@jakarta.annotation.Nullable final Boolean value) {
        this.truncated = value;
    }
    /**
     * Sets the type property value. The type property
     * @param value Value to set for the type property.
     */
    public void setType(@jakarta.annotation.Nullable final String value) {
        this.type = value;
    }
}
