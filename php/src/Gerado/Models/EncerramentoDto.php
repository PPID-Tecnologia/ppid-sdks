<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class EncerramentoDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var EncerramentoDto_motivo|null $motivo The motivo property
    */
    private ?EncerramentoDto_motivo $motivo = null;
    
    /**
     * @var string|null $solicitadoEm Instante de corte: depois dele nenhuma sessão abre.
    */
    private ?string $solicitadoEm = null;
    
    /**
     * Instantiates a new EncerramentoDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return EncerramentoDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): EncerramentoDto {
        return new EncerramentoDto();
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
            'motivo' => fn(ParseNode $n) => $o->setMotivo($n->getEnumValue(EncerramentoDto_motivo::class)),
            'solicitadoEm' => fn(ParseNode $n) => $o->setSolicitadoEm($n->getStringValue()),
        ];
    }

    /**
     * Gets the motivo property value. The motivo property
     * @return EncerramentoDto_motivo|null
    */
    public function getMotivo(): ?EncerramentoDto_motivo {
        return $this->motivo;
    }

    /**
     * Gets the solicitadoEm property value. Instante de corte: depois dele nenhuma sessão abre.
     * @return string|null
    */
    public function getSolicitadoEm(): ?string {
        return $this->solicitadoEm;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeEnumValue('motivo', $this->getMotivo());
        $writer->writeStringValue('solicitadoEm', $this->getSolicitadoEm());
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
     * Sets the motivo property value. The motivo property
     * @param EncerramentoDto_motivo|null $value Value to set for the motivo property.
    */
    public function setMotivo(?EncerramentoDto_motivo $value): void {
        $this->motivo = $value;
    }

    /**
     * Sets the solicitadoEm property value. Instante de corte: depois dele nenhuma sessão abre.
     * @param string|null $value Value to set for the solicitadoEm property.
    */
    public function setSolicitadoEm(?string $value): void {
        $this->solicitadoEm = $value;
    }

}
