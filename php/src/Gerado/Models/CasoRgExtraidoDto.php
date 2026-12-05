<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CasoRgExtraidoDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $numero The numero property
    */
    private ?string $numero = null;
    
    /**
     * @var string|null $orgaoEmissor The orgaoEmissor property
    */
    private ?string $orgaoEmissor = null;
    
    /**
     * @var string|null $uf The uf property
    */
    private ?string $uf = null;
    
    /**
     * Instantiates a new CasoRgExtraidoDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoRgExtraidoDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoRgExtraidoDto {
        return new CasoRgExtraidoDto();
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
            'numero' => fn(ParseNode $n) => $o->setNumero($n->getStringValue()),
            'orgaoEmissor' => fn(ParseNode $n) => $o->setOrgaoEmissor($n->getStringValue()),
            'uf' => fn(ParseNode $n) => $o->setUf($n->getStringValue()),
        ];
    }

    /**
     * Gets the numero property value. The numero property
     * @return string|null
    */
    public function getNumero(): ?string {
        return $this->numero;
    }

    /**
     * Gets the orgaoEmissor property value. The orgaoEmissor property
     * @return string|null
    */
    public function getOrgaoEmissor(): ?string {
        return $this->orgaoEmissor;
    }

    /**
     * Gets the uf property value. The uf property
     * @return string|null
    */
    public function getUf(): ?string {
        return $this->uf;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('numero', $this->getNumero());
        $writer->writeStringValue('orgaoEmissor', $this->getOrgaoEmissor());
        $writer->writeStringValue('uf', $this->getUf());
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
     * Sets the numero property value. The numero property
     * @param string|null $value Value to set for the numero property.
    */
    public function setNumero(?string $value): void {
        $this->numero = $value;
    }

    /**
     * Sets the orgaoEmissor property value. The orgaoEmissor property
     * @param string|null $value Value to set for the orgaoEmissor property.
    */
    public function setOrgaoEmissor(?string $value): void {
        $this->orgaoEmissor = $value;
    }

    /**
     * Sets the uf property value. The uf property
     * @param string|null $value Value to set for the uf property.
    */
    public function setUf(?string $value): void {
        $this->uf = $value;
    }

}
