<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class ProcessoDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $admitidoEm The admitidoEm property
    */
    private ?string $admitidoEm = null;
    
    /**
     * @var CobrancaDto|null $cobranca The cobranca property
    */
    private ?CobrancaDto $cobranca = null;
    
    /**
     * @var string|null $concluidoEm The concluidoEm property
    */
    private ?string $concluidoEm = null;
    
    /**
     * @var ProcessoDto_desfecho|null $desfecho Só com o processo concluído; `null` antes.
    */
    private ?ProcessoDto_desfecho $desfecho = null;
    
    /**
     * @var ProcessoDto_encerramento|null $encerramento Pedido de encerramento (cancelamento, expiração ou reprovação antecipada).
    */
    private ?ProcessoDto_encerramento $encerramento = null;
    
    /**
     * @var ProcessoDto_estado|null $estado The estado property
    */
    private ?ProcessoDto_estado $estado = null;
    
    /**
     * @var string|null $expiraEm The expiraEm property
    */
    private ?string $expiraEm = null;
    
    /**
     * @var string|null $id The id property
    */
    private ?string $id = null;
    
    /**
     * @var array<PosicaoDto>|null $posicoes Na ordem declarada; sem dado da pessoa.
    */
    private ?array $posicoes = null;
    
    /**
     * @var string|null $produto Chave do produto.
    */
    private ?string $produto = null;
    
    /**
     * @var string|null $referenciaExterna The referenciaExterna property
    */
    private ?string $referenciaExterna = null;
    
    /**
     * @var bool|null $sintetico Preço provisório (`true`) ou definitivo (`false`) da oferta fixada.
    */
    private ?bool $sintetico = null;
    
    /**
     * Instantiates a new ProcessoDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return ProcessoDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): ProcessoDto {
        return new ProcessoDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the admitidoEm property value. The admitidoEm property
     * @return string|null
    */
    public function getAdmitidoEm(): ?string {
        return $this->admitidoEm;
    }

    /**
     * Gets the cobranca property value. The cobranca property
     * @return CobrancaDto|null
    */
    public function getCobranca(): ?CobrancaDto {
        return $this->cobranca;
    }

    /**
     * Gets the concluidoEm property value. The concluidoEm property
     * @return string|null
    */
    public function getConcluidoEm(): ?string {
        return $this->concluidoEm;
    }

    /**
     * Gets the desfecho property value. Só com o processo concluído; `null` antes.
     * @return ProcessoDto_desfecho|null
    */
    public function getDesfecho(): ?ProcessoDto_desfecho {
        return $this->desfecho;
    }

    /**
     * Gets the encerramento property value. Pedido de encerramento (cancelamento, expiração ou reprovação antecipada).
     * @return ProcessoDto_encerramento|null
    */
    public function getEncerramento(): ?ProcessoDto_encerramento {
        return $this->encerramento;
    }

    /**
     * Gets the estado property value. The estado property
     * @return ProcessoDto_estado|null
    */
    public function getEstado(): ?ProcessoDto_estado {
        return $this->estado;
    }

    /**
     * Gets the expiraEm property value. The expiraEm property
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
            'admitidoEm' => fn(ParseNode $n) => $o->setAdmitidoEm($n->getStringValue()),
            'cobranca' => fn(ParseNode $n) => $o->setCobranca($n->getObjectValue([CobrancaDto::class, 'createFromDiscriminatorValue'])),
            'concluidoEm' => fn(ParseNode $n) => $o->setConcluidoEm($n->getStringValue()),
            'desfecho' => fn(ParseNode $n) => $o->setDesfecho($n->getEnumValue(ProcessoDto_desfecho::class)),
            'encerramento' => fn(ParseNode $n) => $o->setEncerramento($n->getObjectValue([ProcessoDto_encerramento::class, 'createFromDiscriminatorValue'])),
            'estado' => fn(ParseNode $n) => $o->setEstado($n->getEnumValue(ProcessoDto_estado::class)),
            'expiraEm' => fn(ParseNode $n) => $o->setExpiraEm($n->getStringValue()),
            'id' => fn(ParseNode $n) => $o->setId($n->getStringValue()),
            'posicoes' => fn(ParseNode $n) => $o->setPosicoes($n->getCollectionOfObjectValues([PosicaoDto::class, 'createFromDiscriminatorValue'])),
            'produto' => fn(ParseNode $n) => $o->setProduto($n->getStringValue()),
            'referenciaExterna' => fn(ParseNode $n) => $o->setReferenciaExterna($n->getStringValue()),
            'sintetico' => fn(ParseNode $n) => $o->setSintetico($n->getBooleanValue()),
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
     * Gets the posicoes property value. Na ordem declarada; sem dado da pessoa.
     * @return array<PosicaoDto>|null
    */
    public function getPosicoes(): ?array {
        return $this->posicoes;
    }

    /**
     * Gets the produto property value. Chave do produto.
     * @return string|null
    */
    public function getProduto(): ?string {
        return $this->produto;
    }

    /**
     * Gets the referenciaExterna property value. The referenciaExterna property
     * @return string|null
    */
    public function getReferenciaExterna(): ?string {
        return $this->referenciaExterna;
    }

    /**
     * Gets the sintetico property value. Preço provisório (`true`) ou definitivo (`false`) da oferta fixada.
     * @return bool|null
    */
    public function getSintetico(): ?bool {
        return $this->sintetico;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('admitidoEm', $this->getAdmitidoEm());
        $writer->writeObjectValue('cobranca', $this->getCobranca());
        $writer->writeStringValue('concluidoEm', $this->getConcluidoEm());
        $writer->writeEnumValue('desfecho', $this->getDesfecho());
        $writer->writeObjectValue('encerramento', $this->getEncerramento());
        $writer->writeEnumValue('estado', $this->getEstado());
        $writer->writeStringValue('expiraEm', $this->getExpiraEm());
        $writer->writeStringValue('id', $this->getId());
        $writer->writeCollectionOfObjectValues('posicoes', $this->getPosicoes());
        $writer->writeStringValue('produto', $this->getProduto());
        $writer->writeStringValue('referenciaExterna', $this->getReferenciaExterna());
        $writer->writeBooleanValue('sintetico', $this->getSintetico());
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
     * Sets the admitidoEm property value. The admitidoEm property
     * @param string|null $value Value to set for the admitidoEm property.
    */
    public function setAdmitidoEm(?string $value): void {
        $this->admitidoEm = $value;
    }

    /**
     * Sets the cobranca property value. The cobranca property
     * @param CobrancaDto|null $value Value to set for the cobranca property.
    */
    public function setCobranca(?CobrancaDto $value): void {
        $this->cobranca = $value;
    }

    /**
     * Sets the concluidoEm property value. The concluidoEm property
     * @param string|null $value Value to set for the concluidoEm property.
    */
    public function setConcluidoEm(?string $value): void {
        $this->concluidoEm = $value;
    }

    /**
     * Sets the desfecho property value. Só com o processo concluído; `null` antes.
     * @param ProcessoDto_desfecho|null $value Value to set for the desfecho property.
    */
    public function setDesfecho(?ProcessoDto_desfecho $value): void {
        $this->desfecho = $value;
    }

    /**
     * Sets the encerramento property value. Pedido de encerramento (cancelamento, expiração ou reprovação antecipada).
     * @param ProcessoDto_encerramento|null $value Value to set for the encerramento property.
    */
    public function setEncerramento(?ProcessoDto_encerramento $value): void {
        $this->encerramento = $value;
    }

    /**
     * Sets the estado property value. The estado property
     * @param ProcessoDto_estado|null $value Value to set for the estado property.
    */
    public function setEstado(?ProcessoDto_estado $value): void {
        $this->estado = $value;
    }

    /**
     * Sets the expiraEm property value. The expiraEm property
     * @param string|null $value Value to set for the expiraEm property.
    */
    public function setExpiraEm(?string $value): void {
        $this->expiraEm = $value;
    }

    /**
     * Sets the id property value. The id property
     * @param string|null $value Value to set for the id property.
    */
    public function setId(?string $value): void {
        $this->id = $value;
    }

    /**
     * Sets the posicoes property value. Na ordem declarada; sem dado da pessoa.
     * @param array<PosicaoDto>|null $value Value to set for the posicoes property.
    */
    public function setPosicoes(?array $value): void {
        $this->posicoes = $value;
    }

    /**
     * Sets the produto property value. Chave do produto.
     * @param string|null $value Value to set for the produto property.
    */
    public function setProduto(?string $value): void {
        $this->produto = $value;
    }

    /**
     * Sets the referenciaExterna property value. The referenciaExterna property
     * @param string|null $value Value to set for the referenciaExterna property.
    */
    public function setReferenciaExterna(?string $value): void {
        $this->referenciaExterna = $value;
    }

    /**
     * Sets the sintetico property value. Preço provisório (`true`) ou definitivo (`false`) da oferta fixada.
     * @param bool|null $value Value to set for the sintetico property.
    */
    public function setSintetico(?bool $value): void {
        $this->sintetico = $value;
    }

}
