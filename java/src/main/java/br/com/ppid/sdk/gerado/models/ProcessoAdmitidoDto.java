package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class ProcessoAdmitidoDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Estado de agora (num replay, no o da primeira resposta).
     */
    private ProcessoAdmitidoDtoEstado estado;
    /**
     * Fim do prazo do processo.
     */
    private String expiraEm;
    /**
     * The id property
     */
    private String id;
    /**
     * The posicoes property
     */
    private java.util.List<PosicaoAdmitidaDto> posicoes;
    /**
     * Instantiates a new {@link ProcessoAdmitidoDto} and sets the default values.
     */
    public ProcessoAdmitidoDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link ProcessoAdmitidoDto}
     */
    @jakarta.annotation.Nonnull
    public static ProcessoAdmitidoDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new ProcessoAdmitidoDto();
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
     * Gets the estado property value. Estado de agora (num replay, no o da primeira resposta).
     * @return a {@link ProcessoAdmitidoDtoEstado}
     */
    @jakarta.annotation.Nullable
    public ProcessoAdmitidoDtoEstado getEstado() {
        return this.estado;
    }
    /**
     * Gets the expiraEm property value. Fim do prazo do processo.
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
        deserializerMap.put("estado", (n) -> { this.setEstado(n.getEnumValue(ProcessoAdmitidoDtoEstado::forValue)); });
        deserializerMap.put("expiraEm", (n) -> { this.setExpiraEm(n.getStringValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("posicoes", (n) -> { this.setPosicoes(n.getCollectionOfObjectValues(PosicaoAdmitidaDto::createFromDiscriminatorValue)); });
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
     * Gets the posicoes property value. The posicoes property
     * @return a {@link java.util.List<PosicaoAdmitidaDto>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PosicaoAdmitidaDto> getPosicoes() {
        return this.posicoes;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("estado", this.getEstado());
        writer.writeStringValue("expiraEm", this.getExpiraEm());
        writer.writeStringValue("id", this.getId());
        writer.writeCollectionOfObjectValues("posicoes", this.getPosicoes());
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
     * Sets the estado property value. Estado de agora (num replay, no o da primeira resposta).
     * @param value Value to set for the estado property.
     */
    public void setEstado(@jakarta.annotation.Nullable final ProcessoAdmitidoDtoEstado value) {
        this.estado = value;
    }
    /**
     * Sets the expiraEm property value. Fim do prazo do processo.
     * @param value Value to set for the expiraEm property.
     */
    public void setExpiraEm(@jakarta.annotation.Nullable final String value) {
        this.expiraEm = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the posicoes property value. The posicoes property
     * @param value Value to set for the posicoes property.
     */
    public void setPosicoes(@jakarta.annotation.Nullable final java.util.List<PosicaoAdmitidaDto> value) {
        this.posicoes = value;
    }
}
