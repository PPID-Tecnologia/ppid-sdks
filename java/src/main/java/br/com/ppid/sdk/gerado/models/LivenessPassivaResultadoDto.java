package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class LivenessPassivaResultadoDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The concluidoEm property
     */
    private String concluidoEm;
    /**
     * The criadoEm property
     */
    private String criadoEm;
    /**
     * The desfecho property
     */
    private LivenessPassivaResultadoDtoDesfecho desfecho;
    /**
     * The estado property
     */
    private LivenessPassivaResultadoDtoEstado estado;
    /**
     * The id property
     */
    private String id;
    /**
     * Nota da anlise (texto decimal de 4 casas, 01); presente quando o fornecedor avaliou a captura; pode ser nula em `reprovada`.
     */
    private String nota;
    /**
     * Instantiates a new {@link LivenessPassivaResultadoDto} and sets the default values.
     */
    public LivenessPassivaResultadoDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link LivenessPassivaResultadoDto}
     */
    @jakarta.annotation.Nonnull
    public static LivenessPassivaResultadoDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new LivenessPassivaResultadoDto();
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
     * Gets the concluidoEm property value. The concluidoEm property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getConcluidoEm() {
        return this.concluidoEm;
    }
    /**
     * Gets the criadoEm property value. The criadoEm property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCriadoEm() {
        return this.criadoEm;
    }
    /**
     * Gets the desfecho property value. The desfecho property
     * @return a {@link LivenessPassivaResultadoDtoDesfecho}
     */
    @jakarta.annotation.Nullable
    public LivenessPassivaResultadoDtoDesfecho getDesfecho() {
        return this.desfecho;
    }
    /**
     * Gets the estado property value. The estado property
     * @return a {@link LivenessPassivaResultadoDtoEstado}
     */
    @jakarta.annotation.Nullable
    public LivenessPassivaResultadoDtoEstado getEstado() {
        return this.estado;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("concluidoEm", (n) -> { this.setConcluidoEm(n.getStringValue()); });
        deserializerMap.put("criadoEm", (n) -> { this.setCriadoEm(n.getStringValue()); });
        deserializerMap.put("desfecho", (n) -> { this.setDesfecho(n.getEnumValue(LivenessPassivaResultadoDtoDesfecho::forValue)); });
        deserializerMap.put("estado", (n) -> { this.setEstado(n.getEnumValue(LivenessPassivaResultadoDtoEstado::forValue)); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("nota", (n) -> { this.setNota(n.getStringValue()); });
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
     * Gets the nota property value. Nota da anlise (texto decimal de 4 casas, 01); presente quando o fornecedor avaliou a captura; pode ser nula em `reprovada`.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNota() {
        return this.nota;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("concluidoEm", this.getConcluidoEm());
        writer.writeStringValue("criadoEm", this.getCriadoEm());
        writer.writeEnumValue("desfecho", this.getDesfecho());
        writer.writeEnumValue("estado", this.getEstado());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("nota", this.getNota());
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
     * Sets the concluidoEm property value. The concluidoEm property
     * @param value Value to set for the concluidoEm property.
     */
    public void setConcluidoEm(@jakarta.annotation.Nullable final String value) {
        this.concluidoEm = value;
    }
    /**
     * Sets the criadoEm property value. The criadoEm property
     * @param value Value to set for the criadoEm property.
     */
    public void setCriadoEm(@jakarta.annotation.Nullable final String value) {
        this.criadoEm = value;
    }
    /**
     * Sets the desfecho property value. The desfecho property
     * @param value Value to set for the desfecho property.
     */
    public void setDesfecho(@jakarta.annotation.Nullable final LivenessPassivaResultadoDtoDesfecho value) {
        this.desfecho = value;
    }
    /**
     * Sets the estado property value. The estado property
     * @param value Value to set for the estado property.
     */
    public void setEstado(@jakarta.annotation.Nullable final LivenessPassivaResultadoDtoEstado value) {
        this.estado = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the nota property value. Nota da anlise (texto decimal de 4 casas, 01); presente quando o fornecedor avaliou a captura; pode ser nula em `reprovada`.
     * @param value Value to set for the nota property.
     */
    public void setNota(@jakarta.annotation.Nullable final String value) {
        this.nota = value;
    }
}
