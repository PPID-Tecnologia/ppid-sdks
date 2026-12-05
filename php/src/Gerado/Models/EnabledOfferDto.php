<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class EnabledOfferDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $offerId The offerId property
    */
    private ?string $offerId = null;
    
    /**
     * @var MoneyDto|null $price The price property
    */
    private ?MoneyDto $price = null;
    
    /**
     * @var bool|null $synthetic The synthetic property
    */
    private ?bool $synthetic = null;
    
    /**
     * @var float|null $version The version property
    */
    private ?float $version = null;
    
    /**
     * Instantiates a new EnabledOfferDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return EnabledOfferDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): EnabledOfferDto {
        return new EnabledOfferDto();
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
            'offerId' => fn(ParseNode $n) => $o->setOfferId($n->getStringValue()),
            'price' => fn(ParseNode $n) => $o->setPrice($n->getObjectValue([MoneyDto::class, 'createFromDiscriminatorValue'])),
            'synthetic' => fn(ParseNode $n) => $o->setSynthetic($n->getBooleanValue()),
            'version' => fn(ParseNode $n) => $o->setVersion($n->getFloatValue()),
        ];
    }

    /**
     * Gets the offerId property value. The offerId property
     * @return string|null
    */
    public function getOfferId(): ?string {
        return $this->offerId;
    }

    /**
     * Gets the price property value. The price property
     * @return MoneyDto|null
    */
    public function getPrice(): ?MoneyDto {
        return $this->price;
    }

    /**
     * Gets the synthetic property value. The synthetic property
     * @return bool|null
    */
    public function getSynthetic(): ?bool {
        return $this->synthetic;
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
        $writer->writeStringValue('offerId', $this->getOfferId());
        $writer->writeObjectValue('price', $this->getPrice());
        $writer->writeBooleanValue('synthetic', $this->getSynthetic());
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
     * Sets the offerId property value. The offerId property
     * @param string|null $value Value to set for the offerId property.
    */
    public function setOfferId(?string $value): void {
        $this->offerId = $value;
    }

    /**
     * Sets the price property value. The price property
     * @param MoneyDto|null $value Value to set for the price property.
    */
    public function setPrice(?MoneyDto $value): void {
        $this->price = $value;
    }

    /**
     * Sets the synthetic property value. The synthetic property
     * @param bool|null $value Value to set for the synthetic property.
    */
    public function setSynthetic(?bool $value): void {
        $this->synthetic = $value;
    }

    /**
     * Sets the version property value. The version property
     * @param float|null $value Value to set for the version property.
    */
    public function setVersion(?float $value): void {
        $this->version = $value;
    }

}
