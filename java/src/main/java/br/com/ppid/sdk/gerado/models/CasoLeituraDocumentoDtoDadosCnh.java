package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoLeituraDocumentoDtoDadosCnh implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The categoria property
     */
    private CasoLeituraDocumentoDtoDadosCnhCategoria categoria;
    /**
     * The espelho property
     */
    private CasoLeituraDocumentoDtoDadosCnhEspelho espelho;
    /**
     * The numeroRegistro property
     */
    private CasoLeituraDocumentoDtoDadosCnhNumeroRegistro numeroRegistro;
    /**
     * The observacoes property
     */
    private CasoLeituraDocumentoDtoDadosCnhObservacoes observacoes;
    /**
     * The primeiraHabilitacao property
     */
    private CasoLeituraDocumentoDtoDadosCnhPrimeiraHabilitacao primeiraHabilitacao;
    /**
     * The renach property
     */
    private CasoLeituraDocumentoDtoDadosCnhRenach renach;
    /**
     * Instantiates a new {@link CasoLeituraDocumentoDtoDadosCnh} and sets the default values.
     */
    public CasoLeituraDocumentoDtoDadosCnh() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoLeituraDocumentoDtoDadosCnh}
     */
    @jakarta.annotation.Nonnull
    public static CasoLeituraDocumentoDtoDadosCnh createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoLeituraDocumentoDtoDadosCnh();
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
     * @return a {@link CasoLeituraDocumentoDtoDadosCnhCategoria}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDadosCnhCategoria getCategoria() {
        return this.categoria;
    }
    /**
     * Gets the espelho property value. The espelho property
     * @return a {@link CasoLeituraDocumentoDtoDadosCnhEspelho}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDadosCnhEspelho getEspelho() {
        return this.espelho;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("categoria", (n) -> { this.setCategoria(n.getObjectValue(CasoLeituraDocumentoDtoDadosCnhCategoria::createFromDiscriminatorValue)); });
        deserializerMap.put("espelho", (n) -> { this.setEspelho(n.getObjectValue(CasoLeituraDocumentoDtoDadosCnhEspelho::createFromDiscriminatorValue)); });
        deserializerMap.put("numeroRegistro", (n) -> { this.setNumeroRegistro(n.getObjectValue(CasoLeituraDocumentoDtoDadosCnhNumeroRegistro::createFromDiscriminatorValue)); });
        deserializerMap.put("observacoes", (n) -> { this.setObservacoes(n.getObjectValue(CasoLeituraDocumentoDtoDadosCnhObservacoes::createFromDiscriminatorValue)); });
        deserializerMap.put("primeiraHabilitacao", (n) -> { this.setPrimeiraHabilitacao(n.getObjectValue(CasoLeituraDocumentoDtoDadosCnhPrimeiraHabilitacao::createFromDiscriminatorValue)); });
        deserializerMap.put("renach", (n) -> { this.setRenach(n.getObjectValue(CasoLeituraDocumentoDtoDadosCnhRenach::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the numeroRegistro property value. The numeroRegistro property
     * @return a {@link CasoLeituraDocumentoDtoDadosCnhNumeroRegistro}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDadosCnhNumeroRegistro getNumeroRegistro() {
        return this.numeroRegistro;
    }
    /**
     * Gets the observacoes property value. The observacoes property
     * @return a {@link CasoLeituraDocumentoDtoDadosCnhObservacoes}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDadosCnhObservacoes getObservacoes() {
        return this.observacoes;
    }
    /**
     * Gets the primeiraHabilitacao property value. The primeiraHabilitacao property
     * @return a {@link CasoLeituraDocumentoDtoDadosCnhPrimeiraHabilitacao}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDadosCnhPrimeiraHabilitacao getPrimeiraHabilitacao() {
        return this.primeiraHabilitacao;
    }
    /**
     * Gets the renach property value. The renach property
     * @return a {@link CasoLeituraDocumentoDtoDadosCnhRenach}
     */
    @jakarta.annotation.Nullable
    public CasoLeituraDocumentoDtoDadosCnhRenach getRenach() {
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
    public void setCategoria(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDadosCnhCategoria value) {
        this.categoria = value;
    }
    /**
     * Sets the espelho property value. The espelho property
     * @param value Value to set for the espelho property.
     */
    public void setEspelho(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDadosCnhEspelho value) {
        this.espelho = value;
    }
    /**
     * Sets the numeroRegistro property value. The numeroRegistro property
     * @param value Value to set for the numeroRegistro property.
     */
    public void setNumeroRegistro(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDadosCnhNumeroRegistro value) {
        this.numeroRegistro = value;
    }
    /**
     * Sets the observacoes property value. The observacoes property
     * @param value Value to set for the observacoes property.
     */
    public void setObservacoes(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDadosCnhObservacoes value) {
        this.observacoes = value;
    }
    /**
     * Sets the primeiraHabilitacao property value. The primeiraHabilitacao property
     * @param value Value to set for the primeiraHabilitacao property.
     */
    public void setPrimeiraHabilitacao(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDadosCnhPrimeiraHabilitacao value) {
        this.primeiraHabilitacao = value;
    }
    /**
     * Sets the renach property value. The renach property
     * @param value Value to set for the renach property.
     */
    public void setRenach(@jakarta.annotation.Nullable final CasoLeituraDocumentoDtoDadosCnhRenach value) {
        this.renach = value;
    }
}
