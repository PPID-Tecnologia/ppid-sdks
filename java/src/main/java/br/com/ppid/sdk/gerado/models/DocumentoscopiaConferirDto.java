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
public class DocumentoscopiaConferirDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * CPF a conferir (11 dgitos, sem pontuao).
     */
    private String cpf;
    /**
     * Data de nascimento (data civil).
     */
    private LocalDate nascimento;
    /**
     * Nome completo a conferir.
     */
    private String nome;
    /**
     * Nome da me a conferir.
     */
    private String nomeMae;
    /**
     * Instantiates a new {@link DocumentoscopiaConferirDto} and sets the default values.
     */
    public DocumentoscopiaConferirDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DocumentoscopiaConferirDto}
     */
    @jakarta.annotation.Nonnull
    public static DocumentoscopiaConferirDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DocumentoscopiaConferirDto();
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
     * Gets the cpf property value. CPF a conferir (11 dgitos, sem pontuao).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCpf() {
        return this.cpf;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("cpf", (n) -> { this.setCpf(n.getStringValue()); });
        deserializerMap.put("nascimento", (n) -> { this.setNascimento(n.getLocalDateValue()); });
        deserializerMap.put("nome", (n) -> { this.setNome(n.getStringValue()); });
        deserializerMap.put("nomeMae", (n) -> { this.setNomeMae(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the nascimento property value. Data de nascimento (data civil).
     * @return a {@link LocalDate}
     */
    @jakarta.annotation.Nullable
    public LocalDate getNascimento() {
        return this.nascimento;
    }
    /**
     * Gets the nome property value. Nome completo a conferir.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNome() {
        return this.nome;
    }
    /**
     * Gets the nomeMae property value. Nome da me a conferir.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNomeMae() {
        return this.nomeMae;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("cpf", this.getCpf());
        writer.writeLocalDateValue("nascimento", this.getNascimento());
        writer.writeStringValue("nome", this.getNome());
        writer.writeStringValue("nomeMae", this.getNomeMae());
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
     * Sets the cpf property value. CPF a conferir (11 dgitos, sem pontuao).
     * @param value Value to set for the cpf property.
     */
    public void setCpf(@jakarta.annotation.Nullable final String value) {
        this.cpf = value;
    }
    /**
     * Sets the nascimento property value. Data de nascimento (data civil).
     * @param value Value to set for the nascimento property.
     */
    public void setNascimento(@jakarta.annotation.Nullable final LocalDate value) {
        this.nascimento = value;
    }
    /**
     * Sets the nome property value. Nome completo a conferir.
     * @param value Value to set for the nome property.
     */
    public void setNome(@jakarta.annotation.Nullable final String value) {
        this.nome = value;
    }
    /**
     * Sets the nomeMae property value. Nome da me a conferir.
     * @param value Value to set for the nomeMae property.
     */
    public void setNomeMae(@jakarta.annotation.Nullable final String value) {
        this.nomeMae = value;
    }
}
