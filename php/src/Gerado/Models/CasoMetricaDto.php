<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CasoMetricaDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var bool|null $atingiu `null` sem valor ou sem meta.
    */
    private ?bool $atingiu = null;
    
    /**
     * @var CasoMetricaDto_chave|null $chave The chave property
    */
    private ?CasoMetricaDto_chave $chave = null;
    
    /**
     * @var float|null $duvidaDesde Só FaceMatch e validação facial na base governamental: o limite da reprovação do template; dele até a meta, zona de dúvida (vai à mesa).
    */
    private ?float $duvidaDesde = null;
    
    /**
     * @var float|null $meta Meta aplicada; `null` quando não foi gravada (ex.: documento anterior aos limiares do motor).
    */
    private ?float $meta = null;
    
    /**
     * @var CasoMetricaDto_sentido|null $sentido `minimo`: valor ≥ meta; `maximo`: valor ≤ meta.
    */
    private ?CasoMetricaDto_sentido $sentido = null;
    
    /**
     * @var CasoMetricaDto_unidade|null $unidade `fracao` (0 a 1), `px`, `pontuacao` (score ou foco) ou `quantidade` (amostras).
    */
    private ?CasoMetricaDto_unidade $unidade = null;
    
    /**
     * @var float|null $valor Valor medido; `null` se não medido.
    */
    private ?float $valor = null;
    
    /**
     * Instantiates a new CasoMetricaDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoMetricaDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoMetricaDto {
        return new CasoMetricaDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the atingiu property value. `null` sem valor ou sem meta.
     * @return bool|null
    */
    public function getAtingiu(): ?bool {
        return $this->atingiu;
    }

    /**
     * Gets the chave property value. The chave property
     * @return CasoMetricaDto_chave|null
    */
    public function getChave(): ?CasoMetricaDto_chave {
        return $this->chave;
    }

    /**
     * Gets the duvidaDesde property value. Só FaceMatch e validação facial na base governamental: o limite da reprovação do template; dele até a meta, zona de dúvida (vai à mesa).
     * @return float|null
    */
    public function getDuvidaDesde(): ?float {
        return $this->duvidaDesde;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'atingiu' => fn(ParseNode $n) => $o->setAtingiu($n->getBooleanValue()),
            'chave' => fn(ParseNode $n) => $o->setChave($n->getEnumValue(CasoMetricaDto_chave::class)),
            'duvidaDesde' => fn(ParseNode $n) => $o->setDuvidaDesde($n->getFloatValue()),
            'meta' => fn(ParseNode $n) => $o->setMeta($n->getFloatValue()),
            'sentido' => fn(ParseNode $n) => $o->setSentido($n->getEnumValue(CasoMetricaDto_sentido::class)),
            'unidade' => fn(ParseNode $n) => $o->setUnidade($n->getEnumValue(CasoMetricaDto_unidade::class)),
            'valor' => fn(ParseNode $n) => $o->setValor($n->getFloatValue()),
        ];
    }

    /**
     * Gets the meta property value. Meta aplicada; `null` quando não foi gravada (ex.: documento anterior aos limiares do motor).
     * @return float|null
    */
    public function getMeta(): ?float {
        return $this->meta;
    }

    /**
     * Gets the sentido property value. `minimo`: valor ≥ meta; `maximo`: valor ≤ meta.
     * @return CasoMetricaDto_sentido|null
    */
    public function getSentido(): ?CasoMetricaDto_sentido {
        return $this->sentido;
    }

    /**
     * Gets the unidade property value. `fracao` (0 a 1), `px`, `pontuacao` (score ou foco) ou `quantidade` (amostras).
     * @return CasoMetricaDto_unidade|null
    */
    public function getUnidade(): ?CasoMetricaDto_unidade {
        return $this->unidade;
    }

    /**
     * Gets the valor property value. Valor medido; `null` se não medido.
     * @return float|null
    */
    public function getValor(): ?float {
        return $this->valor;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeBooleanValue('atingiu', $this->getAtingiu());
        $writer->writeEnumValue('chave', $this->getChave());
        $writer->writeFloatValue('duvidaDesde', $this->getDuvidaDesde());
        $writer->writeFloatValue('meta', $this->getMeta());
        $writer->writeEnumValue('sentido', $this->getSentido());
        $writer->writeEnumValue('unidade', $this->getUnidade());
        $writer->writeFloatValue('valor', $this->getValor());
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
     * Sets the atingiu property value. `null` sem valor ou sem meta.
     * @param bool|null $value Value to set for the atingiu property.
    */
    public function setAtingiu(?bool $value): void {
        $this->atingiu = $value;
    }

    /**
     * Sets the chave property value. The chave property
     * @param CasoMetricaDto_chave|null $value Value to set for the chave property.
    */
    public function setChave(?CasoMetricaDto_chave $value): void {
        $this->chave = $value;
    }

    /**
     * Sets the duvidaDesde property value. Só FaceMatch e validação facial na base governamental: o limite da reprovação do template; dele até a meta, zona de dúvida (vai à mesa).
     * @param float|null $value Value to set for the duvidaDesde property.
    */
    public function setDuvidaDesde(?float $value): void {
        $this->duvidaDesde = $value;
    }

    /**
     * Sets the meta property value. Meta aplicada; `null` quando não foi gravada (ex.: documento anterior aos limiares do motor).
     * @param float|null $value Value to set for the meta property.
    */
    public function setMeta(?float $value): void {
        $this->meta = $value;
    }

    /**
     * Sets the sentido property value. `minimo`: valor ≥ meta; `maximo`: valor ≤ meta.
     * @param CasoMetricaDto_sentido|null $value Value to set for the sentido property.
    */
    public function setSentido(?CasoMetricaDto_sentido $value): void {
        $this->sentido = $value;
    }

    /**
     * Sets the unidade property value. `fracao` (0 a 1), `px`, `pontuacao` (score ou foco) ou `quantidade` (amostras).
     * @param CasoMetricaDto_unidade|null $value Value to set for the unidade property.
    */
    public function setUnidade(?CasoMetricaDto_unidade $value): void {
        $this->unidade = $value;
    }

    /**
     * Sets the valor property value. Valor medido; `null` se não medido.
     * @param float|null $value Value to set for the valor property.
    */
    public function setValor(?float $value): void {
        $this->valor = $value;
    }

}
