<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class LivenessLightDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var LivenessLightDto_estado|null $estado The estado property
    */
    private ?LivenessLightDto_estado $estado = null;
    
    /**
     * @var float|null $magnitudeMedia The magnitudeMedia property
    */
    private ?float $magnitudeMedia = null;
    
    /**
     * @var float|null $score The score property
    */
    private ?float $score = null;
    
    /**
     * Instantiates a new LivenessLightDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return LivenessLightDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): LivenessLightDto {
        return new LivenessLightDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the estado property value. The estado property
     * @return LivenessLightDto_estado|null
    */
    public function getEstado(): ?LivenessLightDto_estado {
        return $this->estado;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'estado' => fn(ParseNode $n) => $o->setEstado($n->getEnumValue(LivenessLightDto_estado::class)),
            'magnitudeMedia' => fn(ParseNode $n) => $o->setMagnitudeMedia($n->getFloatValue()),
            'score' => fn(ParseNode $n) => $o->setScore($n->getFloatValue()),
        ];
    }

    /**
     * Gets the magnitudeMedia property value. The magnitudeMedia property
     * @return float|null
    */
    public function getMagnitudeMedia(): ?float {
        return $this->magnitudeMedia;
    }

    /**
     * Gets the score property value. The score property
     * @return float|null
    */
    public function getScore(): ?float {
        return $this->score;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeEnumValue('estado', $this->getEstado());
        $writer->writeFloatValue('magnitudeMedia', $this->getMagnitudeMedia());
        $writer->writeFloatValue('score', $this->getScore());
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
     * Sets the estado property value. The estado property
     * @param LivenessLightDto_estado|null $value Value to set for the estado property.
    */
    public function setEstado(?LivenessLightDto_estado $value): void {
        $this->estado = $value;
    }

    /**
     * Sets the magnitudeMedia property value. The magnitudeMedia property
     * @param float|null $value Value to set for the magnitudeMedia property.
    */
    public function setMagnitudeMedia(?float $value): void {
        $this->magnitudeMedia = $value;
    }

    /**
     * Sets the score property value. The score property
     * @param float|null $value Value to set for the score property.
    */
    public function setScore(?float $value): void {
        $this->score = $value;
    }

}
