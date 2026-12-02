package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class AdmitirProcessoDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Uma posio por pessoa, na ordem declarada; a quantidade por vaga respeita `min..max` do template. Vazio  422 `KYC_PROCESSO_SEM_POSICOES`.
     */
    private java.util.List<PosicaoPedidaDto> posicoes;
    /**
     * Prazo do processo em dias, de 1 at o mximo do template; fora disso 422 `KYC_PRAZO_FORA_DO_LIMITE`. Ausente: o padro do template.
     */
    private Double prazoDias;
    /**
     * Chave do produto `kyc_composto` habilitado.
     */
    private String produto;
    /**
     * Referncia da empresa.
     */
    private String referenciaExterna;
    /**
     * Instantiates a new {@link AdmitirProcessoDto} and sets the default values.
     */
    public AdmitirProcessoDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link AdmitirProcessoDto}
     */
    @jakarta.annotation.Nonnull
    public static AdmitirProcessoDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new AdmitirProcessoDto();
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
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(4);
        deserializerMap.put("posicoes", (n) -> { this.setPosicoes(n.getCollectionOfObjectValues(PosicaoPedidaDto::createFromDiscriminatorValue)); });
        deserializerMap.put("prazoDias", (n) -> { this.setPrazoDias(n.getDoubleValue()); });
        deserializerMap.put("produto", (n) -> { this.setProduto(n.getStringValue()); });
        deserializerMap.put("referenciaExterna", (n) -> { this.setReferenciaExterna(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the posicoes property value. Uma posio por pessoa, na ordem declarada; a quantidade por vaga respeita `min..max` do template. Vazio  422 `KYC_PROCESSO_SEM_POSICOES`.
     * @return a {@link java.util.List<PosicaoPedidaDto>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<PosicaoPedidaDto> getPosicoes() {
        return this.posicoes;
    }
    /**
     * Gets the prazoDias property value. Prazo do processo em dias, de 1 at o mximo do template; fora disso 422 `KYC_PRAZO_FORA_DO_LIMITE`. Ausente: o padro do template.
     * @return a {@link Double}
     */
    @jakarta.annotation.Nullable
    public Double getPrazoDias() {
        return this.prazoDias;
    }
    /**
     * Gets the produto property value. Chave do produto `kyc_composto` habilitado.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getProduto() {
        return this.produto;
    }
    /**
     * Gets the referenciaExterna property value. Referncia da empresa.
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReferenciaExterna() {
        return this.referenciaExterna;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeCollectionOfObjectValues("posicoes", this.getPosicoes());
        writer.writeDoubleValue("prazoDias", this.getPrazoDias());
        writer.writeStringValue("produto", this.getProduto());
        writer.writeStringValue("referenciaExterna", this.getReferenciaExterna());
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
     * Sets the posicoes property value. Uma posio por pessoa, na ordem declarada; a quantidade por vaga respeita `min..max` do template. Vazio  422 `KYC_PROCESSO_SEM_POSICOES`.
     * @param value Value to set for the posicoes property.
     */
    public void setPosicoes(@jakarta.annotation.Nullable final java.util.List<PosicaoPedidaDto> value) {
        this.posicoes = value;
    }
    /**
     * Sets the prazoDias property value. Prazo do processo em dias, de 1 at o mximo do template; fora disso 422 `KYC_PRAZO_FORA_DO_LIMITE`. Ausente: o padro do template.
     * @param value Value to set for the prazoDias property.
     */
    public void setPrazoDias(@jakarta.annotation.Nullable final Double value) {
        this.prazoDias = value;
    }
    /**
     * Sets the produto property value. Chave do produto `kyc_composto` habilitado.
     * @param value Value to set for the produto property.
     */
    public void setProduto(@jakarta.annotation.Nullable final String value) {
        this.produto = value;
    }
    /**
     * Sets the referenciaExterna property value. Referncia da empresa.
     * @param value Value to set for the referenciaExterna property.
     */
    public void setReferenciaExterna(@jakarta.annotation.Nullable final String value) {
        this.referenciaExterna = value;
    }
}
