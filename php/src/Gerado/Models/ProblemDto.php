<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\ApiException;
use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class ProblemDto extends ApiException implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $correlationId Mesmo valor do cabeçalho x-correlation-id
    */
    private ?string $correlationId = null;
    
    /**
     * @var string|null $detail Texto seguro e legível, sem dado interno; pode variar. O que é fixo é o `title`
    */
    private ?string $detail = null;
    
    /**
     * @var string|null $escapedCode Código estável (enumeração aberta)
    */
    private ?string $escapedCode = null;
    
    /**
     * @var string|null $instance Identificador público do recurso, quando aplicável
    */
    private ?string $instance = null;
    
    /**
     * @var bool|null $retryable Repetir a mesma requisição é seguro
    */
    private ?bool $retryable = null;
    
    /**
     * @var float|null $status The status property
    */
    private ?float $status = null;
    
    /**
     * @var string|null $title Fixo por código
    */
    private ?string $title = null;
    
    /**
     * @var string|null $type The type property
    */
    private ?string $type = null;
    
    /**
     * Instantiates a new ProblemDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return ProblemDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): ProblemDto {
        return new ProblemDto();
    }

    /**
     * Gets the code property value. Código estável (enumeração aberta)
     * @return string|null
    */
    public function escapedGetCode(): ?string {
        return $this->escapedCode;
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the correlationId property value. Mesmo valor do cabeçalho x-correlation-id
     * @return string|null
    */
    public function getCorrelationId(): ?string {
        return $this->correlationId;
    }

    /**
     * Gets the detail property value. Texto seguro e legível, sem dado interno; pode variar. O que é fixo é o `title`
     * @return string|null
    */
    public function getDetail(): ?string {
        return $this->detail;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'correlationId' => fn(ParseNode $n) => $o->setCorrelationId($n->getStringValue()),
            'detail' => fn(ParseNode $n) => $o->setDetail($n->getStringValue()),
            'code' => fn(ParseNode $n) => $o->setCode($n->getStringValue()),
            'instance' => fn(ParseNode $n) => $o->setInstance($n->getStringValue()),
            'retryable' => fn(ParseNode $n) => $o->setRetryable($n->getBooleanValue()),
            'status' => fn(ParseNode $n) => $o->setStatus($n->getFloatValue()),
            'title' => fn(ParseNode $n) => $o->setTitle($n->getStringValue()),
            'type' => fn(ParseNode $n) => $o->setType($n->getStringValue()),
        ];
    }

    /**
     * Gets the instance property value. Identificador público do recurso, quando aplicável
     * @return string|null
    */
    public function getInstance(): ?string {
        return $this->instance;
    }

    /**
     * The primary error message.
     * @return string
    */
    public function getPrimaryErrorMessage(): string {
        return parent::getMessage();
    }

    /**
     * Gets the retryable property value. Repetir a mesma requisição é seguro
     * @return bool|null
    */
    public function getRetryable(): ?bool {
        return $this->retryable;
    }

    /**
     * Gets the status property value. The status property
     * @return float|null
    */
    public function getStatus(): ?float {
        return $this->status;
    }

    /**
     * Gets the title property value. Fixo por código
     * @return string|null
    */
    public function getTitle(): ?string {
        return $this->title;
    }

    /**
     * Gets the type property value. The type property
     * @return string|null
    */
    public function getType(): ?string {
        return $this->type;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('correlationId', $this->getCorrelationId());
        $writer->writeStringValue('detail', $this->getDetail());
        $writer->writeStringValue('code', $this->escapedGetCode());
        $writer->writeStringValue('instance', $this->getInstance());
        $writer->writeBooleanValue('retryable', $this->getRetryable());
        $writer->writeFloatValue('status', $this->getStatus());
        $writer->writeStringValue('title', $this->getTitle());
        $writer->writeStringValue('type', $this->getType());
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
     * Sets the code property value. Código estável (enumeração aberta)
     * @param string|null $value Value to set for the code property.
    */
    public function setCode(?string $value): void {
        $this->escapedCode = $value;
    }

    /**
     * Sets the correlationId property value. Mesmo valor do cabeçalho x-correlation-id
     * @param string|null $value Value to set for the correlationId property.
    */
    public function setCorrelationId(?string $value): void {
        $this->correlationId = $value;
    }

    /**
     * Sets the detail property value. Texto seguro e legível, sem dado interno; pode variar. O que é fixo é o `title`
     * @param string|null $value Value to set for the detail property.
    */
    public function setDetail(?string $value): void {
        $this->detail = $value;
    }

    /**
     * Sets the instance property value. Identificador público do recurso, quando aplicável
     * @param string|null $value Value to set for the instance property.
    */
    public function setInstance(?string $value): void {
        $this->instance = $value;
    }

    /**
     * Sets the retryable property value. Repetir a mesma requisição é seguro
     * @param bool|null $value Value to set for the retryable property.
    */
    public function setRetryable(?bool $value): void {
        $this->retryable = $value;
    }

    /**
     * Sets the status property value. The status property
     * @param float|null $value Value to set for the status property.
    */
    public function setStatus(?float $value): void {
        $this->status = $value;
    }

    /**
     * Sets the title property value. Fixo por código
     * @param string|null $value Value to set for the title property.
    */
    public function setTitle(?string $value): void {
        $this->title = $value;
    }

    /**
     * Sets the type property value. The type property
     * @param string|null $value Value to set for the type property.
    */
    public function setType(?string $value): void {
        $this->type = $value;
    }

}
