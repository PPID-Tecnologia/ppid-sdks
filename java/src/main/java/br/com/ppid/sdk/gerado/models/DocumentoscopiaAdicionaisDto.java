package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DocumentoscopiaAdicionaisDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The face property
     */
    private DocumentoscopiaParteFaceDto face;
    /**
     * The multas property
     */
    private DocumentoscopiaParteMultasDto multas;
    /**
     * Instantiates a new {@link DocumentoscopiaAdicionaisDto} and sets the default values.
     */
    public DocumentoscopiaAdicionaisDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DocumentoscopiaAdicionaisDto}
     */
    @jakarta.annotation.Nonnull
    public static DocumentoscopiaAdicionaisDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DocumentoscopiaAdicionaisDto();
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
     * Gets the face property value. The face property
     * @return a {@link DocumentoscopiaParteFaceDto}
     */
    @jakarta.annotation.Nullable
    public DocumentoscopiaParteFaceDto getFace() {
        return this.face;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(2);
        deserializerMap.put("face", (n) -> { this.setFace(n.getObjectValue(DocumentoscopiaParteFaceDto::createFromDiscriminatorValue)); });
        deserializerMap.put("multas", (n) -> { this.setMultas(n.getObjectValue(DocumentoscopiaParteMultasDto::createFromDiscriminatorValue)); });
        return deserializerMap;
    }
    /**
     * Gets the multas property value. The multas property
     * @return a {@link DocumentoscopiaParteMultasDto}
     */
    @jakarta.annotation.Nullable
    public DocumentoscopiaParteMultasDto getMultas() {
        return this.multas;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeObjectValue("face", this.getFace());
        writer.writeObjectValue("multas", this.getMultas());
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
     * Sets the face property value. The face property
     * @param value Value to set for the face property.
     */
    public void setFace(@jakarta.annotation.Nullable final DocumentoscopiaParteFaceDto value) {
        this.face = value;
    }
    /**
     * Sets the multas property value. The multas property
     * @param value Value to set for the multas property.
     */
    public void setMultas(@jakarta.annotation.Nullable final DocumentoscopiaParteMultasDto value) {
        this.multas = value;
    }
}
