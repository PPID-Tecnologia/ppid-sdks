package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class CasoDocumentoIdentificadoDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Confiana do tipo (0 a 1).
     */
    private Double confianca;
    /**
     * Rosto presente; `null` em tipo sem foto.
     */
    private Boolean facePresente;
    /**
     * The modelo property
     */
    private String modelo;
    /**
     * The tipo property
     */
    private CasoDocumentoIdentificadoDtoTipo tipo;
    /**
     * The ufEmissora property
     */
    private String ufEmissora;
    /**
     * Instantiates a new {@link CasoDocumentoIdentificadoDto} and sets the default values.
     */
    public CasoDocumentoIdentificadoDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link CasoDocumentoIdentificadoDto}
     */
    @jakarta.annotation.Nonnull
    public static CasoDocumentoIdentificadoDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new CasoDocumentoIdentificadoDto();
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
     * Gets the confianca property value. Confiana do tipo (0 a 1).
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getConfianca() {
        return this.confianca;
    }
    /**
     * Gets the facePresente property value. Rosto presente; `null` em tipo sem foto.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getFacePresente() {
        return this.facePresente;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("confianca", (n) -> { this.setConfianca(n.getDoubleValue()); });
        deserializerMap.put("facePresente", (n) -> { this.setFacePresente(n.getBooleanValue()); });
        deserializerMap.put("modelo", (n) -> { this.setModelo(n.getStringValue()); });
        deserializerMap.put("tipo", (n) -> { this.setTipo(n.getEnumValue(CasoDocumentoIdentificadoDtoTipo::forValue)); });
        deserializerMap.put("ufEmissora", (n) -> { this.setUfEmissora(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the modelo property value. The modelo property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getModelo() {
        return this.modelo;
    }
    /**
     * Gets the tipo property value. The tipo property
     * @return a {@link CasoDocumentoIdentificadoDtoTipo}
     */
    @jakarta.annotation.Nullable
    public CasoDocumentoIdentificadoDtoTipo getTipo() {
        return this.tipo;
    }
    /**
     * Gets the ufEmissora property value. The ufEmissora property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getUfEmissora() {
        return this.ufEmissora;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeDoubleValue("confianca", this.getConfianca());
        writer.writeBooleanValue("facePresente", this.getFacePresente());
        writer.writeStringValue("modelo", this.getModelo());
        writer.writeEnumValue("tipo", this.getTipo());
        writer.writeStringValue("ufEmissora", this.getUfEmissora());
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
     * Sets the confianca property value. Confiana do tipo (0 a 1).
     * @param value Value to set for the confianca property.
     */
    public void setConfianca(@jakarta.annotation.Nullable final Double value) {
        this.confianca = value;
    }
    /**
     * Sets the facePresente property value. Rosto presente; `null` em tipo sem foto.
     * @param value Value to set for the facePresente property.
     */
    public void setFacePresente(@jakarta.annotation.Nullable final Boolean value) {
        this.facePresente = value;
    }
    /**
     * Sets the modelo property value. The modelo property
     * @param value Value to set for the modelo property.
     */
    public void setModelo(@jakarta.annotation.Nullable final String value) {
        this.modelo = value;
    }
    /**
     * Sets the tipo property value. The tipo property
     * @param value Value to set for the tipo property.
     */
    public void setTipo(@jakarta.annotation.Nullable final CasoDocumentoIdentificadoDtoTipo value) {
        this.tipo = value;
    }
    /**
     * Sets the ufEmissora property value. The ufEmissora property
     * @param value Value to set for the ufEmissora property.
     */
    public void setUfEmissora(@jakarta.annotation.Nullable final String value) {
        this.ufEmissora = value;
    }
}
