<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class DocumentoscopiaParteFaceDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var DocumentoscopiaParteFaceDto_estado|null $estado `indisponivel`: não respondido (não cobrado).
    */
    private ?DocumentoscopiaParteFaceDto_estado $estado = null;
    
    /**
     * @var DocumentoscopiaFaceDto|null $resultado Só quando `respondido`.
    */
    private ?DocumentoscopiaFaceDto $resultado = null;
    
    /**
     * Instantiates a new DocumentoscopiaParteFaceDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return DocumentoscopiaParteFaceDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): DocumentoscopiaParteFaceDto {
        return new DocumentoscopiaParteFaceDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the estado property value. `indisponivel`: não respondido (não cobrado).
     * @return DocumentoscopiaParteFaceDto_estado|null
    */
    public function getEstado(): ?DocumentoscopiaParteFaceDto_estado {
        return $this->estado;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'estado' => fn(ParseNode $n) => $o->setEstado($n->getEnumValue(DocumentoscopiaParteFaceDto_estado::class)),
            'resultado' => fn(ParseNode $n) => $o->setResultado($n->getObjectValue([DocumentoscopiaFaceDto::class, 'createFromDiscriminatorValue'])),
        ];
    }

    /**
     * Gets the resultado property value. Só quando `respondido`.
     * @return DocumentoscopiaFaceDto|null
    */
    public function getResultado(): ?DocumentoscopiaFaceDto {
        return $this->resultado;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeEnumValue('estado', $this->getEstado());
        $writer->writeObjectValue('resultado', $this->getResultado());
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
     * Sets the estado property value. `indisponivel`: não respondido (não cobrado).
     * @param DocumentoscopiaParteFaceDto_estado|null $value Value to set for the estado property.
    */
    public function setEstado(?DocumentoscopiaParteFaceDto_estado $value): void {
        $this->estado = $value;
    }

    /**
     * Sets the resultado property value. Só quando `respondido`.
     * @param DocumentoscopiaFaceDto|null $value Value to set for the resultado property.
    */
    public function setResultado(?DocumentoscopiaFaceDto $value): void {
        $this->resultado = $value;
    }

}
