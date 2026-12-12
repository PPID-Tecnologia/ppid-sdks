<?php

namespace Ppid\Sdk\Gerado\Models;

use DateTime;
use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class LivenessPassivaOperationDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $captureToken Token de captura da operação para a página hospedada do SDK (curto; só para o KYC), de mesma validade do `uploadToken`. Não serve ao envio pela API.
    */
    private ?string $captureToken = null;
    
    /**
     * @var string|null $captureUrl Página hospedada de captura da liveness passiva, com o `captureToken` no fragmento.
    */
    private ?string $captureUrl = null;
    
    /**
     * @var DateTime|null $expiraEm Fim da sessão de envio (e da validade do token).
    */
    private ?DateTime $expiraEm = null;
    
    /**
     * @var string|null $id The id property
    */
    private ?string $id = null;
    
    /**
     * @var string|null $uploadToken Token de envio da foto desta operação: vai em `Authorization: Bearer` no envio, no lugar do token da credencial de API; vale até `expiraEm` e só para esta operação.
    */
    private ?string $uploadToken = null;
    
    /**
     * Instantiates a new LivenessPassivaOperationDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return LivenessPassivaOperationDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): LivenessPassivaOperationDto {
        return new LivenessPassivaOperationDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the captureToken property value. Token de captura da operação para a página hospedada do SDK (curto; só para o KYC), de mesma validade do `uploadToken`. Não serve ao envio pela API.
     * @return string|null
    */
    public function getCaptureToken(): ?string {
        return $this->captureToken;
    }

    /**
     * Gets the captureUrl property value. Página hospedada de captura da liveness passiva, com o `captureToken` no fragmento.
     * @return string|null
    */
    public function getCaptureUrl(): ?string {
        return $this->captureUrl;
    }

    /**
     * Gets the expiraEm property value. Fim da sessão de envio (e da validade do token).
     * @return DateTime|null
    */
    public function getExpiraEm(): ?DateTime {
        return $this->expiraEm;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'captureToken' => fn(ParseNode $n) => $o->setCaptureToken($n->getStringValue()),
            'captureUrl' => fn(ParseNode $n) => $o->setCaptureUrl($n->getStringValue()),
            'expiraEm' => fn(ParseNode $n) => $o->setExpiraEm($n->getDateTimeValue()),
            'id' => fn(ParseNode $n) => $o->setId($n->getStringValue()),
            'uploadToken' => fn(ParseNode $n) => $o->setUploadToken($n->getStringValue()),
        ];
    }

    /**
     * Gets the id property value. The id property
     * @return string|null
    */
    public function getId(): ?string {
        return $this->id;
    }

    /**
     * Gets the uploadToken property value. Token de envio da foto desta operação: vai em `Authorization: Bearer` no envio, no lugar do token da credencial de API; vale até `expiraEm` e só para esta operação.
     * @return string|null
    */
    public function getUploadToken(): ?string {
        return $this->uploadToken;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('captureToken', $this->getCaptureToken());
        $writer->writeStringValue('captureUrl', $this->getCaptureUrl());
        $writer->writeDateTimeValue('expiraEm', $this->getExpiraEm());
        $writer->writeStringValue('id', $this->getId());
        $writer->writeStringValue('uploadToken', $this->getUploadToken());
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
     * Sets the captureToken property value. Token de captura da operação para a página hospedada do SDK (curto; só para o KYC), de mesma validade do `uploadToken`. Não serve ao envio pela API.
     * @param string|null $value Value to set for the captureToken property.
    */
    public function setCaptureToken(?string $value): void {
        $this->captureToken = $value;
    }

    /**
     * Sets the captureUrl property value. Página hospedada de captura da liveness passiva, com o `captureToken` no fragmento.
     * @param string|null $value Value to set for the captureUrl property.
    */
    public function setCaptureUrl(?string $value): void {
        $this->captureUrl = $value;
    }

    /**
     * Sets the expiraEm property value. Fim da sessão de envio (e da validade do token).
     * @param DateTime|null $value Value to set for the expiraEm property.
    */
    public function setExpiraEm(?DateTime $value): void {
        $this->expiraEm = $value;
    }

    /**
     * Sets the id property value. The id property
     * @param string|null $value Value to set for the id property.
    */
    public function setId(?string $value): void {
        $this->id = $value;
    }

    /**
     * Sets the uploadToken property value. Token de envio da foto desta operação: vai em `Authorization: Bearer` no envio, no lugar do token da credencial de API; vale até `expiraEm` e só para esta operação.
     * @param string|null $value Value to set for the uploadToken property.
    */
    public function setUploadToken(?string $value): void {
        $this->uploadToken = $value;
    }

}
