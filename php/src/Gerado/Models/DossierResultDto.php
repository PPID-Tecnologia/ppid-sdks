<?php

namespace Ppid\Sdk\Gerado\Models;

use DateTime;
use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class DossierResultDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var array<ResultBlockDto>|null $blocks Só em manifesto `/1`/`/2`
    */
    private ?array $blocks = null;
    
    /**
     * @var DateTime|null $composedAt The composedAt property
    */
    private ?DateTime $composedAt = null;
    
    /**
     * @var DateTime|null $descartadoEm Instante (UTC) em que o conteúdo foi descartado no prazo de retenção; presente, a resposta não traz blocos, resposta nem campos
    */
    private ?DateTime $descartadoEm = null;
    
    /**
     * @var array<ResultFieldStatusDto>|null $fields Só em manifesto `/3`: estado de cada campo
    */
    private ?array $fields = null;
    
    /**
     * @var string|null $format Formato do manifesto executado
    */
    private ?string $format = null;
    
    /**
     * @var string|null $id The id property
    */
    private ?string $id = null;
    
    /**
     * @var DossierResultDto_outcome|null $outcome The outcome property
    */
    private ?DossierResultDto_outcome $outcome = null;
    
    /**
     * @var DossierResultDto_response|null $response Só em manifesto `/3`: a resposta aninhada, com a forma publicada no produto; `null` em todo campo sem valor
    */
    private ?DossierResultDto_response $response = null;
    
    /**
     * Instantiates a new DossierResultDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return DossierResultDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): DossierResultDto {
        return new DossierResultDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the blocks property value. Só em manifesto `/1`/`/2`
     * @return array<ResultBlockDto>|null
    */
    public function getBlocks(): ?array {
        return $this->blocks;
    }

    /**
     * Gets the composedAt property value. The composedAt property
     * @return DateTime|null
    */
    public function getComposedAt(): ?DateTime {
        return $this->composedAt;
    }

    /**
     * Gets the descartadoEm property value. Instante (UTC) em que o conteúdo foi descartado no prazo de retenção; presente, a resposta não traz blocos, resposta nem campos
     * @return DateTime|null
    */
    public function getDescartadoEm(): ?DateTime {
        return $this->descartadoEm;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'blocks' => fn(ParseNode $n) => $o->setBlocks($n->getCollectionOfObjectValues([ResultBlockDto::class, 'createFromDiscriminatorValue'])),
            'composedAt' => fn(ParseNode $n) => $o->setComposedAt($n->getDateTimeValue()),
            'descartadoEm' => fn(ParseNode $n) => $o->setDescartadoEm($n->getDateTimeValue()),
            'fields' => fn(ParseNode $n) => $o->setFields($n->getCollectionOfObjectValues([ResultFieldStatusDto::class, 'createFromDiscriminatorValue'])),
            'format' => fn(ParseNode $n) => $o->setFormat($n->getStringValue()),
            'id' => fn(ParseNode $n) => $o->setId($n->getStringValue()),
            'outcome' => fn(ParseNode $n) => $o->setOutcome($n->getEnumValue(DossierResultDto_outcome::class)),
            'response' => fn(ParseNode $n) => $o->setResponse($n->getObjectValue([DossierResultDto_response::class, 'createFromDiscriminatorValue'])),
        ];
    }

    /**
     * Gets the fields property value. Só em manifesto `/3`: estado de cada campo
     * @return array<ResultFieldStatusDto>|null
    */
    public function getFields(): ?array {
        return $this->fields;
    }

    /**
     * Gets the format property value. Formato do manifesto executado
     * @return string|null
    */
    public function getFormat(): ?string {
        return $this->format;
    }

    /**
     * Gets the id property value. The id property
     * @return string|null
    */
    public function getId(): ?string {
        return $this->id;
    }

    /**
     * Gets the outcome property value. The outcome property
     * @return DossierResultDto_outcome|null
    */
    public function getOutcome(): ?DossierResultDto_outcome {
        return $this->outcome;
    }

    /**
     * Gets the response property value. Só em manifesto `/3`: a resposta aninhada, com a forma publicada no produto; `null` em todo campo sem valor
     * @return DossierResultDto_response|null
    */
    public function getResponse(): ?DossierResultDto_response {
        return $this->response;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeCollectionOfObjectValues('blocks', $this->getBlocks());
        $writer->writeDateTimeValue('composedAt', $this->getComposedAt());
        $writer->writeDateTimeValue('descartadoEm', $this->getDescartadoEm());
        $writer->writeCollectionOfObjectValues('fields', $this->getFields());
        $writer->writeStringValue('format', $this->getFormat());
        $writer->writeStringValue('id', $this->getId());
        $writer->writeEnumValue('outcome', $this->getOutcome());
        $writer->writeObjectValue('response', $this->getResponse());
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
     * Sets the blocks property value. Só em manifesto `/1`/`/2`
     * @param array<ResultBlockDto>|null $value Value to set for the blocks property.
    */
    public function setBlocks(?array $value): void {
        $this->blocks = $value;
    }

    /**
     * Sets the composedAt property value. The composedAt property
     * @param DateTime|null $value Value to set for the composedAt property.
    */
    public function setComposedAt(?DateTime $value): void {
        $this->composedAt = $value;
    }

    /**
     * Sets the descartadoEm property value. Instante (UTC) em que o conteúdo foi descartado no prazo de retenção; presente, a resposta não traz blocos, resposta nem campos
     * @param DateTime|null $value Value to set for the descartadoEm property.
    */
    public function setDescartadoEm(?DateTime $value): void {
        $this->descartadoEm = $value;
    }

    /**
     * Sets the fields property value. Só em manifesto `/3`: estado de cada campo
     * @param array<ResultFieldStatusDto>|null $value Value to set for the fields property.
    */
    public function setFields(?array $value): void {
        $this->fields = $value;
    }

    /**
     * Sets the format property value. Formato do manifesto executado
     * @param string|null $value Value to set for the format property.
    */
    public function setFormat(?string $value): void {
        $this->format = $value;
    }

    /**
     * Sets the id property value. The id property
     * @param string|null $value Value to set for the id property.
    */
    public function setId(?string $value): void {
        $this->id = $value;
    }

    /**
     * Sets the outcome property value. The outcome property
     * @param DossierResultDto_outcome|null $value Value to set for the outcome property.
    */
    public function setOutcome(?DossierResultDto_outcome $value): void {
        $this->outcome = $value;
    }

    /**
     * Sets the response property value. Só em manifesto `/3`: a resposta aninhada, com a forma publicada no produto; `null` em todo campo sem valor
     * @param DossierResultDto_response|null $value Value to set for the response property.
    */
    public function setResponse(?DossierResultDto_response $value): void {
        $this->response = $value;
    }

}
