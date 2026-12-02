package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class LivenessAttemptItemDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Categoria da nova tentativa (tambm no esgotamento: `tentativas_esgotadas` e `tentativas_esgotadas_sem_decisao`); `rede` = queda por rede que no consumiu tentativa.
     */
    private LivenessAttemptItemDtoCategoria categoria;
    /**
     * The concluidaEm property
     */
    private String concluidaEm;
    /**
     * Deciso da tentativa (`aprovada`, `reprovada`, `inconclusiva`, `nova_tentativa`, `falha_tecnica`, `expirada`).
     */
    private String decisao;
    /**
     * The estado property
     */
    private LivenessAttemptItemDtoEstado estado;
    /**
     * The motivo property
     */
    private String motivo;
    /**
     * Nmero da tentativa na sesso (1).
     */
    private Double n;
    /**
     * The resultado property
     */
    private LivenessAttemptItemDtoResultado resultado;
    /**
     * Instantiates a new {@link LivenessAttemptItemDto} and sets the default values.
     */
    public LivenessAttemptItemDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link LivenessAttemptItemDto}
     */
    @jakarta.annotation.Nonnull
    public static LivenessAttemptItemDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new LivenessAttemptItemDto();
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
     * Gets the categoria property value. Categoria da nova tentativa (tambm no esgotamento: `tentativas_esgotadas` e `tentativas_esgotadas_sem_decisao`); `rede` = queda por rede que no consumiu tentativa.
     * @return a {@link LivenessAttemptItemDtoCategoria}
     */
    @jakarta.annotation.Nullable
    public LivenessAttemptItemDtoCategoria getCategoria() {
        return this.categoria;
    }
    /**
     * Gets the concluidaEm property value. The concluidaEm property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getConcluidaEm() {
        return this.concluidaEm;
    }
    /**
     * Gets the decisao property value. Deciso da tentativa (`aprovada`, `reprovada`, `inconclusiva`, `nova_tentativa`, `falha_tecnica`, `expirada`).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDecisao() {
        return this.decisao;
    }
    /**
     * Gets the estado property value. The estado property
     * @return a {@link LivenessAttemptItemDtoEstado}
     */
    @jakarta.annotation.Nullable
    public LivenessAttemptItemDtoEstado getEstado() {
        return this.estado;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("categoria", (n) -> { this.setCategoria(n.getEnumValue(LivenessAttemptItemDtoCategoria::forValue)); });
        deserializerMap.put("concluidaEm", (n) -> { this.setConcluidaEm(n.getStringValue()); });
        deserializerMap.put("decisao", (n) -> { this.setDecisao(n.getStringValue()); });
        deserializerMap.put("estado", (n) -> { this.setEstado(n.getEnumValue(LivenessAttemptItemDtoEstado::forValue)); });
        deserializerMap.put("motivo", (n) -> { this.setMotivo(n.getStringValue()); });
        deserializerMap.put("n", (n) -> { this.setN(n.getDoubleValue()); });
        deserializerMap.put("resultado", (n) -> { this.setResultado(n.getEnumValue(LivenessAttemptItemDtoResultado::forValue)); });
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
     * Gets the n property value. Nmero da tentativa na sesso (1).
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getN() {
        return this.n;
    }
    /**
     * Gets the resultado property value. The resultado property
     * @return a {@link LivenessAttemptItemDtoResultado}
     */
    @jakarta.annotation.Nullable
    public LivenessAttemptItemDtoResultado getResultado() {
        return this.resultado;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("categoria", this.getCategoria());
        writer.writeStringValue("concluidaEm", this.getConcluidaEm());
        writer.writeStringValue("decisao", this.getDecisao());
        writer.writeEnumValue("estado", this.getEstado());
        writer.writeStringValue("motivo", this.getMotivo());
        writer.writeDoubleValue("n", this.getN());
        writer.writeEnumValue("resultado", this.getResultado());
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
     * Sets the categoria property value. Categoria da nova tentativa (tambm no esgotamento: `tentativas_esgotadas` e `tentativas_esgotadas_sem_decisao`); `rede` = queda por rede que no consumiu tentativa.
     * @param value Value to set for the categoria property.
     */
    public void setCategoria(@jakarta.annotation.Nullable final LivenessAttemptItemDtoCategoria value) {
        this.categoria = value;
    }
    /**
     * Sets the concluidaEm property value. The concluidaEm property
     * @param value Value to set for the concluidaEm property.
     */
    public void setConcluidaEm(@jakarta.annotation.Nullable final String value) {
        this.concluidaEm = value;
    }
    /**
     * Sets the decisao property value. Deciso da tentativa (`aprovada`, `reprovada`, `inconclusiva`, `nova_tentativa`, `falha_tecnica`, `expirada`).
     * @param value Value to set for the decisao property.
     */
    public void setDecisao(@jakarta.annotation.Nullable final String value) {
        this.decisao = value;
    }
    /**
     * Sets the estado property value. The estado property
     * @param value Value to set for the estado property.
     */
    public void setEstado(@jakarta.annotation.Nullable final LivenessAttemptItemDtoEstado value) {
        this.estado = value;
    }
    /**
     * Sets the motivo property value. The motivo property
     * @param value Value to set for the motivo property.
     */
    public void setMotivo(@jakarta.annotation.Nullable final String value) {
        this.motivo = value;
    }
    /**
     * Sets the n property value. Nmero da tentativa na sesso (1).
     * @param value Value to set for the n property.
     */
    public void setN(@jakarta.annotation.Nullable final Double value) {
        this.n = value;
    }
    /**
     * Sets the resultado property value. The resultado property
     * @param value Value to set for the resultado property.
     */
    public void setResultado(@jakarta.annotation.Nullable final LivenessAttemptItemDtoResultado value) {
        this.resultado = value;
    }
}
