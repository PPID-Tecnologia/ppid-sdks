<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\ComposedTypeWrapper;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

/**
 * Composed type wrapper for classes bool, float, ResultFieldDto_valueMember1, ResultFieldDto_valueMember2, ResultFieldDto_valueMember3, string
*/
class ResultFieldDto_value implements ComposedTypeWrapper, Parsable 
{
    /**
     * @var bool|null $boolean Composed type representation for type bool
    */
    private ?bool $boolean = null;
    
    /**
     * @var float|null $double Composed type representation for type float
    */
    private ?float $double = null;
    
    /**
     * @var ResultFieldDto_valueMember1|null $resultFieldDto_valueMember1 Composed type representation for type ResultFieldDto_valueMember1
    */
    private ?ResultFieldDto_valueMember1 $resultFieldDto_valueMember1 = null;
    
    /**
     * @var ResultFieldDto_valueMember2|null $resultFieldDto_valueMember2 Composed type representation for type ResultFieldDto_valueMember2
    */
    private ?ResultFieldDto_valueMember2 $resultFieldDto_valueMember2 = null;
    
    /**
     * @var ResultFieldDto_valueMember3|null $resultFieldDto_valueMember3 Composed type representation for type ResultFieldDto_valueMember3
    */
    private ?ResultFieldDto_valueMember3 $resultFieldDto_valueMember3 = null;
    
    /**
     * @var string|null $string Composed type representation for type string
    */
    private ?string $string = null;
    
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return ResultFieldDto_value
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): ResultFieldDto_value {
        $result = new ResultFieldDto_value();
        if ($parseNode->getBooleanValue() !== null) {
            $finalValue = $parseNode->getBooleanValue();
            $result->setBoolean($finalValue);
        } else if ($parseNode->getFloatValue() !== null) {
            $finalValue = $parseNode->getFloatValue();
            $result->setDouble($finalValue);
        } else if ($parseNode->getStringValue() !== null) {
            $finalValue = $parseNode->getStringValue();
            $result->setString($finalValue);
        }
        return $result;
    }

    /**
     * Gets the boolean property value. Composed type representation for type bool
     * @return bool|null
    */
    public function getBoolean(): ?bool {
        return $this->boolean;
    }

    /**
     * Gets the double property value. Composed type representation for type float
     * @return float|null
    */
    public function getDouble(): ?float {
        return $this->double;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        if ($this->getResultFieldDtoValueMember1() !== null) {
            return $this->getResultFieldDtoValueMember1()->getFieldDeserializers();
        } else if ($this->getResultFieldDtoValueMember2() !== null) {
            return $this->getResultFieldDtoValueMember2()->getFieldDeserializers();
        } else if ($this->getResultFieldDtoValueMember3() !== null) {
            return $this->getResultFieldDtoValueMember3()->getFieldDeserializers();
        }
        return [];
    }

    /**
     * Gets the ResultFieldDto_valueMember1 property value. Composed type representation for type ResultFieldDto_valueMember1
     * @return ResultFieldDto_valueMember1|null
    */
    public function getResultFieldDtoValueMember1(): ?ResultFieldDto_valueMember1 {
        return $this->resultFieldDto_valueMember1;
    }

    /**
     * Gets the ResultFieldDto_valueMember2 property value. Composed type representation for type ResultFieldDto_valueMember2
     * @return ResultFieldDto_valueMember2|null
    */
    public function getResultFieldDtoValueMember2(): ?ResultFieldDto_valueMember2 {
        return $this->resultFieldDto_valueMember2;
    }

    /**
     * Gets the ResultFieldDto_valueMember3 property value. Composed type representation for type ResultFieldDto_valueMember3
     * @return ResultFieldDto_valueMember3|null
    */
    public function getResultFieldDtoValueMember3(): ?ResultFieldDto_valueMember3 {
        return $this->resultFieldDto_valueMember3;
    }

    /**
     * Gets the string property value. Composed type representation for type string
     * @return string|null
    */
    public function getString(): ?string {
        return $this->string;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        if ($this->getResultFieldDtoValueMember1() !== null) {
            $writer->writeObjectValue(null, $this->getResultFieldDtoValueMember1());
        } else if ($this->getResultFieldDtoValueMember2() !== null) {
            $writer->writeObjectValue(null, $this->getResultFieldDtoValueMember2());
        } else if ($this->getResultFieldDtoValueMember3() !== null) {
            $writer->writeObjectValue(null, $this->getResultFieldDtoValueMember3());
        } else if ($this->getBoolean() !== null) {
            $writer->writeBooleanValue(null, $this->getBoolean());
        } else if ($this->getDouble() !== null) {
            $writer->writeFloatValue(null, $this->getDouble());
        } else if ($this->getString() !== null) {
            $writer->writeStringValue(null, $this->getString());
        }
    }

    /**
     * Sets the boolean property value. Composed type representation for type bool
     * @param bool|null $value Value to set for the boolean property.
    */
    public function setBoolean(?bool $value): void {
        $this->boolean = $value;
    }

    /**
     * Sets the double property value. Composed type representation for type float
     * @param float|null $value Value to set for the double property.
    */
    public function setDouble(?float $value): void {
        $this->double = $value;
    }

    /**
     * Sets the ResultFieldDto_valueMember1 property value. Composed type representation for type ResultFieldDto_valueMember1
     * @param ResultFieldDto_valueMember1|null $value Value to set for the ResultFieldDto_valueMember1 property.
    */
    public function setResultFieldDtoValueMember1(?ResultFieldDto_valueMember1 $value): void {
        $this->resultFieldDto_valueMember1 = $value;
    }

    /**
     * Sets the ResultFieldDto_valueMember2 property value. Composed type representation for type ResultFieldDto_valueMember2
     * @param ResultFieldDto_valueMember2|null $value Value to set for the ResultFieldDto_valueMember2 property.
    */
    public function setResultFieldDtoValueMember2(?ResultFieldDto_valueMember2 $value): void {
        $this->resultFieldDto_valueMember2 = $value;
    }

    /**
     * Sets the ResultFieldDto_valueMember3 property value. Composed type representation for type ResultFieldDto_valueMember3
     * @param ResultFieldDto_valueMember3|null $value Value to set for the ResultFieldDto_valueMember3 property.
    */
    public function setResultFieldDtoValueMember3(?ResultFieldDto_valueMember3 $value): void {
        $this->resultFieldDto_valueMember3 = $value;
    }

    /**
     * Sets the string property value. Composed type representation for type string
     * @param string|null $value Value to set for the string property.
    */
    public function setString(?string $value): void {
        $this->string = $value;
    }

}
