<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class DocumentoscopiaAdicionaisDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var DocumentoscopiaParteFaceDto|null $face The face property
    */
    private ?DocumentoscopiaParteFaceDto $face = null;
    
    /**
     * @var DocumentoscopiaParteMultasDto|null $multas The multas property
    */
    private ?DocumentoscopiaParteMultasDto $multas = null;
    
    /**
     * Instantiates a new DocumentoscopiaAdicionaisDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return DocumentoscopiaAdicionaisDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): DocumentoscopiaAdicionaisDto {
        return new DocumentoscopiaAdicionaisDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the face property value. The face property
     * @return DocumentoscopiaParteFaceDto|null
    */
    public function getFace(): ?DocumentoscopiaParteFaceDto {
        return $this->face;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'face' => fn(ParseNode $n) => $o->setFace($n->getObjectValue([DocumentoscopiaParteFaceDto::class, 'createFromDiscriminatorValue'])),
            'multas' => fn(ParseNode $n) => $o->setMultas($n->getObjectValue([DocumentoscopiaParteMultasDto::class, 'createFromDiscriminatorValue'])),
        ];
    }

    /**
     * Gets the multas property value. The multas property
     * @return DocumentoscopiaParteMultasDto|null
    */
    public function getMultas(): ?DocumentoscopiaParteMultasDto {
        return $this->multas;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeObjectValue('face', $this->getFace());
        $writer->writeObjectValue('multas', $this->getMultas());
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
     * Sets the face property value. The face property
     * @param DocumentoscopiaParteFaceDto|null $value Value to set for the face property.
    */
    public function setFace(?DocumentoscopiaParteFaceDto $value): void {
        $this->face = $value;
    }

    /**
     * Sets the multas property value. The multas property
     * @param DocumentoscopiaParteMultasDto|null $value Value to set for the multas property.
    */
    public function setMultas(?DocumentoscopiaParteMultasDto $value): void {
        $this->multas = $value;
    }

}
