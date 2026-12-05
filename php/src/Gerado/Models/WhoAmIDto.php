<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;
use Microsoft\Kiota\Abstractions\Types\TypeUtils;

class WhoAmIDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $credentialId Credencial do token (`apk_`).
    */
    private ?string $credentialId = null;
    
    /**
     * @var WhoAmIDto_environment|null $environment The environment property
    */
    private ?WhoAmIDto_environment $environment = null;
    
    /**
     * @var array<string>|null $permissions Permissões do token (vazio no MS-12: as de produto entram com as rotas do MS-18/MS-21).
    */
    private ?array $permissions = null;
    
    /**
     * @var string|null $tenantId Tenant da credencial (vem do cadastro, nunca do pedido).
    */
    private ?string $tenantId = null;
    
    /**
     * @var string|null $tokenExpiresAt The tokenExpiresAt property
    */
    private ?string $tokenExpiresAt = null;
    
    /**
     * Instantiates a new WhoAmIDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return WhoAmIDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): WhoAmIDto {
        return new WhoAmIDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the credentialId property value. Credencial do token (`apk_`).
     * @return string|null
    */
    public function getCredentialId(): ?string {
        return $this->credentialId;
    }

    /**
     * Gets the environment property value. The environment property
     * @return WhoAmIDto_environment|null
    */
    public function getEnvironment(): ?WhoAmIDto_environment {
        return $this->environment;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'credentialId' => fn(ParseNode $n) => $o->setCredentialId($n->getStringValue()),
            'environment' => fn(ParseNode $n) => $o->setEnvironment($n->getEnumValue(WhoAmIDto_environment::class)),
            'permissions' => function (ParseNode $n) {
                $val = $n->getCollectionOfPrimitiveValues();
                if (is_array($val)) {
                    TypeUtils::validateCollectionValues($val, 'string');
                }
                /** @var array<string>|null $val */
                $this->setPermissions($val);
            },
            'tenantId' => fn(ParseNode $n) => $o->setTenantId($n->getStringValue()),
            'tokenExpiresAt' => fn(ParseNode $n) => $o->setTokenExpiresAt($n->getStringValue()),
        ];
    }

    /**
     * Gets the permissions property value. Permissões do token (vazio no MS-12: as de produto entram com as rotas do MS-18/MS-21).
     * @return array<string>|null
    */
    public function getPermissions(): ?array {
        return $this->permissions;
    }

    /**
     * Gets the tenantId property value. Tenant da credencial (vem do cadastro, nunca do pedido).
     * @return string|null
    */
    public function getTenantId(): ?string {
        return $this->tenantId;
    }

    /**
     * Gets the tokenExpiresAt property value. The tokenExpiresAt property
     * @return string|null
    */
    public function getTokenExpiresAt(): ?string {
        return $this->tokenExpiresAt;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('credentialId', $this->getCredentialId());
        $writer->writeEnumValue('environment', $this->getEnvironment());
        $writer->writeCollectionOfPrimitiveValues('permissions', $this->getPermissions());
        $writer->writeStringValue('tenantId', $this->getTenantId());
        $writer->writeStringValue('tokenExpiresAt', $this->getTokenExpiresAt());
        $writer->writeAdditionalData($this->getAdditionalData());
    }

    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param array<string,mixed> $value Value to set for the AdditionalData property.
    */
    public function setAdditionalData(?array $value): void {
        $this->additionalData = $value;
    }

    /**
     * Sets the credentialId property value. Credencial do token (`apk_`).
     * @param string|null $value Value to set for the credentialId property.
    */
    public function setCredentialId(?string $value): void {
        $this->credentialId = $value;
    }

    /**
     * Sets the environment property value. The environment property
     * @param WhoAmIDto_environment|null $value Value to set for the environment property.
    */
    public function setEnvironment(?WhoAmIDto_environment $value): void {
        $this->environment = $value;
    }

    /**
     * Sets the permissions property value. Permissões do token (vazio no MS-12: as de produto entram com as rotas do MS-18/MS-21).
     * @param array<string>|null $value Value to set for the permissions property.
    */
    public function setPermissions(?array $value): void {
        $this->permissions = $value;
    }

    /**
     * Sets the tenantId property value. Tenant da credencial (vem do cadastro, nunca do pedido).
     * @param string|null $value Value to set for the tenantId property.
    */
    public function setTenantId(?string $value): void {
        $this->tenantId = $value;
    }

    /**
     * Sets the tokenExpiresAt property value. The tokenExpiresAt property
     * @param string|null $value Value to set for the tokenExpiresAt property.
    */
    public function setTokenExpiresAt(?string $value): void {
        $this->tokenExpiresAt = $value;
    }

}
