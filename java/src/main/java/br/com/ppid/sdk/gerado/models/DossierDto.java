package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DossierDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The admittedAt property
     */
    private String admittedAt;
    /**
     * Pedido de cancelamento.
     */
    private String cancelRequestedAt;
    /**
     * Prazo absoluto da execuo: admisso + 120 s, ou at 10 min no produto de longa durao.
     */
    private String deadline;
    /**
     * Despacho ao fornecedor.
     */
    private String dispatchedAt;
    /**
     * The id property
     */
    private String id;
    /**
     * The offer property
     */
    private DossierOfferDto offer;
    /**
     * Desfecho assentado pelo DataCore; `null` enquanto no assentada.
     */
    private DossierDtoOutcome outcome;
    /**
     * The product property
     */
    private DossierVersionRefDto product;
    /**
     * Resultado consultvel em `GET /v1/dossie-resultados/{id}` (cancelado nunca tem).
     */
    private Boolean resultAvailable;
    /**
     * Assentamento no DataCore.
     */
    private String settledAt;
    /**
     * Estado atual (num replay, o de agora  no o da primeira resposta).
     */
    private DossierDtoState state;
    /**
     * Instantiates a new {@link DossierDto} and sets the default values.
     */
    public DossierDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DossierDto}
     */
    @jakarta.annotation.Nonnull
    public static DossierDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DossierDto();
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
     * Gets the admittedAt property value. The admittedAt property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAdmittedAt() {
        return this.admittedAt;
    }
    /**
     * Gets the cancelRequestedAt property value. Pedido de cancelamento.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCancelRequestedAt() {
        return this.cancelRequestedAt;
    }
    /**
     * Gets the deadline property value. Prazo absoluto da execuo: admisso + 120 s, ou at 10 min no produto de longa durao.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDeadline() {
        return this.deadline;
    }
    /**
     * Gets the dispatchedAt property value. Despacho ao fornecedor.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDispatchedAt() {
        return this.dispatchedAt;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(11);
        deserializerMap.put("admittedAt", (n) -> { this.setAdmittedAt(n.getStringValue()); });
        deserializerMap.put("cancelRequestedAt", (n) -> { this.setCancelRequestedAt(n.getStringValue()); });
        deserializerMap.put("deadline", (n) -> { this.setDeadline(n.getStringValue()); });
        deserializerMap.put("dispatchedAt", (n) -> { this.setDispatchedAt(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("offer", (n) -> { this.setOffer(n.getObjectValue(DossierOfferDto::createFromDiscriminatorValue)); });
        deserializerMap.put("outcome", (n) -> { this.setOutcome(n.getEnumValue(DossierDtoOutcome::forValue)); });
        deserializerMap.put("product", (n) -> { this.setProduct(n.getObjectValue(DossierVersionRefDto::createFromDiscriminatorValue)); });
        deserializerMap.put("resultAvailable", (n) -> { this.setResultAvailable(n.getBooleanValue()); });
        deserializerMap.put("settledAt", (n) -> { this.setSettledAt(n.getStringValue()); });
        deserializerMap.put("state", (n) -> { this.setState(n.getEnumValue(DossierDtoState::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the id property value. The id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the offer property value. The offer property
     * @return a {@link DossierOfferDto}
     */
    @jakarta.annotation.Nullable
    public DossierOfferDto getOffer() {
        return this.offer;
    }
    /**
     * Gets the outcome property value. Desfecho assentado pelo DataCore; `null` enquanto no assentada.
     * @return a {@link DossierDtoOutcome}
     */
    @jakarta.annotation.Nullable
    public DossierDtoOutcome getOutcome() {
        return this.outcome;
    }
    /**
     * Gets the product property value. The product property
     * @return a {@link DossierVersionRefDto}
     */
    @jakarta.annotation.Nullable
    public DossierVersionRefDto getProduct() {
        return this.product;
    }
    /**
     * Gets the resultAvailable property value. Resultado consultvel em `GET /v1/dossie-resultados/{id}` (cancelado nunca tem).
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getResultAvailable() {
        return this.resultAvailable;
    }
    /**
     * Gets the settledAt property value. Assentamento no DataCore.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSettledAt() {
        return this.settledAt;
    }
    /**
     * Gets the state property value. Estado atual (num replay, o de agora  no o da primeira resposta).
     * @return a {@link DossierDtoState}
     */
    @jakarta.annotation.Nullable
    public DossierDtoState getState() {
        return this.state;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("admittedAt", this.getAdmittedAt());
        writer.writeStringValue("cancelRequestedAt", this.getCancelRequestedAt());
        writer.writeStringValue("deadline", this.getDeadline());
        writer.writeStringValue("dispatchedAt", this.getDispatchedAt());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("offer", this.getOffer());
        writer.writeEnumValue("outcome", this.getOutcome());
        writer.writeObjectValue("product", this.getProduct());
        writer.writeBooleanValue("resultAvailable", this.getResultAvailable());
        writer.writeStringValue("settledAt", this.getSettledAt());
        writer.writeEnumValue("state", this.getState());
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
     * Sets the admittedAt property value. The admittedAt property
     * @param value Value to set for the admittedAt property.
     */
    public void setAdmittedAt(@jakarta.annotation.Nullable final String value) {
        this.admittedAt = value;
    }
    /**
     * Sets the cancelRequestedAt property value. Pedido de cancelamento.
     * @param value Value to set for the cancelRequestedAt property.
     */
    public void setCancelRequestedAt(@jakarta.annotation.Nullable final String value) {
        this.cancelRequestedAt = value;
    }
    /**
     * Sets the deadline property value. Prazo absoluto da execuo: admisso + 120 s, ou at 10 min no produto de longa durao.
     * @param value Value to set for the deadline property.
     */
    public void setDeadline(@jakarta.annotation.Nullable final String value) {
        this.deadline = value;
    }
    /**
     * Sets the dispatchedAt property value. Despacho ao fornecedor.
     * @param value Value to set for the dispatchedAt property.
     */
    public void setDispatchedAt(@jakarta.annotation.Nullable final String value) {
        this.dispatchedAt = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the offer property value. The offer property
     * @param value Value to set for the offer property.
     */
    public void setOffer(@jakarta.annotation.Nullable final DossierOfferDto value) {
        this.offer = value;
    }
    /**
     * Sets the outcome property value. Desfecho assentado pelo DataCore; `null` enquanto no assentada.
     * @param value Value to set for the outcome property.
     */
    public void setOutcome(@jakarta.annotation.Nullable final DossierDtoOutcome value) {
        this.outcome = value;
    }
    /**
     * Sets the product property value. The product property
     * @param value Value to set for the product property.
     */
    public void setProduct(@jakarta.annotation.Nullable final DossierVersionRefDto value) {
        this.product = value;
    }
    /**
     * Sets the resultAvailable property value. Resultado consultvel em `GET /v1/dossie-resultados/{id}` (cancelado nunca tem).
     * @param value Value to set for the resultAvailable property.
     */
    public void setResultAvailable(@jakarta.annotation.Nullable final Boolean value) {
        this.resultAvailable = value;
    }
    /**
     * Sets the settledAt property value. Assentamento no DataCore.
     * @param value Value to set for the settledAt property.
     */
    public void setSettledAt(@jakarta.annotation.Nullable final String value) {
        this.settledAt = value;
    }
    /**
     * Sets the state property value. Estado atual (num replay, o de agora  no o da primeira resposta).
     * @param value Value to set for the state property.
     */
    public void setState(@jakarta.annotation.Nullable final DossierDtoState value) {
        this.state = value;
    }
}
