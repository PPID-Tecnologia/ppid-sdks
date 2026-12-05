<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CasoRetencaoDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var CasoRetencaoDto_estado|null $estado `vencida` a partir de `venceEm` (o conteúdo fica retido até a decisão); `proxima` dentro da antecedência configurada (168 h provisório); senão `em_dia`.
    */
    private ?CasoRetencaoDto_estado $estado = null;
    
    /**
     * @var string|null $venceEm Fim da retenção do conteúdo do caso: admissão + dias de retenção fixados nela (RFC 3339, UTC).
    */
    private ?string $venceEm = null;
    
    /**
     * Instantiates a new CasoRetencaoDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoRetencaoDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoRetencaoDto {
        return new CasoRetencaoDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the estado property value. `vencida` a partir de `venceEm` (o conteúdo fica retido até a decisão); `proxima` dentro da antecedência configurada (168 h provisório); senão `em_dia`.
     * @return CasoRetencaoDto_estado|null
    */
    public function getEstado(): ?CasoRetencaoDto_estado {
        return $this->estado;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'estado' => fn(ParseNode $n) => $o->setEstado($n->getEnumValue(CasoRetencaoDto_estado::class)),
            'venceEm' => fn(ParseNode $n) => $o->setVenceEm($n->getStringValue()),
        ];
    }

    /**
     * Gets the venceEm property value. Fim da retenção do conteúdo do caso: admissão + dias de retenção fixados nela (RFC 3339, UTC).
     * @return string|null
    */
    public function getVenceEm(): ?string {
        return $this->venceEm;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeEnumValue('estado', $this->getEstado());
        $writer->writeStringValue('venceEm', $this->getVenceEm());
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
     * Sets the estado property value. `vencida` a partir de `venceEm` (o conteúdo fica retido até a decisão); `proxima` dentro da antecedência configurada (168 h provisório); senão `em_dia`.
     * @param CasoRetencaoDto_estado|null $value Value to set for the estado property.
    */
    public function setEstado(?CasoRetencaoDto_estado $value): void {
        $this->estado = $value;
    }

    /**
     * Sets the venceEm property value. Fim da retenção do conteúdo do caso: admissão + dias de retenção fixados nela (RFC 3339, UTC).
     * @param string|null $value Value to set for the venceEm property.
    */
    public function setVenceEm(?string $value): void {
        $this->venceEm = $value;
    }

}
