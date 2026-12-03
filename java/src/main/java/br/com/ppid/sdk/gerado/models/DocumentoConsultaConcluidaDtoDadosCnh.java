package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DocumentoConsultaConcluidaDtoDadosCnh implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The categoria property
     */
    private DocumentoConsultaConcluidaDtoDadosCnhCategoria categoria;
    /**
     * The espelho property
     */
    private DocumentoConsultaConcluidaDtoDadosCnhEspelho espelho;
    /**
     * The numeroRegistro property
     */
    private DocumentoConsultaConcluidaDtoDadosCnhNumeroRegistro numeroRegistro;
    /**
     * The observacoes property
     */
    private DocumentoConsultaConcluidaDtoDadosCnhObservacoes observacoes;
    /**
     * The primeiraHabilitacao property
     */
    private DocumentoConsultaConcluidaDtoDadosCnhPrimeiraHabilitacao primeiraHabilitacao;
    /**
     * The renach property
     */
    private DocumentoConsultaConcluidaDtoDadosCnhRenach renach;
    /**
     * Instantiates a new {@link DocumentoConsultaConcluidaDtoDadosCnh} and sets the default values.
     */
    public DocumentoConsultaConcluidaDtoDadosCnh() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DocumentoConsultaConcluidaDtoDadosCnh}
     */
    @jakarta.annotation.Nonnull
    public static DocumentoConsultaConcluidaDtoDadosCnh createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DocumentoConsultaConcluidaDtoDadosCnh();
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
     * Gets the categoria property value. The categoria property
     * @return a {@link DocumentoConsultaConcluidaDtoDadosCnhCategoria}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaConcluidaDtoDadosCnhCategoria getCategoria() {
        return this.categoria;
    }
    /**
     * Gets the espelho property value. The espelho property
     * @return a {@link DocumentoConsultaConcluidaDtoDadosCnhEspelho}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaConcluidaDtoDadosCnhEspelho getEspelho() {
        return this.espelho;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("categoria", (n) -> { this.setCategoria(n.getObjectValue(DocumentoConsultaConcluidaDtoDadosCnhCategoria::createFromDiscriminatorValue)); });
        deserializerMap.put("espelho", (n) -> { this.setEspelho(n.getObjectValue(DocumentoConsultaConcluidaDtoDadosCnhEspelho::createFromDiscriminatorValue)); });
        deserializerMap.put("numeroRegistro", (n) -> { this.setNumeroRegistro(n.getObjectValue(DocumentoConsultaConcluidaDtoDadosCnhNumeroRegistro::createFromDiscriminatorValue)); });
        deserializerMap.put("observacoes", (n) -> { this.setObservacoes(n.getObjectValue(DocumentoConsultaConcluidaDtoDadosCnhObservacoes::createFromDiscriminatorValue)); });
        deserializerMap.put("primeiraHabilitacao", (n) -> { this.setPrimeiraHabilitacao(n.getObjectValue(DocumentoConsultaConcluidaDtoDadosCnhPrimeiraHabilitacao::createFromDiscriminatorValue)); });
        deserializerMap.put("renach", (n) -> { this.setRenach(n.getObjectValue(DocumentoConsultaConcluidaDtoDadosCnhRenach::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the numeroRegistro property value. The numeroRegistro property
     * @return a {@link DocumentoConsultaConcluidaDtoDadosCnhNumeroRegistro}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaConcluidaDtoDadosCnhNumeroRegistro getNumeroRegistro() {
        return this.numeroRegistro;
    }
    /**
     * Gets the observacoes property value. The observacoes property
     * @return a {@link DocumentoConsultaConcluidaDtoDadosCnhObservacoes}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaConcluidaDtoDadosCnhObservacoes getObservacoes() {
        return this.observacoes;
    }
    /**
     * Gets the primeiraHabilitacao property value. The primeiraHabilitacao property
     * @return a {@link DocumentoConsultaConcluidaDtoDadosCnhPrimeiraHabilitacao}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaConcluidaDtoDadosCnhPrimeiraHabilitacao getPrimeiraHabilitacao() {
        return this.primeiraHabilitacao;
    }
    /**
     * Gets the renach property value. The renach property
     * @return a {@link DocumentoConsultaConcluidaDtoDadosCnhRenach}
     */
    @jakarta.annotation.Nullable
    public DocumentoConsultaConcluidaDtoDadosCnhRenach getRenach() {
        return this.renach;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("categoria", this.getCategoria());
        writer.writeObjectValue("espelho", this.getEspelho());
        writer.writeObjectValue("numeroRegistro", this.getNumeroRegistro());
        writer.writeObjectValue("observacoes", this.getObservacoes());
        writer.writeObjectValue("primeiraHabilitacao", this.getPrimeiraHabilitacao());
        writer.writeObjectValue("renach", this.getRenach());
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
     * Sets the categoria property value. The categoria property
     * @param value Value to set for the categoria property.
     */
    public void setCategoria(@jakarta.annotation.Nullable final DocumentoConsultaConcluidaDtoDadosCnhCategoria value) {
        this.categoria = value;
    }
    /**
     * Sets the espelho property value. The espelho property
     * @param value Value to set for the espelho property.
     */
    public void setEspelho(@jakarta.annotation.Nullable final DocumentoConsultaConcluidaDtoDadosCnhEspelho value) {
        this.espelho = value;
    }
    /**
     * Sets the numeroRegistro property value. The numeroRegistro property
     * @param value Value to set for the numeroRegistro property.
     */
    public void setNumeroRegistro(@jakarta.annotation.Nullable final DocumentoConsultaConcluidaDtoDadosCnhNumeroRegistro value) {
        this.numeroRegistro = value;
    }
    /**
     * Sets the observacoes property value. The observacoes property
     * @param value Value to set for the observacoes property.
     */
    public void setObservacoes(@jakarta.annotation.Nullable final DocumentoConsultaConcluidaDtoDadosCnhObservacoes value) {
        this.observacoes = value;
    }
    /**
     * Sets the primeiraHabilitacao property value. The primeiraHabilitacao property
     * @param value Value to set for the primeiraHabilitacao property.
     */
    public void setPrimeiraHabilitacao(@jakarta.annotation.Nullable final DocumentoConsultaConcluidaDtoDadosCnhPrimeiraHabilitacao value) {
        this.primeiraHabilitacao = value;
    }
    /**
     * Sets the renach property value. The renach property
     * @param value Value to set for the renach property.
     */
    public void setRenach(@jakarta.annotation.Nullable final DocumentoConsultaConcluidaDtoDadosCnhRenach value) {
        this.renach = value;
    }
}
