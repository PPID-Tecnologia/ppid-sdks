package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoRetencaoDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * `vencida` a partir de `venceEm` (o contedo fica retido at a deciso); `proxima` dentro da antecedncia configurada (168 h provisrio); seno `em_dia`.
     */
    private CasoRetencaoDtoEstado estado;
    /**
     * Fim da reteno do contedo do caso: admisso + dias de reteno fixados nela (RFC 3339, UTC).
     */
    private String venceEm;
    /**
     * Instantiates a new {@link CasoRetencaoDto} and sets the default values.
     */
    public CasoRetencaoDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoRetencaoDto}
     */
    @jakarta.annotation.Nonnull
    public static CasoRetencaoDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoRetencaoDto();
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
     * Gets the estado property value. `vencida` a partir de `venceEm` (o contedo fica retido at a deciso); `proxima` dentro da antecedncia configurada (168 h provisrio); seno `em_dia`.
     * @return a {@link CasoRetencaoDtoEstado}
     */
    @jakarta.annotation.Nullable
    public CasoRetencaoDtoEstado getEstado() {
        return this.estado;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("estado", (n) -> { this.setEstado(n.getEnumValue(CasoRetencaoDtoEstado::forValue)); });
        deserializerMap.put("venceEm", (n) -> { this.setVenceEm(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the venceEm property value. Fim da reteno do contedo do caso: admisso + dias de reteno fixados nela (RFC 3339, UTC).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getVenceEm() {
        return this.venceEm;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("estado", this.getEstado());
        writer.writeStringValue("venceEm", this.getVenceEm());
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
     * Sets the estado property value. `vencida` a partir de `venceEm` (o contedo fica retido at a deciso); `proxima` dentro da antecedncia configurada (168 h provisrio); seno `em_dia`.
     * @param value Value to set for the estado property.
     */
    public void setEstado(@jakarta.annotation.Nullable final CasoRetencaoDtoEstado value) {
        this.estado = value;
    }
    /**
     * Sets the venceEm property value. Fim da reteno do contedo do caso: admisso + dias de reteno fixados nela (RFC 3339, UTC).
     * @param value Value to set for the venceEm property.
     */
    public void setVenceEm(@jakarta.annotation.Nullable final String value) {
        this.venceEm = value;
    }
}
