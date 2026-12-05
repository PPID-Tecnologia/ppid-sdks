<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CasoCorAuditadaDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $cor Cor da paleta do motor de liveness.
    */
    private ?string $cor = null;
    
    /**
     * @var float|null $direcao Semelhança da direção de cor observada com a esperada.
    */
    private ?float $direcao = null;
    
    /**
     * @var array<CasoCorAuditadaDto_falhas>|null $falhas Critérios abaixo da meta (vazio na cor aprovada). `pixels` (poucos pixels de pele) só por exclusão: o motor não grava a contagem, então só aparece com a cor reprovada e direção, reflexo e pontuação atingidos.
    */
    private ?array $falhas = null;
    
    /**
     * @var float|null $meta Pontuação mínima por cor do motor de liveness.
    */
    private ?float $meta = null;
    
    /**
     * @var float|null $ordem Posição na sequência sorteada.
    */
    private ?float $ordem = null;
    
    /**
     * @var bool|null $passou The passou property
    */
    private ?bool $passou = null;
    
    /**
     * @var float|null $pontuacao Pontuação da cor (0 a 1).
    */
    private ?float $pontuacao = null;
    
    /**
     * @var CasoCorAuditadaDto_quadro|null $quadro Quadro guardado da cor.
    */
    private ?CasoCorAuditadaDto_quadro $quadro = null;
    
    /**
     * @var float|null $resposta Magnitude da resposta da pele à cor.
    */
    private ?float $resposta = null;
    
    /**
     * Instantiates a new CasoCorAuditadaDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoCorAuditadaDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoCorAuditadaDto {
        return new CasoCorAuditadaDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the cor property value. Cor da paleta do motor de liveness.
     * @return string|null
    */
    public function getCor(): ?string {
        return $this->cor;
    }

    /**
     * Gets the direcao property value. Semelhança da direção de cor observada com a esperada.
     * @return float|null
    */
    public function getDirecao(): ?float {
        return $this->direcao;
    }

    /**
     * Gets the falhas property value. Critérios abaixo da meta (vazio na cor aprovada). `pixels` (poucos pixels de pele) só por exclusão: o motor não grava a contagem, então só aparece com a cor reprovada e direção, reflexo e pontuação atingidos.
     * @return array<CasoCorAuditadaDto_falhas>|null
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
            'cor' => fn(ParseNode $n) => $o->setCor($n->getStringValue()),
            'direcao' => fn(ParseNode $n) => $o->setDirecao($n->getFloatValue()),
            'falhas' => fn(ParseNode $n) => $o->setFalhas($n->getCollectionOfEnumValues(CasoCorAuditadaDto_falhas::class)),
            'meta' => fn(ParseNode $n) => $o->setMeta($n->getFloatValue()),
            'ordem' => fn(ParseNode $n) => $o->setOrdem($n->getFloatValue()),
            'passou' => fn(ParseNode $n) => $o->setPassou($n->getBooleanValue()),
            'pontuacao' => fn(ParseNode $n) => $o->setPontuacao($n->getFloatValue()),
            'quadro' => fn(ParseNode $n) => $o->setQuadro($n->getObjectValue([CasoCorAuditadaDto_quadro::class, 'createFromDiscriminatorValue'])),
            'resposta' => fn(ParseNode $n) => $o->setResposta($n->getFloatValue()),
        ];
    }

    /**
     * Gets the meta property value. Pontuação mínima por cor do motor de liveness.
     * @return float|null
    */
    public function getMeta(): ?float {
        return $this->meta;
    }

    /**
     * Gets the ordem property value. Posição na sequência sorteada.
     * @return float|null
    */
    public function getOrdem(): ?float {
        return $this->ordem;
    }

    /**
     * Gets the passou property value. The passou property
     * @return bool|null
    */
    public function getPassou(): ?bool {
        return $this->passou;
    }

    /**
     * Gets the pontuacao property value. Pontuação da cor (0 a 1).
     * @return float|null
    */
    public function getPontuacao(): ?float {
        return $this->pontuacao;
    }

    /**
     * Gets the quadro property value. Quadro guardado da cor.
     * @return CasoCorAuditadaDto_quadro|null
    */
    public function getQuadro(): ?CasoCorAuditadaDto_quadro {
        return $this->quadro;
    }

    /**
     * Gets the resposta property value. Magnitude da resposta da pele à cor.
     * @return float|null
    */
    public function getResposta(): ?float {
        return $this->resposta;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('cor', $this->getCor());
        $writer->writeFloatValue('direcao', $this->getDirecao());
        $writer->writeCollectionOfEnumValues('falhas', $this->getFalhas());
        $writer->writeFloatValue('meta', $this->getMeta());
        $writer->writeFloatValue('ordem', $this->getOrdem());
        $writer->writeBooleanValue('passou', $this->getPassou());
        $writer->writeFloatValue('pontuacao', $this->getPontuacao());
        $writer->writeObjectValue('quadro', $this->getQuadro());
        $writer->writeFloatValue('resposta', $this->getResposta());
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
     * Sets the cor property value. Cor da paleta do motor de liveness.
     * @param string|null $value Value to set for the cor property.
    */
    public function setCor(?string $value): void {
        $this->cor = $value;
    }

    /**
     * Sets the direcao property value. Semelhança da direção de cor observada com a esperada.
     * @param float|null $value Value to set for the direcao property.
    */
    public function setDirecao(?float $value): void {
        $this->direcao = $value;
    }

    /**
     * Sets the falhas property value. Critérios abaixo da meta (vazio na cor aprovada). `pixels` (poucos pixels de pele) só por exclusão: o motor não grava a contagem, então só aparece com a cor reprovada e direção, reflexo e pontuação atingidos.
     * @param array<CasoCorAuditadaDto_falhas>|null $value Value to set for the falhas property.
    */
    public function setFalhas(?array $value): void {
        $this->falhas = $value;
    }

    /**
     * Sets the meta property value. Pontuação mínima por cor do motor de liveness.
     * @param float|null $value Value to set for the meta property.
    */
    public function setMeta(?float $value): void {
        $this->meta = $value;
    }

    /**
     * Sets the ordem property value. Posição na sequência sorteada.
     * @param float|null $value Value to set for the ordem property.
    */
    public function setOrdem(?float $value): void {
        $this->ordem = $value;
    }

    /**
     * Sets the passou property value. The passou property
     * @param bool|null $value Value to set for the passou property.
    */
    public function setPassou(?bool $value): void {
        $this->passou = $value;
    }

    /**
     * Sets the pontuacao property value. Pontuação da cor (0 a 1).
     * @param float|null $value Value to set for the pontuacao property.
    */
    public function setPontuacao(?float $value): void {
        $this->pontuacao = $value;
    }

    /**
     * Sets the quadro property value. Quadro guardado da cor.
     * @param CasoCorAuditadaDto_quadro|null $value Value to set for the quadro property.
    */
    public function setQuadro(?CasoCorAuditadaDto_quadro $value): void {
        $this->quadro = $value;
    }

    /**
     * Sets the resposta property value. Magnitude da resposta da pele à cor.
     * @param float|null $value Value to set for the resposta property.
    */
    public function setResposta(?float $value): void {
        $this->resposta = $value;
    }

}
