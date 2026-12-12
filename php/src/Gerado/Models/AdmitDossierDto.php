<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class AdmitDossierDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var DossierPriceDto|null $expectedPrice Preço confirmado; diferente do vigente ⇒ 409 PRICE_CHANGED (nada cobrado).
    */
    private ?DossierPriceDto $expectedPrice = null;
    
    /**
     * @var AdmitDossierDto_inputs|null $inputs Entradas declaradas pelo manifesto do produto (GET /v1/products): nome → texto, inteiro ou booleano; entrada `multiple` ⇒ lista de textos (sem repetição, cada um entre as `options` quando há); entrada `range` ⇒ intervalo `{from, to}` (ao menos um, `from ≤ to`). Entradas de configuração (`config`) são opcionais.
    */
    private ?AdmitDossierDto_inputs $inputs = null;
    
    /**
     * @var string|null $productId Produto habilitado (GET /v1/products).
    */
    private ?string $productId = null;
    
    /**
     * @var AdmitDossierDto_purpose|null $purpose Obsoleto e ignorado: o dossiê não tem finalidade.
    */
    private ?AdmitDossierDto_purpose $purpose = null;
    
    /**
     * Instantiates a new AdmitDossierDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return AdmitDossierDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): AdmitDossierDto {
        return new AdmitDossierDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the expectedPrice property value. Preço confirmado; diferente do vigente ⇒ 409 PRICE_CHANGED (nada cobrado).
     * @return DossierPriceDto|null
    */
    public function getExpectedPrice(): ?DossierPriceDto {
        return $this->expectedPrice;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'expectedPrice' => fn(ParseNode $n) => $o->setExpectedPrice($n->getObjectValue([DossierPriceDto::class, 'createFromDiscriminatorValue'])),
            'inputs' => fn(ParseNode $n) => $o->setInputs($n->getObjectValue([AdmitDossierDto_inputs::class, 'createFromDiscriminatorValue'])),
            'productId' => fn(ParseNode $n) => $o->setProductId($n->getStringValue()),
            'purpose' => fn(ParseNode $n) => $o->setPurpose($n->getEnumValue(AdmitDossierDto_purpose::class)),
        ];
    }

    /**
     * Gets the inputs property value. Entradas declaradas pelo manifesto do produto (GET /v1/products): nome → texto, inteiro ou booleano; entrada `multiple` ⇒ lista de textos (sem repetição, cada um entre as `options` quando há); entrada `range` ⇒ intervalo `{from, to}` (ao menos um, `from ≤ to`). Entradas de configuração (`config`) são opcionais.
     * @return AdmitDossierDto_inputs|null
    */
    public function getInputs(): ?AdmitDossierDto_inputs {
        return $this->inputs;
    }

    /**
     * Gets the productId property value. Produto habilitado (GET /v1/products).
     * @return string|null
    */
    public function getProductId(): ?string {
        return $this->productId;
    }

    /**
     * Gets the purpose property value. Obsoleto e ignorado: o dossiê não tem finalidade.
     * @return AdmitDossierDto_purpose|null
    */
    public function getPurpose(): ?AdmitDossierDto_purpose {
        return $this->purpose;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeObjectValue('expectedPrice', $this->getExpectedPrice());
        $writer->writeObjectValue('inputs', $this->getInputs());
        $writer->writeStringValue('productId', $this->getProductId());
        $writer->writeEnumValue('purpose', $this->getPurpose());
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
     * Sets the expectedPrice property value. Preço confirmado; diferente do vigente ⇒ 409 PRICE_CHANGED (nada cobrado).
     * @param DossierPriceDto|null $value Value to set for the expectedPrice property.
    */
    public function setExpectedPrice(?DossierPriceDto $value): void {
        $this->expectedPrice = $value;
    }

    /**
     * Sets the inputs property value. Entradas declaradas pelo manifesto do produto (GET /v1/products): nome → texto, inteiro ou booleano; entrada `multiple` ⇒ lista de textos (sem repetição, cada um entre as `options` quando há); entrada `range` ⇒ intervalo `{from, to}` (ao menos um, `from ≤ to`). Entradas de configuração (`config`) são opcionais.
     * @param AdmitDossierDto_inputs|null $value Value to set for the inputs property.
    */
    public function setInputs(?AdmitDossierDto_inputs $value): void {
        $this->inputs = $value;
    }

    /**
     * Sets the productId property value. Produto habilitado (GET /v1/products).
     * @param string|null $value Value to set for the productId property.
    */
    public function setProductId(?string $value): void {
        $this->productId = $value;
    }

    /**
     * Sets the purpose property value. Obsoleto e ignorado: o dossiê não tem finalidade.
     * @param AdmitDossierDto_purpose|null $value Value to set for the purpose property.
    */
    public function setPurpose(?AdmitDossierDto_purpose $value): void {
        $this->purpose = $value;
    }

}
