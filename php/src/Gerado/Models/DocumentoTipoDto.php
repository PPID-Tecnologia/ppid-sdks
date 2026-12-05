<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class DocumentoTipoDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var DocumentoTipoDto_tipo|null $tipo Tipo do documento.
    */
    private ?DocumentoTipoDto_tipo $tipo = null;
    
    /**
     * Instantiates a new DocumentoTipoDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return DocumentoTipoDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): DocumentoTipoDto {
        return new DocumentoTipoDto();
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
            'tipo' => fn(ParseNode $n) => $o->setTipo($n->getEnumValue(DocumentoTipoDto_tipo::class)),
        ];
    }

    /**
     * Gets the tipo property value. Tipo do documento.
     * @return DocumentoTipoDto_tipo|null
    */
    public function getTipo(): ?DocumentoTipoDto_tipo {
        return $this->tipo;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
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
     * Sets the tipo property value. Tipo do documento.
     * @param DocumentoTipoDto_tipo|null $value Value to set for the tipo property.
    */
    public function setTipo(?DocumentoTipoDto_tipo $value): void {
        $this->tipo = $value;
    }

}
