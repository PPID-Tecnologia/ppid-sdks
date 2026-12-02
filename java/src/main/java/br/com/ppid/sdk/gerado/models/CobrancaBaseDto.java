package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CobrancaBaseDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * S com o processo concludo; `null` antes.
     */
    private CobrancaBaseDtoEfeito efeito;
    /**
     * Valor reservado da base (total da admisso).
     */
    private ValorDto valor;
    /**
     * Instantiates a new {@link CobrancaBaseDto} and sets the default values.
     */
    public CobrancaBaseDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CobrancaBaseDto}
     */
    @jakarta.annotation.Nonnull
    public static CobrancaBaseDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CobrancaBaseDto();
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
     * Gets the efeito property value. S com o processo concludo; `null` antes.
     * @return a {@link CobrancaBaseDtoEfeito}
     */
    @jakarta.annotation.Nullable
    public CobrancaBaseDtoEfeito getEfeito() {
        return this.efeito;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("efeito", (n) -> { this.setEfeito(n.getEnumValue(CobrancaBaseDtoEfeito::forValue)); });
        deserializerMap.put("valor", (n) -> { this.setValor(n.getObjectValue(ValorDto::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the valor property value. Valor reservado da base (total da admisso).
     * @return a {@link ValorDto}
     */
    @jakarta.annotation.Nullable
    public ValorDto getValor() {
        return this.valor;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("efeito", this.getEfeito());
        writer.writeObjectValue("valor", this.getValor());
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
     * Sets the efeito property value. S com o processo concludo; `null` antes.
     * @param value Value to set for the efeito property.
     */
    public void setEfeito(@jakarta.annotation.Nullable final CobrancaBaseDtoEfeito value) {
        this.efeito = value;
    }
    /**
     * Sets the valor property value. Valor reservado da base (total da admisso).
     * @param value Value to set for the valor property.
     */
    public void setValor(@jakarta.annotation.Nullable final ValorDto value) {
        this.valor = value;
    }
}
