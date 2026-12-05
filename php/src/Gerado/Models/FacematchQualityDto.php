<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class FacematchQualityDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var float|null $nitidez Nitidez (escala do modelo).
    */
    private ?float $nitidez = null;
    
    /**
     * @var float|null $pitch Inclinação vertical do rosto, em graus.
    */
    private ?float $pitch = null;
    
    /**
     * @var float|null $proporcaoRosto Área do rosto relativa à imagem (0 a 1).
    */
    private ?float $proporcaoRosto = null;
    
    /**
     * @var float|null $roll Rotação no plano da imagem, em graus.
    */
    private ?float $roll = null;
    
    /**
     * @var float|null $yaw Guinada do rosto, em graus.
    */
    private ?float $yaw = null;
    
    /**
     * Instantiates a new FacematchQualityDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return FacematchQualityDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): FacematchQualityDto {
        return new FacematchQualityDto();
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
            'nitidez' => fn(ParseNode $n) => $o->setNitidez($n->getFloatValue()),
            'pitch' => fn(ParseNode $n) => $o->setPitch($n->getFloatValue()),
            'proporcaoRosto' => fn(ParseNode $n) => $o->setProporcaoRosto($n->getFloatValue()),
            'roll' => fn(ParseNode $n) => $o->setRoll($n->getFloatValue()),
            'yaw' => fn(ParseNode $n) => $o->setYaw($n->getFloatValue()),
        ];
    }

    /**
     * Gets the nitidez property value. Nitidez (escala do modelo).
     * @return float|null
    */
    public function getNitidez(): ?float {
        return $this->nitidez;
    }

    /**
     * Gets the pitch property value. Inclinação vertical do rosto, em graus.
     * @return float|null
    */
    public function getPitch(): ?float {
        return $this->pitch;
    }

    /**
     * Gets the proporcaoRosto property value. Área do rosto relativa à imagem (0 a 1).
     * @return float|null
    */
    public function getProporcaoRosto(): ?float {
        return $this->proporcaoRosto;
    }

    /**
     * Gets the roll property value. Rotação no plano da imagem, em graus.
     * @return float|null
    */
    public function getRoll(): ?float {
        return $this->roll;
    }

    /**
     * Gets the yaw property value. Guinada do rosto, em graus.
     * @return float|null
    */
    public function getYaw(): ?float {
        return $this->yaw;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeFloatValue('nitidez', $this->getNitidez());
        $writer->writeFloatValue('pitch', $this->getPitch());
        $writer->writeFloatValue('proporcaoRosto', $this->getProporcaoRosto());
        $writer->writeFloatValue('roll', $this->getRoll());
        $writer->writeFloatValue('yaw', $this->getYaw());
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
     * Sets the nitidez property value. Nitidez (escala do modelo).
     * @param float|null $value Value to set for the nitidez property.
    */
    public function setNitidez(?float $value): void {
        $this->nitidez = $value;
    }

    /**
     * Sets the pitch property value. Inclinação vertical do rosto, em graus.
     * @param float|null $value Value to set for the pitch property.
    */
    public function setPitch(?float $value): void {
        $this->pitch = $value;
    }

    /**
     * Sets the proporcaoRosto property value. Área do rosto relativa à imagem (0 a 1).
     * @param float|null $value Value to set for the proporcaoRosto property.
    */
    public function setProporcaoRosto(?float $value): void {
        $this->proporcaoRosto = $value;
    }

    /**
     * Sets the roll property value. Rotação no plano da imagem, em graus.
     * @param float|null $value Value to set for the roll property.
    */
    public function setRoll(?float $value): void {
        $this->roll = $value;
    }

    /**
     * Sets the yaw property value. Guinada do rosto, em graus.
     * @param float|null $value Value to set for the yaw property.
    */
    public function setYaw(?float $value): void {
        $this->yaw = $value;
    }

}
