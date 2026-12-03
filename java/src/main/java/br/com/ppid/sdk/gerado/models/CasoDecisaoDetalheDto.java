package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoDecisaoDetalheDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The decididoEm property
     */
    private String decididoEm;
    /**
     * The decididoPor property
     */
    private CasoDecisaoDetalheDtoDecididoPor decididoPor;
    /**
     * The estado property
     */
    private CasoDecisaoDetalheDtoEstado estado;
    /**
     * Texto do analista que decidiu o caso na mesa; s para quem tem `kyc_mesa:operar` (ausente para os demais). `null` sem deciso da mesa.
     */
    private String justificativa;
    /**
     * The motivo property
     */
    private String motivo;
    /**
     * Motivos da deciso da poltica, o principal primeiro (`decisao.motivo`); vazio sem deciso dela.
     */
    private java.util.List<CasoDecisaoDetalheDtoMotivos> motivos;
    /**
     * Instantiates a new {@link CasoDecisaoDetalheDto} and sets the default values.
     */
    public CasoDecisaoDetalheDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoDecisaoDetalheDto}
     */
    @jakarta.annotation.Nonnull
    public static CasoDecisaoDetalheDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoDecisaoDetalheDto();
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
     * Gets the decididoEm property value. The decididoEm property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDecididoEm() {
        return this.decididoEm;
    }
    /**
     * Gets the decididoPor property value. The decididoPor property
     * @return a {@link CasoDecisaoDetalheDtoDecididoPor}
     */
    @jakarta.annotation.Nullable
    public CasoDecisaoDetalheDtoDecididoPor getDecididoPor() {
        return this.decididoPor;
    }
    /**
     * Gets the estado property value. The estado property
     * @return a {@link CasoDecisaoDetalheDtoEstado}
     */
    @jakarta.annotation.Nullable
    public CasoDecisaoDetalheDtoEstado getEstado() {
        return this.estado;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(6);
        deserializerMap.put("decididoEm", (n) -> { this.setDecididoEm(n.getStringValue()); });
        deserializerMap.put("decididoPor", (n) -> { this.setDecididoPor(n.getEnumValue(CasoDecisaoDetalheDtoDecididoPor::forValue)); });
        deserializerMap.put("estado", (n) -> { this.setEstado(n.getEnumValue(CasoDecisaoDetalheDtoEstado::forValue)); });
        deserializerMap.put("justificativa", (n) -> { this.setJustificativa(n.getStringValue()); });
        deserializerMap.put("motivo", (n) -> { this.setMotivo(n.getStringValue()); });
        deserializerMap.put("motivos", (n) -> { this.setMotivos(n.getCollectionOfEnumValues(CasoDecisaoDetalheDtoMotivos::forValue)); });
        return deserializerMap;
    }
    /**
     * Gets the justificativa property value. Texto do analista que decidiu o caso na mesa; s para quem tem `kyc_mesa:operar` (ausente para os demais). `null` sem deciso da mesa.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getJustificativa() {
        return this.justificativa;
    }
    /**
     * Gets the motivo property value. The motivo property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getMotivo() {
        return this.motivo;
    }
    /**
     * Gets the motivos property value. Motivos da deciso da poltica, o principal primeiro (`decisao.motivo`); vazio sem deciso dela.
     * @return a {@link java.util.List<CasoDecisaoDetalheDtoMotivos>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CasoDecisaoDetalheDtoMotivos> getMotivos() {
        return this.motivos;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("decididoEm", this.getDecididoEm());
        writer.writeEnumValue("decididoPor", this.getDecididoPor());
        writer.writeEnumValue("estado", this.getEstado());
        writer.writeStringValue("justificativa", this.getJustificativa());
        writer.writeStringValue("motivo", this.getMotivo());
        writer.writeCollectionOfEnumValues("motivos", this.getMotivos());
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
     * Sets the decididoEm property value. The decididoEm property
     * @param value Value to set for the decididoEm property.
     */
    public void setDecididoEm(@jakarta.annotation.Nullable final String value) {
        this.decididoEm = value;
    }
    /**
     * Sets the decididoPor property value. The decididoPor property
     * @param value Value to set for the decididoPor property.
     */
    public void setDecididoPor(@jakarta.annotation.Nullable final CasoDecisaoDetalheDtoDecididoPor value) {
        this.decididoPor = value;
    }
    /**
     * Sets the estado property value. The estado property
     * @param value Value to set for the estado property.
     */
    public void setEstado(@jakarta.annotation.Nullable final CasoDecisaoDetalheDtoEstado value) {
        this.estado = value;
    }
    /**
     * Sets the justificativa property value. Texto do analista que decidiu o caso na mesa; s para quem tem `kyc_mesa:operar` (ausente para os demais). `null` sem deciso da mesa.
     * @param value Value to set for the justificativa property.
     */
    public void setJustificativa(@jakarta.annotation.Nullable final String value) {
        this.justificativa = value;
    }
    /**
     * Sets the motivo property value. The motivo property
     * @param value Value to set for the motivo property.
     */
    public void setMotivo(@jakarta.annotation.Nullable final String value) {
        this.motivo = value;
    }
    /**
     * Sets the motivos property value. Motivos da deciso da poltica, o principal primeiro (`decisao.motivo`); vazio sem deciso dela.
     * @param value Value to set for the motivos property.
     */
    public void setMotivos(@jakarta.annotation.Nullable final java.util.List<CasoDecisaoDetalheDtoMotivos> value) {
        this.motivos = value;
    }
}
