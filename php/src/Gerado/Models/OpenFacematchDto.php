<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class OpenFacematchDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $livenessSessionId Liveness aprovada desta empresa e deste ambiente cuja selfie é comparada com o documento.
    */
    private ?string $livenessSessionId = null;
    
    /**
     * Instantiates a new OpenFacematchDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return OpenFacematchDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): OpenFacematchDto {
        return new OpenFacematchDto();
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
            'livenessSessionId' => fn(ParseNode $n) => $o->setLivenessSessionId($n->getStringValue()),
        ];
    }

    /**
     * Gets the livenessSessionId property value. Liveness aprovada desta empresa e deste ambiente cuja selfie é comparada com o documento.
     * @return string|null
    */
    public function getLivenessSessionId(): ?string {
        return $this->livenessSessionId;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('livenessSessionId', $this->getLivenessSessionId());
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
     * Sets the livenessSessionId property value. Liveness aprovada desta empresa e deste ambiente cuja selfie é comparada com o documento.
     * @param string|null $value Value to set for the livenessSessionId property.
    */
    public function setLivenessSessionId(?string $value): void {
        $this->livenessSessionId = $value;
    }

}
