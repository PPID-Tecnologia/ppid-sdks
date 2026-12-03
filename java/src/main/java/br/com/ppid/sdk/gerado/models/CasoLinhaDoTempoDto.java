package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoLinhaDoTempoDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The decididoPor property
     */
    private CasoLinhaDoTempoDtoDecididoPor decididoPor;
    /**
     * The decisao property
     */
    private CasoLinhaDoTempoDtoDecisao decisao;
    /**
     * The em property
     */
    private String em;
    /**
     * The etapa property
     */
    private CasoLinhaDoTempoDtoEtapa etapa;
    /**
     * The evento property
     */
    private CasoLinhaDoTempoDtoEvento evento;
    /**
     * O ato foi de quem consulta; `null` se no foi de uma pessoa. Sem leitor pessoal (credencial de API, backoffice) os atos de analista do `false`.
     */
    private Boolean porMim;
    /**
     * Instantiates a new {@link CasoLinhaDoTempoDto} and sets the default values.
     */
    public CasoLinhaDoTempoDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoLinhaDoTempoDto}
     */
    @jakarta.annotation.Nonnull
    public static CasoLinhaDoTempoDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoLinhaDoTempoDto();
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
     * Gets the decididoPor property value. The decididoPor property
     * @return a {@link CasoLinhaDoTempoDtoDecididoPor}
     */
    @jakarta.annotation.Nullable
    public CasoLinhaDoTempoDtoDecididoPor getDecididoPor() {
        return this.decididoPor;
    }
    /**
     * Gets the decisao property value. The decisao property
     * @return a {@link CasoLinhaDoTempoDtoDecisao}
     */
    @jakarta.annotation.Nullable
    public CasoLinhaDoTempoDtoDecisao getDecisao() {
        return this.decisao;
    }
    /**
     * Gets the em property value. The em property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEm() {
        return this.em;
    }
    /**
     * Gets the etapa property value. The etapa property
     * @return a {@link CasoLinhaDoTempoDtoEtapa}
     */
    @jakarta.annotation.Nullable
    public CasoLinhaDoTempoDtoEtapa getEtapa() {
        return this.etapa;
    }
    /**
     * Gets the evento property value. The evento property
     * @return a {@link CasoLinhaDoTempoDtoEvento}
     */
    @jakarta.annotation.Nullable
    public CasoLinhaDoTempoDtoEvento getEvento() {
        return this.evento;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("decididoPor", (n) -> { this.setDecididoPor(n.getEnumValue(CasoLinhaDoTempoDtoDecididoPor::forValue)); });
        deserializerMap.put("decisao", (n) -> { this.setDecisao(n.getEnumValue(CasoLinhaDoTempoDtoDecisao::forValue)); });
        deserializerMap.put("em", (n) -> { this.setEm(n.getStringValue()); });
        deserializerMap.put("etapa", (n) -> { this.setEtapa(n.getEnumValue(CasoLinhaDoTempoDtoEtapa::forValue)); });
        deserializerMap.put("evento", (n) -> { this.setEvento(n.getEnumValue(CasoLinhaDoTempoDtoEvento::forValue)); });
        deserializerMap.put("porMim", (n) -> { this.setPorMim(n.getBooleanValue()); });
        return deserializerMap;
    }
    /**
     * Gets the porMim property value. O ato foi de quem consulta; `null` se no foi de uma pessoa. Sem leitor pessoal (credencial de API, backoffice) os atos de analista do `false`.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getPorMim() {
        return this.porMim;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeEnumValue("decididoPor", this.getDecididoPor());
        writer.writeEnumValue("decisao", this.getDecisao());
        writer.writeStringValue("em", this.getEm());
        writer.writeEnumValue("etapa", this.getEtapa());
        writer.writeEnumValue("evento", this.getEvento());
        writer.writeBooleanValue("porMim", this.getPorMim());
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
     * Sets the decididoPor property value. The decididoPor property
     * @param value Value to set for the decididoPor property.
     */
    public void setDecididoPor(@jakarta.annotation.Nullable final CasoLinhaDoTempoDtoDecididoPor value) {
        this.decididoPor = value;
    }
    /**
     * Sets the decisao property value. The decisao property
     * @param value Value to set for the decisao property.
     */
    public void setDecisao(@jakarta.annotation.Nullable final CasoLinhaDoTempoDtoDecisao value) {
        this.decisao = value;
    }
    /**
     * Sets the em property value. The em property
     * @param value Value to set for the em property.
     */
    public void setEm(@jakarta.annotation.Nullable final String value) {
        this.em = value;
    }
    /**
     * Sets the etapa property value. The etapa property
     * @param value Value to set for the etapa property.
     */
    public void setEtapa(@jakarta.annotation.Nullable final CasoLinhaDoTempoDtoEtapa value) {
        this.etapa = value;
    }
    /**
     * Sets the evento property value. The evento property
     * @param value Value to set for the evento property.
     */
    public void setEvento(@jakarta.annotation.Nullable final CasoLinhaDoTempoDtoEvento value) {
        this.evento = value;
    }
    /**
     * Sets the porMim property value. O ato foi de quem consulta; `null` se no foi de uma pessoa. Sem leitor pessoal (credencial de API, backoffice) os atos de analista do `false`.
     * @param value Value to set for the porMim property.
     */
    public void setPorMim(@jakarta.annotation.Nullable final Boolean value) {
        this.porMim = value;
    }
}
