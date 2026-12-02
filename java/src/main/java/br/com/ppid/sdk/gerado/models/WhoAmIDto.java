package br.com.ppid.sdk.gerado.models;

import com.microsoft.kiota.serialization.AdditionalDataHolder;
import com.microsoft.kiota.serialization.Parsable;
import com.microsoft.kiota.serialization.ParseNode;
import com.microsoft.kiota.serialization.SerializationWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
@jakarta.annotation.Generated("com.microsoft.kiota")
public class WhoAmIDto implements AdditionalDataHolder, Parsable {
    /**
     * Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     */
    private Map<String, Object> additionalData;
    /**
     * Credencial do token (`apk_`).
     */
    private String credentialId;
    /**
     * The environment property
     */
    private WhoAmIDtoEnvironment environment;
    /**
     * Permisses do token (vazio no MS-12: as de produto entram com as rotas do MS-18/MS-21).
     */
    private java.util.List<String> permissions;
    /**
     * Tenant da credencial (vem do cadastro, nunca do pedido).
     */
    private String tenantId;
    /**
     * The tokenExpiresAt property
     */
    private String tokenExpiresAt;
    /**
     * Instantiates a new {@link WhoAmIDto} and sets the default values.
     */
    public WhoAmIDto() {
        this.setAdditionalData(new HashMap<>());
    }
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param parseNode The parse node to use to read the discriminator value and create the object
     * @return a {@link WhoAmIDto}
     */
    @jakarta.annotation.Nonnull
    public static WhoAmIDto createFromDiscriminatorValue(@jakarta.annotation.Nonnull final ParseNode parseNode) {
        Objects.requireNonNull(parseNode);
        return new WhoAmIDto();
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
     * Gets the credentialId property value. Credencial do token (`apk_`).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getCredentialId() {
        return this.credentialId;
    }
    /**
     * Gets the environment property value. The environment property
     * @return a {@link WhoAmIDtoEnvironment}
     */
    @jakarta.annotation.Nullable
    public WhoAmIDtoEnvironment getEnvironment() {
        return this.environment;
    }
    /**
     * The deserialization information for the current model
     * @return a {@link Map<String, java.util.function.Consumer<ParseNode>>}
     */
    @jakarta.annotation.Nonnull
    public Map<String, java.util.function.Consumer<ParseNode>> getFieldDeserializers() {
        final HashMap<String, java.util.function.Consumer<ParseNode>> deserializerMap = new HashMap<String, java.util.function.Consumer<ParseNode>>(5);
        deserializerMap.put("credentialId", (n) -> { this.setCredentialId(n.getStringValue()); });
        deserializerMap.put("environment", (n) -> { this.setEnvironment(n.getEnumValue(WhoAmIDtoEnvironment::forValue)); });
        deserializerMap.put("permissions", (n) -> { this.setPermissions(n.getCollectionOfPrimitiveValues(String.class)); });
        deserializerMap.put("tenantId", (n) -> { this.setTenantId(n.getStringValue()); });
        deserializerMap.put("tokenExpiresAt", (n) -> { this.setTokenExpiresAt(n.getStringValue()); });
        return deserializerMap;
    }
    /**
     * Gets the permissions property value. Permisses do token (vazio no MS-12: as de produto entram com as rotas do MS-18/MS-21).
     * @return a {@link java.util.List<String>}
     */
    @jakarta.annotation.Nullable
    public java.util.List<String> getPermissions() {
        return this.permissions;
    }
    /**
     * Gets the tenantId property value. Tenant da credencial (vem do cadastro, nunca do pedido).
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTenantId() {
        return this.tenantId;
    }
    /**
     * Gets the tokenExpiresAt property value. The tokenExpiresAt property
     * @return a {@link String}
     */
    @jakarta.annotation.Nullable
    public String getTokenExpiresAt() {
        return this.tokenExpiresAt;
    }
    /**
     * Serializes information the current object
     * @param writer Serialization writer to use to serialize this model
     */
    public void serialize(@jakarta.annotation.Nonnull final SerializationWriter writer) {
        Objects.requireNonNull(writer);
        writer.writeStringValue("credentialId", this.getCredentialId());
        writer.writeEnumValue("environment", this.getEnvironment());
        writer.writeCollectionOfPrimitiveValues("permissions", this.getPermissions());
        writer.writeStringValue("tenantId", this.getTenantId());
        writer.writeStringValue("tokenExpiresAt", this.getTokenExpiresAt());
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
     * Sets the credentialId property value. Credencial do token (`apk_`).
     * @param value Value to set for the credentialId property.
     */
    public void setCredentialId(@jakarta.annotation.Nullable final String value) {
        this.credentialId = value;
    }
    /**
     * Sets the environment property value. The environment property
     * @param value Value to set for the environment property.
     */
    public void setEnvironment(@jakarta.annotation.Nullable final WhoAmIDtoEnvironment value) {
        this.environment = value;
    }
    /**
     * Sets the permissions property value. Permisses do token (vazio no MS-12: as de produto entram com as rotas do MS-18/MS-21).
     * @param value Value to set for the permissions property.
     */
    public void setPermissions(@jakarta.annotation.Nullable final java.util.List<String> value) {
        this.permissions = value;
    }
    /**
     * Sets the tenantId property value. Tenant da credencial (vem do cadastro, nunca do pedido).
     * @param value Value to set for the tenantId property.
     */
    public void setTenantId(@jakarta.annotation.Nullable final String value) {
        this.tenantId = value;
    }
    /**
     * Sets the tokenExpiresAt property value. The tokenExpiresAt property
     * @param value Value to set for the tokenExpiresAt property.
     */
    public void setTokenExpiresAt(@jakarta.annotation.Nullable final String value) {
        this.tokenExpiresAt = value;
    }
}
