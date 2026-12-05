<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CasoDecisaoDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $decididoEm The decididoEm property
    */
    private ?string $decididoEm = null;
    
    /**
     * @var CasoDecisaoDto_decididoPor|null $decididoPor The decididoPor property
    */
    private ?CasoDecisaoDto_decididoPor $decididoPor = null;
    
    /**
     * @var CasoDecisaoDto_estado|null $estado The estado property
    */
    private ?CasoDecisaoDto_estado $estado = null;
    
    /**
     * @var string|null $motivo The motivo property
    */
    private ?string $motivo = null;
    
    /**
     * Instantiates a new CasoDecisaoDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoDecisaoDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoDecisaoDto {
        return new CasoDecisaoDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the decididoEm property value. The decididoEm property
     * @return string|null
    */
    public function getDecididoEm(): ?string {
        return $this->decididoEm;
    }

    /**
     * Gets the decididoPor property value. The decididoPor property
     * @return CasoDecisaoDto_decididoPor|null
    */
    public function getDecididoPor(): ?CasoDecisaoDto_decididoPor {
        return $this->decididoPor;
    }

    /**
     * Gets the estado property value. The estado property
     * @return CasoDecisaoDto_estado|null
    */
    public function getEstado(): ?CasoDecisaoDto_estado {
        return $this->estado;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'decididoEm' => fn(ParseNode $n) => $o->setDecididoEm($n->getStringValue()),
            'decididoPor' => fn(ParseNode $n) => $o->setDecididoPor($n->getEnumValue(CasoDecisaoDto_decididoPor::class)),
            'estado' => fn(ParseNode $n) => $o->setEstado($n->getEnumValue(CasoDecisaoDto_estado::class)),
            'motivo' => fn(ParseNode $n) => $o->setMotivo($n->getStringValue()),
        ];
    }

    /**
     * Gets the motivo property value. The motivo property
     * @return string|null
    */
    public function getMotivo(): ?string {
        return $this->motivo;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('decididoEm', $this->getDecididoEm());
        $writer->writeEnumValue('decididoPor', $this->getDecididoPor());
        $writer->writeEnumValue('estado', $this->getEstado());
        $writer->writeStringValue('motivo', $this->getMotivo());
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
     * Sets the decididoEm property value. The decididoEm property
     * @param string|null $value Value to set for the decididoEm property.
    */
    public function setDecididoEm(?string $value): void {
        $this->decididoEm = $value;
    }

    /**
     * Sets the decididoPor property value. The decididoPor property
     * @param CasoDecisaoDto_decididoPor|null $value Value to set for the decididoPor property.
    */
    public function setDecididoPor(?CasoDecisaoDto_decididoPor $value): void {
        $this->decididoPor = $value;
    }

    /**
     * Sets the estado property value. The estado property
     * @param CasoDecisaoDto_estado|null $value Value to set for the estado property.
    */
    public function setEstado(?CasoDecisaoDto_estado $value): void {
        $this->estado = $value;
    }

    /**
     * Sets the motivo property value. The motivo property
     * @param string|null $value Value to set for the motivo property.
    */
    public function setMotivo(?string $value): void {
        $this->motivo = $value;
    }

}
