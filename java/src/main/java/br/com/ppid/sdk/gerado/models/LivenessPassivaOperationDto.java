package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.time.OffsetDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class LivenessPassivaOperationDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Token de captura da operao para a pgina hospedada do SDK (curto; s para o KYC), de mesma validade do `uploadToken`. No serve ao envio pela API.
     */
    private String captureToken;
    /**
     * Pgina hospedada de captura da liveness passiva, com o `captureToken` no fragmento.
     */
    private String captureUrl;
    /**
     * Fim da sesso de envio (e da validade do token).
     */
    private OffsetDateTime expiraEm;
    /**
     * The id property
     */
    private String id;
    /**
     * Token de envio da foto desta operao: vai em `Authorization: Bearer` no envio, no lugar do token da credencial de API; vale at `expiraEm` e s para esta operao.
     */
    private String uploadToken;
    /**
     * Instantiates a new {@link LivenessPassivaOperationDto} and sets the default values.
     */
    public LivenessPassivaOperationDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link LivenessPassivaOperationDto}
     */
    @jakarta.annotation.Nonnull
    public static LivenessPassivaOperationDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new LivenessPassivaOperationDto();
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
     * Gets the captureToken property value. Token de captura da operao para a pgina hospedada do SDK (curto; s para o KYC), de mesma validade do `uploadToken`. No serve ao envio pela API.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCaptureToken() {
        return this.captureToken;
    }
    /**
     * Gets the captureUrl property value. Pgina hospedada de captura da liveness passiva, com o `captureToken` no fragmento.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCaptureUrl() {
        return this.captureUrl;
    }
    /**
     * Gets the expiraEm property value. Fim da sesso de envio (e da validade do token).
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getExpiraEm() {
        return this.expiraEm;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("captureToken", (n) -> { this.setCaptureToken(n.getStringValue()); });
        deserializerMap.put("captureUrl", (n) -> { this.setCaptureUrl(n.getStringValue()); });
        deserializerMap.put("expiraEm", (n) -> { this.setExpiraEm(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("uploadToken", (n) -> { this.setUploadToken(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the id property value. The id property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the uploadToken property value. Token de envio da foto desta operao: vai em `Authorization: Bearer` no envio, no lugar do token da credencial de API; vale at `expiraEm` e s para esta operao.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUploadToken() {
        return this.uploadToken;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("captureToken", this.getCaptureToken());
        writer.writeStringValue("captureUrl", this.getCaptureUrl());
        writer.writeOffsetDateTimeValue("expiraEm", this.getExpiraEm());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("uploadToken", this.getUploadToken());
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
     * Sets the captureToken property value. Token de captura da operao para a pgina hospedada do SDK (curto; s para o KYC), de mesma validade do `uploadToken`. No serve ao envio pela API.
     * @param value Value to set for the captureToken property.
     */
    public void setCaptureToken(@jakarta.annotation.Nullable final String value) {
        this.captureToken = value;
    }
    /**
     * Sets the captureUrl property value. Pgina hospedada de captura da liveness passiva, com o `captureToken` no fragmento.
     * @param value Value to set for the captureUrl property.
     */
    public void setCaptureUrl(@jakarta.annotation.Nullable final String value) {
        this.captureUrl = value;
    }
    /**
     * Sets the expiraEm property value. Fim da sesso de envio (e da validade do token).
     * @param value Value to set for the expiraEm property.
     */
    public void setExpiraEm(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.expiraEm = value;
    }
    /**
     * Sets the id property value. The id property
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the uploadToken property value. Token de envio da foto desta operao: vai em `Authorization: Bearer` no envio, no lugar do token da credencial de API; vale at `expiraEm` e s para esta operao.
     * @param value Value to set for the uploadToken property.
     */
    public void setUploadToken(@jakarta.annotation.Nullable final String value) {
        this.uploadToken = value;
    }
}
