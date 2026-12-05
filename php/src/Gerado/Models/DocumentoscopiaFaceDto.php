<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class DocumentoscopiaFaceDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var bool|null $encontrada Face encontrada nas bases de referência.
    */
    private ?bool $encontrada = null;
    
    /**
     * @var string|null $similaridade Similaridade da face encontrada (texto decimal de 4 casas, 0–1).
    */
    private ?string $similaridade = null;
    
    /**
     * Instantiates a new DocumentoscopiaFaceDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return DocumentoscopiaFaceDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): DocumentoscopiaFaceDto {
        return new DocumentoscopiaFaceDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the encontrada property value. Face encontrada nas bases de referência.
     * @return bool|null
    */
    public function getEncontrada(): ?bool {
        return $this->encontrada;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'encontrada' => fn(ParseNode $n) => $o->setEncontrada($n->getBooleanValue()),
            'similaridade' => fn(ParseNode $n) => $o->setSimilaridade($n->getStringValue()),
        ];
    }

    /**
     * Gets the similaridade property value. Similaridade da face encontrada (texto decimal de 4 casas, 0–1).
     * @return string|null
    */
    public function getSimilaridade(): ?string {
        return $this->similaridade;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeBooleanValue('encontrada', $this->getEncontrada());
        $writer->writeStringValue('similaridade', $this->getSimilaridade());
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
     * Sets the encontrada property value. Face encontrada nas bases de referência.
     * @param bool|null $value Value to set for the encontrada property.
    */
    public function setEncontrada(?bool $value): void {
        $this->encontrada = $value;
    }

    /**
     * Sets the similaridade property value. Similaridade da face encontrada (texto decimal de 4 casas, 0–1).
     * @param string|null $value Value to set for the similaridade property.
    */
    public function setSimilaridade(?string $value): void {
        $this->similaridade = $value;
    }

}
