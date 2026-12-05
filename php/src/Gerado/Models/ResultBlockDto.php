<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class ResultBlockDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $block The block property
    */
    private ?string $block = null;
    
    /**
     * @var ResultBlockDto_coverage|null $coverage The coverage property
    */
    private ?ResultBlockDto_coverage $coverage = null;
    
    /**
     * @var array<ResultFieldDto>|null $fields The fields property
    */
    private ?array $fields = null;
    
    /**
     * @var float|null $revision The revision property
    */
    private ?float $revision = null;
    
    /**
     * Instantiates a new ResultBlockDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return ResultBlockDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): ResultBlockDto {
        return new ResultBlockDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the block property value. The block property
     * @return string|null
    */
    public function getBlock(): ?string {
        return $this->block;
    }

    /**
     * Gets the coverage property value. The coverage property
     * @return ResultBlockDto_coverage|null
    */
    public function getCoverage(): ?ResultBlockDto_coverage {
        return $this->coverage;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'block' => fn(ParseNode $n) => $o->setBlock($n->getStringValue()),
            'coverage' => fn(ParseNode $n) => $o->setCoverage($n->getEnumValue(ResultBlockDto_coverage::class)),
            'fields' => fn(ParseNode $n) => $o->setFields($n->getCollectionOfObjectValues([ResultFieldDto::class, 'createFromDiscriminatorValue'])),
            'revision' => fn(ParseNode $n) => $o->setRevision($n->getFloatValue()),
        ];
    }

    /**
     * Gets the fields property value. The fields property
     * @return array<ResultFieldDto>|null
    */
    public function getFields(): ?array {
        return $this->fields;
    }

    /**
     * Gets the revision property value. The revision property
     * @return float|null
    */
    public function getRevision(): ?float {
        return $this->revision;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('block', $this->getBlock());
        $writer->writeEnumValue('coverage', $this->getCoverage());
        $writer->writeCollectionOfObjectValues('fields', $this->getFields());
        $writer->writeFloatValue('revision', $this->getRevision());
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
     * Sets the block property value. The block property
     * @param string|null $value Value to set for the block property.
    */
    public function setBlock(?string $value): void {
        $this->block = $value;
    }

    /**
     * Sets the coverage property value. The coverage property
     * @param ResultBlockDto_coverage|null $value Value to set for the coverage property.
    */
    public function setCoverage(?ResultBlockDto_coverage $value): void {
        $this->coverage = $value;
    }

    /**
     * Sets the fields property value. The fields property
     * @param array<ResultFieldDto>|null $value Value to set for the fields property.
    */
    public function setFields(?array $value): void {
        $this->fields = $value;
    }

    /**
     * Sets the revision property value. The revision property
     * @param float|null $value Value to set for the revision property.
    */
    public function setRevision(?float $value): void {
        $this->revision = $value;
    }

}
