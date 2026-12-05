<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CobrancaDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var CobrancaBaseDto|null $base The base property
    */
    private ?CobrancaBaseDto $base = null;
    
    /**
     * @var array<CobrancaRetentativaDto>|null $retentativas The retentativas property
    */
    private ?array $retentativas = null;
    
    /**
     * Instantiates a new CobrancaDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CobrancaDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CobrancaDto {
        return new CobrancaDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the base property value. The base property
     * @return CobrancaBaseDto|null
    */
    public function getBase(): ?CobrancaBaseDto {
        return $this->base;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'base' => fn(ParseNode $n) => $o->setBase($n->getObjectValue([CobrancaBaseDto::class, 'createFromDiscriminatorValue'])),
            'retentativas' => fn(ParseNode $n) => $o->setRetentativas($n->getCollectionOfObjectValues([CobrancaRetentativaDto::class, 'createFromDiscriminatorValue'])),
        ];
    }

    /**
     * Gets the retentativas property value. The retentativas property
     * @return array<CobrancaRetentativaDto>|null
    */
    public function getRetentativas(): ?array {
        return $this->retentativas;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeObjectValue('base', $this->getBase());
        $writer->writeCollectionOfObjectValues('retentativas', $this->getRetentativas());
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
     * Sets the base property value. The base property
     * @param CobrancaBaseDto|null $value Value to set for the base property.
    */
    public function setBase(?CobrancaBaseDto $value): void {
        $this->base = $value;
    }

    /**
     * Sets the retentativas property value. The retentativas property
     * @param array<CobrancaRetentativaDto>|null $value Value to set for the retentativas property.
    */
    public function setRetentativas(?array $value): void {
        $this->retentativas = $value;
    }

}
