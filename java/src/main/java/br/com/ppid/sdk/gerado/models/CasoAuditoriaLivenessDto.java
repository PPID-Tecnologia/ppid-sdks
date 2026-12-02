package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoAuditoriaLivenessDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * The decididaEm property
     */
    private String decididaEm;
    /**
     * The decisao property
     */
    private String decisao;
    /**
     * The desafios property
     */
    private CasoDesafiosAuditadosDto desafios;
    /**
     * Selfie frontal.
     */
    private CasoAuditoriaLivenessDtoFrontal frontal;
    /**
     * The luz property
     */
    private CasoAuditoriaLivenessDtoLuz luz;
    /**
     * The motivo property
     */
    private String motivo;
    /**
     * The rosto property
     */
    private CasoAuditoriaLivenessDtoRosto rosto;
    /**
     * The spoof property
     */
    private CasoAuditoriaLivenessDtoSpoof spoof;
    /**
     * Nmero da tentativa decisiva na sesso.
     */
    private Double tentativa;
    /**
     * Tentativas em todas as sesses da Liveness do caso.
     */
    private Double tentativas;
    /**
     * Instantiates a new {@link CasoAuditoriaLivenessDto} and sets the default values.
     */
    public CasoAuditoriaLivenessDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoAuditoriaLivenessDto}
     */
    @jakarta.annotation.Nonnull
    public static CasoAuditoriaLivenessDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoAuditoriaLivenessDto();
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
     * Gets the decididaEm property value. The decididaEm property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDecididaEm() {
        return this.decididaEm;
    }
    /**
     * Gets the decisao property value. The decisao property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getDecisao() {
        return this.decisao;
    }
    /**
     * Gets the desafios property value. The desafios property
     * @return a {@link CasoDesafiosAuditadosDto}
     */
    @jakarta.annotation.Nullable
    public CasoDesafiosAuditadosDto getDesafios() {
        return this.desafios;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(10);
        deserializerMap.put("decididaEm", (n) -> { this.setDecididaEm(n.getStringValue()); });
        deserializerMap.put("decisao", (n) -> { this.setDecisao(n.getStringValue()); });
        deserializerMap.put("desafios", (n) -> { this.setDesafios(n.getObjectValue(CasoDesafiosAuditadosDto::createFromDiscriminatorValue)); });
        deserializerMap.put("frontal", (n) -> { this.setFrontal(n.getObjectValue(CasoAuditoriaLivenessDtoFrontal::createFromDiscriminatorValue)); });
        deserializerMap.put("luz", (n) -> { this.setLuz(n.getObjectValue(CasoAuditoriaLivenessDtoLuz::createFromDiscriminatorValue)); });
        deserializerMap.put("motivo", (n) -> { this.setMotivo(n.getStringValue()); });
        deserializerMap.put("rosto", (n) -> { this.setRosto(n.getObjectValue(CasoAuditoriaLivenessDtoRosto::createFromDiscriminatorValue)); });
        deserializerMap.put("spoof", (n) -> { this.setSpoof(n.getObjectValue(CasoAuditoriaLivenessDtoSpoof::createFromDiscriminatorValue)); });
        deserializerMap.put("tentativa", (n) -> { this.setTentativa(n.getDoubleValue()); });
        deserializerMap.put("tentativas", (n) -> { this.setTentativas(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the frontal property value. Selfie frontal.
     * @return a {@link CasoAuditoriaLivenessDtoFrontal}
     */
    @jakarta.annotation.Nullable
    public CasoAuditoriaLivenessDtoFrontal getFrontal() {
        return this.frontal;
    }
    /**
     * Gets the luz property value. The luz property
     * @return a {@link CasoAuditoriaLivenessDtoLuz}
     */
    @jakarta.annotation.Nullable
    public CasoAuditoriaLivenessDtoLuz getLuz() {
        return this.luz;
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
     * Gets the rosto property value. The rosto property
     * @return a {@link CasoAuditoriaLivenessDtoRosto}
     */
    @jakarta.annotation.Nullable
    public CasoAuditoriaLivenessDtoRosto getRosto() {
        return this.rosto;
    }
    /**
     * Gets the spoof property value. The spoof property
     * @return a {@link CasoAuditoriaLivenessDtoSpoof}
     */
    @jakarta.annotation.Nullable
    public CasoAuditoriaLivenessDtoSpoof getSpoof() {
        return this.spoof;
    }
    /**
     * Gets the tentativa property value. Nmero da tentativa decisiva na sesso.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTentativa() {
        return this.tentativa;
    }
    /**
     * Gets the tentativas property value. Tentativas em todas as sesses da Liveness do caso.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTentativas() {
        return this.tentativas;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("decididaEm", this.getDecididaEm());
        writer.writeStringValue("decisao", this.getDecisao());
        writer.writeObjectValue("desafios", this.getDesafios());
        writer.writeObjectValue("frontal", this.getFrontal());
        writer.writeObjectValue("luz", this.getLuz());
        writer.writeStringValue("motivo", this.getMotivo());
        writer.writeObjectValue("rosto", this.getRosto());
        writer.writeObjectValue("spoof", this.getSpoof());
        writer.writeDoubleValue("tentativa", this.getTentativa());
        writer.writeDoubleValue("tentativas", this.getTentativas());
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
     * Sets the decididaEm property value. The decididaEm property
     * @param value Value to set for the decididaEm property.
     */
    public void setDecididaEm(@jakarta.annotation.Nullable final String value) {
        this.decididaEm = value;
    }
    /**
     * Sets the decisao property value. The decisao property
     * @param value Value to set for the decisao property.
     */
    public void setDecisao(@jakarta.annotation.Nullable final String value) {
        this.decisao = value;
    }
    /**
     * Sets the desafios property value. The desafios property
     * @param value Value to set for the desafios property.
     */
    public void setDesafios(@jakarta.annotation.Nullable final CasoDesafiosAuditadosDto value) {
        this.desafios = value;
    }
    /**
     * Sets the frontal property value. Selfie frontal.
     * @param value Value to set for the frontal property.
     */
    public void setFrontal(@jakarta.annotation.Nullable final CasoAuditoriaLivenessDtoFrontal value) {
        this.frontal = value;
    }
    /**
     * Sets the luz property value. The luz property
     * @param value Value to set for the luz property.
     */
    public void setLuz(@jakarta.annotation.Nullable final CasoAuditoriaLivenessDtoLuz value) {
        this.luz = value;
    }
    /**
     * Sets the motivo property value. The motivo property
     * @param value Value to set for the motivo property.
     */
    public void setMotivo(@jakarta.annotation.Nullable final String value) {
        this.motivo = value;
    }
    /**
     * Sets the rosto property value. The rosto property
     * @param value Value to set for the rosto property.
     */
    public void setRosto(@jakarta.annotation.Nullable final CasoAuditoriaLivenessDtoRosto value) {
        this.rosto = value;
    }
    /**
     * Sets the spoof property value. The spoof property
     * @param value Value to set for the spoof property.
     */
    public void setSpoof(@jakarta.annotation.Nullable final CasoAuditoriaLivenessDtoSpoof value) {
        this.spoof = value;
    }
    /**
     * Sets the tentativa property value. Nmero da tentativa decisiva na sesso.
     * @param value Value to set for the tentativa property.
     */
    public void setTentativa(@jakarta.annotation.Nullable final Double value) {
        this.tentativa = value;
    }
    /**
     * Sets the tentativas property value. Tentativas em todas as sesses da Liveness do caso.
     * @param value Value to set for the tentativas property.
     */
    public void setTentativas(@jakarta.annotation.Nullable final Double value) {
        this.tentativas = value;
    }
}
