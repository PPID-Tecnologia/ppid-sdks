<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class DossierDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $admittedAt The admittedAt property
    */
    private ?string $admittedAt = null;
    
    /**
     * @var string|null $cancelRequestedAt Pedido de cancelamento.
    */
    private ?string $cancelRequestedAt = null;
    
    /**
     * @var string|null $deadline Prazo absoluto da execução: admissão + 120 s, ou até 10 min no produto de longa duração.
    */
    private ?string $deadline = null;
    
    /**
     * @var string|null $dispatchedAt Despacho ao fornecedor.
    */
    private ?string $dispatchedAt = null;
    
    /**
     * @var string|null $id The id property
    */
    private ?string $id = null;
    
    /**
     * @var DossierOfferDto|null $offer The offer property
    */
    private ?DossierOfferDto $offer = null;
    
    /**
     * @var DossierDto_outcome|null $outcome Desfecho assentado pelo DataCore; `null` enquanto não assentada.
    */
    private ?DossierDto_outcome $outcome = null;
    
    /**
     * @var DossierVersionRefDto|null $product The product property
    */
    private ?DossierVersionRefDto $product = null;
    
    /**
     * @var bool|null $resultAvailable Resultado consultável em `GET /v1/dossie-resultados/{id}` (cancelado nunca tem).
    */
    private ?bool $resultAvailable = null;
    
    /**
     * @var string|null $settledAt Assentamento no DataCore.
    */
    private ?string $settledAt = null;
    
    /**
     * @var DossierDto_state|null $state Estado atual (num replay, o de agora — não o da primeira resposta).
    */
    private ?DossierDto_state $state = null;
    
    /**
     * Instantiates a new DossierDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return DossierDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): DossierDto {
        return new DossierDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the admittedAt property value. The admittedAt property
     * @return string|null
    */
    public function getAdmittedAt(): ?string {
        return $this->admittedAt;
    }

    /**
     * Gets the cancelRequestedAt property value. Pedido de cancelamento.
     * @return string|null
    */
    public function getCancelRequestedAt(): ?string {
        return $this->cancelRequestedAt;
    }

    /**
     * Gets the deadline property value. Prazo absoluto da execução: admissão + 120 s, ou até 10 min no produto de longa duração.
     * @return string|null
    */
    public function getDeadline(): ?string {
        return $this->deadline;
    }

    /**
     * Gets the dispatchedAt property value. Despacho ao fornecedor.
     * @return string|null
    */
    public function getDispatchedAt(): ?string {
        return $this->dispatchedAt;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'admittedAt' => fn(ParseNode $n) => $o->setAdmittedAt($n->getStringValue()),
            'cancelRequestedAt' => fn(ParseNode $n) => $o->setCancelRequestedAt($n->getStringValue()),
            'deadline' => fn(ParseNode $n) => $o->setDeadline($n->getStringValue()),
            'dispatchedAt' => fn(ParseNode $n) => $o->setDispatchedAt($n->getStringValue()),
            'id' => fn(ParseNode $n) => $o->setId($n->getStringValue()),
            'offer' => fn(ParseNode $n) => $o->setOffer($n->getObjectValue([DossierOfferDto::class, 'createFromDiscriminatorValue'])),
            'outcome' => fn(ParseNode $n) => $o->setOutcome($n->getEnumValue(DossierDto_outcome::class)),
            'product' => fn(ParseNode $n) => $o->setProduct($n->getObjectValue([DossierVersionRefDto::class, 'createFromDiscriminatorValue'])),
            'resultAvailable' => fn(ParseNode $n) => $o->setResultAvailable($n->getBooleanValue()),
            'settledAt' => fn(ParseNode $n) => $o->setSettledAt($n->getStringValue()),
            'state' => fn(ParseNode $n) => $o->setState($n->getEnumValue(DossierDto_state::class)),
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
     * Gets the offer property value. The offer property
     * @return DossierOfferDto|null
    */
    public function getOffer(): ?DossierOfferDto {
        return $this->offer;
    }

    /**
     * Gets the outcome property value. Desfecho assentado pelo DataCore; `null` enquanto não assentada.
     * @return DossierDto_outcome|null
    */
    public function getOutcome(): ?DossierDto_outcome {
        return $this->outcome;
    }

    /**
     * Gets the product property value. The product property
     * @return DossierVersionRefDto|null
    */
    public function getProduct(): ?DossierVersionRefDto {
        return $this->product;
    }

    /**
     * Gets the resultAvailable property value. Resultado consultável em `GET /v1/dossie-resultados/{id}` (cancelado nunca tem).
     * @return bool|null
    */
    public function getResultAvailable(): ?bool {
        return $this->resultAvailable;
    }

    /**
     * Gets the settledAt property value. Assentamento no DataCore.
     * @return string|null
    */
    public function getSettledAt(): ?string {
        return $this->settledAt;
    }

    /**
     * Gets the state property value. Estado atual (num replay, o de agora — não o da primeira resposta).
     * @return DossierDto_state|null
    */
    public function getState(): ?DossierDto_state {
        return $this->state;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('admittedAt', $this->getAdmittedAt());
        $writer->writeStringValue('cancelRequestedAt', $this->getCancelRequestedAt());
        $writer->writeStringValue('deadline', $this->getDeadline());
        $writer->writeStringValue('dispatchedAt', $this->getDispatchedAt());
        $writer->writeStringValue('id', $this->getId());
        $writer->writeObjectValue('offer', $this->getOffer());
        $writer->writeEnumValue('outcome', $this->getOutcome());
        $writer->writeObjectValue('product', $this->getProduct());
        $writer->writeBooleanValue('resultAvailable', $this->getResultAvailable());
        $writer->writeStringValue('settledAt', $this->getSettledAt());
        $writer->writeEnumValue('state', $this->getState());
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
     * Sets the admittedAt property value. The admittedAt property
     * @param string|null $value Value to set for the admittedAt property.
    */
    public function setAdmittedAt(?string $value): void {
        $this->admittedAt = $value;
    }

    /**
     * Sets the cancelRequestedAt property value. Pedido de cancelamento.
     * @param string|null $value Value to set for the cancelRequestedAt property.
    */
    public function setCancelRequestedAt(?string $value): void {
        $this->cancelRequestedAt = $value;
    }

    /**
     * Sets the deadline property value. Prazo absoluto da execução: admissão + 120 s, ou até 10 min no produto de longa duração.
     * @param string|null $value Value to set for the deadline property.
    */
    public function setDeadline(?string $value): void {
        $this->deadline = $value;
    }

    /**
     * Sets the dispatchedAt property value. Despacho ao fornecedor.
     * @param string|null $value Value to set for the dispatchedAt property.
    */
    public function setDispatchedAt(?string $value): void {
        $this->dispatchedAt = $value;
    }

    /**
     * Sets the id property value. The id property
     * @param string|null $value Value to set for the id property.
    */
    public function setId(?string $value): void {
        $this->id = $value;
    }

    /**
     * Sets the offer property value. The offer property
     * @param DossierOfferDto|null $value Value to set for the offer property.
    */
    public function setOffer(?DossierOfferDto $value): void {
        $this->offer = $value;
    }

    /**
     * Sets the outcome property value. Desfecho assentado pelo DataCore; `null` enquanto não assentada.
     * @param DossierDto_outcome|null $value Value to set for the outcome property.
    */
    public function setOutcome(?DossierDto_outcome $value): void {
        $this->outcome = $value;
    }

    /**
     * Sets the product property value. The product property
     * @param DossierVersionRefDto|null $value Value to set for the product property.
    */
    public function setProduct(?DossierVersionRefDto $value): void {
        $this->product = $value;
    }

    /**
     * Sets the resultAvailable property value. Resultado consultável em `GET /v1/dossie-resultados/{id}` (cancelado nunca tem).
     * @param bool|null $value Value to set for the resultAvailable property.
    */
    public function setResultAvailable(?bool $value): void {
        $this->resultAvailable = $value;
    }

    /**
     * Sets the settledAt property value. Assentamento no DataCore.
     * @param string|null $value Value to set for the settledAt property.
    */
    public function setSettledAt(?string $value): void {
        $this->settledAt = $value;
    }

    /**
     * Sets the state property value. Estado atual (num replay, o de agora — não o da primeira resposta).
     * @param DossierDto_state|null $value Value to set for the state property.
    */
    public function setState(?DossierDto_state $value): void {
        $this->state = $value;
    }

}
