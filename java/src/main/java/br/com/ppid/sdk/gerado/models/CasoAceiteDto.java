package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoAceiteDto implements AdditionalDataHolder, Parsable {
    /**
     * The aceitoEm property
     */
    private String aceitoEm;
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Posio do aparelho, quando a pessoa a concedeu; `null` sem posio ou depois do descarte.
     */
    private CasoAceiteDtoAparelho aparelho;
    /**
     * Localizao aproximada pelo IP, quando a borda a repassou; `null` sem ela ou depois do descarte.
     */
    private CasoAceiteDtoAproximadaPorIp aproximadaPorIp;
    /**
     * O caso teve o contedo descartado: IP, navegador, sistema e posies j saram e voltam nulos.
     */
    private Boolean descartado;
    /**
     * IP do aceite; `null` depois do descarte.
     */
    private String ip;
    /**
     * The navegador property
     */
    private String navegador;
    /**
     * The sistema property
     */
    private String sistema;
    /**
     * The termoVersao property
     */
    private String termoVersao;
    /**
     * The versao property
     */
    private String versao;
    /**
     * Instantiates a new {@link CasoAceiteDto} and sets the default values.
     */
    public CasoAceiteDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoAceiteDto}
     */
    @jakarta.annotation.Nonnull
    public static CasoAceiteDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoAceiteDto();
    }
    /**
     * Gets the aceitoEm property value. The aceitoEm property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getAceitoEm() {
        return this.aceitoEm;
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
     * Gets the aparelho property value. Posio do aparelho, quando a pessoa a concedeu; `null` sem posio ou depois do descarte.
     * @return a {@link CasoAceiteDtoAparelho}
     */
    @jakarta.annotation.Nullable
    public CasoAceiteDtoAparelho getAparelho() {
        return this.aparelho;
    }
    /**
     * Gets the aproximadaPorIp property value. Localizao aproximada pelo IP, quando a borda a repassou; `null` sem ela ou depois do descarte.
     * @return a {@link CasoAceiteDtoAproximadaPorIp}
     */
    @jakarta.annotation.Nullable
    public CasoAceiteDtoAproximadaPorIp getAproximadaPorIp() {
        return this.aproximadaPorIp;
    }
    /**
     * Gets the descartado property value. O caso teve o contedo descartado: IP, navegador, sistema e posies j saram e voltam nulos.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getDescartado() {
        return this.descartado;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(9);
        deserializerMap.put("aceitoEm", (n) -> { this.setAceitoEm(n.getStringValue()); });
        deserializerMap.put("aparelho", (n) -> { this.setAparelho(n.getObjectValue(CasoAceiteDtoAparelho::createFromDiscriminatorValue)); });
        deserializerMap.put("aproximadaPorIp", (n) -> { this.setAproximadaPorIp(n.getObjectValue(CasoAceiteDtoAproximadaPorIp::createFromDiscriminatorValue)); });
        deserializerMap.put("descartado", (n) -> { this.setDescartado(n.getBooleanValue()); });
        deserializerMap.put("ip", (n) -> { this.setIp(n.getStringValue()); });
        deserializerMap.put("navegador", (n) -> { this.setNavegador(n.getStringValue()); });
        deserializerMap.put("sistema", (n) -> { this.setSistema(n.getStringValue()); });
        deserializerMap.put("termoVersao", (n) -> { this.setTermoVersao(n.getStringValue()); });
        deserializerMap.put("versao", (n) -> { this.setVersao(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the ip property value. IP do aceite; `null` depois do descarte.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getIp() {
        return this.ip;
    }
    /**
     * Gets the navegador property value. The navegador property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNavegador() {
        return this.navegador;
    }
    /**
     * Gets the sistema property value. The sistema property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getSistema() {
        return this.sistema;
    }
    /**
     * Gets the termoVersao property value. The termoVersao property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTermoVersao() {
        return this.termoVersao;
    }
    /**
     * Gets the versao property value. The versao property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getVersao() {
        return this.versao;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("aceitoEm", this.getAceitoEm());
        writer.writeObjectValue("aparelho", this.getAparelho());
        writer.writeObjectValue("aproximadaPorIp", this.getAproximadaPorIp());
        writer.writeBooleanValue("descartado", this.getDescartado());
        writer.writeStringValue("ip", this.getIp());
        writer.writeStringValue("navegador", this.getNavegador());
        writer.writeStringValue("sistema", this.getSistema());
        writer.writeStringValue("termoVersao", this.getTermoVersao());
        writer.writeStringValue("versao", this.getVersao());
        writer.writeAdditionalData(this.getAdditionalData());
    }
    /**
     * Sets the aceitoEm property value. The aceitoEm property
     * @param value Value to set for the aceitoEm property.
     */
    public void setAceitoEm(@jakarta.annotation.Nullable final String value) {
        this.aceitoEm = value;
    }
    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param value Value to set for the AdditionalData property.
     */
    public void setAdditionalData(@jakarta.annotation.Nullable final Map<String, Object> value) {
        this.additionalData = value;
    }
    /**
     * Sets the aparelho property value. Posio do aparelho, quando a pessoa a concedeu; `null` sem posio ou depois do descarte.
     * @param value Value to set for the aparelho property.
     */
    public void setAparelho(@jakarta.annotation.Nullable final CasoAceiteDtoAparelho value) {
        this.aparelho = value;
    }
    /**
     * Sets the aproximadaPorIp property value. Localizao aproximada pelo IP, quando a borda a repassou; `null` sem ela ou depois do descarte.
     * @param value Value to set for the aproximadaPorIp property.
     */
    public void setAproximadaPorIp(@jakarta.annotation.Nullable final CasoAceiteDtoAproximadaPorIp value) {
        this.aproximadaPorIp = value;
    }
    /**
     * Sets the descartado property value. O caso teve o contedo descartado: IP, navegador, sistema e posies j saram e voltam nulos.
     * @param value Value to set for the descartado property.
     */
    public void setDescartado(@jakarta.annotation.Nullable final Boolean value) {
        this.descartado = value;
    }
    /**
     * Sets the ip property value. IP do aceite; `null` depois do descarte.
     * @param value Value to set for the ip property.
     */
    public void setIp(@jakarta.annotation.Nullable final String value) {
        this.ip = value;
    }
    /**
     * Sets the navegador property value. The navegador property
     * @param value Value to set for the navegador property.
     */
    public void setNavegador(@jakarta.annotation.Nullable final String value) {
        this.navegador = value;
    }
    /**
     * Sets the sistema property value. The sistema property
     * @param value Value to set for the sistema property.
     */
    public void setSistema(@jakarta.annotation.Nullable final String value) {
        this.sistema = value;
    }
    /**
     * Sets the termoVersao property value. The termoVersao property
     * @param value Value to set for the termoVersao property.
     */
    public void setTermoVersao(@jakarta.annotation.Nullable final String value) {
        this.termoVersao = value;
    }
    /**
     * Sets the versao property value. The versao property
     * @param value Value to set for the versao property.
     */
    public void setVersao(@jakarta.annotation.Nullable final String value) {
        this.versao = value;
    }
}
