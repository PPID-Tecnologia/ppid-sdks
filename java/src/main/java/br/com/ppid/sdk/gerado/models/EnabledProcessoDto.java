package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class EnabledProcessoDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The prazo property
     */
    private EnabledPrazoDto prazo;
    /**
     * The vagas property
     */
    private java.util.List<EnabledVagaDto> vagas;
    /**
     * Instantiates a new {@link EnabledProcessoDto} and sets the default values.
     */
    public EnabledProcessoDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link EnabledProcessoDto}
     */
    @jakarta.annotation.Nonnull
    public static EnabledProcessoDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new EnabledProcessoDto();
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
        deserializerMap.put("prazo", (n) -> { this.setPrazo(n.getObjectValue(EnabledPrazoDto::createFromDiscriminatorValue)); });
        deserializerMap.put("vagas", (n) -> { this.setVagas(n.getCollectionOfObjectValues(EnabledVagaDto::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the prazo property value. The prazo property
     * @return a {@link EnabledPrazoDto}
     */
    @jakarta.annotation.Nullable
    public EnabledPrazoDto getPrazo() {
        return this.prazo;
    }
    /**
     * Gets the vagas property value. The vagas property
     * @return a {@link java.util.List<EnabledVagaDto>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<EnabledVagaDto> getVagas() {
        return this.vagas;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("prazo", this.getPrazo());
        writer.writeCollectionOfObjectValues("vagas", this.getVagas());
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
     * Sets the prazo property value. The prazo property
     * @param value Value to set for the prazo property.
     */
    public void setPrazo(@jakarta.annotation.Nullable final EnabledPrazoDto value) {
        this.prazo = value;
    }
    /**
     * Sets the vagas property value. The vagas property
     * @param value Value to set for the vagas property.
     */
    public void setVagas(@jakarta.annotation.Nullable final java.util.List<EnabledVagaDto> value) {
        this.vagas = value;
    }
}
