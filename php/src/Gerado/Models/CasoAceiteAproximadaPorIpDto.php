<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CasoAceiteAproximadaPorIpDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $cidade The cidade property
    */
    private ?string $cidade = null;
    
    /**
     * @var float|null $latitude The latitude property
    */
    private ?float $latitude = null;
    
    /**
     * @var float|null $longitude The longitude property
    */
    private ?float $longitude = null;
    
    /**
     * @var string|null $pais The pais property
    */
    private ?string $pais = null;
    
    /**
     * @var string|null $regiao The regiao property
    */
    private ?string $regiao = null;
    
    /**
     * Instantiates a new CasoAceiteAproximadaPorIpDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoAceiteAproximadaPorIpDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoAceiteAproximadaPorIpDto {
        return new CasoAceiteAproximadaPorIpDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the cidade property value. The cidade property
     * @return string|null
    */
    public function getCidade(): ?string {
        return $this->cidade;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'cidade' => fn(ParseNode $n) => $o->setCidade($n->getStringValue()),
            'latitude' => fn(ParseNode $n) => $o->setLatitude($n->getFloatValue()),
            'longitude' => fn(ParseNode $n) => $o->setLongitude($n->getFloatValue()),
            'pais' => fn(ParseNode $n) => $o->setPais($n->getStringValue()),
            'regiao' => fn(ParseNode $n) => $o->setRegiao($n->getStringValue()),
        ];
    }

    /**
     * Gets the latitude property value. The latitude property
     * @return float|null
    */
    public function getLatitude(): ?float {
        return $this->latitude;
    }

    /**
     * Gets the longitude property value. The longitude property
     * @return float|null
    */
    public function getLongitude(): ?float {
        return $this->longitude;
    }

    /**
     * Gets the pais property value. The pais property
     * @return string|null
    */
    public function getPais(): ?string {
        return $this->pais;
    }

    /**
     * Gets the regiao property value. The regiao property
     * @return string|null
    */
    public function getRegiao(): ?string {
        return $this->regiao;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('cidade', $this->getCidade());
        $writer->writeFloatValue('latitude', $this->getLatitude());
        $writer->writeFloatValue('longitude', $this->getLongitude());
        $writer->writeStringValue('pais', $this->getPais());
        $writer->writeStringValue('regiao', $this->getRegiao());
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
     * Sets the cidade property value. The cidade property
     * @param string|null $value Value to set for the cidade property.
    */
    public function setCidade(?string $value): void {
        $this->cidade = $value;
    }

    /**
     * Sets the latitude property value. The latitude property
     * @param float|null $value Value to set for the latitude property.
    */
    public function setLatitude(?float $value): void {
        $this->latitude = $value;
    }

    /**
     * Sets the longitude property value. The longitude property
     * @param float|null $value Value to set for the longitude property.
    */
    public function setLongitude(?float $value): void {
        $this->longitude = $value;
    }

    /**
     * Sets the pais property value. The pais property
     * @param string|null $value Value to set for the pais property.
    */
    public function setPais(?string $value): void {
        $this->pais = $value;
    }

    /**
     * Sets the regiao property value. The regiao property
     * @param string|null $value Value to set for the regiao property.
    */
    public function setRegiao(?string $value): void {
        $this->regiao = $value;
    }

}
