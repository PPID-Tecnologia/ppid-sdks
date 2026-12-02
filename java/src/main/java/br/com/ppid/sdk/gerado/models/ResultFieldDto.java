package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.ComposedTypeWrapper;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ResultFieldDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The field property
     */
    private String field;
    /**
     * The status property
     */
    private ResultFieldDtoStatus status;
    /**
     * Valor do campo, s em `present`: texto, nmero, booleano, dinheiro exato, registro ou lista (de escalares ou registros)
     */
    private ResultFieldDtoValue value;
    /**
     * Instantiates a new {@link ResultFieldDto} and sets the default values.
     */
    public ResultFieldDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ResultFieldDto}
     */
    @jakarta.annotation.Nonnull
    public static ResultFieldDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ResultFieldDto();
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
     * Gets the field property value. The field property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getField() {
        return this.field;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("field", (n) -> { this.setField(n.getStringValue()); });
        deserializerMap.put("status", (n) -> { this.setStatus(n.getEnumValue(ResultFieldDtoStatus::forValue)); });
        deserializerMap.put("value", (n) -> { this.setValue(n.getObjectValue(ResultFieldDtoValue::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the status property value. The status property
     * @return a {@link ResultFieldDtoStatus}
     */
    @jakarta.annotation.Nullable
    public ResultFieldDtoStatus getStatus() {
        return this.status;
    }
    /**
     * Gets the value property value. Valor do campo, s em `present`: texto, nmero, booleano, dinheiro exato, registro ou lista (de escalares ou registros)
     * @return a {@link ResultFieldDtoValue}
     */
    @jakarta.annotation.Nullable
    public ResultFieldDtoValue getValue() {
        return this.value;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("field", this.getField());
        writer.writeEnumValue("status", this.getStatus());
        writer.writeObjectValue("value", this.getValue());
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
     * Sets the field property value. The field property
     * @param value Value to set for the field property.
     */
    public void setField(@jakarta.annotation.Nullable final String value) {
        this.field = value;
    }
    /**
     * Sets the status property value. The status property
     * @param value Value to set for the status property.
     */
    public void setStatus(@jakarta.annotation.Nullable final ResultFieldDtoStatus value) {
        this.status = value;
    }
    /**
     * Sets the value property value. Valor do campo, s em `present`: texto, nmero, booleano, dinheiro exato, registro ou lista (de escalares ou registros)
     * @param value Value to set for the value property.
     */
    public void setValue(@jakarta.annotation.Nullable final ResultFieldDtoValue value) {
        this.value = value;
    }
    /**
     * Composed type wrapper for classes {@link Boolean}, {@link Double}, {@link ResultFieldDtoValueMember1}, {@link ResultFieldDtoValueMember2}, {@link ResultFieldDtoValueMember3}, {@link String}
     */
    @jakarta.annotation.Generated("com.microsoft.kiota")
    public static class ResultFieldDtoValue implements ComposedTypeWrapper, Parsable {
        /**
         * Composed type representation for type {@link Boolean}
         */
        private Boolean booleanEscaped;
        /**
         * Composed type representation for type {@link Double}
         */
        private Double doubleEscaped;
        /**
         * Composed type representation for type {@link ResultFieldDtoValueMember1}
         */
        private ResultFieldDtoValueMember1 resultFieldDtoValueMember1;
        /**
         * Composed type representation for type {@link ResultFieldDtoValueMember2}
         */
        private ResultFieldDtoValueMember2 resultFieldDtoValueMember2;
        /**
         * Composed type representation for type {@link ResultFieldDtoValueMember3}
         */
        private ResultFieldDtoValueMember3 resultFieldDtoValueMember3;
        /**
         * Composed type representation for type {@link String}
         */
        private String string;
        /**
         * Creates a new instance of the appropriate class based on discriminator value
         * @param parseNode The parse node to use to read the discriminator value and create the object
         * @return a {@link ResultFieldDtoValue}
         */
        @jakarta.annotation.Nonnull
        public static ResultFieldDtoValue createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
            Objects.requireNonNull(parseNode);
            final ResultFieldDtoValue result = new ResultFieldDtoValue();
            final ParseNode mappingValueNode = parseNode.getChildNode("");
            if (mappingValueNode != null) {
                final String mappingValue = mappingValueNode.getStringValue();
            }
            if (parseNode.getBooleanValue() != null) {
                result.setBoolean(parseNode.getBooleanValue());
            } else if (parseNode.getDoubleValue() != null) {
                result.setDouble(parseNode.getDoubleValue());
            } else if (parseNode.getStringValue() != null) {
                result.setString(parseNode.getStringValue());
            }
            return result;
        }
        /**
         * Gets the boolean property value. Composed type representation for type {@link Boolean}
         * @return a {@link Boolean}
         */
        @jakarta.annotation.Nullable
        public Boolean getBoolean() {
            return this.booleanEscaped;
        }
        /**
         * Gets the double property value. Composed type representation for type {@link Double}
         * @return a {@link Double}
         */
        @jakarta.annotation.Nullable
        public Double getDouble() {
            return this.doubleEscaped;
        }
        /**
         * The deserialization information for the current model
         * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
         */
        @jakarta.annotation.Nonnull
        public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
            if (this.getResultFieldDtoValueMember1() != null) {
                return this.getResultFieldDtoValueMember1().getFieldDeserializers();
            } else if (this.getResultFieldDtoValueMember2() != null) {
                return this.getResultFieldDtoValueMember2().getFieldDeserializers();
            } else if (this.getResultFieldDtoValueMember3() != null) {
                return this.getResultFieldDtoValueMember3().getFieldDeserializers();
            }
            return new HashMap<String, java.util.function.Consumer<ParseNode>>();
        }
        /**
         * Gets the ResultFieldDto_valueMember1 property value. Composed type representation for type {@link ResultFieldDtoValueMember1}
         * @return a {@link ResultFieldDtoValueMember1}
         */
        @jakarta.annotation.Nullable
        public ResultFieldDtoValueMember1 getResultFieldDtoValueMember1() {
            return this.resultFieldDtoValueMember1;
        }
        /**
         * Gets the ResultFieldDto_valueMember2 property value. Composed type representation for type {@link ResultFieldDtoValueMember2}
         * @return a {@link ResultFieldDtoValueMember2}
         */
        @jakarta.annotation.Nullable
        public ResultFieldDtoValueMember2 getResultFieldDtoValueMember2() {
            return this.resultFieldDtoValueMember2;
        }
        /**
         * Gets the ResultFieldDto_valueMember3 property value. Composed type representation for type {@link ResultFieldDtoValueMember3}
         * @return a {@link ResultFieldDtoValueMember3}
         */
        @jakarta.annotation.Nullable
        public ResultFieldDtoValueMember3 getResultFieldDtoValueMember3() {
            return this.resultFieldDtoValueMember3;
        }
        /**
         * Gets the string property value. Composed type representation for type {@link String}
         * @return a {@link String}
         */
        @jakarta.annotation.Nullable
        public String getString() {
            return this.string;
        }
        /**
         * Serializes information the current object
         * @param writer Serialization writer to use to serialize this model
         */
        public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
            Objects.requireNonNull(writer);
            if (this.getResultFieldDtoValueMember1() != null) {
                writer.writeObjectValue(null, this.getResultFieldDtoValueMember1());
            } else if (this.getResultFieldDtoValueMember2() != null) {
                writer.writeObjectValue(null, this.getResultFieldDtoValueMember2());
            } else if (this.getResultFieldDtoValueMember3() != null) {
                writer.writeObjectValue(null, this.getResultFieldDtoValueMember3());
            } else if (this.getBoolean() != null) {
                writer.writeBooleanValue(null, this.getBoolean());
            } else if (this.getDouble() != null) {
                writer.writeDoubleValue(null, this.getDouble());
            } else if (this.getString() != null) {
                writer.writeStringValue(null, this.getString());
            }
        }
        /**
         * Sets the boolean property value. Composed type representation for type {@link Boolean}
         * @param value Value to set for the boolean property.
         */
        public void setBoolean(@jakarta.annotation.Nullable final Boolean value) {
            this.booleanEscaped = value;
        }
        /**
         * Sets the double property value. Composed type representation for type {@link Double}
         * @param value Value to set for the double property.
         */
        public void setDouble(@jakarta.annotation.Nullable final Double value) {
            this.doubleEscaped = value;
        }
        /**
         * Sets the ResultFieldDto_valueMember1 property value. Composed type representation for type {@link ResultFieldDtoValueMember1}
         * @param value Value to set for the ResultFieldDto_valueMember1 property.
         */
        public void setResultFieldDtoValueMember1(@jakarta.annotation.Nullable final ResultFieldDtoValueMember1 value) {
            this.resultFieldDtoValueMember1 = value;
        }
        /**
         * Sets the ResultFieldDto_valueMember2 property value. Composed type representation for type {@link ResultFieldDtoValueMember2}
         * @param value Value to set for the ResultFieldDto_valueMember2 property.
         */
        public void setResultFieldDtoValueMember2(@jakarta.annotation.Nullable final ResultFieldDtoValueMember2 value) {
            this.resultFieldDtoValueMember2 = value;
        }
        /**
         * Sets the ResultFieldDto_valueMember3 property value. Composed type representation for type {@link ResultFieldDtoValueMember3}
         * @param value Value to set for the ResultFieldDto_valueMember3 property.
         */
        public void setResultFieldDtoValueMember3(@jakarta.annotation.Nullable final ResultFieldDtoValueMember3 value) {
            this.resultFieldDtoValueMember3 = value;
        }
        /**
         * Sets the string property value. Composed type representation for type {@link String}
         * @param value Value to set for the string property.
         */
        public void setString(@jakarta.annotation.Nullable final String value) {
            this.string = value;
        }
    }
}
