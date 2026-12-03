package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoMesaDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Na fila h mais que o alerta configurado; falso fora da fila.
     */
    private Boolean atrasado;
    /**
     * The atribuidoA property
     */
    private String atribuidoA;
    /**
     * O caso est atribudo a quem consulta.
     */
    private Boolean atribuidoAMim;
    /**
     * The atribuidoEm property
     */
    private String atribuidoEm;
    /**
     * Entrada vigente na fila (RFC 3339, UTC).
     */
    private String emRevisaoDesde;
    /**
     * Estado da deciso do caso; `em_revisao` ou `atribuido` na fila.
     */
    private CasoMesaDtoEstado estado;
    /**
     * The novaColeta property
     */
    private CasoMesaDtoNovaColeta novaColeta;
    /**
     * Reteno do caso ainda sem desfecho; `null` no caso decidido.
     */
    private CasoMesaDtoRetencao retencao;
    /**
     * Instantiates a new {@link CasoMesaDto} and sets the default values.
     */
    public CasoMesaDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoMesaDto}
     */
    @jakarta.annotation.Nonnull
    public static CasoMesaDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoMesaDto();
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
     * Gets the atrasado property value. Na fila h mais que o alerta configurado; falso fora da fila.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAtrasado() {
        return this.atrasado;
    }
    /**
     * Gets the atribuidoA property value. The atribuidoA property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAtribuidoA() {
        return this.atribuidoA;
    }
    /**
     * Gets the atribuidoAMim property value. O caso est atribudo a quem consulta.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAtribuidoAMim() {
        return this.atribuidoAMim;
    }
    /**
     * Gets the atribuidoEm property value. The atribuidoEm property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAtribuidoEm() {
        return this.atribuidoEm;
    }
    /**
     * Gets the emRevisaoDesde property value. Entrada vigente na fila (RFC 3339, UTC).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEmRevisaoDesde() {
        return this.emRevisaoDesde;
    }
    /**
     * Gets the estado property value. Estado da deciso do caso; `em_revisao` ou `atribuido` na fila.
     * @return a {@link CasoMesaDtoEstado}
     */
    @jakarta.annotation.Nullable
    public CasoMesaDtoEstado getEstado() {
        return this.estado;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(8);
        deserializerMap.put("atrasado", (n) -> { this.setAtrasado(n.getBooleanValue()); });
        deserializerMap.put("atribuidoA", (n) -> { this.setAtribuidoA(n.getStringValue()); });
        deserializerMap.put("atribuidoAMim", (n) -> { this.setAtribuidoAMim(n.getBooleanValue()); });
        deserializerMap.put("atribuidoEm", (n) -> { this.setAtribuidoEm(n.getStringValue()); });
        deserializerMap.put("emRevisaoDesde", (n) -> { this.setEmRevisaoDesde(n.getStringValue()); });
        deserializerMap.put("estado", (n) -> { this.setEstado(n.getEnumValue(CasoMesaDtoEstado::forValue)); });
        deserializerMap.put("novaColeta", (n) -> { this.setNovaColeta(n.getObjectValue(CasoMesaDtoNovaColeta::createFromDiscriminatorValue)); });
        deserializerMap.put("retencao", (n) -> { this.setRetencao(n.getObjectValue(CasoMesaDtoRetencao::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the novaColeta property value. The novaColeta property
     * @return a {@link CasoMesaDtoNovaColeta}
     */
    @jakarta.annotation.Nullable
    public CasoMesaDtoNovaColeta getNovaColeta() {
        return this.novaColeta;
    }
    /**
     * Gets the retencao property value. Reteno do caso ainda sem desfecho; `null` no caso decidido.
     * @return a {@link CasoMesaDtoRetencao}
     */
    @jakarta.annotation.Nullable
    public CasoMesaDtoRetencao getRetencao() {
        return this.retencao;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("atrasado", this.getAtrasado());
        writer.writeStringValue("atribuidoA", this.getAtribuidoA());
        writer.writeBooleanValue("atribuidoAMim", this.getAtribuidoAMim());
        writer.writeStringValue("atribuidoEm", this.getAtribuidoEm());
        writer.writeStringValue("emRevisaoDesde", this.getEmRevisaoDesde());
        writer.writeEnumValue("estado", this.getEstado());
        writer.writeObjectValue("novaColeta", this.getNovaColeta());
        writer.writeObjectValue("retencao", this.getRetencao());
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
     * Sets the atrasado property value. Na fila h mais que o alerta configurado; falso fora da fila.
     * @param value Value to set for the atrasado property.
     */
    public void setAtrasado(@jakarta.annotation.Nullable final Boolean value) {
        this.atrasado = value;
    }
    /**
     * Sets the atribuidoA property value. The atribuidoA property
     * @param value Value to set for the atribuidoA property.
     */
    public void setAtribuidoA(@jakarta.annotation.Nullable final String value) {
        this.atribuidoA = value;
    }
    /**
     * Sets the atribuidoAMim property value. O caso est atribudo a quem consulta.
     * @param value Value to set for the atribuidoAMim property.
     */
    public void setAtribuidoAMim(@jakarta.annotation.Nullable final Boolean value) {
        this.atribuidoAMim = value;
    }
    /**
     * Sets the atribuidoEm property value. The atribuidoEm property
     * @param value Value to set for the atribuidoEm property.
     */
    public void setAtribuidoEm(@jakarta.annotation.Nullable final String value) {
        this.atribuidoEm = value;
    }
    /**
     * Sets the emRevisaoDesde property value. Entrada vigente na fila (RFC 3339, UTC).
     * @param value Value to set for the emRevisaoDesde property.
     */
    public void setEmRevisaoDesde(@jakarta.annotation.Nullable final String value) {
        this.emRevisaoDesde = value;
    }
    /**
     * Sets the estado property value. Estado da deciso do caso; `em_revisao` ou `atribuido` na fila.
     * @param value Value to set for the estado property.
     */
    public void setEstado(@jakarta.annotation.Nullable final CasoMesaDtoEstado value) {
        this.estado = value;
    }
    /**
     * Sets the novaColeta property value. The novaColeta property
     * @param value Value to set for the novaColeta property.
     */
    public void setNovaColeta(@jakarta.annotation.Nullable final CasoMesaDtoNovaColeta value) {
        this.novaColeta = value;
    }
    /**
     * Sets the retencao property value. Reteno do caso ainda sem desfecho; `null` no caso decidido.
     * @param value Value to set for the retencao property.
     */
    public void setRetencao(@jakarta.annotation.Nullable final CasoMesaDtoRetencao value) {
        this.retencao = value;
    }
}
