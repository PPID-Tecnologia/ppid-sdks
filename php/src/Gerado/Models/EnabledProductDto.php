<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class EnabledProductDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var array<ProductInputDto>|null $inputs The inputs property
    */
    private ?array $inputs = null;
    
    /**
     * @var string|null $key The key property
    */
    private ?string $key = null;
    
    /**
     * @var EnabledProductDto_line|null $line The line property
    */
    private ?EnabledProductDto_line $line = null;
    
    /**
     * @var string|null $name The name property
    */
    private ?string $name = null;
    
    /**
     * @var EnabledOfferDto|null $offer The offer property
    */
    private ?EnabledOfferDto $offer = null;
    
    /**
     * @var EnabledProductDto_processo|null $processo The processo property
    */
    private ?EnabledProductDto_processo $processo = null;
    
    /**
     * @var string|null $productId The productId property
    */
    private ?string $productId = null;
    
    /**
     * @var array<EnabledProductDto_response>|null $response The response property
    */
    private ?array $response = null;
    
    /**
     * @var float|null $version The version property
    */
    private ?float $version = null;
    
    /**
     * Instantiates a new EnabledProductDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return EnabledProductDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): EnabledProductDto {
        return new EnabledProductDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'inputs' => fn(ParseNode $n) => $o->setInputs($n->getCollectionOfObjectValues([ProductInputDto::class, 'createFromDiscriminatorValue'])),
            'key' => fn(ParseNode $n) => $o->setKey($n->getStringValue()),
            'line' => fn(ParseNode $n) => $o->setLine($n->getEnumValue(EnabledProductDto_line::class)),
            'name' => fn(ParseNode $n) => $o->setName($n->getStringValue()),
            'offer' => fn(ParseNode $n) => $o->setOffer($n->getObjectValue([EnabledOfferDto::class, 'createFromDiscriminatorValue'])),
            'processo' => fn(ParseNode $n) => $o->setProcesso($n->getObjectValue([EnabledProductDto_processo::class, 'createFromDiscriminatorValue'])),
            'productId' => fn(ParseNode $n) => $o->setProductId($n->getStringValue()),
            'response' => fn(ParseNode $n) => $o->setResponse($n->getCollectionOfObjectValues([EnabledProductDto_response::class, 'createFromDiscriminatorValue'])),
            'version' => fn(ParseNode $n) => $o->setVersion($n->getFloatValue()),
        ];
    }

    /**
     * Gets the inputs property value. The inputs property
     * @return array<ProductInputDto>|null
    */
    public function getInputs(): ?array {
        return $this->inputs;
    }

    /**
     * Gets the key property value. The key property
     * @return string|null
    */
    public function getKey(): ?string {
        return $this->key;
    }

    /**
     * Gets the line property value. The line property
     * @return EnabledProductDto_line|null
    */
    public function getLine(): ?EnabledProductDto_line {
        return $this->line;
    }

    /**
     * Gets the name property value. The name property
     * @return string|null
    */
    public function getName(): ?string {
        return $this->name;
    }

    /**
     * Gets the offer property value. The offer property
     * @return EnabledOfferDto|null
    */
    public function getOffer(): ?EnabledOfferDto {
        return $this->offer;
    }

    /**
     * Gets the processo property value. The processo property
     * @return EnabledProductDto_processo|null
    */
    public function getProcesso(): ?EnabledProductDto_processo {
        return $this->processo;
    }

    /**
     * Gets the productId property value. The productId property
     * @return string|null
    */
    public function getProductId(): ?string {
        return $this->productId;
    }

    /**
     * Gets the response property value. The response property
     * @return array<EnabledProductDto_response>|null
    */
    public function getResponse(): ?array {
        return $this->response;
    }

    /**
     * Gets the version property value. The version property
     * @return float|null
    */
    public function getVersion(): ?float {
        return $this->version;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeCollectionOfObjectValues('inputs', $this->getInputs());
        $writer->writeStringValue('key', $this->getKey());
        $writer->writeEnumValue('line', $this->getLine());
        $writer->writeStringValue('name', $this->getName());
        $writer->writeObjectValue('offer', $this->getOffer());
        $writer->writeObjectValue('processo', $this->getProcesso());
        $writer->writeStringValue('productId', $this->getProductId());
        $writer->writeCollectionOfObjectValues('response', $this->getResponse());
        $writer->writeFloatValue('version', $this->getVersion());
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
     * Sets the inputs property value. The inputs property
     * @param array<ProductInputDto>|null $value Value to set for the inputs property.
    */
    public function setInputs(?array $value): void {
        $this->inputs = $value;
    }

    /**
     * Sets the key property value. The key property
     * @param string|null $value Value to set for the key property.
    */
    public function setKey(?string $value): void {
        $this->key = $value;
    }

    /**
     * Sets the line property value. The line property
     * @param EnabledProductDto_line|null $value Value to set for the line property.
    */
    public function setLine(?EnabledProductDto_line $value): void {
        $this->line = $value;
    }

    /**
     * Sets the name property value. The name property
     * @param string|null $value Value to set for the name property.
    */
    public function setName(?string $value): void {
        $this->name = $value;
    }

    /**
     * Sets the offer property value. The offer property
     * @param EnabledOfferDto|null $value Value to set for the offer property.
    */
    public function setOffer(?EnabledOfferDto $value): void {
        $this->offer = $value;
    }

    /**
     * Sets the processo property value. The processo property
     * @param EnabledProductDto_processo|null $value Value to set for the processo property.
    */
    public function setProcesso(?EnabledProductDto_processo $value): void {
        $this->processo = $value;
    }

    /**
     * Sets the productId property value. The productId property
     * @param string|null $value Value to set for the productId property.
    */
    public function setProductId(?string $value): void {
        $this->productId = $value;
    }

    /**
     * Sets the response property value. The response property
     * @param array<EnabledProductDto_response>|null $value Value to set for the response property.
    */
    public function setResponse(?array $value): void {
        $this->response = $value;
    }

    /**
     * Sets the version property value. The version property
     * @param float|null $value Value to set for the version property.
    */
    public function setVersion(?float $value): void {
        $this->version = $value;
    }

}
