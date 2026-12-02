package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoNovaColetaDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The etapa property
     */
    private CasoNovaColetaDtoEtapa etapa;
    /**
     * Fim do prazo da nova coleta.
     */
    private String expiraEm;
    /**
     * Texto do analista; s para quem tem `kyc_mesa:operar`.
     */
    private String motivo;
    /**
     * The pedidaEm property
     */
    private String pedidaEm;
    /**
     * Instantiates a new {@link CasoNovaColetaDto} and sets the default values.
     */
    public CasoNovaColetaDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoNovaColetaDto}
     */
    @jakarta.annotation.Nonnull
    public static CasoNovaColetaDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoNovaColetaDto();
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
     * Gets the etapa property value. The etapa property
     * @return a {@link CasoNovaColetaDtoEtapa}
     */
    @jakarta.annotation.Nullable
    public CasoNovaColetaDtoEtapa getEtapa() {
        return this.etapa;
    }
    /**
     * Gets the expiraEm property value. Fim do prazo da nova coleta.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getExpiraEm() {
        return this.expiraEm;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("etapa", (n) -> { this.setEtapa(n.getEnumValue(CasoNovaColetaDtoEtapa::forValue)); });
        deserializerMap.put("expiraEm", (n) -> { this.setExpiraEm(n.getStringValue()); });
        deserializerMap.put("motivo", (n) -> { this.setMotivo(n.getStringValue()); });
        deserializerMap.put("pedidaEm", (n) -> { this.setPedidaEm(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the motivo property value. Texto do analista; s para quem tem `kyc_mesa:operar`.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMotivo() {
        return this.motivo;
    }
    /**
     * Gets the pedidaEm property value. The pedidaEm property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPedidaEm() {
        return this.pedidaEm;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("etapa", this.getEtapa());
        writer.writeStringValue("expiraEm", this.getExpiraEm());
        writer.writeStringValue("motivo", this.getMotivo());
        writer.writeStringValue("pedidaEm", this.getPedidaEm());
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
     * Sets the etapa property value. The etapa property
     * @param value Value to set for the etapa property.
     */
    public void setEtapa(@jakarta.annotation.Nullable final CasoNovaColetaDtoEtapa value) {
        this.etapa = value;
    }
    /**
     * Sets the expiraEm property value. Fim do prazo da nova coleta.
     * @param value Value to set for the expiraEm property.
     */
    public void setExpiraEm(@jakarta.annotation.Nullable final String value) {
        this.expiraEm = value;
    }
    /**
     * Sets the motivo property value. Texto do analista; s para quem tem `kyc_mesa:operar`.
     * @param value Value to set for the motivo property.
     */
    public void setMotivo(@jakarta.annotation.Nullable final String value) {
        this.motivo = value;
    }
    /**
     * Sets the pedidaEm property value. The pedidaEm property
     * @param value Value to set for the pedidaEm property.
     */
    public void setPedidaEm(@jakarta.annotation.Nullable final String value) {
        this.pedidaEm = value;
    }
}
