package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DocumentoConsultaConcluidaDtoDadosEstrangeiroClassificacao implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Confiana de 0 a 1.
     */
    private Double confianca;
    /**
     * Valor normalizado; `null` quando no lido.
     */
    private String valor;
    /**
     * Instantiates a new {@link DocumentoConsultaConcluidaDtoDadosEstrangeiroClassificacao} and sets the default values.
     */
    public DocumentoConsultaConcluidaDtoDadosEstrangeiroClassificacao() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DocumentoConsultaConcluidaDtoDadosEstrangeiroClassificacao}
     */
    @jakarta.annotation.Nonnull
    public static DocumentoConsultaConcluidaDtoDadosEstrangeiroClassificacao createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DocumentoConsultaConcluidaDtoDadosEstrangeiroClassificacao();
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
     * Gets the confianca property value. Confiana de 0 a 1.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getConfianca() {
        return this.confianca;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("confianca", (n) -> { this.setConfianca(n.getDoubleValue()); });
        deserializerMap.put("valor", (n) -> { this.setValor(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the valor property value. Valor normalizado; `null` quando no lido.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getValor() {
        return this.valor;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("confianca", this.getConfianca());
        writer.writeStringValue("valor", this.getValor());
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
     * Sets the confianca property value. Confiana de 0 a 1.
     * @param value Value to set for the confianca property.
     */
    public void setConfianca(@jakarta.annotation.Nullable final Double value) {
        this.confianca = value;
    }
    /**
     * Sets the valor property value. Valor normalizado; `null` quando no lido.
     * @param value Value to set for the valor property.
     */
    public void setValor(@jakarta.annotation.Nullable final String value) {
        this.valor = value;
    }
}
