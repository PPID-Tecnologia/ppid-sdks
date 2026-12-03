package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DocumentoEnvioDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * 1 ou 2 imagens (frente e verso) ou 1 PDF sozinho de at 2 pginas.
     */
    private java.util.List<DocumentoArquivoDto> imagens;
    /**
     * Modo do envio (entra na identidade do envio; ausente = sincrono). `sincrono`: 200 com o resultado se o desfecho sai dentro da espera, seno 202 e o processamento continua; `assincrono`: 202.
     */
    private DocumentoEnvioDtoModo modo;
    /**
     * Instantiates a new {@link DocumentoEnvioDto} and sets the default values.
     */
    public DocumentoEnvioDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DocumentoEnvioDto}
     */
    @jakarta.annotation.Nonnull
    public static DocumentoEnvioDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DocumentoEnvioDto();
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("imagens", (n) -> { this.setImagens(n.getCollectionOfObjectValues(DocumentoArquivoDto::createFromDiscriminatorValue)); });
        deserializerMap.put("modo", (n) -> { this.setModo(n.getEnumValue(DocumentoEnvioDtoModo::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the imagens property value. 1 ou 2 imagens (frente e verso) ou 1 PDF sozinho de at 2 pginas.
     * @return a {@link java.util.List<DocumentoArquivoDto>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<DocumentoArquivoDto> getImagens() {
        return this.imagens;
    }
    /**
     * Gets the modo property value. Modo do envio (entra na identidade do envio; ausente = sincrono). `sincrono`: 200 com o resultado se o desfecho sai dentro da espera, seno 202 e o processamento continua; `assincrono`: 202.
     * @return a {@link DocumentoEnvioDtoModo}
     */
    @jakarta.annotation.Nullable
    public DocumentoEnvioDtoModo getModo() {
        return this.modo;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("imagens", this.getImagens());
        writer.writeEnumValue("modo", this.getModo());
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
     * Sets the imagens property value. 1 ou 2 imagens (frente e verso) ou 1 PDF sozinho de at 2 pginas.
     * @param value Value to set for the imagens property.
     */
    public void setImagens(@jakarta.annotation.Nullable final java.util.List<DocumentoArquivoDto> value) {
        this.imagens = value;
    }
    /**
     * Sets the modo property value. Modo do envio (entra na identidade do envio; ausente = sincrono). `sincrono`: 200 com o resultado se o desfecho sai dentro da espera, seno 202 e o processamento continua; `assincrono`: 202.
     * @param value Value to set for the modo property.
     */
    public void setModo(@jakarta.annotation.Nullable final DocumentoEnvioDtoModo value) {
        this.modo = value;
    }
}
