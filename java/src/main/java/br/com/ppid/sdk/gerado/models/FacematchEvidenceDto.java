package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class FacematchEvidenceDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Instante do descarte; s se descartada.
     */
    private String descartadaEm;
    /**
     * The disponivel property
     */
    private Boolean disponivel;
    /**
     * S com `disponivel: false`.
     */
    private FacematchEvidenceDtoMotivo motivo;
    /**
     * SHA-256 dos bytes da imagem, hexadecimal minsculo; presente enquanto a evidncia tem registro.
     */
    private String sha256;
    /**
     * The tipo property
     */
    private FacematchEvidenceDtoTipo tipo;
    /**
     * URL assinada de curta durao; s com `disponivel: true`.
     */
    private String url;
    /**
     * Prazo de descarte j vencido, com a imagem ainda no apagada; junto de `motivo: vencida`.
     */
    private String vencidaEm;
    /**
     * Instantiates a new {@link FacematchEvidenceDto} and sets the default values.
     */
    public FacematchEvidenceDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link FacematchEvidenceDto}
     */
    @jakarta.annotation.Nonnull
    public static FacematchEvidenceDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new FacematchEvidenceDto();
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
     * Gets the descartadaEm property value. Instante do descarte; s se descartada.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescartadaEm() {
        return this.descartadaEm;
    }
    /**
     * Gets the disponivel property value. The disponivel property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getDisponivel() {
        return this.disponivel;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("descartadaEm", (n) -> { this.setDescartadaEm(n.getStringValue()); });
        deserializerMap.put("disponivel", (n) -> { this.setDisponivel(n.getBooleanValue()); });
        deserializerMap.put("motivo", (n) -> { this.setMotivo(n.getEnumValue(FacematchEvidenceDtoMotivo::forValue)); });
        deserializerMap.put("sha256", (n) -> { this.setSha256(n.getStringValue()); });
        deserializerMap.put("tipo", (n) -> { this.setTipo(n.getEnumValue(FacematchEvidenceDtoTipo::forValue)); });
        deserializerMap.put("url", (n) -> { this.setUrl(n.getStringValue()); });
        deserializerMap.put("vencidaEm", (n) -> { this.setVencidaEm(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the motivo property value. S com `disponivel: false`.
     * @return a {@link FacematchEvidenceDtoMotivo}
     */
    @jakarta.annotation.Nullable
    public FacematchEvidenceDtoMotivo getMotivo() {
        return this.motivo;
    }
    /**
     * Gets the sha256 property value. SHA-256 dos bytes da imagem, hexadecimal minsculo; presente enquanto a evidncia tem registro.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSha256() {
        return this.sha256;
    }
    /**
     * Gets the tipo property value. The tipo property
     * @return a {@link FacematchEvidenceDtoTipo}
     */
    @jakarta.annotation.Nullable
    public FacematchEvidenceDtoTipo getTipo() {
        return this.tipo;
    }
    /**
     * Gets the url property value. URL assinada de curta durao; s com `disponivel: true`.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUrl() {
        return this.url;
    }
    /**
     * Gets the vencidaEm property value. Prazo de descarte j vencido, com a imagem ainda no apagada; junto de `motivo: vencida`.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getVencidaEm() {
        return this.vencidaEm;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("descartadaEm", this.getDescartadaEm());
        writer.writeBooleanValue("disponivel", this.getDisponivel());
        writer.writeEnumValue("motivo", this.getMotivo());
        writer.writeStringValue("sha256", this.getSha256());
        writer.writeEnumValue("tipo", this.getTipo());
        writer.writeStringValue("url", this.getUrl());
        writer.writeStringValue("vencidaEm", this.getVencidaEm());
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
     * Sets the descartadaEm property value. Instante do descarte; s se descartada.
     * @param value Value to set for the descartadaEm property.
     */
    public void setDescartadaEm(@jakarta.annotation.Nullable final String value) {
        this.descartadaEm = value;
    }
    /**
     * Sets the disponivel property value. The disponivel property
     * @param value Value to set for the disponivel property.
     */
    public void setDisponivel(@jakarta.annotation.Nullable final Boolean value) {
        this.disponivel = value;
    }
    /**
     * Sets the motivo property value. S com `disponivel: false`.
     * @param value Value to set for the motivo property.
     */
    public void setMotivo(@jakarta.annotation.Nullable final FacematchEvidenceDtoMotivo value) {
        this.motivo = value;
    }
    /**
     * Sets the sha256 property value. SHA-256 dos bytes da imagem, hexadecimal minsculo; presente enquanto a evidncia tem registro.
     * @param value Value to set for the sha256 property.
     */
    public void setSha256(@jakarta.annotation.Nullable final String value) {
        this.sha256 = value;
    }
    /**
     * Sets the tipo property value. The tipo property
     * @param value Value to set for the tipo property.
     */
    public void setTipo(@jakarta.annotation.Nullable final FacematchEvidenceDtoTipo value) {
        this.tipo = value;
    }
    /**
     * Sets the url property value. URL assinada de curta durao; s com `disponivel: true`.
     * @param value Value to set for the url property.
     */
    public void setUrl(@jakarta.annotation.Nullable final String value) {
        this.url = value;
    }
    /**
     * Sets the vencidaEm property value. Prazo de descarte j vencido, com a imagem ainda no apagada; junto de `motivo: vencida`.
     * @param value Value to set for the vencidaEm property.
     */
    public void setVencidaEm(@jakarta.annotation.Nullable final String value) {
        this.vencidaEm = value;
    }
}
