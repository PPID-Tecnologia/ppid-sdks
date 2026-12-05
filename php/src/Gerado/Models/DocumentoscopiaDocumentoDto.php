<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class DocumentoscopiaDocumentoDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var DocumentoscopiaDocumentoDto_lado|null $lado The lado property
    */
    private ?DocumentoscopiaDocumentoDto_lado $lado = null;
    
    /**
     * @var DocumentoscopiaDocumentoDto_tipo|null $tipo The tipo property
    */
    private ?DocumentoscopiaDocumentoDto_tipo $tipo = null;
    
    /**
     * Instantiates a new DocumentoscopiaDocumentoDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return DocumentoscopiaDocumentoDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): DocumentoscopiaDocumentoDto {
        return new DocumentoscopiaDocumentoDto();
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
            'lado' => fn(ParseNode $n) => $o->setLado($n->getEnumValue(DocumentoscopiaDocumentoDto_lado::class)),
            'tipo' => fn(ParseNode $n) => $o->setTipo($n->getEnumValue(DocumentoscopiaDocumentoDto_tipo::class)),
        ];
    }

    /**
     * Gets the lado property value. The lado property
     * @return DocumentoscopiaDocumentoDto_lado|null
    */
    public function getLado(): ?DocumentoscopiaDocumentoDto_lado {
        return $this->lado;
    }

    /**
     * Gets the tipo property value. The tipo property
     * @return DocumentoscopiaDocumentoDto_tipo|null
    */
    public function getTipo(): ?DocumentoscopiaDocumentoDto_tipo {
        return $this->tipo;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeEnumValue('lado', $this->getLado());
        $writer->writeEnumValue('tipo', $this->getTipo());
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
     * Sets the lado property value. The lado property
     * @param DocumentoscopiaDocumentoDto_lado|null $value Value to set for the lado property.
    */
    public function setLado(?DocumentoscopiaDocumentoDto_lado $value): void {
        $this->lado = $value;
    }

    /**
     * Sets the tipo property value. The tipo property
     * @param DocumentoscopiaDocumentoDto_tipo|null $value Value to set for the tipo property.
    */
    public function setTipo(?DocumentoscopiaDocumentoDto_tipo $value): void {
        $this->tipo = $value;
    }

}
