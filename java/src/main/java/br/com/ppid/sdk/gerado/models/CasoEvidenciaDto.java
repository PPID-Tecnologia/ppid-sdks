package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoEvidenciaDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Instante do descarte; s se descartada (sem URL).
     */
    private String descartadaEm;
    /**
     * Fim da validade da URL, nunca depois do prazo de descarte.
     */
    private String expiraEm;
    /**
     * A imagem no pde ser servida.
     */
    private Boolean indisponivel;
    /**
     * The motivo property
     */
    private CasoEvidenciaDtoMotivo motivo;
    /**
     * Posio a partir de 1 dentro do tipo.
     */
    private Double ordem;
    /**
     * SHA-256 dos bytes da imagem, hexadecimal minsculo.
     */
    private String sha256;
    /**
     * The tipo property
     */
    private CasoEvidenciaDtoTipo tipo;
    /**
     * Tipo de mdia gravado: o documento pode ser PDF (a tela o mostra no visualizador do navegador).
     */
    private String tipoMidia;
    /**
     * URL assinada de curta durao; s com a imagem disponvel.
     */
    private String url;
    /**
     * Prazo de descarte vencido, imagem ainda no apagada: sem URL.
     */
    private String vencidaEm;
    /**
     * Instantiates a new {@link CasoEvidenciaDto} and sets the default values.
     */
    public CasoEvidenciaDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoEvidenciaDto}
     */
    @jakarta.annotation.Nonnull
    public static CasoEvidenciaDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoEvidenciaDto();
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
     * Gets the descartadaEm property value. Instante do descarte; s se descartada (sem URL).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDescartadaEm() {
        return this.descartadaEm;
    }
    /**
     * Gets the expiraEm property value. Fim da validade da URL, nunca depois do prazo de descarte.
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(10);
        deserializerMap.put("descartadaEm", (n) -> { this.setDescartadaEm(n.getStringValue()); });
        deserializerMap.put("expiraEm", (n) -> { this.setExpiraEm(n.getStringValue()); });
        deserializerMap.put("indisponivel", (n) -> { this.setIndisponivel(n.getBooleanValue()); });
        deserializerMap.put("motivo", (n) -> { this.setMotivo(n.getEnumValue(CasoEvidenciaDtoMotivo::forValue)); });
        deserializerMap.put("ordem", (n) -> { this.setOrdem(n.getDoubleValue()); });
        deserializerMap.put("sha256", (n) -> { this.setSha256(n.getStringValue()); });
        deserializerMap.put("tipo", (n) -> { this.setTipo(n.getEnumValue(CasoEvidenciaDtoTipo::forValue)); });
        deserializerMap.put("tipoMidia", (n) -> { this.setTipoMidia(n.getStringValue()); });
        deserializerMap.put("url", (n) -> { this.setUrl(n.getStringValue()); });
        deserializerMap.put("vencidaEm", (n) -> { this.setVencidaEm(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the indisponivel property value. A imagem no pde ser servida.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getIndisponivel() {
        return this.indisponivel;
    }
    /**
     * Gets the motivo property value. The motivo property
     * @return a {@link CasoEvidenciaDtoMotivo}
     */
    @jakarta.annotation.Nullable
    public CasoEvidenciaDtoMotivo getMotivo() {
        return this.motivo;
    }
    /**
     * Gets the ordem property value. Posio a partir de 1 dentro do tipo.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getOrdem() {
        return this.ordem;
    }
    /**
     * Gets the sha256 property value. SHA-256 dos bytes da imagem, hexadecimal minsculo.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSha256() {
        return this.sha256;
    }
    /**
     * Gets the tipo property value. The tipo property
     * @return a {@link CasoEvidenciaDtoTipo}
     */
    @jakarta.annotation.Nullable
    public CasoEvidenciaDtoTipo getTipo() {
        return this.tipo;
    }
    /**
     * Gets the tipoMidia property value. Tipo de mdia gravado: o documento pode ser PDF (a tela o mostra no visualizador do navegador).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTipoMidia() {
        return this.tipoMidia;
    }
    /**
     * Gets the url property value. URL assinada de curta durao; s com a imagem disponvel.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUrl() {
        return this.url;
    }
    /**
     * Gets the vencidaEm property value. Prazo de descarte vencido, imagem ainda no apagada: sem URL.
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
        writer.writeStringValue("tipoMidia", this.getTipoMidia());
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
     * Sets the descartadaEm property value. Instante do descarte; s se descartada (sem URL).
     * @param value Value to set for the descartadaEm property.
     */
    public void setDescartadaEm(@jakarta.annotation.Nullable final String value) {
        this.descartadaEm = value;
    }
    /**
     * Sets the expiraEm property value. Fim da validade da URL, nunca depois do prazo de descarte.
     * @param value Value to set for the expiraEm property.
     */
    public void setExpiraEm(@jakarta.annotation.Nullable final String value) {
        this.expiraEm = value;
    }
    /**
     * Sets the indisponivel property value. A imagem no pde ser servida.
     * @param value Value to set for the indisponivel property.
     */
    public void setIndisponivel(@jakarta.annotation.Nullable final Boolean value) {
        this.indisponivel = value;
    }
    /**
     * Sets the motivo property value. The motivo property
     * @param value Value to set for the motivo property.
     */
    public void setMotivo(@jakarta.annotation.Nullable final CasoEvidenciaDtoMotivo value) {
        this.motivo = value;
    }
    /**
     * Sets the ordem property value. Posio a partir de 1 dentro do tipo.
     * @param value Value to set for the ordem property.
     */
    public void setOrdem(@jakarta.annotation.Nullable final Double value) {
        this.ordem = value;
    }
    /**
     * Sets the sha256 property value. SHA-256 dos bytes da imagem, hexadecimal minsculo.
     * @param value Value to set for the sha256 property.
     */
    public void setSha256(@jakarta.annotation.Nullable final String value) {
        this.sha256 = value;
    }
    /**
     * Sets the tipo property value. The tipo property
     * @param value Value to set for the tipo property.
     */
    public void setTipo(@jakarta.annotation.Nullable final CasoEvidenciaDtoTipo value) {
        this.tipo = value;
    }
    /**
     * Sets the tipoMidia property value. Tipo de mdia gravado: o documento pode ser PDF (a tela o mostra no visualizador do navegador).
     * @param value Value to set for the tipoMidia property.
     */
    public void setTipoMidia(@jakarta.annotation.Nullable final String value) {
        this.tipoMidia = value;
    }
    /**
     * Sets the url property value. URL assinada de curta durao; s com a imagem disponvel.
     * @param value Value to set for the url property.
     */
    public void setUrl(@jakarta.annotation.Nullable final String value) {
        this.url = value;
    }
    /**
     * Sets the vencidaEm property value. Prazo de descarte vencido, imagem ainda no apagada: sem URL.
     * @param value Value to set for the vencidaEm property.
     */
    public void setVencidaEm(@jakarta.annotation.Nullable final String value) {
        this.vencidaEm = value;
    }
}
