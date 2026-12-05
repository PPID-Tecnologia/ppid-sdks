<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class FieldErrorDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $code The code property
    */
    private ?string $code = null;
    
    /**
     * @var string|null $detail The detail property
    */
    private ?string $detail = null;
    
    /**
     * @var string|null $parameter Parâmetro de query ou path
    */
    private ?string $parameter = null;
    
    /**
     * @var string|null $pointer JSON Pointer (RFC 6901) no corpo
    */
    private ?string $pointer = null;
    
    /**
     * Instantiates a new FieldErrorDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return FieldErrorDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): FieldErrorDto {
        return new FieldErrorDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the code property value. The code property
     * @return string|null
    */
    public function getCode(): ?string {
        return $this->code;
    }

    /**
     * Gets the detail property value. The detail property
     * @return string|null
    */
    public function getDetail(): ?string {
        return $this->detail;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'code' => fn(ParseNode $n) => $o->setCode($n->getStringValue()),
            'detail' => fn(ParseNode $n) => $o->setDetail($n->getStringValue()),
            'parameter' => fn(ParseNode $n) => $o->setParameter($n->getStringValue()),
            'pointer' => fn(ParseNode $n) => $o->setPointer($n->getStringValue()),
        ];
    }

    /**
     * Gets the parameter property value. Parâmetro de query ou path
     * @return string|null
    */
    public function getParameter(): ?string {
        return $this->parameter;
    }

    /**
     * Gets the pointer property value. JSON Pointer (RFC 6901) no corpo
     * @return string|null
    */
    public function getPointer(): ?string {
        return $this->pointer;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('code', $this->getCode());
        $writer->writeStringValue('detail', $this->getDetail());
        $writer->writeStringValue('parameter', $this->getParameter());
        $writer->writeStringValue('pointer', $this->getPointer());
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
     * Sets the code property value. The code property
     * @param string|null $value Value to set for the code property.
    */
    public function setCode(?string $value): void {
        $this->code = $value;
    }

    /**
     * Sets the detail property value. The detail property
     * @param string|null $value Value to set for the detail property.
    */
    public function setDetail(?string $value): void {
        $this->detail = $value;
    }

    /**
     * Sets the parameter property value. Parâmetro de query ou path
     * @param string|null $value Value to set for the parameter property.
    */
    public function setParameter(?string $value): void {
        $this->parameter = $value;
    }

    /**
     * Sets the pointer property value. JSON Pointer (RFC 6901) no corpo
     * @param string|null $value Value to set for the pointer property.
    */
    public function setPointer(?string $value): void {
        $this->pointer = $value;
    }

}
