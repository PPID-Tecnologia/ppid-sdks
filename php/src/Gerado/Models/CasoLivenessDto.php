<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CasoLivenessDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var float|null $coleta 1, ou 2 na nova coleta da Liveness pedida pela mesa.
    */
    private ?float $coleta = null;
    
    /**
     * @var string|null $desfecho Desfecho da Liveness da coleta vigente; `null` em andamento.
    */
    private ?string $desfecho = null;
    
    /**
     * @var float|null $tentativas Tentativas abertas em todas as sessões da Liveness do caso.
    */
    private ?float $tentativas = null;
    
    /**
     * Instantiates a new CasoLivenessDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoLivenessDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoLivenessDto {
        return new CasoLivenessDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the coleta property value. 1, ou 2 na nova coleta da Liveness pedida pela mesa.
     * @return float|null
    */
    public function getColeta(): ?float {
        return $this->coleta;
    }

    /**
     * Gets the desfecho property value. Desfecho da Liveness da coleta vigente; `null` em andamento.
     * @return string|null
    */
    public function getDesfecho(): ?string {
        return $this->desfecho;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'coleta' => fn(ParseNode $n) => $o->setColeta($n->getFloatValue()),
            'desfecho' => fn(ParseNode $n) => $o->setDesfecho($n->getStringValue()),
            'tentativas' => fn(ParseNode $n) => $o->setTentativas($n->getFloatValue()),
        ];
    }

    /**
     * Gets the tentativas property value. Tentativas abertas em todas as sessões da Liveness do caso.
     * @return float|null
    */
    public function getTentativas(): ?float {
        return $this->tentativas;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeFloatValue('coleta', $this->getColeta());
        $writer->writeStringValue('desfecho', $this->getDesfecho());
        $writer->writeFloatValue('tentativas', $this->getTentativas());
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
     * Sets the coleta property value. 1, ou 2 na nova coleta da Liveness pedida pela mesa.
     * @param float|null $value Value to set for the coleta property.
    */
    public function setColeta(?float $value): void {
        $this->coleta = $value;
    }

    /**
     * Sets the desfecho property value. Desfecho da Liveness da coleta vigente; `null` em andamento.
     * @param string|null $value Value to set for the desfecho property.
    */
    public function setDesfecho(?string $value): void {
        $this->desfecho = $value;
    }

    /**
     * Sets the tentativas property value. Tentativas abertas em todas as sessões da Liveness do caso.
     * @param float|null $value Value to set for the tentativas property.
    */
    public function setTentativas(?float $value): void {
        $this->tentativas = $value;
    }

}
