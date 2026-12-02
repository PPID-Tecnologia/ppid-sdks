package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class KycPersonDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * CPF com 11 dgitos, sem mscara.
     */
    private String cpf;
    /**
     * Data civil (AAAA-MM-DD) entre 1900-01-01 e hoje em America/Sao_Paulo.
     */
    private LocalDate dataNascimento;
    /**
     * Nome (normalizado: NFC e espaos).
     */
    private String nome;
    /**
     * Instantiates a new {@link KycPersonDto} and sets the default values.
     */
    public KycPersonDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link KycPersonDto}
     */
    @jakarta.annotation.Nonnull
    public static KycPersonDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new KycPersonDto();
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
     * Gets the cpf property value. CPF com 11 dgitos, sem mscara.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCpf() {
        return this.cpf;
    }
    /**
     * Gets the dataNascimento property value. Data civil (AAAA-MM-DD) entre 1900-01-01 e hoje em America/Sao_Paulo.
     * @return a {@link LocalDate}
     */
    @jakarta.annotation.Nullable
    public LocalDate getDataNascimento() {
        return this.dataNascimento;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("cpf", (n) -> { this.setCpf(n.getStringValue()); });
        deserializerMap.put("dataNascimento", (n) -> { this.setDataNascimento(n.getLocalDateValue()); });
        deserializerMap.put("nome", (n) -> { this.setNome(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the nome property value. Nome (normalizado: NFC e espaos).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNome() {
        return this.nome;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("cpf", this.getCpf());
        writer.writeLocalDateValue("dataNascimento", this.getDataNascimento());
        writer.writeStringValue("nome", this.getNome());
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
     * Sets the cpf property value. CPF com 11 dgitos, sem mscara.
     * @param value Value to set for the cpf property.
     */
    public void setCpf(@jakarta.annotation.Nullable final String value) {
        this.cpf = value;
    }
    /**
     * Sets the dataNascimento property value. Data civil (AAAA-MM-DD) entre 1900-01-01 e hoje em America/Sao_Paulo.
     * @param value Value to set for the dataNascimento property.
     */
    public void setDataNascimento(@jakarta.annotation.Nullable final LocalDate value) {
        this.dataNascimento = value;
    }
    /**
     * Sets the nome property value. Nome (normalizado: NFC e espaos).
     * @param value Value to set for the nome property.
     */
    public void setNome(@jakarta.annotation.Nullable final String value) {
        this.nome = value;
    }
}
