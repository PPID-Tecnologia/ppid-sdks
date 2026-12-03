package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoVerificacaoDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The estado property
     */
    private CasoVerificacaoDtoEstado estado;
    /**
     * Resumo do resultado sem dado pessoal nem bruto de fornecedor; `null` sem resultado.
     */
    private CasoVerificacaoDtoResultado resultado;
    /**
     * The tipo property
     */
    private CasoVerificacaoDtoTipo tipo;
    /**
     * Instantiates a new {@link CasoVerificacaoDto} and sets the default values.
     */
    public CasoVerificacaoDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoVerificacaoDto}
     */
    @jakarta.annotation.Nonnull
    public static CasoVerificacaoDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoVerificacaoDto();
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
     * Gets the estado property value. The estado property
     * @return a {@link CasoVerificacaoDtoEstado}
     */
    @jakarta.annotation.Nullable
    public CasoVerificacaoDtoEstado getEstado() {
        return this.estado;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("estado", (n) -> { this.setEstado(n.getEnumValue(CasoVerificacaoDtoEstado::forValue)); });
        deserializerMap.put("resultado", (n) -> { this.setResultado(n.getObjectValue(CasoVerificacaoDtoResultado::createFromDiscriminatorValue)); });
        deserializerMap.put("tipo", (n) -> { this.setTipo(n.getEnumValue(CasoVerificacaoDtoTipo::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the resultado property value. Resumo do resultado sem dado pessoal nem bruto de fornecedor; `null` sem resultado.
     * @return a {@link CasoVerificacaoDtoResultado}
     */
    @jakarta.annotation.Nullable
    public CasoVerificacaoDtoResultado getResultado() {
        return this.resultado;
    }
    /**
     * Gets the tipo property value. The tipo property
     * @return a {@link CasoVerificacaoDtoTipo}
     */
    @jakarta.annotation.Nullable
    public CasoVerificacaoDtoTipo getTipo() {
        return this.tipo;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("estado", this.getEstado());
        writer.writeObjectValue("resultado", this.getResultado());
        writer.writeEnumValue("tipo", this.getTipo());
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
     * Sets the estado property value. The estado property
     * @param value Value to set for the estado property.
     */
    public void setEstado(@jakarta.annotation.Nullable final CasoVerificacaoDtoEstado value) {
        this.estado = value;
    }
    /**
     * Sets the resultado property value. Resumo do resultado sem dado pessoal nem bruto de fornecedor; `null` sem resultado.
     * @param value Value to set for the resultado property.
     */
    public void setResultado(@jakarta.annotation.Nullable final CasoVerificacaoDtoResultado value) {
        this.resultado = value;
    }
    /**
     * Sets the tipo property value. The tipo property
     * @param value Value to set for the tipo property.
     */
    public void setTipo(@jakarta.annotation.Nullable final CasoVerificacaoDtoTipo value) {
        this.tipo = value;
    }
}
