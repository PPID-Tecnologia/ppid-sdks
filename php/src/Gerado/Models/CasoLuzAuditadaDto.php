<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CasoLuzAuditadaDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var float|null $casadas Cores aprovadas.
    */
    private ?float $casadas = null;
    
    /**
     * @var array<CasoCorAuditadaDto>|null $cores The cores property
    */
    private ?array $cores = null;
    
    /**
     * @var float|null $correlacao Correlação esperado × observado (−1 a 1).
    */
    private ?float $correlacao = null;
    
    /**
     * @var CasoLuzAuditadaDto_estado|null $estado The estado property
    */
    private ?CasoLuzAuditadaDto_estado $estado = null;
    
    /**
     * @var array<CasoLuzAuditadaDto_falhas>|null $falhas Critérios da sequência que reprovaram (vazio fora de `failed` e `parcial`). Desde a decisão por contagem só `cores`; `score` e `reflexo` ficam em tentativa antiga.
    */
    private ?array $falhas = null;
    
    /**
     * @var float|null $magnitude The magnitude property
    */
    private ?float $magnitude = null;
    
    /**
     * @var float|null $metaMagnitude Magnitude média mínima.
    */
    private ?float $metaMagnitude = null;
    
    /**
     * @var CasoMetasDaLuzDto|null $metas Metas de cada critério da luz e de onde vieram.
    */
    private ?CasoMetasDaLuzDto $metas = null;
    
    /**
     * @var float|null $metaScore Score mínimo da sequência.
    */
    private ?float $metaScore = null;
    
    /**
     * @var float|null $minimoCores Mínimo de cores aprovadas para a luz passar (dois terços, arredondado para cima).
    */
    private ?float $minimoCores = null;
    
    /**
     * @var bool|null $passou The passou property
    */
    private ?bool $passou = null;
    
    /**
     * @var float|null $score The score property
    */
    private ?float $score = null;
    
    /**
     * @var float|null $total Cores sorteadas.
    */
    private ?float $total = null;
    
    /**
     * Instantiates a new CasoLuzAuditadaDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoLuzAuditadaDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoLuzAuditadaDto {
        return new CasoLuzAuditadaDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the casadas property value. Cores aprovadas.
     * @return float|null
    */
    public function getCasadas(): ?float {
        return $this->casadas;
    }

    /**
     * Gets the cores property value. The cores property
     * @return array<CasoCorAuditadaDto>|null
    */
    public function getCores(): ?array {
        return $this->cores;
    }

    /**
     * Gets the correlacao property value. Correlação esperado × observado (−1 a 1).
     * @return float|null
    */
    public function getCorrelacao(): ?float {
        return $this->correlacao;
    }

    /**
     * Gets the estado property value. The estado property
     * @return CasoLuzAuditadaDto_estado|null
    */
    public function getEstado(): ?CasoLuzAuditadaDto_estado {
        return $this->estado;
    }

    /**
     * Gets the falhas property value. Critérios da sequência que reprovaram (vazio fora de `failed` e `parcial`). Desde a decisão por contagem só `cores`; `score` e `reflexo` ficam em tentativa antiga.
     * @return array<CasoLuzAuditadaDto_falhas>|null
    */
    public function getFalhas(): ?array {
        return $this->falhas;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'casadas' => fn(ParseNode $n) => $o->setCasadas($n->getFloatValue()),
            'cores' => fn(ParseNode $n) => $o->setCores($n->getCollectionOfObjectValues([CasoCorAuditadaDto::class, 'createFromDiscriminatorValue'])),
            'correlacao' => fn(ParseNode $n) => $o->setCorrelacao($n->getFloatValue()),
            'estado' => fn(ParseNode $n) => $o->setEstado($n->getEnumValue(CasoLuzAuditadaDto_estado::class)),
            'falhas' => fn(ParseNode $n) => $o->setFalhas($n->getCollectionOfEnumValues(CasoLuzAuditadaDto_falhas::class)),
            'magnitude' => fn(ParseNode $n) => $o->setMagnitude($n->getFloatValue()),
            'metaMagnitude' => fn(ParseNode $n) => $o->setMetaMagnitude($n->getFloatValue()),
            'metas' => fn(ParseNode $n) => $o->setMetas($n->getObjectValue([CasoMetasDaLuzDto::class, 'createFromDiscriminatorValue'])),
            'metaScore' => fn(ParseNode $n) => $o->setMetaScore($n->getFloatValue()),
            'minimoCores' => fn(ParseNode $n) => $o->setMinimoCores($n->getFloatValue()),
            'passou' => fn(ParseNode $n) => $o->setPassou($n->getBooleanValue()),
            'score' => fn(ParseNode $n) => $o->setScore($n->getFloatValue()),
            'total' => fn(ParseNode $n) => $o->setTotal($n->getFloatValue()),
        ];
    }

    /**
     * Gets the magnitude property value. The magnitude property
     * @return float|null
    */
    public function getMagnitude(): ?float {
        return $this->magnitude;
    }

    /**
     * Gets the metaMagnitude property value. Magnitude média mínima.
     * @return float|null
    */
    public function getMetaMagnitude(): ?float {
        return $this->metaMagnitude;
    }

    /**
     * Gets the metas property value. Metas de cada critério da luz e de onde vieram.
     * @return CasoMetasDaLuzDto|null
    */
    public function getMetas(): ?CasoMetasDaLuzDto {
        return $this->metas;
    }

    /**
     * Gets the metaScore property value. Score mínimo da sequência.
     * @return float|null
    */
    public function getMetaScore(): ?float {
        return $this->metaScore;
    }

    /**
     * Gets the minimoCores property value. Mínimo de cores aprovadas para a luz passar (dois terços, arredondado para cima).
     * @return float|null
    */
    public function getMinimoCores(): ?float {
        return $this->minimoCores;
    }

    /**
     * Gets the passou property value. The passou property
     * @return bool|null
    */
    public function getPassou(): ?bool {
        return $this->passou;
    }

    /**
     * Gets the score property value. The score property
     * @return float|null
    */
    public function getScore(): ?float {
        return $this->score;
    }

    /**
     * Gets the total property value. Cores sorteadas.
     * @return float|null
    */
    public function getTotal(): ?float {
        return $this->total;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeFloatValue('casadas', $this->getCasadas());
        $writer->writeCollectionOfObjectValues('cores', $this->getCores());
        $writer->writeFloatValue('correlacao', $this->getCorrelacao());
        $writer->writeEnumValue('estado', $this->getEstado());
        $writer->writeCollectionOfEnumValues('falhas', $this->getFalhas());
        $writer->writeFloatValue('magnitude', $this->getMagnitude());
        $writer->writeFloatValue('metaMagnitude', $this->getMetaMagnitude());
        $writer->writeObjectValue('metas', $this->getMetas());
        $writer->writeFloatValue('metaScore', $this->getMetaScore());
        $writer->writeFloatValue('minimoCores', $this->getMinimoCores());
        $writer->writeBooleanValue('passou', $this->getPassou());
        $writer->writeFloatValue('score', $this->getScore());
        $writer->writeFloatValue('total', $this->getTotal());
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
     * Sets the casadas property value. Cores aprovadas.
     * @param float|null $value Value to set for the casadas property.
    */
    public function setCasadas(?float $value): void {
        $this->casadas = $value;
    }

    /**
     * Sets the cores property value. The cores property
     * @param array<CasoCorAuditadaDto>|null $value Value to set for the cores property.
    */
    public function setCores(?array $value): void {
        $this->cores = $value;
    }

    /**
     * Sets the correlacao property value. Correlação esperado × observado (−1 a 1).
     * @param float|null $value Value to set for the correlacao property.
    */
    public function setCorrelacao(?float $value): void {
        $this->correlacao = $value;
    }

    /**
     * Sets the estado property value. The estado property
     * @param CasoLuzAuditadaDto_estado|null $value Value to set for the estado property.
    */
    public function setEstado(?CasoLuzAuditadaDto_estado $value): void {
        $this->estado = $value;
    }

    /**
     * Sets the falhas property value. Critérios da sequência que reprovaram (vazio fora de `failed` e `parcial`). Desde a decisão por contagem só `cores`; `score` e `reflexo` ficam em tentativa antiga.
     * @param array<CasoLuzAuditadaDto_falhas>|null $value Value to set for the falhas property.
    */
    public function setFalhas(?array $value): void {
        $this->falhas = $value;
    }

    /**
     * Sets the magnitude property value. The magnitude property
     * @param float|null $value Value to set for the magnitude property.
    */
    public function setMagnitude(?float $value): void {
        $this->magnitude = $value;
    }

    /**
     * Sets the metaMagnitude property value. Magnitude média mínima.
     * @param float|null $value Value to set for the metaMagnitude property.
    */
    public function setMetaMagnitude(?float $value): void {
        $this->metaMagnitude = $value;
    }

    /**
     * Sets the metas property value. Metas de cada critério da luz e de onde vieram.
     * @param CasoMetasDaLuzDto|null $value Value to set for the metas property.
    */
    public function setMetas(?CasoMetasDaLuzDto $value): void {
        $this->metas = $value;
    }

    /**
     * Sets the metaScore property value. Score mínimo da sequência.
     * @param float|null $value Value to set for the metaScore property.
    */
    public function setMetaScore(?float $value): void {
        $this->metaScore = $value;
    }

    /**
     * Sets the minimoCores property value. Mínimo de cores aprovadas para a luz passar (dois terços, arredondado para cima).
     * @param float|null $value Value to set for the minimoCores property.
    */
    public function setMinimoCores(?float $value): void {
        $this->minimoCores = $value;
    }

    /**
     * Sets the passou property value. The passou property
     * @param bool|null $value Value to set for the passou property.
    */
    public function setPassou(?bool $value): void {
        $this->passou = $value;
    }

    /**
     * Sets the score property value. The score property
     * @param float|null $value Value to set for the score property.
    */
    public function setScore(?float $value): void {
        $this->score = $value;
    }

    /**
     * Sets the total property value. Cores sorteadas.
     * @param float|null $value Value to set for the total property.
    */
    public function setTotal(?float $value): void {
        $this->total = $value;
    }

}
