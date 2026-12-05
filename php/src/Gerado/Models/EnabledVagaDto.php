<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class EnabledVagaDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $chave The chave property
    */
    private ?string $chave = null;
    
    /**
     * @var bool|null $cpfObrigatorio The cpfObrigatorio property
    */
    private ?bool $cpfObrigatorio = null;
    
    /**
     * @var float|null $max The max property
    */
    private ?float $max = null;
    
    /**
     * @var float|null $min The min property
    */
    private ?float $min = null;
    
    /**
     * @var string|null $rotulo The rotulo property
    */
    private ?string $rotulo = null;
    
    /**
     * Instantiates a new EnabledVagaDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return EnabledVagaDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): EnabledVagaDto {
        return new EnabledVagaDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the chave property value. The chave property
     * @return string|null
    */
    public function getChave(): ?string {
        return $this->chave;
    }

    /**
     * Gets the cpfObrigatorio property value. The cpfObrigatorio property
     * @return bool|null
    */
    public function getCpfObrigatorio(): ?bool {
        return $this->cpfObrigatorio;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'chave' => fn(ParseNode $n) => $o->setChave($n->getStringValue()),
            'cpfObrigatorio' => fn(ParseNode $n) => $o->setCpfObrigatorio($n->getBooleanValue()),
            'max' => fn(ParseNode $n) => $o->setMax($n->getFloatValue()),
            'min' => fn(ParseNode $n) => $o->setMin($n->getFloatValue()),
            'rotulo' => fn(ParseNode $n) => $o->setRotulo($n->getStringValue()),
        ];
    }

    /**
     * Gets the max property value. The max property
     * @return float|null
    */
    public function getMax(): ?float {
        return $this->max;
    }

    /**
     * Gets the min property value. The min property
     * @return float|null
    */
    public function getMin(): ?float {
        return $this->min;
    }

    /**
     * Gets the rotulo property value. The rotulo property
     * @return string|null
    */
    public function getRotulo(): ?string {
        return $this->rotulo;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('chave', $this->getChave());
        $writer->writeBooleanValue('cpfObrigatorio', $this->getCpfObrigatorio());
        $writer->writeFloatValue('max', $this->getMax());
        $writer->writeFloatValue('min', $this->getMin());
        $writer->writeStringValue('rotulo', $this->getRotulo());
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
     * Sets the chave property value. The chave property
     * @param string|null $value Value to set for the chave property.
    */
    public function setChave(?string $value): void {
        $this->chave = $value;
    }

    /**
     * Sets the cpfObrigatorio property value. The cpfObrigatorio property
     * @param bool|null $value Value to set for the cpfObrigatorio property.
    */
    public function setCpfObrigatorio(?bool $value): void {
        $this->cpfObrigatorio = $value;
    }

    /**
     * Sets the max property value. The max property
     * @param float|null $value Value to set for the max property.
    */
    public function setMax(?float $value): void {
        $this->max = $value;
    }

    /**
     * Sets the min property value. The min property
     * @param float|null $value Value to set for the min property.
    */
    public function setMin(?float $value): void {
        $this->min = $value;
    }

    /**
     * Sets the rotulo property value. The rotulo property
     * @param string|null $value Value to set for the rotulo property.
    */
    public function setRotulo(?string $value): void {
        $this->rotulo = $value;
    }

}
