<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class ResultFieldDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $field The field property
    */
    private ?string $field = null;
    
    /**
     * @var ResultFieldDto_status|null $status The status property
    */
    private ?ResultFieldDto_status $status = null;
    
    /**
     * @var ResultFieldDto_value|null $value Valor do campo, só em `present`: texto, número, booleano, dinheiro exato, registro ou lista (de escalares ou registros)
    */
    private ?ResultFieldDto_value $value = null;
    
    /**
     * Instantiates a new ResultFieldDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return ResultFieldDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): ResultFieldDto {
        return new ResultFieldDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the field property value. The field property
     * @return string|null
    */
    public function getField(): ?string {
        return $this->field;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'field' => fn(ParseNode $n) => $o->setField($n->getStringValue()),
            'status' => fn(ParseNode $n) => $o->setStatus($n->getEnumValue(ResultFieldDto_status::class)),
            'value' => fn(ParseNode $n) => $o->setValue($n->getObjectValue([ResultFieldDto_value::class, 'createFromDiscriminatorValue'])),
        ];
    }

    /**
     * Gets the status property value. The status property
     * @return ResultFieldDto_status|null
    */
    public function getStatus(): ?ResultFieldDto_status {
        return $this->status;
    }

    /**
     * Gets the value property value. Valor do campo, só em `present`: texto, número, booleano, dinheiro exato, registro ou lista (de escalares ou registros)
     * @return ResultFieldDto_value|null
    */
    public function getValue(): ?ResultFieldDto_value {
        return $this->value;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('field', $this->getField());
        $writer->writeEnumValue('status', $this->getStatus());
        $writer->writeObjectValue('value', $this->getValue());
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
     * Sets the field property value. The field property
     * @param string|null $value Value to set for the field property.
    */
    public function setField(?string $value): void {
        $this->field = $value;
    }

    /**
     * Sets the status property value. The status property
     * @param ResultFieldDto_status|null $value Value to set for the status property.
    */
    public function setStatus(?ResultFieldDto_status $value): void {
        $this->status = $value;
    }

    /**
     * Sets the value property value. Valor do campo, só em `present`: texto, número, booleano, dinheiro exato, registro ou lista (de escalares ou registros)
     * @param ResultFieldDto_value|null $value Value to set for the value property.
    */
    public function setValue(?ResultFieldDto_value $value): void {
        $this->value = $value;
    }

}
