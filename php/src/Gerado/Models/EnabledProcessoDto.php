<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class EnabledProcessoDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var EnabledPrazoDto|null $prazo The prazo property
    */
    private ?EnabledPrazoDto $prazo = null;
    
    /**
     * @var array<EnabledVagaDto>|null $vagas The vagas property
    */
    private ?array $vagas = null;
    
    /**
     * Instantiates a new EnabledProcessoDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return EnabledProcessoDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): EnabledProcessoDto {
        return new EnabledProcessoDto();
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
            'prazo' => fn(ParseNode $n) => $o->setPrazo($n->getObjectValue([EnabledPrazoDto::class, 'createFromDiscriminatorValue'])),
            'vagas' => fn(ParseNode $n) => $o->setVagas($n->getCollectionOfObjectValues([EnabledVagaDto::class, 'createFromDiscriminatorValue'])),
        ];
    }

    /**
     * Gets the prazo property value. The prazo property
     * @return EnabledPrazoDto|null
    */
    public function getPrazo(): ?EnabledPrazoDto {
        return $this->prazo;
    }

    /**
     * Gets the vagas property value. The vagas property
     * @return array<EnabledVagaDto>|null
    */
    public function getVagas(): ?array {
        return $this->vagas;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeObjectValue('prazo', $this->getPrazo());
        $writer->writeCollectionOfObjectValues('vagas', $this->getVagas());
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
     * Sets the prazo property value. The prazo property
     * @param EnabledPrazoDto|null $value Value to set for the prazo property.
    */
    public function setPrazo(?EnabledPrazoDto $value): void {
        $this->prazo = $value;
    }

    /**
     * Sets the vagas property value. The vagas property
     * @param array<EnabledVagaDto>|null $value Value to set for the vagas property.
    */
    public function setVagas(?array $value): void {
        $this->vagas = $value;
    }

}
