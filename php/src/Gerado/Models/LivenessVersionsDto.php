<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class LivenessVersionsDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $limiares SHA-256 do conjunto de limiares usado na decisão.
    */
    private ?string $limiares = null;
    
    /**
     * Instantiates a new LivenessVersionsDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return LivenessVersionsDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): LivenessVersionsDto {
        return new LivenessVersionsDto();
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
            'limiares' => fn(ParseNode $n) => $o->setLimiares($n->getStringValue()),
        ];
    }

    /**
     * Gets the limiares property value. SHA-256 do conjunto de limiares usado na decisão.
     * @return string|null
    */
    public function getLimiares(): ?string {
        return $this->limiares;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('limiares', $this->getLimiares());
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
     * Sets the limiares property value. SHA-256 do conjunto de limiares usado na decisão.
     * @param string|null $value Value to set for the limiares property.
    */
    public function setLimiares(?string $value): void {
        $this->limiares = $value;
    }

}
