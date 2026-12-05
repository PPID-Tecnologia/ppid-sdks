<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class ResultFieldStatusDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $path Caminho do campo na resposta, separado por ponto
    */
    private ?string $path = null;
    
    /**
     * @var ResultFieldStatusDto_status|null $status The status property
    */
    private ?ResultFieldStatusDto_status $status = null;
    
    /**
     * Instantiates a new ResultFieldStatusDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return ResultFieldStatusDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): ResultFieldStatusDto {
        return new ResultFieldStatusDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'path' => fn(ParseNode $n) => $o->setPath($n->getStringValue()),
            'status' => fn(ParseNode $n) => $o->setStatus($n->getEnumValue(ResultFieldStatusDto_status::class)),
        ];
    }

    /**
     * Gets the path property value. Caminho do campo na resposta, separado por ponto
     * @return string|null
    */
    public function getPath(): ?string {
        return $this->path;
    }

    /**
     * Gets the status property value. The status property
     * @return ResultFieldStatusDto_status|null
    */
    public function getStatus(): ?ResultFieldStatusDto_status {
        return $this->status;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('path', $this->getPath());
        $writer->writeEnumValue('status', $this->getStatus());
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
     * Sets the path property value. Caminho do campo na resposta, separado por ponto
     * @param string|null $value Value to set for the path property.
    */
    public function setPath(?string $value): void {
        $this->path = $value;
    }

    /**
     * Sets the status property value. The status property
     * @param ResultFieldStatusDto_status|null $value Value to set for the status property.
    */
    public function setStatus(?ResultFieldStatusDto_status $value): void {
        $this->status = $value;
    }

}
