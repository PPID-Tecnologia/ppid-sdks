package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OpenDocumentoscopiaDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Adicionais da anlise, sem repetio: `multas` (consulta de multas) e `face` (busca da face). Cada um  reservado e cobrado  parte, pelo preo da oferta vigente; adicional fora da oferta  422.
     */
    private java.util.List<OpenDocumentoscopiaDtoAdicionais> adicionais;
    /**
     * Instantiates a new {@link OpenDocumentoscopiaDto} and sets the default values.
     */
    public OpenDocumentoscopiaDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OpenDocumentoscopiaDto}
     */
    @jakarta.annotation.Nonnull
    public static OpenDocumentoscopiaDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OpenDocumentoscopiaDto();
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
     * Gets the adicionais property value. Adicionais da anlise, sem repetio: `multas` (consulta de multas) e `face` (busca da face). Cada um  reservado e cobrado  parte, pelo preo da oferta vigente; adicional fora da oferta  422.
     * @return a {@link java.util.List<OpenDocumentoscopiaDtoAdicionais>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<OpenDocumentoscopiaDtoAdicionais> getAdicionais() {
        return this.adicionais;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(1);
        deserializerMap.put("adicionais", (n) -> { this.setAdicionais(n.getCollectionOfEnumValues(OpenDocumentoscopiaDtoAdicionais::forValue)); });
        return deserializerMap;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfEnumValues("adicionais", this.getAdicionais());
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
     * Sets the adicionais property value. Adicionais da anlise, sem repetio: `multas` (consulta de multas) e `face` (busca da face). Cada um  reservado e cobrado  parte, pelo preo da oferta vigente; adicional fora da oferta  422.
     * @param value Value to set for the adicionais property.
     */
    public void setAdicionais(@jakarta.annotation.Nullable final java.util.List<OpenDocumentoscopiaDtoAdicionais> value) {
        this.adicionais = value;
    }
}
