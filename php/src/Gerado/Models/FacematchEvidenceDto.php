<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class FacematchEvidenceDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $descartadaEm Instante do descarte; só se descartada.
    */
    private ?string $descartadaEm = null;
    
    /**
     * @var bool|null $disponivel The disponivel property
    */
    private ?bool $disponivel = null;
    
    /**
     * @var FacematchEvidenceDto_motivo|null $motivo Só com `disponivel: false`.
    */
    private ?FacematchEvidenceDto_motivo $motivo = null;
    
    /**
     * @var string|null $sha256 SHA-256 dos bytes da imagem, hexadecimal minúsculo; presente enquanto a evidência tem registro.
    */
    private ?string $sha256 = null;
    
    /**
     * @var FacematchEvidenceDto_tipo|null $tipo The tipo property
    */
    private ?FacematchEvidenceDto_tipo $tipo = null;
    
    /**
     * @var string|null $url URL assinada de curta duração; só com `disponivel: true`.
    */
    private ?string $url = null;
    
    /**
     * @var string|null $vencidaEm Prazo de descarte já vencido, com a imagem ainda não apagada; junto de `motivo: vencida`.
    */
    private ?string $vencidaEm = null;
    
    /**
     * Instantiates a new FacematchEvidenceDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return FacematchEvidenceDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): FacematchEvidenceDto {
        return new FacematchEvidenceDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the descartadaEm property value. Instante do descarte; só se descartada.
     * @return string|null
    */
    public function getDescartadaEm(): ?string {
        return $this->descartadaEm;
    }

    /**
     * Gets the disponivel property value. The disponivel property
     * @return bool|null
    */
    public function getDisponivel(): ?bool {
        return $this->disponivel;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'descartadaEm' => fn(ParseNode $n) => $o->setDescartadaEm($n->getStringValue()),
            'disponivel' => fn(ParseNode $n) => $o->setDisponivel($n->getBooleanValue()),
            'motivo' => fn(ParseNode $n) => $o->setMotivo($n->getEnumValue(FacematchEvidenceDto_motivo::class)),
            'sha256' => fn(ParseNode $n) => $o->setSha256($n->getStringValue()),
            'tipo' => fn(ParseNode $n) => $o->setTipo($n->getEnumValue(FacematchEvidenceDto_tipo::class)),
            'url' => fn(ParseNode $n) => $o->setUrl($n->getStringValue()),
            'vencidaEm' => fn(ParseNode $n) => $o->setVencidaEm($n->getStringValue()),
        ];
    }

    /**
     * Gets the motivo property value. Só com `disponivel: false`.
     * @return FacematchEvidenceDto_motivo|null
    */
    public function getMotivo(): ?FacematchEvidenceDto_motivo {
        return $this->motivo;
    }

    /**
     * Gets the sha256 property value. SHA-256 dos bytes da imagem, hexadecimal minúsculo; presente enquanto a evidência tem registro.
     * @return string|null
    */
    public function getSha256(): ?string {
        return $this->sha256;
    }

    /**
     * Gets the tipo property value. The tipo property
     * @return FacematchEvidenceDto_tipo|null
    */
    public function getTipo(): ?FacematchEvidenceDto_tipo {
        return $this->tipo;
    }

    /**
     * Gets the url property value. URL assinada de curta duração; só com `disponivel: true`.
     * @return string|null
    */
    public function getUrl(): ?string {
        return $this->url;
    }

    /**
     * Gets the vencidaEm property value. Prazo de descarte já vencido, com a imagem ainda não apagada; junto de `motivo: vencida`.
     * @return string|null
    */
    public function getVencidaEm(): ?string {
        return $this->vencidaEm;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('descartadaEm', $this->getDescartadaEm());
        $writer->writeBooleanValue('disponivel', $this->getDisponivel());
        $writer->writeEnumValue('motivo', $this->getMotivo());
        $writer->writeStringValue('sha256', $this->getSha256());
        $writer->writeEnumValue('tipo', $this->getTipo());
        $writer->writeStringValue('url', $this->getUrl());
        $writer->writeStringValue('vencidaEm', $this->getVencidaEm());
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
     * Sets the descartadaEm property value. Instante do descarte; só se descartada.
     * @param string|null $value Value to set for the descartadaEm property.
    */
    public function setDescartadaEm(?string $value): void {
        $this->descartadaEm = $value;
    }

    /**
     * Sets the disponivel property value. The disponivel property
     * @param bool|null $value Value to set for the disponivel property.
    */
    public function setDisponivel(?bool $value): void {
        $this->disponivel = $value;
    }

    /**
     * Sets the motivo property value. Só com `disponivel: false`.
     * @param FacematchEvidenceDto_motivo|null $value Value to set for the motivo property.
    */
    public function setMotivo(?FacematchEvidenceDto_motivo $value): void {
        $this->motivo = $value;
    }

    /**
     * Sets the sha256 property value. SHA-256 dos bytes da imagem, hexadecimal minúsculo; presente enquanto a evidência tem registro.
     * @param string|null $value Value to set for the sha256 property.
    */
    public function setSha256(?string $value): void {
        $this->sha256 = $value;
    }

    /**
     * Sets the tipo property value. The tipo property
     * @param FacematchEvidenceDto_tipo|null $value Value to set for the tipo property.
    */
    public function setTipo(?FacematchEvidenceDto_tipo $value): void {
        $this->tipo = $value;
    }

    /**
     * Sets the url property value. URL assinada de curta duração; só com `disponivel: true`.
     * @param string|null $value Value to set for the url property.
    */
    public function setUrl(?string $value): void {
        $this->url = $value;
    }

    /**
     * Sets the vencidaEm property value. Prazo de descarte já vencido, com a imagem ainda não apagada; junto de `motivo: vencida`.
     * @param string|null $value Value to set for the vencidaEm property.
    */
    public function setVencidaEm(?string $value): void {
        $this->vencidaEm = $value;
    }

}
