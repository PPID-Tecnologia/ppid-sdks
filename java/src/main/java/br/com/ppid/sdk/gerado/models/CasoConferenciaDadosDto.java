package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoConferenciaDadosDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * S se o CPF foi informado (s dgitos).
     */
    private CasoConferenciaDadosDtoCpf cpf;
    /**
     * S se o nascimento foi informado (data civil).
     */
    private CasoConferenciaDadosDtoDataNascimento dataNascimento;
    /**
     * S se o nome foi informado (similaridade do OCR).
     */
    private CasoConferenciaDadosDtoNome nome;
    /**
     * Instantiates a new {@link CasoConferenciaDadosDto} and sets the default values.
     */
    public CasoConferenciaDadosDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoConferenciaDadosDto}
     */
    @jakarta.annotation.Nonnull
    public static CasoConferenciaDadosDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoConferenciaDadosDto();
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
     * Gets the cpf property value. S se o CPF foi informado (s dgitos).
     * @return a {@link CasoConferenciaDadosDtoCpf}
     */
    @jakarta.annotation.Nullable
    public CasoConferenciaDadosDtoCpf getCpf() {
        return this.cpf;
    }
    /**
     * Gets the dataNascimento property value. S se o nascimento foi informado (data civil).
     * @return a {@link CasoConferenciaDadosDtoDataNascimento}
     */
    @jakarta.annotation.Nullable
    public CasoConferenciaDadosDtoDataNascimento getDataNascimento() {
        return this.dataNascimento;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("cpf", (n) -> { this.setCpf(n.getEnumValue(CasoConferenciaDadosDtoCpf::forValue)); });
        deserializerMap.put("dataNascimento", (n) -> { this.setDataNascimento(n.getEnumValue(CasoConferenciaDadosDtoDataNascimento::forValue)); });
        deserializerMap.put("nome", (n) -> { this.setNome(n.getEnumValue(CasoConferenciaDadosDtoNome::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the nome property value. S se o nome foi informado (similaridade do OCR).
     * @return a {@link CasoConferenciaDadosDtoNome}
     */
    @jakarta.annotation.Nullable
    public CasoConferenciaDadosDtoNome getNome() {
        return this.nome;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("cpf", this.getCpf());
        writer.writeEnumValue("dataNascimento", this.getDataNascimento());
        writer.writeEnumValue("nome", this.getNome());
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
     * Sets the cpf property value. S se o CPF foi informado (s dgitos).
     * @param value Value to set for the cpf property.
     */
    public void setCpf(@jakarta.annotation.Nullable final CasoConferenciaDadosDtoCpf value) {
        this.cpf = value;
    }
    /**
     * Sets the dataNascimento property value. S se o nascimento foi informado (data civil).
     * @param value Value to set for the dataNascimento property.
     */
    public void setDataNascimento(@jakarta.annotation.Nullable final CasoConferenciaDadosDtoDataNascimento value) {
        this.dataNascimento = value;
    }
    /**
     * Sets the nome property value. S se o nome foi informado (similaridade do OCR).
     * @param value Value to set for the nome property.
     */
    public void setNome(@jakarta.annotation.Nullable final CasoConferenciaDadosDtoNome value) {
        this.nome = value;
    }
}
