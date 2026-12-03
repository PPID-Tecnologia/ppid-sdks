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
public class SessaoDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * A sesso (o caso KYC filho).
     */
    private String id;
    /**
     * Link de captura da sesso, com o token no fragmento; o link anterior deixa de valer.
     */
    private String link;
    /**
     * Fim do link (e da validade do token).
     */
    private OffsetDateTime linkExpiraEm;
    /**
     * Ordem da sesso na posio (inclui as sesses vazias).
     */
    private Double ordinal;
    /**
     * Retentativa paga (cobrada se consumir).
     */
    private Boolean paga;
    /**
     * The posicao property
     */
    private String posicao;
    /**
     * Instantiates a new {@link SessaoDto} and sets the default values.
     */
    public SessaoDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link SessaoDto}
     */
    @jakarta.annotation.Nonnull
    public static SessaoDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new SessaoDto();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("id", (n) -> { this.setId(n.getStringValue()); });
        deserializerMap.put("link", (n) -> { this.setLink(n.getStringValue()); });
        deserializerMap.put("linkExpiraEm", (n) -> { this.setLinkExpiraEm(n.getOffsetDateTimeValue()); });
        deserializerMap.put("ordinal", (n) -> { this.setOrdinal(n.getDoubleValue()); });
        deserializerMap.put("paga", (n) -> { this.setPaga(n.getBooleanValue()); });
        deserializerMap.put("posicao", (n) -> { this.setPosicao(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the id property value. A sesso (o caso KYC filho).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getId() {
        return this.id;
    }
    /**
     * Gets the link property value. Link de captura da sesso, com o token no fragmento; o link anterior deixa de valer.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getLink() {
        return this.link;
    }
    /**
     * Gets the linkExpiraEm property value. Fim do link (e da validade do token).
     * @return a {@link OffsetDateTime}
     */
    @jakarta.annotation.Nullable
    public OffsetDateTime getLinkExpiraEm() {
        return this.linkExpiraEm;
    }
    /**
     * Gets the ordinal property value. Ordem da sesso na posio (inclui as sesses vazias).
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getOrdinal() {
        return this.ordinal;
    }
    /**
     * Gets the paga property value. Retentativa paga (cobrada se consumir).
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getPaga() {
        return this.paga;
    }
    /**
     * Gets the posicao property value. The posicao property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getPosicao() {
        return this.posicao;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("id", this.getId());
        writer.writeStringValue("link", this.getLink());
        writer.writeOffsetDateTimeValue("linkExpiraEm", this.getLinkExpiraEm());
        writer.writeDoubleValue("ordinal", this.getOrdinal());
        writer.writeBooleanValue("paga", this.getPaga());
        writer.writeStringValue("posicao", this.getPosicao());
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
     * Sets the id property value. A sesso (o caso KYC filho).
     * @param value Value to set for the id property.
     */
    public void setId(@jakarta.annotation.Nullable final String value) {
        this.id = value;
    }
    /**
     * Sets the link property value. Link de captura da sesso, com o token no fragmento; o link anterior deixa de valer.
     * @param value Value to set for the link property.
     */
    public void setLink(@jakarta.annotation.Nullable final String value) {
        this.link = value;
    }
    /**
     * Sets the linkExpiraEm property value. Fim do link (e da validade do token).
     * @param value Value to set for the linkExpiraEm property.
     */
    public void setLinkExpiraEm(@jakarta.annotation.Nullable final OffsetDateTime value) {
        this.linkExpiraEm = value;
    }
    /**
     * Sets the ordinal property value. Ordem da sesso na posio (inclui as sesses vazias).
     * @param value Value to set for the ordinal property.
     */
    public void setOrdinal(@jakarta.annotation.Nullable final Double value) {
        this.ordinal = value;
    }
    /**
     * Sets the paga property value. Retentativa paga (cobrada se consumir).
     * @param value Value to set for the paga property.
     */
    public void setPaga(@jakarta.annotation.Nullable final Boolean value) {
        this.paga = value;
    }
    /**
     * Sets the posicao property value. The posicao property
     * @param value Value to set for the posicao property.
     */
    public void setPosicao(@jakarta.annotation.Nullable final String value) {
        this.posicao = value;
    }
}
