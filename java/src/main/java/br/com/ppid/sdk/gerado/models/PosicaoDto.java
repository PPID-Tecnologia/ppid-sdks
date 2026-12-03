package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class PosicaoDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The id property
     */
    private String id;
    /**
     * The referenciaExterna property
     */
    private String referenciaExterna;
    /**
     * The sessoes property
     */
    private java.util.List<ProcessoSessaoDto> sessoes;
    /**
     * The situacao property
     */
    private PosicaoDtoSituacao situacao;
    /**
     * The vaga property
     */
    private String vaga;
    /**
     * Instantiates a new {@link PosicaoDto} and sets the default values.
     */
    public PosicaoDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link PosicaoDto}
     */
    @jakarta.annotation.Nonnull
    public static PosicaoDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new PosicaoDto();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("referenciaExterna", (n) -> { this.setReferenciaExterna(n.getStringValue()); });
        deserializerMap.put("sessoes", (n) -> { this.setSessoes(n.getCollectionOfObjectValues(ProcessoSessaoDto::createFromDiscriminatorValue)); });
        deserializerMap.put("situacao", (n) -> { this.setSituacao(n.getEnumValue(PosicaoDtoSituacao::forValue)); });
        deserializerMap.put("vaga", (n) -> { this.setVaga(n.getStringValue()); });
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
     * Gets the referenciaExterna property value. The referenciaExterna property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReferenciaExterna() {
        return this.referenciaExterna;
    }
    /**
     * Gets the sessoes property value. The sessoes property
     * @return a {@link java.util.List<ProcessoSessaoDto>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<ProcessoSessaoDto> getSessoes() {
        return this.sessoes;
    }
    /**
     * Gets the situacao property value. The situacao property
     * @return a {@link PosicaoDtoSituacao}
     */
    @jakarta.annotation.Nullable
    public PosicaoDtoSituacao getSituacao() {
        return this.situacao;
    }
    /**
     * Gets the vaga property value. The vaga property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getVaga() {
        return this.vaga;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("referenciaExterna", this.getReferenciaExterna());
        writer.writeCollectionOfObjectValues("sessoes", this.getSessoes());
        writer.writeEnumValue("situacao", this.getSituacao());
        writer.writeStringValue("vaga", this.getVaga());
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
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the referenciaExterna property value. The referenciaExterna property
     * @param value Value to set for the referenciaExterna property.
     */
    public void setReferenciaExterna(@jakarta.annotation.Nullable final String value) {
        this.referenciaExterna = value;
    }
    /**
     * Sets the sessoes property value. The sessoes property
     * @param value Value to set for the sessoes property.
     */
    public void setSessoes(@jakarta.annotation.Nullable final java.util.List<ProcessoSessaoDto> value) {
        this.sessoes = value;
    }
    /**
     * Sets the situacao property value. The situacao property
     * @param value Value to set for the situacao property.
     */
    public void setSituacao(@jakarta.annotation.Nullable final PosicaoDtoSituacao value) {
        this.situacao = value;
    }
    /**
     * Sets the vaga property value. The vaga property
     * @param value Value to set for the vaga property.
     */
    public void setVaga(@jakarta.annotation.Nullable final String value) {
        this.vaga = value;
    }
}
