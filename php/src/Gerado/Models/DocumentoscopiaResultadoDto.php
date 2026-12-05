<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class DocumentoscopiaResultadoDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var DocumentoscopiaResultadoDto_adicionais|null $adicionais Cada adicional pedido: respondido com o resultado na forma do adicional, ou indisponível.
    */
    private ?DocumentoscopiaResultadoDto_adicionais $adicionais = null;
    
    /**
     * @var array<DocumentoscopiaResultadoDto_alertas>|null $alertas The alertas property
    */
    private ?array $alertas = null;
    
    /**
     * @var DocumentoscopiaResultadoDto_baseOficial|null $baseOficial The baseOficial property
    */
    private ?DocumentoscopiaResultadoDto_baseOficial $baseOficial = null;
    
    /**
     * @var string|null $concluidoEm The concluidoEm property
    */
    private ?string $concluidoEm = null;
    
    /**
     * @var DocumentoscopiaResultadoDto_conferencia|null $conferencia Resultado por campo enviado em `conferir`.
    */
    private ?DocumentoscopiaResultadoDto_conferencia $conferencia = null;
    
    /**
     * @var string|null $criadoEm The criadoEm property
    */
    private ?string $criadoEm = null;
    
    /**
     * @var DocumentoscopiaResultadoDto_dados|null $dados Campos extraídos do documento (caminhos do catálogo do Documento).
    */
    private ?DocumentoscopiaResultadoDto_dados $dados = null;
    
    /**
     * @var string|null $descartadoEm Prazo de descarte vencido: dados de pessoa não saem mais.
    */
    private ?string $descartadoEm = null;
    
    /**
     * @var DocumentoscopiaResultadoDto_desfecho|null $desfecho The desfecho property
    */
    private ?DocumentoscopiaResultadoDto_desfecho $desfecho = null;
    
    /**
     * @var DocumentoscopiaResultadoDto_documento|null $documento The documento property
    */
    private ?DocumentoscopiaResultadoDto_documento $documento = null;
    
    /**
     * @var DocumentoscopiaResultadoDto_estado|null $estado The estado property
    */
    private ?DocumentoscopiaResultadoDto_estado $estado = null;
    
    /**
     * @var string|null $id The id property
    */
    private ?string $id = null;
    
    /**
     * @var DocumentoscopiaResultadoDto_risco|null $risco The risco property
    */
    private ?DocumentoscopiaResultadoDto_risco $risco = null;
    
    /**
     * Instantiates a new DocumentoscopiaResultadoDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return DocumentoscopiaResultadoDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): DocumentoscopiaResultadoDto {
        return new DocumentoscopiaResultadoDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the adicionais property value. Cada adicional pedido: respondido com o resultado na forma do adicional, ou indisponível.
     * @return DocumentoscopiaResultadoDto_adicionais|null
    */
    public function getAdicionais(): ?DocumentoscopiaResultadoDto_adicionais {
        return $this->adicionais;
    }

    /**
     * Gets the alertas property value. The alertas property
     * @return array<DocumentoscopiaResultadoDto_alertas>|null
    */
    public function getAlertas(): ?array {
        return $this->alertas;
    }

    /**
     * Gets the baseOficial property value. The baseOficial property
     * @return DocumentoscopiaResultadoDto_baseOficial|null
    */
    public function getBaseOficial(): ?DocumentoscopiaResultadoDto_baseOficial {
        return $this->baseOficial;
    }

    /**
     * Gets the concluidoEm property value. The concluidoEm property
     * @return string|null
    */
    public function getConcluidoEm(): ?string {
        return $this->concluidoEm;
    }

    /**
     * Gets the conferencia property value. Resultado por campo enviado em `conferir`.
     * @return DocumentoscopiaResultadoDto_conferencia|null
    */
    public function getConferencia(): ?DocumentoscopiaResultadoDto_conferencia {
        return $this->conferencia;
    }

    /**
     * Gets the criadoEm property value. The criadoEm property
     * @return string|null
    */
    public function getCriadoEm(): ?string {
        return $this->criadoEm;
    }

    /**
     * Gets the dados property value. Campos extraídos do documento (caminhos do catálogo do Documento).
     * @return DocumentoscopiaResultadoDto_dados|null
    */
    public function getDados(): ?DocumentoscopiaResultadoDto_dados {
        return $this->dados;
    }

    /**
     * Gets the descartadoEm property value. Prazo de descarte vencido: dados de pessoa não saem mais.
     * @return string|null
    */
    public function getDescartadoEm(): ?string {
        return $this->descartadoEm;
    }

    /**
     * Gets the desfecho property value. The desfecho property
     * @return DocumentoscopiaResultadoDto_desfecho|null
    */
    public function getDesfecho(): ?DocumentoscopiaResultadoDto_desfecho {
        return $this->desfecho;
    }

    /**
     * Gets the documento property value. The documento property
     * @return DocumentoscopiaResultadoDto_documento|null
    */
    public function getDocumento(): ?DocumentoscopiaResultadoDto_documento {
        return $this->documento;
    }

    /**
     * Gets the estado property value. The estado property
     * @return DocumentoscopiaResultadoDto_estado|null
    */
    public function getEstado(): ?DocumentoscopiaResultadoDto_estado {
        return $this->estado;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'adicionais' => fn(ParseNode $n) => $o->setAdicionais($n->getObjectValue([DocumentoscopiaResultadoDto_adicionais::class, 'createFromDiscriminatorValue'])),
            'alertas' => fn(ParseNode $n) => $o->setAlertas($n->getCollectionOfEnumValues(DocumentoscopiaResultadoDto_alertas::class)),
            'baseOficial' => fn(ParseNode $n) => $o->setBaseOficial($n->getObjectValue([DocumentoscopiaResultadoDto_baseOficial::class, 'createFromDiscriminatorValue'])),
            'concluidoEm' => fn(ParseNode $n) => $o->setConcluidoEm($n->getStringValue()),
            'conferencia' => fn(ParseNode $n) => $o->setConferencia($n->getObjectValue([DocumentoscopiaResultadoDto_conferencia::class, 'createFromDiscriminatorValue'])),
            'criadoEm' => fn(ParseNode $n) => $o->setCriadoEm($n->getStringValue()),
            'dados' => fn(ParseNode $n) => $o->setDados($n->getObjectValue([DocumentoscopiaResultadoDto_dados::class, 'createFromDiscriminatorValue'])),
            'descartadoEm' => fn(ParseNode $n) => $o->setDescartadoEm($n->getStringValue()),
            'desfecho' => fn(ParseNode $n) => $o->setDesfecho($n->getEnumValue(DocumentoscopiaResultadoDto_desfecho::class)),
            'documento' => fn(ParseNode $n) => $o->setDocumento($n->getObjectValue([DocumentoscopiaResultadoDto_documento::class, 'createFromDiscriminatorValue'])),
            'estado' => fn(ParseNode $n) => $o->setEstado($n->getEnumValue(DocumentoscopiaResultadoDto_estado::class)),
            'id' => fn(ParseNode $n) => $o->setId($n->getStringValue()),
            'risco' => fn(ParseNode $n) => $o->setRisco($n->getEnumValue(DocumentoscopiaResultadoDto_risco::class)),
        ];
    }

    /**
     * Gets the id property value. The id property
     * @return string|null
    */
    public function getId(): ?string {
        return $this->id;
    }

    /**
     * Gets the risco property value. The risco property
     * @return DocumentoscopiaResultadoDto_risco|null
    */
    public function getRisco(): ?DocumentoscopiaResultadoDto_risco {
        return $this->risco;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeObjectValue('adicionais', $this->getAdicionais());
        $writer->writeCollectionOfEnumValues('alertas', $this->getAlertas());
        $writer->writeObjectValue('baseOficial', $this->getBaseOficial());
        $writer->writeStringValue('concluidoEm', $this->getConcluidoEm());
        $writer->writeObjectValue('conferencia', $this->getConferencia());
        $writer->writeStringValue('criadoEm', $this->getCriadoEm());
        $writer->writeObjectValue('dados', $this->getDados());
        $writer->writeStringValue('descartadoEm', $this->getDescartadoEm());
        $writer->writeEnumValue('desfecho', $this->getDesfecho());
        $writer->writeObjectValue('documento', $this->getDocumento());
        $writer->writeEnumValue('estado', $this->getEstado());
        $writer->writeStringValue('id', $this->getId());
        $writer->writeEnumValue('risco', $this->getRisco());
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
     * Sets the adicionais property value. Cada adicional pedido: respondido com o resultado na forma do adicional, ou indisponível.
     * @param DocumentoscopiaResultadoDto_adicionais|null $value Value to set for the adicionais property.
    */
    public function setAdicionais(?DocumentoscopiaResultadoDto_adicionais $value): void {
        $this->adicionais = $value;
    }

    /**
     * Sets the alertas property value. The alertas property
     * @param array<DocumentoscopiaResultadoDto_alertas>|null $value Value to set for the alertas property.
    */
    public function setAlertas(?array $value): void {
        $this->alertas = $value;
    }

    /**
     * Sets the baseOficial property value. The baseOficial property
     * @param DocumentoscopiaResultadoDto_baseOficial|null $value Value to set for the baseOficial property.
    */
    public function setBaseOficial(?DocumentoscopiaResultadoDto_baseOficial $value): void {
        $this->baseOficial = $value;
    }

    /**
     * Sets the concluidoEm property value. The concluidoEm property
     * @param string|null $value Value to set for the concluidoEm property.
    */
    public function setConcluidoEm(?string $value): void {
        $this->concluidoEm = $value;
    }

    /**
     * Sets the conferencia property value. Resultado por campo enviado em `conferir`.
     * @param DocumentoscopiaResultadoDto_conferencia|null $value Value to set for the conferencia property.
    */
    public function setConferencia(?DocumentoscopiaResultadoDto_conferencia $value): void {
        $this->conferencia = $value;
    }

    /**
     * Sets the criadoEm property value. The criadoEm property
     * @param string|null $value Value to set for the criadoEm property.
    */
    public function setCriadoEm(?string $value): void {
        $this->criadoEm = $value;
    }

    /**
     * Sets the dados property value. Campos extraídos do documento (caminhos do catálogo do Documento).
     * @param DocumentoscopiaResultadoDto_dados|null $value Value to set for the dados property.
    */
    public function setDados(?DocumentoscopiaResultadoDto_dados $value): void {
        $this->dados = $value;
    }

    /**
     * Sets the descartadoEm property value. Prazo de descarte vencido: dados de pessoa não saem mais.
     * @param string|null $value Value to set for the descartadoEm property.
    */
    public function setDescartadoEm(?string $value): void {
        $this->descartadoEm = $value;
    }

    /**
     * Sets the desfecho property value. The desfecho property
     * @param DocumentoscopiaResultadoDto_desfecho|null $value Value to set for the desfecho property.
    */
    public function setDesfecho(?DocumentoscopiaResultadoDto_desfecho $value): void {
        $this->desfecho = $value;
    }

    /**
     * Sets the documento property value. The documento property
     * @param DocumentoscopiaResultadoDto_documento|null $value Value to set for the documento property.
    */
    public function setDocumento(?DocumentoscopiaResultadoDto_documento $value): void {
        $this->documento = $value;
    }

    /**
     * Sets the estado property value. The estado property
     * @param DocumentoscopiaResultadoDto_estado|null $value Value to set for the estado property.
    */
    public function setEstado(?DocumentoscopiaResultadoDto_estado $value): void {
        $this->estado = $value;
    }

    /**
     * Sets the id property value. The id property
     * @param string|null $value Value to set for the id property.
    */
    public function setId(?string $value): void {
        $this->id = $value;
    }

    /**
     * Sets the risco property value. The risco property
     * @param DocumentoscopiaResultadoDto_risco|null $value Value to set for the risco property.
    */
    public function setRisco(?DocumentoscopiaResultadoDto_risco $value): void {
        $this->risco = $value;
    }

}
