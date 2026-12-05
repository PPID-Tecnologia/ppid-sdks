<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CasoAuditoriaLivenessDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $decididaEm The decididaEm property
    */
    private ?string $decididaEm = null;
    
    /**
     * @var string|null $decisao The decisao property
    */
    private ?string $decisao = null;
    
    /**
     * @var CasoDesafiosAuditadosDto|null $desafios The desafios property
    */
    private ?CasoDesafiosAuditadosDto $desafios = null;
    
    /**
     * @var CasoAuditoriaLivenessDto_frontal|null $frontal Selfie frontal.
    */
    private ?CasoAuditoriaLivenessDto_frontal $frontal = null;
    
    /**
     * @var CasoAuditoriaLivenessDto_luz|null $luz The luz property
    */
    private ?CasoAuditoriaLivenessDto_luz $luz = null;
    
    /**
     * @var string|null $motivo The motivo property
    */
    private ?string $motivo = null;
    
    /**
     * @var CasoAuditoriaLivenessDto_rosto|null $rosto The rosto property
    */
    private ?CasoAuditoriaLivenessDto_rosto $rosto = null;
    
    /**
     * @var CasoAuditoriaLivenessDto_spoof|null $spoof The spoof property
    */
    private ?CasoAuditoriaLivenessDto_spoof $spoof = null;
    
    /**
     * @var float|null $tentativa Número da tentativa decisiva na sessão.
    */
    private ?float $tentativa = null;
    
    /**
     * @var float|null $tentativas Tentativas em todas as sessões da Liveness do caso.
    */
    private ?float $tentativas = null;
    
    /**
     * Instantiates a new CasoAuditoriaLivenessDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoAuditoriaLivenessDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoAuditoriaLivenessDto {
        return new CasoAuditoriaLivenessDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the decididaEm property value. The decididaEm property
     * @return string|null
    */
    public function getDecididaEm(): ?string {
        return $this->decididaEm;
    }

    /**
     * Gets the decisao property value. The decisao property
     * @return string|null
    */
    public function getDecisao(): ?string {
        return $this->decisao;
    }

    /**
     * Gets the desafios property value. The desafios property
     * @return CasoDesafiosAuditadosDto|null
    */
    public function getDesafios(): ?CasoDesafiosAuditadosDto {
        return $this->desafios;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'decididaEm' => fn(ParseNode $n) => $o->setDecididaEm($n->getStringValue()),
            'decisao' => fn(ParseNode $n) => $o->setDecisao($n->getStringValue()),
            'desafios' => fn(ParseNode $n) => $o->setDesafios($n->getObjectValue([CasoDesafiosAuditadosDto::class, 'createFromDiscriminatorValue'])),
            'frontal' => fn(ParseNode $n) => $o->setFrontal($n->getObjectValue([CasoAuditoriaLivenessDto_frontal::class, 'createFromDiscriminatorValue'])),
            'luz' => fn(ParseNode $n) => $o->setLuz($n->getObjectValue([CasoAuditoriaLivenessDto_luz::class, 'createFromDiscriminatorValue'])),
            'motivo' => fn(ParseNode $n) => $o->setMotivo($n->getStringValue()),
            'rosto' => fn(ParseNode $n) => $o->setRosto($n->getObjectValue([CasoAuditoriaLivenessDto_rosto::class, 'createFromDiscriminatorValue'])),
            'spoof' => fn(ParseNode $n) => $o->setSpoof($n->getObjectValue([CasoAuditoriaLivenessDto_spoof::class, 'createFromDiscriminatorValue'])),
            'tentativa' => fn(ParseNode $n) => $o->setTentativa($n->getFloatValue()),
            'tentativas' => fn(ParseNode $n) => $o->setTentativas($n->getFloatValue()),
        ];
    }

    /**
     * Gets the frontal property value. Selfie frontal.
     * @return CasoAuditoriaLivenessDto_frontal|null
    */
    public function getFrontal(): ?CasoAuditoriaLivenessDto_frontal {
        return $this->frontal;
    }

    /**
     * Gets the luz property value. The luz property
     * @return CasoAuditoriaLivenessDto_luz|null
    */
    public function getLuz(): ?CasoAuditoriaLivenessDto_luz {
        return $this->luz;
    }

    /**
     * Gets the motivo property value. The motivo property
     * @return string|null
    */
    public function getMotivo(): ?string {
        return $this->motivo;
    }

    /**
     * Gets the rosto property value. The rosto property
     * @return CasoAuditoriaLivenessDto_rosto|null
    */
    public function getRosto(): ?CasoAuditoriaLivenessDto_rosto {
        return $this->rosto;
    }

    /**
     * Gets the spoof property value. The spoof property
     * @return CasoAuditoriaLivenessDto_spoof|null
    */
    public function getSpoof(): ?CasoAuditoriaLivenessDto_spoof {
        return $this->spoof;
    }

    /**
     * Gets the tentativa property value. Número da tentativa decisiva na sessão.
     * @return float|null
    */
    public function getTentativa(): ?float {
        return $this->tentativa;
    }

    /**
     * Gets the tentativas property value. Tentativas em todas as sessões da Liveness do caso.
     * @return float|null
    */
    public function getTentativas(): ?float {
        return $this->tentativas;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('decididaEm', $this->getDecididaEm());
        $writer->writeStringValue('decisao', $this->getDecisao());
        $writer->writeObjectValue('desafios', $this->getDesafios());
        $writer->writeObjectValue('frontal', $this->getFrontal());
        $writer->writeObjectValue('luz', $this->getLuz());
        $writer->writeStringValue('motivo', $this->getMotivo());
        $writer->writeObjectValue('rosto', $this->getRosto());
        $writer->writeObjectValue('spoof', $this->getSpoof());
        $writer->writeFloatValue('tentativa', $this->getTentativa());
        $writer->writeFloatValue('tentativas', $this->getTentativas());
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
     * Sets the decididaEm property value. The decididaEm property
     * @param string|null $value Value to set for the decididaEm property.
    */
    public function setDecididaEm(?string $value): void {
        $this->decididaEm = $value;
    }

    /**
     * Sets the decisao property value. The decisao property
     * @param string|null $value Value to set for the decisao property.
    */
    public function setDecisao(?string $value): void {
        $this->decisao = $value;
    }

    /**
     * Sets the desafios property value. The desafios property
     * @param CasoDesafiosAuditadosDto|null $value Value to set for the desafios property.
    */
    public function setDesafios(?CasoDesafiosAuditadosDto $value): void {
        $this->desafios = $value;
    }

    /**
     * Sets the frontal property value. Selfie frontal.
     * @param CasoAuditoriaLivenessDto_frontal|null $value Value to set for the frontal property.
    */
    public function setFrontal(?CasoAuditoriaLivenessDto_frontal $value): void {
        $this->frontal = $value;
    }

    /**
     * Sets the luz property value. The luz property
     * @param CasoAuditoriaLivenessDto_luz|null $value Value to set for the luz property.
    */
    public function setLuz(?CasoAuditoriaLivenessDto_luz $value): void {
        $this->luz = $value;
    }

    /**
     * Sets the motivo property value. The motivo property
     * @param string|null $value Value to set for the motivo property.
    */
    public function setMotivo(?string $value): void {
        $this->motivo = $value;
    }

    /**
     * Sets the rosto property value. The rosto property
     * @param CasoAuditoriaLivenessDto_rosto|null $value Value to set for the rosto property.
    */
    public function setRosto(?CasoAuditoriaLivenessDto_rosto $value): void {
        $this->rosto = $value;
    }

    /**
     * Sets the spoof property value. The spoof property
     * @param CasoAuditoriaLivenessDto_spoof|null $value Value to set for the spoof property.
    */
    public function setSpoof(?CasoAuditoriaLivenessDto_spoof $value): void {
        $this->spoof = $value;
    }

    /**
     * Sets the tentativa property value. Número da tentativa decisiva na sessão.
     * @param float|null $value Value to set for the tentativa property.
    */
    public function setTentativa(?float $value): void {
        $this->tentativa = $value;
    }

    /**
     * Sets the tentativas property value. Tentativas em todas as sessões da Liveness do caso.
     * @param float|null $value Value to set for the tentativas property.
    */
    public function setTentativas(?float $value): void {
        $this->tentativas = $value;
    }

}
