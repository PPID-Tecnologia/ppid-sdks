<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class DocumentoResultadoDto_dados_naturalidade implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var DocumentoResultadoDto_dados_naturalidade_municipio|null $municipio The municipio property
    */
    private ?DocumentoResultadoDto_dados_naturalidade_municipio $municipio = null;
    
    /**
     * @var DocumentoResultadoDto_dados_naturalidade_uf|null $uf The uf property
    */
    private ?DocumentoResultadoDto_dados_naturalidade_uf $uf = null;
    
    /**
     * Instantiates a new DocumentoResultadoDto_dados_naturalidade and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return DocumentoResultadoDto_dados_naturalidade
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): DocumentoResultadoDto_dados_naturalidade {
        return new DocumentoResultadoDto_dados_naturalidade();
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
            'municipio' => fn(ParseNode $n) => $o->setMunicipio($n->getObjectValue([DocumentoResultadoDto_dados_naturalidade_municipio::class, 'createFromDiscriminatorValue'])),
            'uf' => fn(ParseNode $n) => $o->setUf($n->getObjectValue([DocumentoResultadoDto_dados_naturalidade_uf::class, 'createFromDiscriminatorValue'])),
        ];
    }

    /**
     * Gets the municipio property value. The municipio property
     * @return DocumentoResultadoDto_dados_naturalidade_municipio|null
    */
    public function getMunicipio(): ?DocumentoResultadoDto_dados_naturalidade_municipio {
        return $this->municipio;
    }

    /**
     * Gets the uf property value. The uf property
     * @return DocumentoResultadoDto_dados_naturalidade_uf|null
    */
    public function getUf(): ?DocumentoResultadoDto_dados_naturalidade_uf {
        return $this->uf;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeObjectValue('municipio', $this->getMunicipio());
        $writer->writeObjectValue('uf', $this->getUf());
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
     * Sets the municipio property value. The municipio property
     * @param DocumentoResultadoDto_dados_naturalidade_municipio|null $value Value to set for the municipio property.
    */
    public function setMunicipio(?DocumentoResultadoDto_dados_naturalidade_municipio $value): void {
        $this->municipio = $value;
    }

    /**
     * Sets the uf property value. The uf property
     * @param DocumentoResultadoDto_dados_naturalidade_uf|null $value Value to set for the uf property.
    */
    public function setUf(?DocumentoResultadoDto_dados_naturalidade_uf $value): void {
        $this->uf = $value;
    }

}
