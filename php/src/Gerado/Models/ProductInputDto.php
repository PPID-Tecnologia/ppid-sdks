<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class ProductInputDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var bool|null $config The config property
    */
    private ?bool $config = null;
    
    /**
     * @var string|null $label The label property
    */
    private ?string $label = null;
    
    /**
     * @var bool|null $multiple The multiple property
    */
    private ?bool $multiple = null;
    
    /**
     * @var string|null $name The name property
    */
    private ?string $name = null;
    
    /**
     * @var array<ProductInputOptionDto>|null $options The options property
    */
    private ?array $options = null;
    
    /**
     * @var bool|null $range The range property
    */
    private ?bool $range = null;
    
    /**
     * @var bool|null $required The required property
    */
    private ?bool $required = null;
    
    /**
     * @var ProductInputDto_type|null $type Tipo da entrada. A API recebe o valor canônico, sem máscara: CEP com 8 dígitos; placa em maiúsculas, sem hífen (ABC1234 ou ABC1D23); CNJ com 20 dígitos; EAN só com dígitos (8 ou 13); CPF e CNPJ só com dígitos; UF com a sigla em maiúsculas (SP).
    */
    private ?ProductInputDto_type $type = null;
    
    /**
     * Instantiates a new ProductInputDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return ProductInputDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): ProductInputDto {
        return new ProductInputDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the config property value. The config property
     * @return bool|null
    */
    public function getConfig(): ?bool {
        return $this->config;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'config' => fn(ParseNode $n) => $o->setConfig($n->getBooleanValue()),
            'label' => fn(ParseNode $n) => $o->setLabel($n->getStringValue()),
            'multiple' => fn(ParseNode $n) => $o->setMultiple($n->getBooleanValue()),
            'name' => fn(ParseNode $n) => $o->setName($n->getStringValue()),
            'options' => fn(ParseNode $n) => $o->setOptions($n->getCollectionOfObjectValues([ProductInputOptionDto::class, 'createFromDiscriminatorValue'])),
            'range' => fn(ParseNode $n) => $o->setRange($n->getBooleanValue()),
            'required' => fn(ParseNode $n) => $o->setRequired($n->getBooleanValue()),
            'type' => fn(ParseNode $n) => $o->setType($n->getEnumValue(ProductInputDto_type::class)),
        ];
    }

    /**
     * Gets the label property value. The label property
     * @return string|null
    */
    public function getLabel(): ?string {
        return $this->label;
    }

    /**
     * Gets the multiple property value. The multiple property
     * @return bool|null
    */
    public function getMultiple(): ?bool {
        return $this->multiple;
    }

    /**
     * Gets the name property value. The name property
     * @return string|null
    */
    public function getName(): ?string {
        return $this->name;
    }

    /**
     * Gets the options property value. The options property
     * @return array<ProductInputOptionDto>|null
    */
    public function getOptions(): ?array {
        return $this->options;
    }

    /**
     * Gets the range property value. The range property
     * @return bool|null
    */
    public function getRange(): ?bool {
        return $this->range;
    }

    /**
     * Gets the required property value. The required property
     * @return bool|null
    */
    public function getRequired(): ?bool {
        return $this->required;
    }

    /**
     * Gets the type property value. Tipo da entrada. A API recebe o valor canônico, sem máscara: CEP com 8 dígitos; placa em maiúsculas, sem hífen (ABC1234 ou ABC1D23); CNJ com 20 dígitos; EAN só com dígitos (8 ou 13); CPF e CNPJ só com dígitos; UF com a sigla em maiúsculas (SP).
     * @return ProductInputDto_type|null
    */
    public function getType(): ?ProductInputDto_type {
        return $this->type;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeBooleanValue('config', $this->getConfig());
        $writer->writeStringValue('label', $this->getLabel());
        $writer->writeBooleanValue('multiple', $this->getMultiple());
        $writer->writeStringValue('name', $this->getName());
        $writer->writeCollectionOfObjectValues('options', $this->getOptions());
        $writer->writeBooleanValue('range', $this->getRange());
        $writer->writeBooleanValue('required', $this->getRequired());
        $writer->writeEnumValue('type', $this->getType());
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
     * Sets the config property value. The config property
     * @param bool|null $value Value to set for the config property.
    */
    public function setConfig(?bool $value): void {
        $this->config = $value;
    }

    /**
     * Sets the label property value. The label property
     * @param string|null $value Value to set for the label property.
    */
    public function setLabel(?string $value): void {
        $this->label = $value;
    }

    /**
     * Sets the multiple property value. The multiple property
     * @param bool|null $value Value to set for the multiple property.
    */
    public function setMultiple(?bool $value): void {
        $this->multiple = $value;
    }

    /**
     * Sets the name property value. The name property
     * @param string|null $value Value to set for the name property.
    */
    public function setName(?string $value): void {
        $this->name = $value;
    }

    /**
     * Sets the options property value. The options property
     * @param array<ProductInputOptionDto>|null $value Value to set for the options property.
    */
    public function setOptions(?array $value): void {
        $this->options = $value;
    }

    /**
     * Sets the range property value. The range property
     * @param bool|null $value Value to set for the range property.
    */
    public function setRange(?bool $value): void {
        $this->range = $value;
    }

    /**
     * Sets the required property value. The required property
     * @param bool|null $value Value to set for the required property.
    */
    public function setRequired(?bool $value): void {
        $this->required = $value;
    }

    /**
     * Sets the type property value. Tipo da entrada. A API recebe o valor canônico, sem máscara: CEP com 8 dígitos; placa em maiúsculas, sem hífen (ABC1234 ou ABC1D23); CNJ com 20 dígitos; EAN só com dígitos (8 ou 13); CPF e CNPJ só com dígitos; UF com a sigla em maiúsculas (SP).
     * @param ProductInputDto_type|null $value Value to set for the type property.
    */
    public function setType(?ProductInputDto_type $value): void {
        $this->type = $value;
    }

}
