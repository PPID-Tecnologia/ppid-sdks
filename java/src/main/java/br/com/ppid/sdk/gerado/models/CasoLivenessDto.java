package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoLivenessDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * 1, ou 2 na nova coleta da Liveness pedida pela mesa.
     */
    private Double coleta;
    /**
     * Desfecho da Liveness da coleta vigente; `null` em andamento.
     */
    private String desfecho;
    /**
     * Tentativas abertas em todas as sesses da Liveness do caso.
     */
    private Double tentativas;
    /**
     * Instantiates a new {@link CasoLivenessDto} and sets the default values.
     */
    public CasoLivenessDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoLivenessDto}
     */
    @jakarta.annotation.Nonnull
    public static CasoLivenessDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoLivenessDto();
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
     * Gets the coleta property value. 1, ou 2 na nova coleta da Liveness pedida pela mesa.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getColeta() {
        return this.coleta;
    }
    /**
     * Gets the desfecho property value. Desfecho da Liveness da coleta vigente; `null` em andamento.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDesfecho() {
        return this.desfecho;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("coleta", (n) -> { this.setColeta(n.getDoubleValue()); });
        deserializerMap.put("desfecho", (n) -> { this.setDesfecho(n.getStringValue()); });
        deserializerMap.put("tentativas", (n) -> { this.setTentativas(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the tentativas property value. Tentativas abertas em todas as sesses da Liveness do caso.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTentativas() {
        return this.tentativas;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("coleta", this.getColeta());
        writer.writeStringValue("desfecho", this.getDesfecho());
        writer.writeDoubleValue("tentativas", this.getTentativas());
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
     * Sets the coleta property value. 1, ou 2 na nova coleta da Liveness pedida pela mesa.
     * @param value Value to set for the coleta property.
     */
    public void setColeta(@jakarta.annotation.Nullable final Double value) {
        this.coleta = value;
    }
    /**
     * Sets the desfecho property value. Desfecho da Liveness da coleta vigente; `null` em andamento.
     * @param value Value to set for the desfecho property.
     */
    public void setDesfecho(@jakarta.annotation.Nullable final String value) {
        this.desfecho = value;
    }
    /**
     * Sets the tentativas property value. Tentativas abertas em todas as sesses da Liveness do caso.
     * @param value Value to set for the tentativas property.
     */
    public void setTentativas(@jakarta.annotation.Nullable final Double value) {
        this.tentativas = value;
    }
}
