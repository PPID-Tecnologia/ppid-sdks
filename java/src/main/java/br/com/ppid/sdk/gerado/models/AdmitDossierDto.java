package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AdmitDossierDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Preo confirmado; diferente do vigente  409 PRICE_CHANGED (nada cobrado).
     */
    private DossierPriceDto expectedPrice;
    /**
     * Entradas declaradas pelo manifesto do produto (GET /v1/products): nome  texto, inteiro ou booleano; entrada `multiple`  lista de textos (sem repetio, cada um entre as `options` quando h); entrada `range`  intervalo `{from, to}` (ao menos um, `from  to`). Entradas de configurao (`config`) so opcionais.
     */
    private AdmitDossierDtoInputs inputs;
    /**
     * Produto habilitado (GET /v1/products).
     */
    private String productId;
    /**
     * Obsoleto e ignorado: o dossi no tem finalidade.
     * @deprecated
     * 
     */
    @Deprecated
    private AdmitDossierDtoPurpose purpose;
    /**
     * Instantiates a new {@link AdmitDossierDto} and sets the default values.
     */
    public AdmitDossierDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AdmitDossierDto}
     */
    @jakarta.annotation.Nonnull
    public static AdmitDossierDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AdmitDossierDto();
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
     * Gets the expectedPrice property value. Preo confirmado; diferente do vigente  409 PRICE_CHANGED (nada cobrado).
     * @return a {@link DossierPriceDto}
     */
    @jakarta.annotation.Nullable
    public DossierPriceDto getExpectedPrice() {
        return this.expectedPrice;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("expectedPrice", (n) -> { this.setExpectedPrice(n.getObjectValue(DossierPriceDto::createFromDiscriminatorValue)); });
        deserializerMap.put("inputs", (n) -> { this.setInputs(n.getObjectValue(AdmitDossierDtoInputs::createFromDiscriminatorValue)); });
        deserializerMap.put("productId", (n) -> { this.setProductId(n.getStringValue()); });
        deserializerMap.put("purpose", (n) -> { this.setPurpose(n.getEnumValue(AdmitDossierDtoPurpose::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the inputs property value. Entradas declaradas pelo manifesto do produto (GET /v1/products): nome  texto, inteiro ou booleano; entrada `multiple`  lista de textos (sem repetio, cada um entre as `options` quando h); entrada `range`  intervalo `{from, to}` (ao menos um, `from  to`). Entradas de configurao (`config`) so opcionais.
     * @return a {@link AdmitDossierDtoInputs}
     */
    @jakarta.annotation.Nullable
    public AdmitDossierDtoInputs getInputs() {
        return this.inputs;
    }
    /**
     * Gets the productId property value. Produto habilitado (GET /v1/products).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getProductId() {
        return this.productId;
    }
    /**
     * Gets the purpose property value. Obsoleto e ignorado: o dossi no tem finalidade.
     * @return a {@link AdmitDossierDtoPurpose}
     * @deprecated
     * 
     */
    @jakarta.annotation.Nullable
    @Deprecated
    public AdmitDossierDtoPurpose getPurpose() {
        return this.purpose;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("expectedPrice", this.getExpectedPrice());
        writer.writeObjectValue("inputs", this.getInputs());
        writer.writeStringValue("productId", this.getProductId());
        writer.writeEnumValue("purpose", this.getPurpose());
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
     * Sets the expectedPrice property value. Preo confirmado; diferente do vigente  409 PRICE_CHANGED (nada cobrado).
     * @param value Value to set for the expectedPrice property.
     */
    public void setExpectedPrice(@jakarta.annotation.Nullable final DossierPriceDto value) {
        this.expectedPrice = value;
    }
    /**
     * Sets the inputs property value. Entradas declaradas pelo manifesto do produto (GET /v1/products): nome  texto, inteiro ou booleano; entrada `multiple`  lista de textos (sem repetio, cada um entre as `options` quando h); entrada `range`  intervalo `{from, to}` (ao menos um, `from  to`). Entradas de configurao (`config`) so opcionais.
     * @param value Value to set for the inputs property.
     */
    public void setInputs(@jakarta.annotation.Nullable final AdmitDossierDtoInputs value) {
        this.inputs = value;
    }
    /**
     * Sets the productId property value. Produto habilitado (GET /v1/products).
     * @param value Value to set for the productId property.
     */
    public void setProductId(@jakarta.annotation.Nullable final String value) {
        this.productId = value;
    }
    /**
     * Sets the purpose property value. Obsoleto e ignorado: o dossi no tem finalidade.
     * @param value Value to set for the purpose property.
     * @deprecated
     * 
     */
    @Deprecated
    public void setPurpose(@jakarta.annotation.Nullable final AdmitDossierDtoPurpose value) {
        this.purpose = value;
    }
}
