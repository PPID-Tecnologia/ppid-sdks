package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DocumentoResultadoDtoDadosEmissao implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The dataEmissao property
     */
    private DocumentoResultadoDtoDadosEmissaoDataEmissao dataEmissao;
    /**
     * The local property
     */
    private DocumentoResultadoDtoDadosEmissaoLocal local;
    /**
     * The validade property
     */
    private DocumentoResultadoDtoDadosEmissaoValidade validade;
    /**
     * The via property
     */
    private DocumentoResultadoDtoDadosEmissaoVia via;
    /**
     * Instantiates a new {@link DocumentoResultadoDtoDadosEmissao} and sets the default values.
     */
    public DocumentoResultadoDtoDadosEmissao() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DocumentoResultadoDtoDadosEmissao}
     */
    @jakarta.annotation.Nonnull
    public static DocumentoResultadoDtoDadosEmissao createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DocumentoResultadoDtoDadosEmissao();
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
     * Gets the dataEmissao property value. The dataEmissao property
     * @return a {@link DocumentoResultadoDtoDadosEmissaoDataEmissao}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosEmissaoDataEmissao getDataEmissao() {
        return this.dataEmissao;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("dataEmissao", (n) -> { this.setDataEmissao(n.getObjectValue(DocumentoResultadoDtoDadosEmissaoDataEmissao::createFromDiscriminatorValue)); });
        deserializerMap.put("local", (n) -> { this.setLocal(n.getObjectValue(DocumentoResultadoDtoDadosEmissaoLocal::createFromDiscriminatorValue)); });
        deserializerMap.put("validade", (n) -> { this.setValidade(n.getObjectValue(DocumentoResultadoDtoDadosEmissaoValidade::createFromDiscriminatorValue)); });
        deserializerMap.put("via", (n) -> { this.setVia(n.getObjectValue(DocumentoResultadoDtoDadosEmissaoVia::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the local property value. The local property
     * @return a {@link DocumentoResultadoDtoDadosEmissaoLocal}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosEmissaoLocal getLocal() {
        return this.local;
    }
    /**
     * Gets the validade property value. The validade property
     * @return a {@link DocumentoResultadoDtoDadosEmissaoValidade}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosEmissaoValidade getValidade() {
        return this.validade;
    }
    /**
     * Gets the via property value. The via property
     * @return a {@link DocumentoResultadoDtoDadosEmissaoVia}
     */
    @jakarta.annotation.Nullable
    public DocumentoResultadoDtoDadosEmissaoVia getVia() {
        return this.via;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("dataEmissao", this.getDataEmissao());
        writer.writeObjectValue("local", this.getLocal());
        writer.writeObjectValue("validade", this.getValidade());
        writer.writeObjectValue("via", this.getVia());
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
     * Sets the dataEmissao property value. The dataEmissao property
     * @param value Value to set for the dataEmissao property.
     */
    public void setDataEmissao(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosEmissaoDataEmissao value) {
        this.dataEmissao = value;
    }
    /**
     * Sets the local property value. The local property
     * @param value Value to set for the local property.
     */
    public void setLocal(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosEmissaoLocal value) {
        this.local = value;
    }
    /**
     * Sets the validade property value. The validade property
     * @param value Value to set for the validade property.
     */
    public void setValidade(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosEmissaoValidade value) {
        this.validade = value;
    }
    /**
     * Sets the via property value. The via property
     * @param value Value to set for the via property.
     */
    public void setVia(@jakarta.annotation.Nullable final DocumentoResultadoDtoDadosEmissaoVia value) {
        this.via = value;
    }
}
