<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CasoDesafioAuditadoDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var float|null $boca Abertura da boca na conclusão (razão).
    */
    private ?float $boca = null;
    
    /**
     * @var string|null $desafio The desafio property
    */
    private ?string $desafio = null;
    
    /**
     * @var float|null $duracaoMs Do início à conclusão, em ms.
    */
    private ?float $duracaoMs = null;
    
    /**
     * @var float|null $ordem The ordem property
    */
    private ?float $ordem = null;
    
    /**
     * @var float|null $pitch Pitch na conclusão (radianos).
    */
    private ?float $pitch = null;
    
    /**
     * @var CasoDesafioAuditadoDto_quadro|null $quadro Quadro de conclusão do desafio.
    */
    private ?CasoDesafioAuditadoDto_quadro $quadro = null;
    
    /**
     * @var float|null $yaw Yaw na conclusão (radianos).
    */
    private ?float $yaw = null;
    
    /**
     * Instantiates a new CasoDesafioAuditadoDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoDesafioAuditadoDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoDesafioAuditadoDto {
        return new CasoDesafioAuditadoDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the boca property value. Abertura da boca na conclusão (razão).
     * @return float|null
    */
    public function getBoca(): ?float {
        return $this->boca;
    }

    /**
     * Gets the desafio property value. The desafio property
     * @return string|null
    */
    public function getDesafio(): ?string {
        return $this->desafio;
    }

    /**
     * Gets the duracaoMs property value. Do início à conclusão, em ms.
     * @return float|null
    */
    public function getDuracaoMs(): ?float {
        return $this->duracaoMs;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'boca' => fn(ParseNode $n) => $o->setBoca($n->getFloatValue()),
            'desafio' => fn(ParseNode $n) => $o->setDesafio($n->getStringValue()),
            'duracaoMs' => fn(ParseNode $n) => $o->setDuracaoMs($n->getFloatValue()),
            'ordem' => fn(ParseNode $n) => $o->setOrdem($n->getFloatValue()),
            'pitch' => fn(ParseNode $n) => $o->setPitch($n->getFloatValue()),
            'quadro' => fn(ParseNode $n) => $o->setQuadro($n->getObjectValue([CasoDesafioAuditadoDto_quadro::class, 'createFromDiscriminatorValue'])),
            'yaw' => fn(ParseNode $n) => $o->setYaw($n->getFloatValue()),
        ];
    }

    /**
     * Gets the ordem property value. The ordem property
     * @return float|null
    */
    public function getOrdem(): ?float {
        return $this->ordem;
    }

    /**
     * Gets the pitch property value. Pitch na conclusão (radianos).
     * @return float|null
    */
    public function getPitch(): ?float {
        return $this->pitch;
    }

    /**
     * Gets the quadro property value. Quadro de conclusão do desafio.
     * @return CasoDesafioAuditadoDto_quadro|null
    */
    public function getQuadro(): ?CasoDesafioAuditadoDto_quadro {
        return $this->quadro;
    }

    /**
     * Gets the yaw property value. Yaw na conclusão (radianos).
     * @return float|null
    */
    public function getYaw(): ?float {
        return $this->yaw;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeFloatValue('boca', $this->getBoca());
        $writer->writeStringValue('desafio', $this->getDesafio());
        $writer->writeFloatValue('duracaoMs', $this->getDuracaoMs());
        $writer->writeFloatValue('ordem', $this->getOrdem());
        $writer->writeFloatValue('pitch', $this->getPitch());
        $writer->writeObjectValue('quadro', $this->getQuadro());
        $writer->writeFloatValue('yaw', $this->getYaw());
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
     * Sets the boca property value. Abertura da boca na conclusão (razão).
     * @param float|null $value Value to set for the boca property.
    */
    public function setBoca(?float $value): void {
        $this->boca = $value;
    }

    /**
     * Sets the desafio property value. The desafio property
     * @param string|null $value Value to set for the desafio property.
    */
    public function setDesafio(?string $value): void {
        $this->desafio = $value;
    }

    /**
     * Sets the duracaoMs property value. Do início à conclusão, em ms.
     * @param float|null $value Value to set for the duracaoMs property.
    */
    public function setDuracaoMs(?float $value): void {
        $this->duracaoMs = $value;
    }

    /**
     * Sets the ordem property value. The ordem property
     * @param float|null $value Value to set for the ordem property.
    */
    public function setOrdem(?float $value): void {
        $this->ordem = $value;
    }

    /**
     * Sets the pitch property value. Pitch na conclusão (radianos).
     * @param float|null $value Value to set for the pitch property.
    */
    public function setPitch(?float $value): void {
        $this->pitch = $value;
    }

    /**
     * Sets the quadro property value. Quadro de conclusão do desafio.
     * @param CasoDesafioAuditadoDto_quadro|null $value Value to set for the quadro property.
    */
    public function setQuadro(?CasoDesafioAuditadoDto_quadro $value): void {
        $this->quadro = $value;
    }

    /**
     * Sets the yaw property value. Yaw na conclusão (radianos).
     * @param float|null $value Value to set for the yaw property.
    */
    public function setYaw(?float $value): void {
        $this->yaw = $value;
    }

}
