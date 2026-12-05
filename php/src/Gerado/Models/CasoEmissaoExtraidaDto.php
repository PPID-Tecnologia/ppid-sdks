<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CasoEmissaoExtraidaDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $data Data civil `AAAA-MM-DD`, sem zona.
    */
    private ?string $data = null;
    
    /**
     * @var string|null $local The local property
    */
    private ?string $local = null;
    
    /**
     * @var string|null $orgao Órgão emissor, quando o documento é o próprio RG.
    */
    private ?string $orgao = null;
    
    /**
     * @var string|null $uf UF emissora do documento.
    */
    private ?string $uf = null;
    
    /**
     * Instantiates a new CasoEmissaoExtraidaDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoEmissaoExtraidaDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoEmissaoExtraidaDto {
        return new CasoEmissaoExtraidaDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the data property value. Data civil `AAAA-MM-DD`, sem zona.
     * @return string|null
    */
    public function getData(): ?string {
        return $this->data;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'data' => fn(ParseNode $n) => $o->setData($n->getStringValue()),
            'local' => fn(ParseNode $n) => $o->setLocal($n->getStringValue()),
            'orgao' => fn(ParseNode $n) => $o->setOrgao($n->getStringValue()),
            'uf' => fn(ParseNode $n) => $o->setUf($n->getStringValue()),
        ];
    }

    /**
     * Gets the local property value. The local property
     * @return string|null
    */
    public function getLocal(): ?string {
        return $this->local;
    }

    /**
     * Gets the orgao property value. Órgão emissor, quando o documento é o próprio RG.
     * @return string|null
    */
    public function getOrgao(): ?string {
        return $this->orgao;
    }

    /**
     * Gets the uf property value. UF emissora do documento.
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
        $writer->writeStringValue('data', $this->getData());
        $writer->writeStringValue('local', $this->getLocal());
        $writer->writeStringValue('orgao', $this->getOrgao());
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
     * Sets the data property value. Data civil `AAAA-MM-DD`, sem zona.
     * @param string|null $value Value to set for the data property.
    */
    public function setData(?string $value): void {
        $this->data = $value;
    }

    /**
     * Sets the local property value. The local property
     * @param string|null $value Value to set for the local property.
    */
    public function setLocal(?string $value): void {
        $this->local = $value;
    }

    /**
     * Sets the orgao property value. Órgão emissor, quando o documento é o próprio RG.
     * @param string|null $value Value to set for the orgao property.
    */
    public function setOrgao(?string $value): void {
        $this->orgao = $value;
    }

    /**
     * Sets the uf property value. UF emissora do documento.
     * @param string|null $value Value to set for the uf property.
    */
    public function setUf(?string $value): void {
        $this->uf = $value;
    }

}
