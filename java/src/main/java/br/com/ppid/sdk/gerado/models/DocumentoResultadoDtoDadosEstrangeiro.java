package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DocumentoResultadoDtoDadosEstrangeiro implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The classificacao property
     */
    private DocumentoResultadoDtoDadosEstrangeiroClassificacao classificacao;
    /**
     * The passaporte property
     */
    private DocumentoResultadoDtoDadosEstrangeiroPassaporte passaporte;
    /**
     * The rnm property
     */
    private DocumentoResultadoDtoDadosEstrangeiroRnm rnm;
    /**
     * Instantiates a new {@link DocumentoResultadoDtoDadosEstrangeiro} and sets the default values.
     */
    public DocumentoResultadoDtoDadosEstrangeiro() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DocumentoResultadoDtoDadosEstrangeiro}
     */
    @jakarta.annotation.Nonnull
    public static DocumentoResultadoDtoDadosEstrangeiro createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DocumentoResultadoDtoDadosEstrangeiro();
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
     * Gets the classificacao property value. The classificacao property
     * @return a {@link DocumentoResultadoDtoDadosEstrangeiroClassificacao}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosEstrangeiroClassificacao getClassificacao() {
        return this.classificacao;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("classificacao", (n) -> { this.setClassificacao(n.getObjectValue(DocumentoResultadoDtoDadosEstrangeiroClassificacao::createFromDiscriminatorValue)); });
        deserializerMap.put("passaporte", (n) -> { this.setPassaporte(n.getObjectValue(DocumentoResultadoDtoDadosEstrangeiroPassaporte::createFromDiscriminatorValue)); });
        deserializerMap.put("rnm", (n) -> { this.setRnm(n.getObjectValue(DocumentoResultadoDtoDadosEstrangeiroRnm::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the passaporte property value. The passaporte property
     * @return a {@link DocumentoResultadoDtoDadosEstrangeiroPassaporte}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosEstrangeiroPassaporte getPassaporte() {
        return this.passaporte;
    }
    /**
     * Gets the rnm property value. The rnm property
     * @return a {@link DocumentoResultadoDtoDadosEstrangeiroRnm}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosEstrangeiroRnm getRnm() {
        return this.rnm;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("classificacao", this.getClassificacao());
        writer.writeObjectValue("passaporte", this.getPassaporte());
        writer.writeObjectValue("rnm", this.getRnm());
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
     * Sets the classificacao property value. The classificacao property
     * @param value Value to set for the classificacao property.
     */
    public void setClassificacao(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosEstrangeiroClassificacao value) {
        this.classificacao = value;
    }
    /**
     * Sets the passaporte property value. The passaporte property
     * @param value Value to set for the passaporte property.
     */
    public void setPassaporte(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosEstrangeiroPassaporte value) {
        this.passaporte = value;
    }
    /**
     * Sets the rnm property value. The rnm property
     * @param value Value to set for the rnm property.
     */
    public void setRnm(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosEstrangeiroRnm value) {
        this.rnm = value;
    }
}
