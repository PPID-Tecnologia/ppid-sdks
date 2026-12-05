<?php

namespace Ppid\Sdk\Gerado\Models;

use DateTime;
use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class DocumentoscopiaOperationDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var DateTime|null $expiraEm Fim da sessão de envio (e da validade do token).
    */
    private ?DateTime $expiraEm = null;
    
    /**
     * @var string|null $id The id property
    */
    private ?string $id = null;
    
    /**
     * @var string|null $uploadToken Token de envio da imagem desta operação: vai em `Authorization: Bearer` no envio, no lugar do token da credencial de API; vale até `expiraEm` e só para esta operação.
    */
    private ?string $uploadToken = null;
    
    /**
     * Instantiates a new DocumentoscopiaOperationDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return DocumentoscopiaOperationDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): DocumentoscopiaOperationDto {
        return new DocumentoscopiaOperationDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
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
     * Gets the uploadToken property value. Token de envio da imagem desta operação: vai em `Authorization: Bearer` no envio, no lugar do token da credencial de API; vale até `expiraEm` e só para esta operação.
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
     * Sets the uploadToken property value. Token de envio da imagem desta operação: vai em `Authorization: Bearer` no envio, no lugar do token da credencial de API; vale até `expiraEm` e só para esta operação.
     * @param string|null $value Value to set for the uploadToken property.
    */
    public function setUploadToken(?string $value): void {
        $this->uploadToken = $value;
    }

}
