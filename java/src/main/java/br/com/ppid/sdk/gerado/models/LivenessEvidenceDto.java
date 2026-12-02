package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class LivenessEvidenceDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Instante do descarte; s se descartada.
     */
    private String descartadaEm;
    /**
     * Validade da URL; junto de `url`.
     */
    private String expiraEm;
    /**
     * Verdadeiro se a evidncia no pde ser servida (descarte falho, quarentena, sem registro ou vencida).
     */
    private Boolean indisponivel;
    /**
     * S com `indisponivel`: descarte que falhou, evidncia sem registro, prazo de descarte vencido ou evidncia em quarentena (integridade divergente ou objeto ausente no armazenamento; nunca servida).
     */
    private LivenessEvidenceDtoMotivo motivo;
    /**
     * Posio do desafio na ordem sorteada; s em `desafio`.
     */
    private Double ordem;
    /**
     * SHA-256 dos bytes da imagem, hexadecimal minsculo; presente enquanto a evidncia tem registro.
     */
    private String sha256;
    /**
     * Quadro-chave.
     */
    private LivenessEvidenceDtoTipo tipo;
    /**
     * URL assinada de curta durao; s com a evidncia disponvel.
     */
    private String url;
    /**
     * Prazo de descarte j vencido, com a imagem ainda no apagada: sem URL.
     */
    private String vencidaEm;
    /**
     * Instantiates a new {@link LivenessEvidenceDto} and sets the default values.
     */
    public LivenessEvidenceDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link LivenessEvidenceDto}
     */
    @jakarta.annotation.Nonnull
    public static LivenessEvidenceDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new LivenessEvidenceDto();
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
     * Gets the expiraEm property value. Validade da URL; junto de `url`.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getExpiraEm() {
        return this.expiraEm;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(9);
        deserializerMap.put("descartadaEm", (n) -> { this.setDescartadaEm(n.getStringValue()); });
        deserializerMap.put("expiraEm", (n) -> { this.setExpiraEm(n.getStringValue()); });
        deserializerMap.put("indisponivel", (n) -> { this.setIndisponivel(n.getBooleanValue()); });
        deserializerMap.put("motivo", (n) -> { this.setMotivo(n.getEnumValue(LivenessEvidenceDtoMotivo::forValue)); });
        deserializerMap.put("ordem", (n) -> { this.setOrdem(n.getDoubleValue()); });
        deserializerMap.put("sha256", (n) -> { this.setSha256(n.getStringValue()); });
        deserializerMap.put("tipo", (n) -> { this.setTipo(n.getEnumValue(LivenessEvidenceDtoTipo::forValue)); });
        deserializerMap.put("url", (n) -> { this.setUrl(n.getStringValue()); });
        deserializerMap.put("vencidaEm", (n) -> { this.setVencidaEm(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the indisponivel property value. Verdadeiro se a evidncia no pde ser servida (descarte falho, quarentena, sem registro ou vencida).
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIndisponivel() {
        return this.indisponivel;
    }
    /**
     * Gets the motivo property value. S com `indisponivel`: descarte que falhou, evidncia sem registro, prazo de descarte vencido ou evidncia em quarentena (integridade divergente ou objeto ausente no armazenamento; nunca servida).
     * @return a {@link LivenessEvidenceDtoMotivo}
     */
    @jakarta.annotation.Nullable
    public LivenessEvidenceDtoMotivo getMotivo() {
        return this.motivo;
    }
    /**
     * Gets the ordem property value. Posio do desafio na ordem sorteada; s em `desafio`.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getOrdem() {
        return this.ordem;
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
     * Gets the tipo property value. Quadro-chave.
     * @return a {@link LivenessEvidenceDtoTipo}
     */
    @jakarta.annotation.Nullable
    public LivenessEvidenceDtoTipo getTipo() {
        return this.tipo;
    }
    /**
     * Gets the url property value. URL assinada de curta durao; s com a evidncia disponvel.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUrl() {
        return this.url;
    }
    /**
     * Gets the vencidaEm property value. Prazo de descarte j vencido, com a imagem ainda no apagada: sem URL.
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
        writer.writeStringValue("expiraEm", this.getExpiraEm());
        writer.writeBooleanValue("indisponivel", this.getIndisponivel());
        writer.writeEnumValue("motivo", this.getMotivo());
        writer.writeDoubleValue("ordem", this.getOrdem());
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
     * Sets the expiraEm property value. Validade da URL; junto de `url`.
     * @param value Value to set for the expiraEm property.
     */
    public void setExpiraEm(@jakarta.annotation.Nullable final String value) {
        this.expiraEm = value;
    }
    /**
     * Sets the indisponivel property value. Verdadeiro se a evidncia no pde ser servida (descarte falho, quarentena, sem registro ou vencida).
     * @param value Value to set for the indisponivel property.
     */
    public void setIndisponivel(@jakarta.annotation.Nullable final Boolean value) {
        this.indisponivel = value;
    }
    /**
     * Sets the motivo property value. S com `indisponivel`: descarte que falhou, evidncia sem registro, prazo de descarte vencido ou evidncia em quarentena (integridade divergente ou objeto ausente no armazenamento; nunca servida).
     * @param value Value to set for the motivo property.
     */
    public void setMotivo(@jakarta.annotation.Nullable final LivenessEvidenceDtoMotivo value) {
        this.motivo = value;
    }
    /**
     * Sets the ordem property value. Posio do desafio na ordem sorteada; s em `desafio`.
     * @param value Value to set for the ordem property.
     */
    public void setOrdem(@jakarta.annotation.Nullable final Double value) {
        this.ordem = value;
    }
    /**
     * Sets the sha256 property value. SHA-256 dos bytes da imagem, hexadecimal minsculo; presente enquanto a evidncia tem registro.
     * @param value Value to set for the sha256 property.
     */
    public void setSha256(@jakarta.annotation.Nullable final String value) {
        this.sha256 = value;
    }
    /**
     * Sets the tipo property value. Quadro-chave.
     * @param value Value to set for the tipo property.
     */
    public void setTipo(@jakarta.annotation.Nullable final LivenessEvidenceDtoTipo value) {
        this.tipo = value;
    }
    /**
     * Sets the url property value. URL assinada de curta durao; s com a evidncia disponvel.
     * @param value Value to set for the url property.
     */
    public void setUrl(@jakarta.annotation.Nullable final String value) {
        this.url = value;
    }
    /**
     * Sets the vencidaEm property value. Prazo de descarte j vencido, com a imagem ainda no apagada: sem URL.
     * @param value Value to set for the vencidaEm property.
     */
    public void setVencidaEm(@jakarta.annotation.Nullable final String value) {
        this.vencidaEm = value;
    }
}
