package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ProcessoSessaoDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The ativa property
     */
    private Boolean ativa;
    /**
     * Nulo at a sesso concluir.
     */
    private Boolean consumida;
    /**
     * O caso KYC da sesso.
     */
    private String id;
    /**
     * Ordem da sesso na posio (inclui as vazias).
     */
    private Double ordinal;
    /**
     * Retentativa paga alm das grtis.
     */
    private Boolean paga;
    /**
     * Ordem entre as consumidas da posio.
     */
    private Double tentativa;
    /**
     * Instantiates a new {@link ProcessoSessaoDto} and sets the default values.
     */
    public ProcessoSessaoDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ProcessoSessaoDto}
     */
    @jakarta.annotation.Nonnull
    public static ProcessoSessaoDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ProcessoSessaoDto();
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
     * Gets the ativa property value. The ativa property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAtiva() {
        return this.ativa;
    }
    /**
     * Gets the consumida property value. Nulo at a sesso concluir.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getConsumida() {
        return this.consumida;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("ativa", (n) -> { this.setAtiva(n.getBooleanValue()); });
        deserializerMap.put("consumida", (n) -> { this.setConsumida(n.getBooleanValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("ordinal", (n) -> { this.setOrdinal(n.getDoubleValue()); });
        deserializerMap.put("paga", (n) -> { this.setPaga(n.getBooleanValue()); });
        deserializerMap.put("tentativa", (n) -> { this.setTentativa(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the id property value. O caso KYC da sesso.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the ordinal property value. Ordem da sesso na posio (inclui as vazias).
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getOrdinal() {
        return this.ordinal;
    }
    /**
     * Gets the paga property value. Retentativa paga alm das grtis.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getPaga() {
        return this.paga;
    }
    /**
     * Gets the tentativa property value. Ordem entre as consumidas da posio.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTentativa() {
        return this.tentativa;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("ativa", this.getAtiva());
        writer.writeBooleanValue("consumida", this.getConsumida());
        writer.writeStringValue("id", this.getId());
        writer.writeDoubleValue("ordinal", this.getOrdinal());
        writer.writeBooleanValue("paga", this.getPaga());
        writer.writeDoubleValue("tentativa", this.getTentativa());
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
     * Sets the ativa property value. The ativa property
     * @param value Value to set for the ativa property.
     */
    public void setAtiva(@jakarta.annotation.Nullable final Boolean value) {
        this.ativa = value;
    }
    /**
     * Sets the consumida property value. Nulo at a sesso concluir.
     * @param value Value to set for the consumida property.
     */
    public void setConsumida(@jakarta.annotation.Nullable final Boolean value) {
        this.consumida = value;
    }
    /**
     * Sets the id property value. O caso KYC da sesso.
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the ordinal property value. Ordem da sesso na posio (inclui as vazias).
     * @param value Value to set for the ordinal property.
     */
    public void setOrdinal(@jakarta.annotation.Nullable final Double value) {
        this.ordinal = value;
    }
    /**
     * Sets the paga property value. Retentativa paga alm das grtis.
     * @param value Value to set for the paga property.
     */
    public void setPaga(@jakarta.annotation.Nullable final Boolean value) {
        this.paga = value;
    }
    /**
     * Sets the tentativa property value. Ordem entre as consumidas da posio.
     * @param value Value to set for the tentativa property.
     */
    public void setTentativa(@jakarta.annotation.Nullable final Double value) {
        this.tentativa = value;
    }
}
