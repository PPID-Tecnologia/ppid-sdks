package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class EncerramentoDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The motivo property
     */
    private EncerramentoDtoMotivo motivo;
    /**
     * Instante de corte: depois dele nenhuma sesso abre.
     */
    private String solicitadoEm;
    /**
     * Instantiates a new {@link EncerramentoDto} and sets the default values.
     */
    public EncerramentoDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link EncerramentoDto}
     */
    @jakarta.annotation.Nonnull
    public static EncerramentoDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new EncerramentoDto();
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("motivo", (n) -> { this.setMotivo(n.getEnumValue(EncerramentoDtoMotivo::forValue)); });
        deserializerMap.put("solicitadoEm", (n) -> { this.setSolicitadoEm(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the motivo property value. The motivo property
     * @return a {@link EncerramentoDtoMotivo}
     */
    @jakarta.annotation.Nullable
    public EncerramentoDtoMotivo getMotivo() {
        return this.motivo;
    }
    /**
     * Gets the solicitadoEm property value. Instante de corte: depois dele nenhuma sesso abre.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSolicitadoEm() {
        return this.solicitadoEm;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("motivo", this.getMotivo());
        writer.writeStringValue("solicitadoEm", this.getSolicitadoEm());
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
     * Sets the motivo property value. The motivo property
     * @param value Value to set for the motivo property.
     */
    public void setMotivo(@jakarta.annotation.Nullable final EncerramentoDtoMotivo value) {
        this.motivo = value;
    }
    /**
     * Sets the solicitadoEm property value. Instante de corte: depois dele nenhuma sesso abre.
     * @param value Value to set for the solicitadoEm property.
     */
    public void setSolicitadoEm(@jakarta.annotation.Nullable final String value) {
        this.solicitadoEm = value;
    }
}
