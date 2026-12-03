package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoMetricaDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * `null` sem valor ou sem meta.
     */
    private Boolean atingiu;
    /**
     * The chave property
     */
    private CasoMetricaDtoChave chave;
    /**
     * S FaceMatch e validao facial na base governamental: o limite da reprovao do template; dele at a meta, zona de dvida (vai  mesa).
     */
    private Double duvidaDesde;
    /**
     * Meta aplicada; `null` quando no foi gravada (ex.: documento anterior aos limiares do motor).
     */
    private Double meta;
    /**
     * `minimo`: valor  meta; `maximo`: valor  meta.
     */
    private CasoMetricaDtoSentido sentido;
    /**
     * `fracao` (0 a 1), `px`, `pontuacao` (score ou foco) ou `quantidade` (amostras).
     */
    private CasoMetricaDtoUnidade unidade;
    /**
     * Valor medido; `null` se no medido.
     */
    private Double valor;
    /**
     * Instantiates a new {@link CasoMetricaDto} and sets the default values.
     */
    public CasoMetricaDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoMetricaDto}
     */
    @jakarta.annotation.Nonnull
    public static CasoMetricaDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoMetricaDto();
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
     * Gets the atingiu property value. `null` sem valor ou sem meta.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getAtingiu() {
        return this.atingiu;
    }
    /**
     * Gets the chave property value. The chave property
     * @return a {@link CasoMetricaDtoChave}
     */
    @jakarta.annotation.Nullable
    public CasoMetricaDtoChave getChave() {
        return this.chave;
    }
    /**
     * Gets the duvidaDesde property value. S FaceMatch e validao facial na base governamental: o limite da reprovao do template; dele at a meta, zona de dvida (vai  mesa).
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getDuvidaDesde() {
        return this.duvidaDesde;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(7);
        deserializerMap.put("atingiu", (n) -> { this.setAtingiu(n.getBooleanValue()); });
        deserializerMap.put("chave", (n) -> { this.setChave(n.getEnumValue(CasoMetricaDtoChave::forValue)); });
        deserializerMap.put("duvidaDesde", (n) -> { this.setDuvidaDesde(n.getDoubleValue()); });
        deserializerMap.put("meta", (n) -> { this.setMeta(n.getDoubleValue()); });
        deserializerMap.put("sentido", (n) -> { this.setSentido(n.getEnumValue(CasoMetricaDtoSentido::forValue)); });
        deserializerMap.put("unidade", (n) -> { this.setUnidade(n.getEnumValue(CasoMetricaDtoUnidade::forValue)); });
        deserializerMap.put("valor", (n) -> { this.setValor(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the meta property value. Meta aplicada; `null` quando no foi gravada (ex.: documento anterior aos limiares do motor).
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getMeta() {
        return this.meta;
    }
    /**
     * Gets the sentido property value. `minimo`: valor  meta; `maximo`: valor  meta.
     * @return a {@link CasoMetricaDtoSentido}
     */
    @jakarta.annotation.Nullable
    public CasoMetricaDtoSentido getSentido() {
        return this.sentido;
    }
    /**
     * Gets the unidade property value. `fracao` (0 a 1), `px`, `pontuacao` (score ou foco) ou `quantidade` (amostras).
     * @return a {@link CasoMetricaDtoUnidade}
     */
    @jakarta.annotation.Nullable
    public CasoMetricaDtoUnidade getUnidade() {
        return this.unidade;
    }
    /**
     * Gets the valor property value. Valor medido; `null` se no medido.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getValor() {
        return this.valor;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeBooleanValue("atingiu", this.getAtingiu());
        writer.writeEnumValue("chave", this.getChave());
        writer.writeDoubleValue("duvidaDesde", this.getDuvidaDesde());
        writer.writeDoubleValue("meta", this.getMeta());
        writer.writeEnumValue("sentido", this.getSentido());
        writer.writeEnumValue("unidade", this.getUnidade());
        writer.writeDoubleValue("valor", this.getValor());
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
     * Sets the atingiu property value. `null` sem valor ou sem meta.
     * @param value Value to set for the atingiu property.
     */
    public void setAtingiu(@jakarta.annotation.Nullable final Boolean value) {
        this.atingiu = value;
    }
    /**
     * Sets the chave property value. The chave property
     * @param value Value to set for the chave property.
     */
    public void setChave(@jakarta.annotation.Nullable final CasoMetricaDtoChave value) {
        this.chave = value;
    }
    /**
     * Sets the duvidaDesde property value. S FaceMatch e validao facial na base governamental: o limite da reprovao do template; dele at a meta, zona de dvida (vai  mesa).
     * @param value Value to set for the duvidaDesde property.
     */
    public void setDuvidaDesde(@jakarta.annotation.Nullable final Double value) {
        this.duvidaDesde = value;
    }
    /**
     * Sets the meta property value. Meta aplicada; `null` quando no foi gravada (ex.: documento anterior aos limiares do motor).
     * @param value Value to set for the meta property.
     */
    public void setMeta(@jakarta.annotation.Nullable final Double value) {
        this.meta = value;
    }
    /**
     * Sets the sentido property value. `minimo`: valor  meta; `maximo`: valor  meta.
     * @param value Value to set for the sentido property.
     */
    public void setSentido(@jakarta.annotation.Nullable final CasoMetricaDtoSentido value) {
        this.sentido = value;
    }
    /**
     * Sets the unidade property value. `fracao` (0 a 1), `px`, `pontuacao` (score ou foco) ou `quantidade` (amostras).
     * @param value Value to set for the unidade property.
     */
    public void setUnidade(@jakarta.annotation.Nullable final CasoMetricaDtoUnidade value) {
        this.unidade = value;
    }
    /**
     * Sets the valor property value. Valor medido; `null` se no medido.
     * @param value Value to set for the valor property.
     */
    public void setValor(@jakarta.annotation.Nullable final Double value) {
        this.valor = value;
    }
}
