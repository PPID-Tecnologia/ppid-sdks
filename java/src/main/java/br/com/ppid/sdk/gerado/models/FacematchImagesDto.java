package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class FacematchImagesDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Foto do documento em base64 (JPEG, PNG ou WebP). Limites de bytes e de pixels.
     */
    private byte[] documento;
    /**
     * Selfie em base64 (JPEG, PNG ou WebP). Obrigatria sem Liveness de referncia; com ela, proibida (a selfie  o quadro frontal da Liveness aprovada). Limites de bytes e de pixels.
     */
    private byte[] selfie;
    /**
     * Instantiates a new {@link FacematchImagesDto} and sets the default values.
     */
    public FacematchImagesDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link FacematchImagesDto}
     */
    @jakarta.annotation.Nonnull
    public static FacematchImagesDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new FacematchImagesDto();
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
     * Gets the documento property value. Foto do documento em base64 (JPEG, PNG ou WebP). Limites de bytes e de pixels.
     * @return a {@link byte[]}
     */
    @jakarta.annotation.Nullable
    public byte[] getDocumento() {
        return this.documento;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("documento", (n) -> { this.setDocumento(n.getByteArrayValue()); });
        deserializerMap.put("selfie", (n) -> { this.setSelfie(n.getByteArrayValue()); });
        return deserializerMap;
    }
    /**
     * Gets the selfie property value. Selfie em base64 (JPEG, PNG ou WebP). Obrigatria sem Liveness de referncia; com ela, proibida (a selfie  o quadro frontal da Liveness aprovada). Limites de bytes e de pixels.
     * @return a {@link byte[]}
     */
    @jakarta.annotation.Nullable
    public byte[] getSelfie() {
        return this.selfie;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeByteArrayValue("documento", this.getDocumento());
        writer.writeByteArrayValue("selfie", this.getSelfie());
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
     * Sets the documento property value. Foto do documento em base64 (JPEG, PNG ou WebP). Limites de bytes e de pixels.
     * @param value Value to set for the documento property.
     */
    public void setDocumento(@jakarta.annotation.Nullable final byte[] value) {
        this.documento = value;
    }
    /**
     * Sets the selfie property value. Selfie em base64 (JPEG, PNG ou WebP). Obrigatria sem Liveness de referncia; com ela, proibida (a selfie  o quadro frontal da Liveness aprovada). Limites de bytes e de pixels.
     * @param value Value to set for the selfie property.
     */
    public void setSelfie(@jakarta.annotation.Nullable final byte[] value) {
        this.selfie = value;
    }
}
