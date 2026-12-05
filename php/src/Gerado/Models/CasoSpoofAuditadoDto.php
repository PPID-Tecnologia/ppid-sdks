<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CasoSpoofAuditadoDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var float|null $amostras The amostras property
    */
    private ?float $amostras = null;
    
    /**
     * @var float|null $fracaoReais Fração de quadros rotulados reais.
    */
    private ?float $fracaoReais = null;
    
    /**
     * @var float|null $limiarAmostras The limiarAmostras property
    */
    private ?float $limiarAmostras = null;
    
    /**
     * @var float|null $limiarFracaoReais The limiarFracaoReais property
    */
    private ?float $limiarFracaoReais = null;
    
    /**
     * @var float|null $limiarMedianaReal 0 = desligado.
    */
    private ?float $limiarMedianaReal = null;
    
    /**
     * @var float|null $medianaReal The medianaReal property
    */
    private ?float $medianaReal = null;
    
    /**
     * @var float|null $mediaReal The mediaReal property
    */
    private ?float $mediaReal = null;
    
    /**
     * Instantiates a new CasoSpoofAuditadoDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoSpoofAuditadoDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoSpoofAuditadoDto {
        return new CasoSpoofAuditadoDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the amostras property value. The amostras property
     * @return float|null
    */
    public function getAmostras(): ?float {
        return $this->amostras;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'amostras' => fn(ParseNode $n) => $o->setAmostras($n->getFloatValue()),
            'fracaoReais' => fn(ParseNode $n) => $o->setFracaoReais($n->getFloatValue()),
            'limiarAmostras' => fn(ParseNode $n) => $o->setLimiarAmostras($n->getFloatValue()),
            'limiarFracaoReais' => fn(ParseNode $n) => $o->setLimiarFracaoReais($n->getFloatValue()),
            'limiarMedianaReal' => fn(ParseNode $n) => $o->setLimiarMedianaReal($n->getFloatValue()),
            'medianaReal' => fn(ParseNode $n) => $o->setMedianaReal($n->getFloatValue()),
            'mediaReal' => fn(ParseNode $n) => $o->setMediaReal($n->getFloatValue()),
        ];
    }

    /**
     * Gets the fracaoReais property value. Fração de quadros rotulados reais.
     * @return float|null
    */
    public function getFracaoReais(): ?float {
        return $this->fracaoReais;
    }

    /**
     * Gets the limiarAmostras property value. The limiarAmostras property
     * @return float|null
    */
    public function getLimiarAmostras(): ?float {
        return $this->limiarAmostras;
    }

    /**
     * Gets the limiarFracaoReais property value. The limiarFracaoReais property
     * @return float|null
    */
    public function getLimiarFracaoReais(): ?float {
        return $this->limiarFracaoReais;
    }

    /**
     * Gets the limiarMedianaReal property value. 0 = desligado.
     * @return float|null
    */
    public function getLimiarMedianaReal(): ?float {
        return $this->limiarMedianaReal;
    }

    /**
     * Gets the medianaReal property value. The medianaReal property
     * @return float|null
    */
    public function getMedianaReal(): ?float {
        return $this->medianaReal;
    }

    /**
     * Gets the mediaReal property value. The mediaReal property
     * @return float|null
    */
    public function getMediaReal(): ?float {
        return $this->mediaReal;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeFloatValue('amostras', $this->getAmostras());
        $writer->writeFloatValue('fracaoReais', $this->getFracaoReais());
        $writer->writeFloatValue('limiarAmostras', $this->getLimiarAmostras());
        $writer->writeFloatValue('limiarFracaoReais', $this->getLimiarFracaoReais());
        $writer->writeFloatValue('limiarMedianaReal', $this->getLimiarMedianaReal());
        $writer->writeFloatValue('medianaReal', $this->getMedianaReal());
        $writer->writeFloatValue('mediaReal', $this->getMediaReal());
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
     * Sets the amostras property value. The amostras property
     * @param float|null $value Value to set for the amostras property.
    */
    public function setAmostras(?float $value): void {
        $this->amostras = $value;
    }

    /**
     * Sets the fracaoReais property value. Fração de quadros rotulados reais.
     * @param float|null $value Value to set for the fracaoReais property.
    */
    public function setFracaoReais(?float $value): void {
        $this->fracaoReais = $value;
    }

    /**
     * Sets the limiarAmostras property value. The limiarAmostras property
     * @param float|null $value Value to set for the limiarAmostras property.
    */
    public function setLimiarAmostras(?float $value): void {
        $this->limiarAmostras = $value;
    }

    /**
     * Sets the limiarFracaoReais property value. The limiarFracaoReais property
     * @param float|null $value Value to set for the limiarFracaoReais property.
    */
    public function setLimiarFracaoReais(?float $value): void {
        $this->limiarFracaoReais = $value;
    }

    /**
     * Sets the limiarMedianaReal property value. 0 = desligado.
     * @param float|null $value Value to set for the limiarMedianaReal property.
    */
    public function setLimiarMedianaReal(?float $value): void {
        $this->limiarMedianaReal = $value;
    }

    /**
     * Sets the medianaReal property value. The medianaReal property
     * @param float|null $value Value to set for the medianaReal property.
    */
    public function setMedianaReal(?float $value): void {
        $this->medianaReal = $value;
    }

    /**
     * Sets the mediaReal property value. The mediaReal property
     * @param float|null $value Value to set for the mediaReal property.
    */
    public function setMediaReal(?float $value): void {
        $this->mediaReal = $value;
    }

}
