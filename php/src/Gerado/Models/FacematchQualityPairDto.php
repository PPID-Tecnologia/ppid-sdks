<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class FacematchQualityPairDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var FacematchQualityPairDto_documento|null $documento The documento property
    */
    private ?FacematchQualityPairDto_documento $documento = null;
    
    /**
     * @var FacematchQualityPairDto_selfie|null $selfie The selfie property
    */
    private ?FacematchQualityPairDto_selfie $selfie = null;
    
    /**
     * Instantiates a new FacematchQualityPairDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return FacematchQualityPairDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): FacematchQualityPairDto {
        return new FacematchQualityPairDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the documento property value. The documento property
     * @return FacematchQualityPairDto_documento|null
    */
    public function getDocumento(): ?FacematchQualityPairDto_documento {
        return $this->documento;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'documento' => fn(ParseNode $n) => $o->setDocumento($n->getObjectValue([FacematchQualityPairDto_documento::class, 'createFromDiscriminatorValue'])),
            'selfie' => fn(ParseNode $n) => $o->setSelfie($n->getObjectValue([FacematchQualityPairDto_selfie::class, 'createFromDiscriminatorValue'])),
        ];
    }

    /**
     * Gets the selfie property value. The selfie property
     * @return FacematchQualityPairDto_selfie|null
    */
    public function getSelfie(): ?FacematchQualityPairDto_selfie {
        return $this->selfie;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeObjectValue('documento', $this->getDocumento());
        $writer->writeObjectValue('selfie', $this->getSelfie());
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
     * Sets the documento property value. The documento property
     * @param FacematchQualityPairDto_documento|null $value Value to set for the documento property.
    */
    public function setDocumento(?FacematchQualityPairDto_documento $value): void {
        $this->documento = $value;
    }

    /**
     * Sets the selfie property value. The selfie property
     * @param FacematchQualityPairDto_selfie|null $value Value to set for the selfie property.
    */
    public function setSelfie(?FacematchQualityPairDto_selfie $value): void {
        $this->selfie = $value;
    }

}
