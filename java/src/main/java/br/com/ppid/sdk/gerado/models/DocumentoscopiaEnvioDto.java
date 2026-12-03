package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DocumentoscopiaEnvioDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Campos a conferir contra o documento (entram na identidade do envio; apagados no descarte).
     */
    private DocumentoscopiaConferirDto conferir;
    /**
     * Imagem do documento em base64 (JPEG, PNG ou WebP, pelos magic bytes; PDF no  aceito).
     */
    private byte[] imagem;
    /**
     * Modo do envio (entra na identidade do envio; ausente = sincrono). `sincrono`: 200 com o resultado se o desfecho sai dentro da espera, seno 202 e o processamento continua; `assincrono`: 202.
     */
    private DocumentoscopiaEnvioDtoModo modo;
    /**
     * Instantiates a new {@link DocumentoscopiaEnvioDto} and sets the default values.
     */
    public DocumentoscopiaEnvioDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DocumentoscopiaEnvioDto}
     */
    @jakarta.annotation.Nonnull
    public static DocumentoscopiaEnvioDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DocumentoscopiaEnvioDto();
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
     * Gets the conferir property value. Campos a conferir contra o documento (entram na identidade do envio; apagados no descarte).
     * @return a {@link DocumentoscopiaConferirDto}
     */
    @jakarta.annotation.Nullable
    public DocumentoscopiaConferirDto getConferir() {
        return this.conferir;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("conferir", (n) -> { this.setConferir(n.getObjectValue(DocumentoscopiaConferirDto::createFromDiscriminatorValue)); });
        deserializerMap.put("imagem", (n) -> { this.setImagem(n.getByteArrayValue()); });
        deserializerMap.put("modo", (n) -> { this.setModo(n.getEnumValue(DocumentoscopiaEnvioDtoModo::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the imagem property value. Imagem do documento em base64 (JPEG, PNG ou WebP, pelos magic bytes; PDF no  aceito).
     * @return a {@link byte[]}
     */
    @jakarta.annotation.Nullable
    public byte[] getImagem() {
        return this.imagem;
    }
    /**
     * Gets the modo property value. Modo do envio (entra na identidade do envio; ausente = sincrono). `sincrono`: 200 com o resultado se o desfecho sai dentro da espera, seno 202 e o processamento continua; `assincrono`: 202.
     * @return a {@link DocumentoscopiaEnvioDtoModo}
     */
    @jakarta.annotation.Nullable
    public DocumentoscopiaEnvioDtoModo getModo() {
        return this.modo;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("conferir", this.getConferir());
        writer.writeByteArrayValue("imagem", this.getImagem());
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
     * Sets the conferir property value. Campos a conferir contra o documento (entram na identidade do envio; apagados no descarte).
     * @param value Value to set for the conferir property.
     */
    public void setConferir(@jakarta.annotation.Nullable final DocumentoscopiaConferirDto value) {
        this.conferir = value;
    }
    /**
     * Sets the imagem property value. Imagem do documento em base64 (JPEG, PNG ou WebP, pelos magic bytes; PDF no  aceito).
     * @param value Value to set for the imagem property.
     */
    public void setImagem(@jakarta.annotation.Nullable final byte[] value) {
        this.imagem = value;
    }
    /**
     * Sets the modo property value. Modo do envio (entra na identidade do envio; ausente = sincrono). `sincrono`: 200 com o resultado se o desfecho sai dentro da espera, seno 202 e o processamento continua; `assincrono`: 202.
     * @param value Value to set for the modo property.
     */
    public void setModo(@jakarta.annotation.Nullable final DocumentoscopiaEnvioDtoModo value) {
        this.modo = value;
    }
}
