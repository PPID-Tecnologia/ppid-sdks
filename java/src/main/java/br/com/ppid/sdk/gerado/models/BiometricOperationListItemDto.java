package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class BiometricOperationListItemDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The admitidaEm property
     */
    private String admitidaEm;
    /**
     * The concluidaEm property
     */
    private String concluidaEm;
    /**
     * The decisao property
     */
    private String decisao;
    /**
     * The estado property
     */
    private BiometricOperationListItemDtoEstado estado;
    /**
     * The id property
     */
    private String id;
    /**
     * The origem property
     */
    private BiometricOperationListItemDtoOrigem origem;
    /**
     * The produto property
     */
    private BiometricOperationListItemDtoProduto produto;
    /**
     * Instantiates a new {@link BiometricOperationListItemDto} and sets the default values.
     */
    public BiometricOperationListItemDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link BiometricOperationListItemDto}
     */
    @jakarta.annotation.Nonnull
    public static BiometricOperationListItemDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new BiometricOperationListItemDto();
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
     * Gets the admitidaEm property value. The admitidaEm property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAdmitidaEm() {
        return this.admitidaEm;
    }
    /**
     * Gets the concluidaEm property value. The concluidaEm property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getConcluidaEm() {
        return this.concluidaEm;
    }
    /**
     * Gets the decisao property value. The decisao property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDecisao() {
        return this.decisao;
    }
    /**
     * Gets the estado property value. The estado property
     * @return a {@link BiometricOperationListItemDtoEstado}
     */
    @jakarta.annotation.Nullable
    public BiometricOperationListItemDtoEstado getEstado() {
        return this.estado;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("admitidaEm", (n) -> { this.setAdmitidaEm(n.getStringValue()); });
        deserializerMap.put("concluidaEm", (n) -> { this.setConcluidaEm(n.getStringValue()); });
        deserializerMap.put("decisao", (n) -> { this.setDecisao(n.getStringValue()); });
        deserializerMap.put("estado", (n) -> { this.setEstado(n.getEnumValue(BiometricOperationListItemDtoEstado::forValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("origem", (n) -> { this.setOrigem(n.getObjectValue(BiometricOperationListItemDtoOrigem::createFromDiscriminatorValue)); });
        deserializerMap.put("produto", (n) -> { this.setProduto(n.getEnumValue(BiometricOperationListItemDtoProduto::forValue)); });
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
     * Gets the origem property value. The origem property
     * @return a {@link BiometricOperationListItemDtoOrigem}
     */
    @jakarta.annotation.Nullable
    public BiometricOperationListItemDtoOrigem getOrigem() {
        return this.origem;
    }
    /**
     * Gets the produto property value. The produto property
     * @return a {@link BiometricOperationListItemDtoProduto}
     */
    @jakarta.annotation.Nullable
    public BiometricOperationListItemDtoProduto getProduto() {
        return this.produto;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("admitidaEm", this.getAdmitidaEm());
        writer.writeStringValue("concluidaEm", this.getConcluidaEm());
        writer.writeStringValue("decisao", this.getDecisao());
        writer.writeEnumValue("estado", this.getEstado());
        writer.writeStringValue("id", this.getId());
        writer.writeObjectValue("origem", this.getOrigem());
        writer.writeEnumValue("produto", this.getProduto());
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
     * Sets the admitidaEm property value. The admitidaEm property
     * @param value Value to set for the admitidaEm property.
     */
    public void setAdmitidaEm(@jakarta.annotation.Nullable final String value) {
        this.admitidaEm = value;
    }
    /**
     * Sets the concluidaEm property value. The concluidaEm property
     * @param value Value to set for the concluidaEm property.
     */
    public void setConcluidaEm(@jakarta.annotation.Nullable final String value) {
        this.concluidaEm = value;
    }
    /**
     * Sets the decisao property value. The decisao property
     * @param value Value to set for the decisao property.
     */
    public void setDecisao(@jakarta.annotation.Nullable final String value) {
        this.decisao = value;
    }
    /**
     * Sets the estado property value. The estado property
     * @param value Value to set for the estado property.
     */
    public void setEstado(@jakarta.annotation.Nullable final BiometricOperationListItemDtoEstado value) {
        this.estado = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the origem property value. The origem property
     * @param value Value to set for the origem property.
     */
    public void setOrigem(@jakarta.annotation.Nullable final BiometricOperationListItemDtoOrigem value) {
        this.origem = value;
    }
    /**
     * Sets the produto property value. The produto property
     * @param value Value to set for the produto property.
     */
    public void setProduto(@jakarta.annotation.Nullable final BiometricOperationListItemDtoProduto value) {
        this.produto = value;
    }
}
