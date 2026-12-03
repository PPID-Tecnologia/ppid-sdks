package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class DossierListDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Com `idempotencyKey`: zero ou uma operao (a da chave, do ator). Sem: a pgina, mais novas primeiro.
     */
    private java.util.List<DossierDto> items;
    /**
     * Cursor da prxima pgina; `null` na ltima (e na consulta pela chave).
     */
    private String nextCursor;
    /**
     * Total com os filtros; s na primeira pgina (sem cursor).
     */
    private Double total;
    /**
     * Instantiates a new {@link DossierListDto} and sets the default values.
     */
    public DossierListDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link DossierListDto}
     */
    @jakarta.annotation.Nonnull
    public static DossierListDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new DossierListDto();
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
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("items", (n) -> { this.setItems(n.getCollectionOfObjectValues(DossierDto::createFromDiscriminatorValue)); });
        deserializerMap.put("nextCursor", (n) -> { this.setNextCursor(n.getStringValue()); });
        deserializerMap.put("total", (n) -> { this.setTotal(n.getDoubleValue()); });
        return deserializerMap;
    }
    /**
     * Gets the items property value. Com `idempotencyKey`: zero ou uma operao (a da chave, do ator). Sem: a pgina, mais novas primeiro.
     * @return a {@link java.util.List<DossierDto>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<DossierDto> getItems() {
        return this.items;
    }
    /**
     * Gets the nextCursor property value. Cursor da prxima pgina; `null` na ltima (e na consulta pela chave).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getNextCursor() {
        return this.nextCursor;
    }
    /**
     * Gets the total property value. Total com os filtros; s na primeira pgina (sem cursor).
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
        writer.writeCollectionOfObjectValues("items", this.getItems());
        writer.writeStringValue("nextCursor", this.getNextCursor());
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
     * Sets the items property value. Com `idempotencyKey`: zero ou uma operao (a da chave, do ator). Sem: a pgina, mais novas primeiro.
     * @param value Value to set for the items property.
     */
    public void setItems(@jakarta.annotation.Nullable final java.util.List<DossierDto> value) {
        this.items = value;
    }
    /**
     * Sets the nextCursor property value. Cursor da prxima pgina; `null` na ltima (e na consulta pela chave).
     * @param value Value to set for the nextCursor property.
     */
    public void setNextCursor(@jakarta.annotation.Nullable final String value) {
        this.nextCursor = value;
    }
    /**
     * Sets the total property value. Total com os filtros; s na primeira pgina (sem cursor).
     * @param value Value to set for the total property.
     */
    public void setTotal(@jakarta.annotation.Nullable final Double value) {
        this.total = value;
    }
}
