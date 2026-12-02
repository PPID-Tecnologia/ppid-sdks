package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoFinanceiroDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Adicional da validao facial na base governamental; `null` no template que no o usa.
     */
    private CasoFinanceiroDtoAdicional adicional;
    /**
     * The base property
     */
    private CasoFinanceiroDtoBase base;
    /**
     * Instantiates a new {@link CasoFinanceiroDto} and sets the default values.
     */
    public CasoFinanceiroDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoFinanceiroDto}
     */
    @jakarta.annotation.Nonnull
    public static CasoFinanceiroDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoFinanceiroDto();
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
     * Gets the adicional property value. Adicional da validao facial na base governamental; `null` no template que no o usa.
     * @return a {@link CasoFinanceiroDtoAdicional}
     */
    @jakarta.annotation.Nullable
    public CasoFinanceiroDtoAdicional getAdicional() {
        return this.adicional;
    }
    /**
     * Gets the base property value. The base property
     * @return a {@link CasoFinanceiroDtoBase}
     */
    @jakarta.annotation.Nullable
    public CasoFinanceiroDtoBase getBase() {
        return this.base;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("adicional", (n) -> { this.setAdicional(n.getEnumValue(CasoFinanceiroDtoAdicional::forValue)); });
        deserializerMap.put("base", (n) -> { this.setBase(n.getEnumValue(CasoFinanceiroDtoBase::forValue)); });
        return deserializerMap;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("adicional", this.getAdicional());
        writer.writeEnumValue("base", this.getBase());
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
     * Sets the adicional property value. Adicional da validao facial na base governamental; `null` no template que no o usa.
     * @param value Value to set for the adicional property.
     */
    public void setAdicional(@jakarta.annotation.Nullable final CasoFinanceiroDtoAdicional value) {
        this.adicional = value;
    }
    /**
     * Sets the base property value. The base property
     * @param value Value to set for the base property.
     */
    public void setBase(@jakarta.annotation.Nullable final CasoFinanceiroDtoBase value) {
        this.base = value;
    }
}
