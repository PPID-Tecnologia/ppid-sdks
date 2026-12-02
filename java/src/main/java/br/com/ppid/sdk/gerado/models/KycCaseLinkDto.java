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
public class KycCaseLinkDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Fim do link (e da validade do token).
     */
    private OffsetDateTime expiraEm;
    /**
     * The id property
     */
    private String id;
    /**
     * Link de captura do caso, com o token no fragmento; o link anterior deixa de valer.
     */
    private String link;
    /**
     * Caso original, quando este foi aberto pela reabertura; seno `null`.
     */
    private String reabertoDe;
    /**
     * Instantiates a new {@link KycCaseLinkDto} and sets the default values.
     */
    public KycCaseLinkDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link KycCaseLinkDto}
     */
    @jakarta.annotation.Nonnull
    public static KycCaseLinkDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new KycCaseLinkDto();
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
     * Gets the expiraEm property value. Fim do link (e da validade do token).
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("expiraEm", (n) -> { this.setExpiraEm(n.getOffsetDateTimeValue()); });
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("link", (n) -> { this.setLink(n.getStringValue()); });
        deserializerMap.put("reabertoDe", (n) -> { this.setReabertoDe(n.getStringValue()); });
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
     * Gets the link property value. Link de captura do caso, com o token no fragmento; o link anterior deixa de valer.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLink() {
        return this.link;
    }
    /**
     * Gets the reabertoDe property value. Caso original, quando este foi aberto pela reabertura; seno `null`.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReabertoDe() {
        return this.reabertoDe;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeOffsetDateTimeValue("expiraEm", this.getExpiraEm());
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("link", this.getLink());
        writer.writeStringValue("reabertoDe", this.getReabertoDe());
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
     * Sets the expiraEm property value. Fim do link (e da validade do token).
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
     * Sets the link property value. Link de captura do caso, com o token no fragmento; o link anterior deixa de valer.
     * @param value Value to set for the link property.
     */
    public void setLink(@jakarta.annotation.Nullable final String value) {
        this.link = value;
    }
    /**
     * Sets the reabertoDe property value. Caso original, quando este foi aberto pela reabertura; seno `null`.
     * @param value Value to set for the reabertoDe property.
     */
    public void setReabertoDe(@jakarta.annotation.Nullable final String value) {
        this.reabertoDe = value;
    }
}
