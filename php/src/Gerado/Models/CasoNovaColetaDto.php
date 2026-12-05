<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CasoNovaColetaDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var CasoNovaColetaDto_etapa|null $etapa The etapa property
    */
    private ?CasoNovaColetaDto_etapa $etapa = null;
    
    /**
     * @var string|null $expiraEm Fim do prazo da nova coleta.
    */
    private ?string $expiraEm = null;
    
    /**
     * @var string|null $motivo Texto do analista; só para quem tem `kyc_mesa:operar`.
    */
    private ?string $motivo = null;
    
    /**
     * @var string|null $pedidaEm The pedidaEm property
    */
    private ?string $pedidaEm = null;
    
    /**
     * Instantiates a new CasoNovaColetaDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoNovaColetaDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoNovaColetaDto {
        return new CasoNovaColetaDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the etapa property value. The etapa property
     * @return CasoNovaColetaDto_etapa|null
    */
    public function getEtapa(): ?CasoNovaColetaDto_etapa {
        return $this->etapa;
    }

    /**
     * Gets the expiraEm property value. Fim do prazo da nova coleta.
     * @return string|null
    */
    public function getExpiraEm(): ?string {
        return $this->expiraEm;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'etapa' => fn(ParseNode $n) => $o->setEtapa($n->getEnumValue(CasoNovaColetaDto_etapa::class)),
            'expiraEm' => fn(ParseNode $n) => $o->setExpiraEm($n->getStringValue()),
            'motivo' => fn(ParseNode $n) => $o->setMotivo($n->getStringValue()),
            'pedidaEm' => fn(ParseNode $n) => $o->setPedidaEm($n->getStringValue()),
        ];
    }

    /**
     * Gets the motivo property value. Texto do analista; só para quem tem `kyc_mesa:operar`.
     * @return string|null
    */
    public function getMotivo(): ?string {
        return $this->motivo;
    }

    /**
     * Gets the pedidaEm property value. The pedidaEm property
     * @return string|null
    */
    public function getPedidaEm(): ?string {
        return $this->pedidaEm;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeEnumValue('etapa', $this->getEtapa());
        $writer->writeStringValue('expiraEm', $this->getExpiraEm());
        $writer->writeStringValue('motivo', $this->getMotivo());
        $writer->writeStringValue('pedidaEm', $this->getPedidaEm());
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
     * Sets the etapa property value. The etapa property
     * @param CasoNovaColetaDto_etapa|null $value Value to set for the etapa property.
    */
    public function setEtapa(?CasoNovaColetaDto_etapa $value): void {
        $this->etapa = $value;
    }

    /**
     * Sets the expiraEm property value. Fim do prazo da nova coleta.
     * @param string|null $value Value to set for the expiraEm property.
    */
    public function setExpiraEm(?string $value): void {
        $this->expiraEm = $value;
    }

    /**
     * Sets the motivo property value. Texto do analista; só para quem tem `kyc_mesa:operar`.
     * @param string|null $value Value to set for the motivo property.
    */
    public function setMotivo(?string $value): void {
        $this->motivo = $value;
    }

    /**
     * Sets the pedidaEm property value. The pedidaEm property
     * @param string|null $value Value to set for the pedidaEm property.
    */
    public function setPedidaEm(?string $value): void {
        $this->pedidaEm = $value;
    }

}
