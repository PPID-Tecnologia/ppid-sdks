<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CasoFiliacaoExtraidaDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $mae The mae property
    */
    private ?string $mae = null;
    
    /**
     * @var string|null $pai The pai property
    */
    private ?string $pai = null;
    
    /**
     * Instantiates a new CasoFiliacaoExtraidaDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoFiliacaoExtraidaDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoFiliacaoExtraidaDto {
        return new CasoFiliacaoExtraidaDto();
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
            'mae' => fn(ParseNode $n) => $o->setMae($n->getStringValue()),
            'pai' => fn(ParseNode $n) => $o->setPai($n->getStringValue()),
        ];
    }

    /**
     * Gets the mae property value. The mae property
     * @return string|null
    */
    public function getMae(): ?string {
        return $this->mae;
    }

    /**
     * Gets the pai property value. The pai property
     * @return string|null
    */
    public function getPai(): ?string {
        return $this->pai;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('mae', $this->getMae());
        $writer->writeStringValue('pai', $this->getPai());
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
     * Sets the mae property value. The mae property
     * @param string|null $value Value to set for the mae property.
    */
    public function setMae(?string $value): void {
        $this->mae = $value;
    }

    /**
     * Sets the pai property value. The pai property
     * @param string|null $value Value to set for the pai property.
    */
    public function setPai(?string $value): void {
        $this->pai = $value;
    }

}
