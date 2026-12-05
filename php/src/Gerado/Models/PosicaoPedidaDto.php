<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class PosicaoPedidaDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $referenciaExterna Referência da posição no sistema da empresa; única no processo quando informada.
    */
    private ?string $referenciaExterna = null;
    
    /**
     * @var string|null $vaga Chave da vaga no template composto do produto.
    */
    private ?string $vaga = null;
    
    /**
     * Instantiates a new PosicaoPedidaDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return PosicaoPedidaDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): PosicaoPedidaDto {
        return new PosicaoPedidaDto();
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
            'referenciaExterna' => fn(ParseNode $n) => $o->setReferenciaExterna($n->getStringValue()),
            'vaga' => fn(ParseNode $n) => $o->setVaga($n->getStringValue()),
        ];
    }

    /**
     * Gets the referenciaExterna property value. Referência da posição no sistema da empresa; única no processo quando informada.
     * @return string|null
    */
    public function getReferenciaExterna(): ?string {
        return $this->referenciaExterna;
    }

    /**
     * Gets the vaga property value. Chave da vaga no template composto do produto.
     * @return string|null
    */
    public function getVaga(): ?string {
        return $this->vaga;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('referenciaExterna', $this->getReferenciaExterna());
        $writer->writeStringValue('vaga', $this->getVaga());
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
     * Sets the referenciaExterna property value. Referência da posição no sistema da empresa; única no processo quando informada.
     * @param string|null $value Value to set for the referenciaExterna property.
    */
    public function setReferenciaExterna(?string $value): void {
        $this->referenciaExterna = $value;
    }

    /**
     * Sets the vaga property value. Chave da vaga no template composto do produto.
     * @param string|null $value Value to set for the vaga property.
    */
    public function setVaga(?string $value): void {
        $this->vaga = $value;
    }

}
