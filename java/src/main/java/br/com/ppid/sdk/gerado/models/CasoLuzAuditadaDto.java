package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoLuzAuditadaDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Cores aprovadas.
     */
    private Double casadas;
    /**
     * The cores property
     */
    private java.util.List<CasoCorAuditadaDto> cores;
    /**
     * Correlao esperado  observado (1 a 1).
     */
    private Double correlacao;
    /**
     * The estado property
     */
    private CasoLuzAuditadaDtoEstado estado;
    /**
     * Critrios da sequncia que reprovaram (vazio fora de `failed` e `parcial`). Desde a deciso por contagem s `cores`; `score` e `reflexo` ficam em tentativa antiga.
     */
    private java.util.List<CasoLuzAuditadaDtoFalhas> falhas;
    /**
     * The magnitude property
     */
    private Double magnitude;
    /**
     * Magnitude mdia mnima.
     */
    private Double metaMagnitude;
    /**
     * Metas de cada critrio da luz e de onde vieram.
     */
    private CasoMetasDaLuzDto metas;
    /**
     * Score mnimo da sequncia.
     */
    private Double metaScore;
    /**
     * Mnimo de cores aprovadas para a luz passar (dois teros, arredondado para cima).
     */
    private Double minimoCores;
    /**
     * The passou property
     */
    private Boolean passou;
    /**
     * The score property
     */
    private Double score;
    /**
     * Cores sorteadas.
     */
    private Double total;
    /**
     * Instantiates a new {@link CasoLuzAuditadaDto} and sets the default values.
     */
    public CasoLuzAuditadaDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoLuzAuditadaDto}
     */
    @jakarta.annotation.Nonnull
    public static CasoLuzAuditadaDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoLuzAuditadaDto();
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
     * Gets the casadas property value. Cores aprovadas.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getCasadas() {
        return this.casadas;
    }
    /**
     * Gets the cores property value. The cores property
     * @return a {@link java.util.List<CasoCorAuditadaDto>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CasoCorAuditadaDto> getCores() {
        return this.cores;
    }
    /**
     * Gets the correlacao property value. Correlao esperado  observado (1 a 1).
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getCorrelacao() {
        return this.correlacao;
    }
    /**
     * Gets the estado property value. The estado property
     * @return a {@link CasoLuzAuditadaDtoEstado}
     */
    @jakarta.annotation.Nullable
    public CasoLuzAuditadaDtoEstado getEstado() {
        return this.estado;
    }
    /**
     * Gets the falhas property value. Critrios da sequncia que reprovaram (vazio fora de `failed` e `parcial`). Desde a deciso por contagem s `cores`; `score` e `reflexo` ficam em tentativa antiga.
     * @return a {@link java.util.List<CasoLuzAuditadaDtoFalhas>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<CasoLuzAuditadaDtoFalhas> getFalhas() {
        return this.falhas;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(13);
        deserializerMap.put("casadas", (n) -> { this.setCasadas(n.getDoubleValue()); });
        deserializerMap.put("cores", (n) -> { this.setCores(n.getCollectionOfObjectValues(CasoCorAuditadaDto::createFromDiscriminatorValue)); });
        deserializerMap.put("correlacao", (n) -> { this.setCorrelacao(n.getDoubleValue()); });
        deserializerMap.put("estado", (n) -> { this.setEstado(n.getEnumValue(CasoLuzAuditadaDtoEstado::forValue)); });
        deserializerMap.put("falhas", (n) -> { this.setFalhas(n.getCollectionOfEnumValues(CasoLuzAuditadaDtoFalhas::forValue)); });
        deserializerMap.put("magnitude", (n) -> { this.setMagnitude(n.getDoubleValue()); });
        deserializerMap.put("metaMagnitude", (n) -> { this.setMetaMagnitude(n.getDoubleValue()); });
        deserializerMap.put("metas", (n) -> { this.setMetas(n.getObjectValue(CasoMetasDaLuzDto::createFromDiscriminatorValue)); });
        deserializerMap.put("metaScore", (n) -> { this.setMetaScore(n.getDoubleValue()); });
        deserializerMap.put("minimoCores", (n) -> { this.setMinimoCores(n.getDoubleValue()); });
        deserializerMap.put("passou", (n) -> { this.setPassou(n.getBooleanValue()); });
        deserializerMap.put("score", (n) -> { this.setScore(n.getDoubleValue()); });
        deserializerMap.put("total", (n) -> { this.setTotal(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the magnitude property value. The magnitude property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMagnitude() {
        return this.magnitude;
    }
    /**
     * Gets the metaMagnitude property value. Magnitude mdia mnima.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMetaMagnitude() {
        return this.metaMagnitude;
    }
    /**
     * Gets the metas property value. Metas de cada critrio da luz e de onde vieram.
     * @return a {@link CasoMetasDaLuzDto}
     */
    @jakarta.annotation.Nullable
    public CasoMetasDaLuzDto getMetas() {
        return this.metas;
    }
    /**
     * Gets the metaScore property value. Score mnimo da sequncia.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMetaScore() {
        return this.metaScore;
    }
    /**
     * Gets the minimoCores property value. Mnimo de cores aprovadas para a luz passar (dois teros, arredondado para cima).
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMinimoCores() {
        return this.minimoCores;
    }
    /**
     * Gets the passou property value. The passou property
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getPassou() {
        return this.passou;
    }
    /**
     * Gets the score property value. The score property
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getScore() {
        return this.score;
    }
    /**
     * Gets the total property value. Cores sorteadas.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getTotal() {
        return this.total;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("casadas", this.getCasadas());
        writer.writeCollectionOfObjectValues("cores", this.getCores());
        writer.writeDoubleValue("correlacao", this.getCorrelacao());
        writer.writeEnumValue("estado", this.getEstado());
        writer.writeCollectionOfEnumValues("falhas", this.getFalhas());
        writer.writeDoubleValue("magnitude", this.getMagnitude());
        writer.writeDoubleValue("metaMagnitude", this.getMetaMagnitude());
        writer.writeObjectValue("metas", this.getMetas());
        writer.writeDoubleValue("metaScore", this.getMetaScore());
        writer.writeDoubleValue("minimoCores", this.getMinimoCores());
        writer.writeBooleanValue("passou", this.getPassou());
        writer.writeDoubleValue("score", this.getScore());
        writer.writeDoubleValue("total", this.getTotal());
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
     * Sets the casadas property value. Cores aprovadas.
     * @param value Value to set for the casadas property.
     */
    public void setCasadas(@jakarta.annotation.Nullable final Double value) {
        this.casadas = value;
    }
    /**
     * Sets the cores property value. The cores property
     * @param value Value to set for the cores property.
     */
    public void setCores(@jakarta.annotation.Nullable final java.util.List<CasoCorAuditadaDto> value) {
        this.cores = value;
    }
    /**
     * Sets the correlacao property value. Correlao esperado  observado (1 a 1).
     * @param value Value to set for the correlacao property.
     */
    public void setCorrelacao(@jakarta.annotation.Nullable final Double value) {
        this.correlacao = value;
    }
    /**
     * Sets the estado property value. The estado property
     * @param value Value to set for the estado property.
     */
    public void setEstado(@jakarta.annotation.Nullable final CasoLuzAuditadaDtoEstado value) {
        this.estado = value;
    }
    /**
     * Sets the falhas property value. Critrios da sequncia que reprovaram (vazio fora de `failed` e `parcial`). Desde a deciso por contagem s `cores`; `score` e `reflexo` ficam em tentativa antiga.
     * @param value Value to set for the falhas property.
     */
    public void setFalhas(@jakarta.annotation.Nullable final java.util.List<CasoLuzAuditadaDtoFalhas> value) {
        this.falhas = value;
    }
    /**
     * Sets the magnitude property value. The magnitude property
     * @param value Value to set for the magnitude property.
     */
    public void setMagnitude(@jakarta.annotation.Nullable final Double value) {
        this.magnitude = value;
    }
    /**
     * Sets the metaMagnitude property value. Magnitude mdia mnima.
     * @param value Value to set for the metaMagnitude property.
     */
    public void setMetaMagnitude(@jakarta.annotation.Nullable final Double value) {
        this.metaMagnitude = value;
    }
    /**
     * Sets the metas property value. Metas de cada critrio da luz e de onde vieram.
     * @param value Value to set for the metas property.
     */
    public void setMetas(@jakarta.annotation.Nullable final CasoMetasDaLuzDto value) {
        this.metas = value;
    }
    /**
     * Sets the metaScore property value. Score mnimo da sequncia.
     * @param value Value to set for the metaScore property.
     */
    public void setMetaScore(@jakarta.annotation.Nullable final Double value) {
        this.metaScore = value;
    }
    /**
     * Sets the minimoCores property value. Mnimo de cores aprovadas para a luz passar (dois teros, arredondado para cima).
     * @param value Value to set for the minimoCores property.
     */
    public void setMinimoCores(@jakarta.annotation.Nullable final Double value) {
        this.minimoCores = value;
    }
    /**
     * Sets the passou property value. The passou property
     * @param value Value to set for the passou property.
     */
    public void setPassou(@jakarta.annotation.Nullable final Boolean value) {
        this.passou = value;
    }
    /**
     * Sets the score property value. The score property
     * @param value Value to set for the score property.
     */
    public void setScore(@jakarta.annotation.Nullable final Double value) {
        this.score = value;
    }
    /**
     * Sets the total property value. Cores sorteadas.
     * @param value Value to set for the total property.
     */
    public void setTotal(@jakarta.annotation.Nullable final Double value) {
        this.total = value;
    }
}
