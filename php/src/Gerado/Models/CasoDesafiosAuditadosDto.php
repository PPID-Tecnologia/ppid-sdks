<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;
use Microsoft\Kiota\Abstractions\Types\TypeUtils;

class CasoDesafiosAuditadosDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var float|null $bocaMax Maior abertura da boca de conclusão.
    */
    private ?float $bocaMax = null;
    
    /**
     * @var float|null $concluidos The concluidos property
    */
    private ?float $concluidos = null;
    
    /**
     * @var float|null $duracaoMs Do início do primeiro à conclusão do último, em ms.
    */
    private ?float $duracaoMs = null;
    
    /**
     * @var array<CasoDesafioAuditadoDto>|null $itens The itens property
    */
    private ?array $itens = null;
    
    /**
     * @var float|null $pitchMax Maior |pitch| de conclusão (radianos).
    */
    private ?float $pitchMax = null;
    
    /**
     * @var array<string>|null $sorteados Sequência sorteada pelo servidor.
    */
    private ?array $sorteados = null;
    
    /**
     * @var float|null $yawMax Maior |yaw| de conclusão (radianos).
    */
    private ?float $yawMax = null;
    
    /**
     * Instantiates a new CasoDesafiosAuditadosDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoDesafiosAuditadosDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoDesafiosAuditadosDto {
        return new CasoDesafiosAuditadosDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the bocaMax property value. Maior abertura da boca de conclusão.
     * @return float|null
    */
    public function getBocaMax(): ?float {
        return $this->bocaMax;
    }

    /**
     * Gets the concluidos property value. The concluidos property
     * @return float|null
    */
    public function getConcluidos(): ?float {
        return $this->concluidos;
    }

    /**
     * Gets the duracaoMs property value. Do início do primeiro à conclusão do último, em ms.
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
            'bocaMax' => fn(ParseNode $n) => $o->setBocaMax($n->getFloatValue()),
            'concluidos' => fn(ParseNode $n) => $o->setConcluidos($n->getFloatValue()),
            'duracaoMs' => fn(ParseNode $n) => $o->setDuracaoMs($n->getFloatValue()),
            'itens' => fn(ParseNode $n) => $o->setItens($n->getCollectionOfObjectValues([CasoDesafioAuditadoDto::class, 'createFromDiscriminatorValue'])),
            'pitchMax' => fn(ParseNode $n) => $o->setPitchMax($n->getFloatValue()),
            'sorteados' => function (ParseNode $n) {
                $val = $n->getCollectionOfPrimitiveValues();
                if (is_array($val)) {
                    TypeUtils::validateCollectionValues($val, 'string');
                }
                /** @var array<string>|null $val */
                $this->setSorteados($val);
            },
            'yawMax' => fn(ParseNode $n) => $o->setYawMax($n->getFloatValue()),
        ];
    }

    /**
     * Gets the itens property value. The itens property
     * @return array<CasoDesafioAuditadoDto>|null
    */
    public function getItens(): ?array {
        return $this->itens;
    }

    /**
     * Gets the pitchMax property value. Maior |pitch| de conclusão (radianos).
     * @return float|null
    */
    public function getPitchMax(): ?float {
        return $this->pitchMax;
    }

    /**
     * Gets the sorteados property value. Sequência sorteada pelo servidor.
     * @return array<string>|null
    */
    public function getSorteados(): ?array {
        return $this->sorteados;
    }

    /**
     * Gets the yawMax property value. Maior |yaw| de conclusão (radianos).
     * @return float|null
    */
    public function getYawMax(): ?float {
        return $this->yawMax;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeFloatValue('bocaMax', $this->getBocaMax());
        $writer->writeFloatValue('concluidos', $this->getConcluidos());
        $writer->writeFloatValue('duracaoMs', $this->getDuracaoMs());
        $writer->writeCollectionOfObjectValues('itens', $this->getItens());
        $writer->writeFloatValue('pitchMax', $this->getPitchMax());
        $writer->writeCollectionOfPrimitiveValues('sorteados', $this->getSorteados());
        $writer->writeFloatValue('yawMax', $this->getYawMax());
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
     * Sets the bocaMax property value. Maior abertura da boca de conclusão.
     * @param float|null $value Value to set for the bocaMax property.
    */
    public function setBocaMax(?float $value): void {
        $this->bocaMax = $value;
    }

    /**
     * Sets the concluidos property value. The concluidos property
     * @param float|null $value Value to set for the concluidos property.
    */
    public function setConcluidos(?float $value): void {
        $this->concluidos = $value;
    }

    /**
     * Sets the duracaoMs property value. Do início do primeiro à conclusão do último, em ms.
     * @param float|null $value Value to set for the duracaoMs property.
    */
    public function setDuracaoMs(?float $value): void {
        $this->duracaoMs = $value;
    }

    /**
     * Sets the itens property value. The itens property
     * @param array<CasoDesafioAuditadoDto>|null $value Value to set for the itens property.
    */
    public function setItens(?array $value): void {
        $this->itens = $value;
    }

    /**
     * Sets the pitchMax property value. Maior |pitch| de conclusão (radianos).
     * @param float|null $value Value to set for the pitchMax property.
    */
    public function setPitchMax(?float $value): void {
        $this->pitchMax = $value;
    }

    /**
     * Sets the sorteados property value. Sequência sorteada pelo servidor.
     * @param array<string>|null $value Value to set for the sorteados property.
    */
    public function setSorteados(?array $value): void {
        $this->sorteados = $value;
    }

    /**
     * Sets the yawMax property value. Maior |yaw| de conclusão (radianos).
     * @param float|null $value Value to set for the yawMax property.
    */
    public function setYawMax(?float $value): void {
        $this->yawMax = $value;
    }

}
