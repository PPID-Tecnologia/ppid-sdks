<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class LivenessChallengeTelemetryDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $desafio The desafio property
    */
    private ?string $desafio = null;
    
    /**
     * @var float|null $fim Instante (ms) em que o desafio foi concluído.
    */
    private ?float $fim = null;
    
    /**
     * @var float|null $inicio Instante (ms desde o início da tentativa) em que o desafio ficou ativo.
    */
    private ?float $inicio = null;
    
    /**
     * @var LivenessChallengeTelemetryDto_poseFinal|null $poseFinal Pose ao concluir.
    */
    private ?LivenessChallengeTelemetryDto_poseFinal $poseFinal = null;
    
    /**
     * @var LivenessChallengeTelemetryDto_poseInicial|null $poseInicial Pose ao ativar.
    */
    private ?LivenessChallengeTelemetryDto_poseInicial $poseInicial = null;
    
    /**
     * Instantiates a new LivenessChallengeTelemetryDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return LivenessChallengeTelemetryDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): LivenessChallengeTelemetryDto {
        return new LivenessChallengeTelemetryDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the desafio property value. The desafio property
     * @return string|null
    */
    public function getDesafio(): ?string {
        return $this->desafio;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'desafio' => fn(ParseNode $n) => $o->setDesafio($n->getStringValue()),
            'fim' => fn(ParseNode $n) => $o->setFim($n->getFloatValue()),
            'inicio' => fn(ParseNode $n) => $o->setInicio($n->getFloatValue()),
            'poseFinal' => fn(ParseNode $n) => $o->setPoseFinal($n->getObjectValue([LivenessChallengeTelemetryDto_poseFinal::class, 'createFromDiscriminatorValue'])),
            'poseInicial' => fn(ParseNode $n) => $o->setPoseInicial($n->getObjectValue([LivenessChallengeTelemetryDto_poseInicial::class, 'createFromDiscriminatorValue'])),
        ];
    }

    /**
     * Gets the fim property value. Instante (ms) em que o desafio foi concluído.
     * @return float|null
    */
    public function getFim(): ?float {
        return $this->fim;
    }

    /**
     * Gets the inicio property value. Instante (ms desde o início da tentativa) em que o desafio ficou ativo.
     * @return float|null
    */
    public function getInicio(): ?float {
        return $this->inicio;
    }

    /**
     * Gets the poseFinal property value. Pose ao concluir.
     * @return LivenessChallengeTelemetryDto_poseFinal|null
    */
    public function getPoseFinal(): ?LivenessChallengeTelemetryDto_poseFinal {
        return $this->poseFinal;
    }

    /**
     * Gets the poseInicial property value. Pose ao ativar.
     * @return LivenessChallengeTelemetryDto_poseInicial|null
    */
    public function getPoseInicial(): ?LivenessChallengeTelemetryDto_poseInicial {
        return $this->poseInicial;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('desafio', $this->getDesafio());
        $writer->writeFloatValue('fim', $this->getFim());
        $writer->writeFloatValue('inicio', $this->getInicio());
        $writer->writeObjectValue('poseFinal', $this->getPoseFinal());
        $writer->writeObjectValue('poseInicial', $this->getPoseInicial());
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
     * Sets the desafio property value. The desafio property
     * @param string|null $value Value to set for the desafio property.
    */
    public function setDesafio(?string $value): void {
        $this->desafio = $value;
    }

    /**
     * Sets the fim property value. Instante (ms) em que o desafio foi concluído.
     * @param float|null $value Value to set for the fim property.
    */
    public function setFim(?float $value): void {
        $this->fim = $value;
    }

    /**
     * Sets the inicio property value. Instante (ms desde o início da tentativa) em que o desafio ficou ativo.
     * @param float|null $value Value to set for the inicio property.
    */
    public function setInicio(?float $value): void {
        $this->inicio = $value;
    }

    /**
     * Sets the poseFinal property value. Pose ao concluir.
     * @param LivenessChallengeTelemetryDto_poseFinal|null $value Value to set for the poseFinal property.
    */
    public function setPoseFinal(?LivenessChallengeTelemetryDto_poseFinal $value): void {
        $this->poseFinal = $value;
    }

    /**
     * Sets the poseInicial property value. Pose ao ativar.
     * @param LivenessChallengeTelemetryDto_poseInicial|null $value Value to set for the poseInicial property.
    */
    public function setPoseInicial(?LivenessChallengeTelemetryDto_poseInicial $value): void {
        $this->poseInicial = $value;
    }

}
