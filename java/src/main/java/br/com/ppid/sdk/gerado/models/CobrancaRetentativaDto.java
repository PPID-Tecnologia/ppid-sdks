package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CobrancaRetentativaDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The efeito property
     */
    private CobrancaRetentativaDtoEfeito efeito;
    /**
     * The reserva property
     */
    private String reserva;
    /**
     * The sessao property
     */
    private String sessao;
    /**
     * The valor property
     */
    private ValorDto valor;
    /**
     * Instantiates a new {@link CobrancaRetentativaDto} and sets the default values.
     */
    public CobrancaRetentativaDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CobrancaRetentativaDto}
     */
    @jakarta.annotation.Nonnull
    public static CobrancaRetentativaDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CobrancaRetentativaDto();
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
     * Gets the efeito property value. The efeito property
     * @return a {@link CobrancaRetentativaDtoEfeito}
     */
    @jakarta.annotation.Nullable
    public CobrancaRetentativaDtoEfeito getEfeito() {
        return this.efeito;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("efeito", (n) -> { this.setEfeito(n.getEnumValue(CobrancaRetentativaDtoEfeito::forValue)); });
        deserializerMap.put("reserva", (n) -> { this.setReserva(n.getStringValue()); });
        deserializerMap.put("sessao", (n) -> { this.setSessao(n.getStringValue()); });
        deserializerMap.put("valor", (n) -> { this.setValor(n.getObjectValue(ValorDto::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the reserva property value. The reserva property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReserva() {
        return this.reserva;
    }
    /**
     * Gets the sessao property value. The sessao property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSessao() {
        return this.sessao;
    }
    /**
     * Gets the valor property value. The valor property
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
        writer.writeStringValue("reserva", this.getReserva());
        writer.writeStringValue("sessao", this.getSessao());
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
     * Sets the efeito property value. The efeito property
     * @param value Value to set for the efeito property.
     */
    public void setEfeito(@jakarta.annotation.Nullable final CobrancaRetentativaDtoEfeito value) {
        this.efeito = value;
    }
    /**
     * Sets the reserva property value. The reserva property
     * @param value Value to set for the reserva property.
     */
    public void setReserva(@jakarta.annotation.Nullable final String value) {
        this.reserva = value;
    }
    /**
     * Sets the sessao property value. The sessao property
     * @param value Value to set for the sessao property.
     */
    public void setSessao(@jakarta.annotation.Nullable final String value) {
        this.sessao = value;
    }
    /**
     * Sets the valor property value. The valor property
     * @param value Value to set for the valor property.
     */
    public void setValor(@jakarta.annotation.Nullable final ValorDto value) {
        this.valor = value;
    }
}
