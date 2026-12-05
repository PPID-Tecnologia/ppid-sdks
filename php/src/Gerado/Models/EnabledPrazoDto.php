<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class EnabledPrazoDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var float|null $maximoDias The maximoDias property
    */
    private ?float $maximoDias = null;
    
    /**
     * @var float|null $padraoDias The padraoDias property
    */
    private ?float $padraoDias = null;
    
    /**
     * Instantiates a new EnabledPrazoDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return EnabledPrazoDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): EnabledPrazoDto {
        return new EnabledPrazoDto();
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
            'maximoDias' => fn(ParseNode $n) => $o->setMaximoDias($n->getFloatValue()),
            'padraoDias' => fn(ParseNode $n) => $o->setPadraoDias($n->getFloatValue()),
        ];
    }

    /**
     * Gets the maximoDias property value. The maximoDias property
     * @return float|null
    */
    public function getMaximoDias(): ?float {
        return $this->maximoDias;
    }

    /**
     * Gets the padraoDias property value. The padraoDias property
     * @return float|null
    */
    public function getPadraoDias(): ?float {
        return $this->padraoDias;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeFloatValue('maximoDias', $this->getMaximoDias());
        $writer->writeFloatValue('padraoDias', $this->getPadraoDias());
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
     * Sets the maximoDias property value. The maximoDias property
     * @param float|null $value Value to set for the maximoDias property.
    */
    public function setMaximoDias(?float $value): void {
        $this->maximoDias = $value;
    }

    /**
     * Sets the padraoDias property value. The padraoDias property
     * @param float|null $value Value to set for the padraoDias property.
    */
    public function setPadraoDias(?float $value): void {
        $this->padraoDias = $value;
    }

}
