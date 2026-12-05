<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CasoMetasDaLuzDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var float|null $baseJanelaMs Janela de média da linha de base em ms (`baseJanelaMs`); nulo na tentativa de antes das janelas.
    */
    private ?float $baseJanelaMs = null;
    
    /**
     * @var float|null $corJanelaMs Janela de média da cor em ms (`corJanelaMs`); nulo na tentativa de antes das janelas.
    */
    private ?float $corJanelaMs = null;
    
    /**
     * @var float|null $direcao Direção mínima por cor (`minColorDirectionSimilarity`).
    */
    private ?float $direcao = null;
    
    /**
     * @var float|null $minAmostrasJanela Quadros mínimos por janela (`minAmostrasJanela`); nulo na tentativa de antes das janelas.
    */
    private ?float $minAmostrasJanela = null;
    
    /**
     * @var CasoMetasDaLuzDto_origem|null $origem `gravadas`: limiares de luz gravados na tentativa (desde a decisão por contagem, com as janelas de média). `vigentes`: tentativa antiga, sem os limiares de luz em `liveness_result.limiares` (só spoof e identidade); valem as opções do motor de liveness em vigor no servidor.
    */
    private ?CasoMetasDaLuzDto_origem $origem = null;
    
    /**
     * @var float|null $pontuacao Pontuação mínima por cor (`minStepScore`).
    */
    private ?float $pontuacao = null;
    
    /**
     * @var float|null $reflexo Reflexo mínimo por cor e médio da sequência (`minColorResponseMagnitude`).
    */
    private ?float $reflexo = null;
    
    /**
     * @var float|null $sequencia Score mínimo da sequência (`minColorSequenceScore`; só auditoria).
    */
    private ?float $sequencia = null;
    
    /**
     * Instantiates a new CasoMetasDaLuzDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoMetasDaLuzDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoMetasDaLuzDto {
        return new CasoMetasDaLuzDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the baseJanelaMs property value. Janela de média da linha de base em ms (`baseJanelaMs`); nulo na tentativa de antes das janelas.
     * @return float|null
    */
    public function getBaseJanelaMs(): ?float {
        return $this->baseJanelaMs;
    }

    /**
     * Gets the corJanelaMs property value. Janela de média da cor em ms (`corJanelaMs`); nulo na tentativa de antes das janelas.
     * @return float|null
    */
    public function getCorJanelaMs(): ?float {
        return $this->corJanelaMs;
    }

    /**
     * Gets the direcao property value. Direção mínima por cor (`minColorDirectionSimilarity`).
     * @return float|null
    */
    public function getDirecao(): ?float {
        return $this->direcao;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'baseJanelaMs' => fn(ParseNode $n) => $o->setBaseJanelaMs($n->getFloatValue()),
            'corJanelaMs' => fn(ParseNode $n) => $o->setCorJanelaMs($n->getFloatValue()),
            'direcao' => fn(ParseNode $n) => $o->setDirecao($n->getFloatValue()),
            'minAmostrasJanela' => fn(ParseNode $n) => $o->setMinAmostrasJanela($n->getFloatValue()),
            'origem' => fn(ParseNode $n) => $o->setOrigem($n->getEnumValue(CasoMetasDaLuzDto_origem::class)),
            'pontuacao' => fn(ParseNode $n) => $o->setPontuacao($n->getFloatValue()),
            'reflexo' => fn(ParseNode $n) => $o->setReflexo($n->getFloatValue()),
            'sequencia' => fn(ParseNode $n) => $o->setSequencia($n->getFloatValue()),
        ];
    }

    /**
     * Gets the minAmostrasJanela property value. Quadros mínimos por janela (`minAmostrasJanela`); nulo na tentativa de antes das janelas.
     * @return float|null
    */
    public function getMinAmostrasJanela(): ?float {
        return $this->minAmostrasJanela;
    }

    /**
     * Gets the origem property value. `gravadas`: limiares de luz gravados na tentativa (desde a decisão por contagem, com as janelas de média). `vigentes`: tentativa antiga, sem os limiares de luz em `liveness_result.limiares` (só spoof e identidade); valem as opções do motor de liveness em vigor no servidor.
     * @return CasoMetasDaLuzDto_origem|null
    */
    public function getOrigem(): ?CasoMetasDaLuzDto_origem {
        return $this->origem;
    }

    /**
     * Gets the pontuacao property value. Pontuação mínima por cor (`minStepScore`).
     * @return float|null
    */
    public function getPontuacao(): ?float {
        return $this->pontuacao;
    }

    /**
     * Gets the reflexo property value. Reflexo mínimo por cor e médio da sequência (`minColorResponseMagnitude`).
     * @return float|null
    */
    public function getReflexo(): ?float {
        return $this->reflexo;
    }

    /**
     * Gets the sequencia property value. Score mínimo da sequência (`minColorSequenceScore`; só auditoria).
     * @return float|null
    */
    public function getSequencia(): ?float {
        return $this->sequencia;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeFloatValue('baseJanelaMs', $this->getBaseJanelaMs());
        $writer->writeFloatValue('corJanelaMs', $this->getCorJanelaMs());
        $writer->writeFloatValue('direcao', $this->getDirecao());
        $writer->writeFloatValue('minAmostrasJanela', $this->getMinAmostrasJanela());
        $writer->writeEnumValue('origem', $this->getOrigem());
        $writer->writeFloatValue('pontuacao', $this->getPontuacao());
        $writer->writeFloatValue('reflexo', $this->getReflexo());
        $writer->writeFloatValue('sequencia', $this->getSequencia());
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
     * Sets the baseJanelaMs property value. Janela de média da linha de base em ms (`baseJanelaMs`); nulo na tentativa de antes das janelas.
     * @param float|null $value Value to set for the baseJanelaMs property.
    */
    public function setBaseJanelaMs(?float $value): void {
        $this->baseJanelaMs = $value;
    }

    /**
     * Sets the corJanelaMs property value. Janela de média da cor em ms (`corJanelaMs`); nulo na tentativa de antes das janelas.
     * @param float|null $value Value to set for the corJanelaMs property.
    */
    public function setCorJanelaMs(?float $value): void {
        $this->corJanelaMs = $value;
    }

    /**
     * Sets the direcao property value. Direção mínima por cor (`minColorDirectionSimilarity`).
     * @param float|null $value Value to set for the direcao property.
    */
    public function setDirecao(?float $value): void {
        $this->direcao = $value;
    }

    /**
     * Sets the minAmostrasJanela property value. Quadros mínimos por janela (`minAmostrasJanela`); nulo na tentativa de antes das janelas.
     * @param float|null $value Value to set for the minAmostrasJanela property.
    */
    public function setMinAmostrasJanela(?float $value): void {
        $this->minAmostrasJanela = $value;
    }

    /**
     * Sets the origem property value. `gravadas`: limiares de luz gravados na tentativa (desde a decisão por contagem, com as janelas de média). `vigentes`: tentativa antiga, sem os limiares de luz em `liveness_result.limiares` (só spoof e identidade); valem as opções do motor de liveness em vigor no servidor.
     * @param CasoMetasDaLuzDto_origem|null $value Value to set for the origem property.
    */
    public function setOrigem(?CasoMetasDaLuzDto_origem $value): void {
        $this->origem = $value;
    }

    /**
     * Sets the pontuacao property value. Pontuação mínima por cor (`minStepScore`).
     * @param float|null $value Value to set for the pontuacao property.
    */
    public function setPontuacao(?float $value): void {
        $this->pontuacao = $value;
    }

    /**
     * Sets the reflexo property value. Reflexo mínimo por cor e médio da sequência (`minColorResponseMagnitude`).
     * @param float|null $value Value to set for the reflexo property.
    */
    public function setReflexo(?float $value): void {
        $this->reflexo = $value;
    }

    /**
     * Sets the sequencia property value. Score mínimo da sequência (`minColorSequenceScore`; só auditoria).
     * @param float|null $value Value to set for the sequencia property.
    */
    public function setSequencia(?float $value): void {
        $this->sequencia = $value;
    }

}
