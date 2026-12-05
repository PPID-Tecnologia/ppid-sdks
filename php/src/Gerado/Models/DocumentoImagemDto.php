<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class DocumentoImagemDto implements AdditionalDataHolder, Parsable 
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
     * @var string|null $expiraEm Fim da validade da URL, nunca depois do prazo de descarte; junto de `url`.
    */
    private ?string $expiraEm = null;
    
    /**
     * @var bool|null $indisponivel Verdadeiro se a imagem não pôde ser servida (descarte falho, quarentena, sem registro ou vencida).
    */
    private ?bool $indisponivel = null;
    
    /**
     * @var DocumentoImagemDto_motivo|null $motivo Só com `indisponivel`: descarte que falhou, imagem sem registro, prazo de descarte vencido ou imagem em quarentena (nunca servida).
    */
    private ?DocumentoImagemDto_motivo $motivo = null;
    
    /**
     * @var float|null $ordem Posição a partir de 1 dentro do tipo (a ordem dos arquivos do envio).
    */
    private ?float $ordem = null;
    
    /**
     * @var string|null $sha256 SHA-256 dos bytes da imagem, hexadecimal minúsculo.
    */
    private ?string $sha256 = null;
    
    /**
     * @var DocumentoImagemDto_tipo|null $tipo Imagem enviada ou recorte do rosto do documento.
    */
    private ?DocumentoImagemDto_tipo $tipo = null;
    
    /**
     * @var string|null $tipoMidia Tipo de mídia gravado: a imagem enviada pode ser PDF (o recorte é sempre JPEG).
    */
    private ?string $tipoMidia = null;
    
    /**
     * @var string|null $url URL assinada de curta duração; só com a imagem disponível.
    */
    private ?string $url = null;
    
    /**
     * @var string|null $vencidaEm Prazo de descarte já vencido, com a imagem ainda não apagada: sem URL.
    */
    private ?string $vencidaEm = null;
    
    /**
     * Instantiates a new DocumentoImagemDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return DocumentoImagemDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): DocumentoImagemDto {
        return new DocumentoImagemDto();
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
     * Gets the expiraEm property value. Fim da validade da URL, nunca depois do prazo de descarte; junto de `url`.
     * @return string|null
    */
    public function getExpiraEm(): ?string {
        return $this->expiraEm;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'descartadaEm' => fn(ParseNode $n) => $o->setDescartadaEm($n->getStringValue()),
            'expiraEm' => fn(ParseNode $n) => $o->setExpiraEm($n->getStringValue()),
            'indisponivel' => fn(ParseNode $n) => $o->setIndisponivel($n->getBooleanValue()),
            'motivo' => fn(ParseNode $n) => $o->setMotivo($n->getEnumValue(DocumentoImagemDto_motivo::class)),
            'ordem' => fn(ParseNode $n) => $o->setOrdem($n->getFloatValue()),
            'sha256' => fn(ParseNode $n) => $o->setSha256($n->getStringValue()),
            'tipo' => fn(ParseNode $n) => $o->setTipo($n->getEnumValue(DocumentoImagemDto_tipo::class)),
            'tipoMidia' => fn(ParseNode $n) => $o->setTipoMidia($n->getStringValue()),
            'url' => fn(ParseNode $n) => $o->setUrl($n->getStringValue()),
            'vencidaEm' => fn(ParseNode $n) => $o->setVencidaEm($n->getStringValue()),
        ];
    }

    /**
     * Gets the indisponivel property value. Verdadeiro se a imagem não pôde ser servida (descarte falho, quarentena, sem registro ou vencida).
     * @return bool|null
    */
    public function getIndisponivel(): ?bool {
        return $this->indisponivel;
    }

    /**
     * Gets the motivo property value. Só com `indisponivel`: descarte que falhou, imagem sem registro, prazo de descarte vencido ou imagem em quarentena (nunca servida).
     * @return DocumentoImagemDto_motivo|null
    */
    public function getMotivo(): ?DocumentoImagemDto_motivo {
        return $this->motivo;
    }

    /**
     * Gets the ordem property value. Posição a partir de 1 dentro do tipo (a ordem dos arquivos do envio).
     * @return float|null
    */
    public function getOrdem(): ?float {
        return $this->ordem;
    }

    /**
     * Gets the sha256 property value. SHA-256 dos bytes da imagem, hexadecimal minúsculo.
     * @return string|null
    */
    public function getSha256(): ?string {
        return $this->sha256;
    }

    /**
     * Gets the tipo property value. Imagem enviada ou recorte do rosto do documento.
     * @return DocumentoImagemDto_tipo|null
    */
    public function getTipo(): ?DocumentoImagemDto_tipo {
        return $this->tipo;
    }

    /**
     * Gets the tipoMidia property value. Tipo de mídia gravado: a imagem enviada pode ser PDF (o recorte é sempre JPEG).
     * @return string|null
    */
    public function getTipoMidia(): ?string {
        return $this->tipoMidia;
    }

    /**
     * Gets the url property value. URL assinada de curta duração; só com a imagem disponível.
     * @return string|null
    */
    public function getUrl(): ?string {
        return $this->url;
    }

    /**
     * Gets the vencidaEm property value. Prazo de descarte já vencido, com a imagem ainda não apagada: sem URL.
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
        $writer->writeStringValue('expiraEm', $this->getExpiraEm());
        $writer->writeBooleanValue('indisponivel', $this->getIndisponivel());
        $writer->writeEnumValue('motivo', $this->getMotivo());
        $writer->writeFloatValue('ordem', $this->getOrdem());
        $writer->writeStringValue('sha256', $this->getSha256());
        $writer->writeEnumValue('tipo', $this->getTipo());
        $writer->writeStringValue('tipoMidia', $this->getTipoMidia());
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
     * Sets the expiraEm property value. Fim da validade da URL, nunca depois do prazo de descarte; junto de `url`.
     * @param string|null $value Value to set for the expiraEm property.
    */
    public function setExpiraEm(?string $value): void {
        $this->expiraEm = $value;
    }

    /**
     * Sets the indisponivel property value. Verdadeiro se a imagem não pôde ser servida (descarte falho, quarentena, sem registro ou vencida).
     * @param bool|null $value Value to set for the indisponivel property.
    */
    public function setIndisponivel(?bool $value): void {
        $this->indisponivel = $value;
    }

    /**
     * Sets the motivo property value. Só com `indisponivel`: descarte que falhou, imagem sem registro, prazo de descarte vencido ou imagem em quarentena (nunca servida).
     * @param DocumentoImagemDto_motivo|null $value Value to set for the motivo property.
    */
    public function setMotivo(?DocumentoImagemDto_motivo $value): void {
        $this->motivo = $value;
    }

    /**
     * Sets the ordem property value. Posição a partir de 1 dentro do tipo (a ordem dos arquivos do envio).
     * @param float|null $value Value to set for the ordem property.
    */
    public function setOrdem(?float $value): void {
        $this->ordem = $value;
    }

    /**
     * Sets the sha256 property value. SHA-256 dos bytes da imagem, hexadecimal minúsculo.
     * @param string|null $value Value to set for the sha256 property.
    */
    public function setSha256(?string $value): void {
        $this->sha256 = $value;
    }

    /**
     * Sets the tipo property value. Imagem enviada ou recorte do rosto do documento.
     * @param DocumentoImagemDto_tipo|null $value Value to set for the tipo property.
    */
    public function setTipo(?DocumentoImagemDto_tipo $value): void {
        $this->tipo = $value;
    }

    /**
     * Sets the tipoMidia property value. Tipo de mídia gravado: a imagem enviada pode ser PDF (o recorte é sempre JPEG).
     * @param string|null $value Value to set for the tipoMidia property.
    */
    public function setTipoMidia(?string $value): void {
        $this->tipoMidia = $value;
    }

    /**
     * Sets the url property value. URL assinada de curta duração; só com a imagem disponível.
     * @param string|null $value Value to set for the url property.
    */
    public function setUrl(?string $value): void {
        $this->url = $value;
    }

    /**
     * Sets the vencidaEm property value. Prazo de descarte já vencido, com a imagem ainda não apagada: sem URL.
     * @param string|null $value Value to set for the vencidaEm property.
    */
    public function setVencidaEm(?string $value): void {
        $this->vencidaEm = $value;
    }

}
