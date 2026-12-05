<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CasoDocumentoIdentificadoDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var float|null $confianca Confiança do tipo (0 a 1).
    */
    private ?float $confianca = null;
    
    /**
     * @var bool|null $facePresente Rosto presente; `null` em tipo sem foto.
    */
    private ?bool $facePresente = null;
    
    /**
     * @var string|null $modelo The modelo property
    */
    private ?string $modelo = null;
    
    /**
     * @var CasoDocumentoIdentificadoDto_tipo|null $tipo The tipo property
    */
    private ?CasoDocumentoIdentificadoDto_tipo $tipo = null;
    
    /**
     * @var string|null $ufEmissora The ufEmissora property
    */
    private ?string $ufEmissora = null;
    
    /**
     * Instantiates a new CasoDocumentoIdentificadoDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoDocumentoIdentificadoDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoDocumentoIdentificadoDto {
        return new CasoDocumentoIdentificadoDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the confianca property value. Confiança do tipo (0 a 1).
     * @return float|null
    */
    public function getConfianca(): ?float {
        return $this->confianca;
    }

    /**
     * Gets the facePresente property value. Rosto presente; `null` em tipo sem foto.
     * @return bool|null
    */
    public function getFacePresente(): ?bool {
        return $this->facePresente;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'confianca' => fn(ParseNode $n) => $o->setConfianca($n->getFloatValue()),
            'facePresente' => fn(ParseNode $n) => $o->setFacePresente($n->getBooleanValue()),
            'modelo' => fn(ParseNode $n) => $o->setModelo($n->getStringValue()),
            'tipo' => fn(ParseNode $n) => $o->setTipo($n->getEnumValue(CasoDocumentoIdentificadoDto_tipo::class)),
            'ufEmissora' => fn(ParseNode $n) => $o->setUfEmissora($n->getStringValue()),
        ];
    }

    /**
     * Gets the modelo property value. The modelo property
     * @return string|null
    */
    public function getModelo(): ?string {
        return $this->modelo;
    }

    /**
     * Gets the tipo property value. The tipo property
     * @return CasoDocumentoIdentificadoDto_tipo|null
    */
    public function getTipo(): ?CasoDocumentoIdentificadoDto_tipo {
        return $this->tipo;
    }

    /**
     * Gets the ufEmissora property value. The ufEmissora property
     * @return string|null
    */
    public function getUfEmissora(): ?string {
        return $this->ufEmissora;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeFloatValue('confianca', $this->getConfianca());
        $writer->writeBooleanValue('facePresente', $this->getFacePresente());
        $writer->writeStringValue('modelo', $this->getModelo());
        $writer->writeEnumValue('tipo', $this->getTipo());
        $writer->writeStringValue('ufEmissora', $this->getUfEmissora());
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
     * Sets the confianca property value. Confiança do tipo (0 a 1).
     * @param float|null $value Value to set for the confianca property.
    */
    public function setConfianca(?float $value): void {
        $this->confianca = $value;
    }

    /**
     * Sets the facePresente property value. Rosto presente; `null` em tipo sem foto.
     * @param bool|null $value Value to set for the facePresente property.
    */
    public function setFacePresente(?bool $value): void {
        $this->facePresente = $value;
    }

    /**
     * Sets the modelo property value. The modelo property
     * @param string|null $value Value to set for the modelo property.
    */
    public function setModelo(?string $value): void {
        $this->modelo = $value;
    }

    /**
     * Sets the tipo property value. The tipo property
     * @param CasoDocumentoIdentificadoDto_tipo|null $value Value to set for the tipo property.
    */
    public function setTipo(?CasoDocumentoIdentificadoDto_tipo $value): void {
        $this->tipo = $value;
    }

    /**
     * Sets the ufEmissora property value. The ufEmissora property
     * @param string|null $value Value to set for the ufEmissora property.
    */
    public function setUfEmissora(?string $value): void {
        $this->ufEmissora = $value;
    }

}
