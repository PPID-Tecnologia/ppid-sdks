package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class OpenLivenessDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Estilo da pgina de captura (cor principal e logo) criado pela empresa no portal (pgina Estilos da captura); vale a verso vigente na criao, mesmo que o estilo mude depois. Removido, inexistente ou de outra empresa  422 `CAPTURE_STYLE_NOT_FOUND`. Ausente: o estilo padro da empresa (sem padro, o visual da PPID).
     */
    private String estiloId;
    /**
     * Permite que a pessoa pule a etapa de cores. Ignorado quando o ambiente tem escolha da etapa de cores nas configuraes da biometria (`etapaCores` em `/v1/biometria/configuracao`: ela vale); sem escolha, vale o pedido; ausente  a etapa  obrigatria.
     */
    private Boolean permitirPularCores;
    /**
     * Para onde a pgina de captura volta. Depois de normalizada, precisa ser igual a uma entrada da lista de URLs de retorno do Cliente no ambiente da credencial ou comear por uma entrada terminada em `/`; seno 422 `RETURN_URL_NOT_ALLOWED`. Ausente: volta para a entrada padro da lista (sem padro, sem retorno).
     */
    private String returnUrl;
    /**
     * Instantiates a new {@link OpenLivenessDto} and sets the default values.
     */
    public OpenLivenessDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link OpenLivenessDto}
     */
    @jakarta.annotation.Nonnull
    public static OpenLivenessDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new OpenLivenessDto();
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
     * Gets the estiloId property value. Estilo da pgina de captura (cor principal e logo) criado pela empresa no portal (pgina Estilos da captura); vale a verso vigente na criao, mesmo que o estilo mude depois. Removido, inexistente ou de outra empresa  422 `CAPTURE_STYLE_NOT_FOUND`. Ausente: o estilo padro da empresa (sem padro, o visual da PPID).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getEstiloId() {
        return this.estiloId;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(3);
        deserializerMap.put("estiloId", (n) -> { this.setEstiloId(n.getStringValue()); });
        deserializerMap.put("permitirPularCores", (n) -> { this.setPermitirPularCores(n.getBooleanValue()); });
        deserializerMap.put("returnUrl", (n) -> { this.setReturnUrl(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the permitirPularCores property value. Permite que a pessoa pule a etapa de cores. Ignorado quando o ambiente tem escolha da etapa de cores nas configuraes da biometria (`etapaCores` em `/v1/biometria/configuracao`: ela vale); sem escolha, vale o pedido; ausente  a etapa  obrigatria.
     * @return a {@link Boolean}
     */
    @jakarta.annotation.Nullable
    public Boolean getPermitirPularCores() {
        return this.permitirPularCores;
    }
    /**
     * Gets the returnUrl property value. Para onde a pgina de captura volta. Depois de normalizada, precisa ser igual a uma entrada da lista de URLs de retorno do Cliente no ambiente da credencial ou comear por uma entrada terminada em `/`; seno 422 `RETURN_URL_NOT_ALLOWED`. Ausente: volta para a entrada padro da lista (sem padro, sem retorno).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getReturnUrl() {
        return this.returnUrl;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("estiloId", this.getEstiloId());
        writer.writeBooleanValue("permitirPularCores", this.getPermitirPularCores());
        writer.writeStringValue("returnUrl", this.getReturnUrl());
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
     * Sets the estiloId property value. Estilo da pgina de captura (cor principal e logo) criado pela empresa no portal (pgina Estilos da captura); vale a verso vigente na criao, mesmo que o estilo mude depois. Removido, inexistente ou de outra empresa  422 `CAPTURE_STYLE_NOT_FOUND`. Ausente: o estilo padro da empresa (sem padro, o visual da PPID).
     * @param value Value to set for the estiloId property.
     */
    public void setEstiloId(@jakarta.annotation.Nullable final String value) {
        this.estiloId = value;
    }
    /**
     * Sets the permitirPularCores property value. Permite que a pessoa pule a etapa de cores. Ignorado quando o ambiente tem escolha da etapa de cores nas configuraes da biometria (`etapaCores` em `/v1/biometria/configuracao`: ela vale); sem escolha, vale o pedido; ausente  a etapa  obrigatria.
     * @param value Value to set for the permitirPularCores property.
     */
    public void setPermitirPularCores(@jakarta.annotation.Nullable final Boolean value) {
        this.permitirPularCores = value;
    }
    /**
     * Sets the returnUrl property value. Para onde a pgina de captura volta. Depois de normalizada, precisa ser igual a uma entrada da lista de URLs de retorno do Cliente no ambiente da credencial ou comear por uma entrada terminada em `/`; seno 422 `RETURN_URL_NOT_ALLOWED`. Ausente: volta para a entrada padro da lista (sem padro, sem retorno).
     * @param value Value to set for the returnUrl property.
     */
    public void setReturnUrl(@jakarta.annotation.Nullable final String value) {
        this.returnUrl = value;
    }
}
