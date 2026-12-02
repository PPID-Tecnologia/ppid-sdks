package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoDecisaoDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The decididoEm property
     */
    private String decididoEm;
    /**
     * The decididoPor property
     */
    private CasoDecisaoDtoDecididoPor decididoPor;
    /**
     * The estado property
     */
    private CasoDecisaoDtoEstado estado;
    /**
     * The motivo property
     */
    private String motivo;
    /**
     * Instantiates a new {@link CasoDecisaoDto} and sets the default values.
     */
    public CasoDecisaoDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoDecisaoDto}
     */
    @jakarta.annotation.Nonnull
    public static CasoDecisaoDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoDecisaoDto();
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
     * Gets the decididoEm property value. The decididoEm property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDecididoEm() {
        return this.decididoEm;
    }
    /**
     * Gets the decididoPor property value. The decididoPor property
     * @return a {@link CasoDecisaoDtoDecididoPor}
     */
    @jakarta.annotation.Nullable
    public CasoDecisaoDtoDecididoPor getDecididoPor() {
        return this.decididoPor;
    }
    /**
     * Gets the estado property value. The estado property
     * @return a {@link CasoDecisaoDtoEstado}
     */
    @jakarta.annotation.Nullable
    public CasoDecisaoDtoEstado getEstado() {
        return this.estado;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("decididoEm", (n) -> { this.setDecididoEm(n.getStringValue()); });
        deserializerMap.put("decididoPor", (n) -> { this.setDecididoPor(n.getEnumValue(CasoDecisaoDtoDecididoPor::forValue)); });
        deserializerMap.put("estado", (n) -> { this.setEstado(n.getEnumValue(CasoDecisaoDtoEstado::forValue)); });
        deserializerMap.put("motivo", (n) -> { this.setMotivo(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the motivo property value. The motivo property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMotivo() {
        return this.motivo;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("decididoEm", this.getDecididoEm());
        writer.writeEnumValue("decididoPor", this.getDecididoPor());
        writer.writeEnumValue("estado", this.getEstado());
        writer.writeStringValue("motivo", this.getMotivo());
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
     * Sets the decididoEm property value. The decididoEm property
     * @param value Value to set for the decididoEm property.
     */
    public void setDecididoEm(@jakarta.annotation.Nullable final String value) {
        this.decididoEm = value;
    }
    /**
     * Sets the decididoPor property value. The decididoPor property
     * @param value Value to set for the decididoPor property.
     */
    public void setDecididoPor(@jakarta.annotation.Nullable final CasoDecisaoDtoDecididoPor value) {
        this.decididoPor = value;
    }
    /**
     * Sets the estado property value. The estado property
     * @param value Value to set for the estado property.
     */
    public void setEstado(@jakarta.annotation.Nullable final CasoDecisaoDtoEstado value) {
        this.estado = value;
    }
    /**
     * Sets the motivo property value. The motivo property
     * @param value Value to set for the motivo property.
     */
    public void setMotivo(@jakarta.annotation.Nullable final String value) {
        this.motivo = value;
    }
}
