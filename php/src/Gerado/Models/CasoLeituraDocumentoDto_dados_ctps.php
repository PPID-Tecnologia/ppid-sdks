<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CasoLeituraDocumentoDto_dados_ctps implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var CasoLeituraDocumentoDto_dados_ctps_numero|null $numero The numero property
    */
    private ?CasoLeituraDocumentoDto_dados_ctps_numero $numero = null;
    
    /**
     * @var CasoLeituraDocumentoDto_dados_ctps_serie|null $serie The serie property
    */
    private ?CasoLeituraDocumentoDto_dados_ctps_serie $serie = null;
    
    /**
     * @var CasoLeituraDocumentoDto_dados_ctps_uf|null $uf The uf property
    */
    private ?CasoLeituraDocumentoDto_dados_ctps_uf $uf = null;
    
    /**
     * Instantiates a new CasoLeituraDocumentoDto_dados_ctps and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoLeituraDocumentoDto_dados_ctps
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoLeituraDocumentoDto_dados_ctps {
        return new CasoLeituraDocumentoDto_dados_ctps();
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
            'numero' => fn(ParseNode $n) => $o->setNumero($n->getObjectValue([CasoLeituraDocumentoDto_dados_ctps_numero::class, 'createFromDiscriminatorValue'])),
            'serie' => fn(ParseNode $n) => $o->setSerie($n->getObjectValue([CasoLeituraDocumentoDto_dados_ctps_serie::class, 'createFromDiscriminatorValue'])),
            'uf' => fn(ParseNode $n) => $o->setUf($n->getObjectValue([CasoLeituraDocumentoDto_dados_ctps_uf::class, 'createFromDiscriminatorValue'])),
        ];
    }

    /**
     * Gets the numero property value. The numero property
     * @return CasoLeituraDocumentoDto_dados_ctps_numero|null
    */
    public function getNumero(): ?CasoLeituraDocumentoDto_dados_ctps_numero {
        return $this->numero;
    }

    /**
     * Gets the serie property value. The serie property
     * @return CasoLeituraDocumentoDto_dados_ctps_serie|null
    */
    public function getSerie(): ?CasoLeituraDocumentoDto_dados_ctps_serie {
        return $this->serie;
    }

    /**
     * Gets the uf property value. The uf property
     * @return CasoLeituraDocumentoDto_dados_ctps_uf|null
    */
    public function getUf(): ?CasoLeituraDocumentoDto_dados_ctps_uf {
        return $this->uf;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeObjectValue('numero', $this->getNumero());
        $writer->writeObjectValue('serie', $this->getSerie());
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
     * Sets the numero property value. The numero property
     * @param CasoLeituraDocumentoDto_dados_ctps_numero|null $value Value to set for the numero property.
    */
    public function setNumero(?CasoLeituraDocumentoDto_dados_ctps_numero $value): void {
        $this->numero = $value;
    }

    /**
     * Sets the serie property value. The serie property
     * @param CasoLeituraDocumentoDto_dados_ctps_serie|null $value Value to set for the serie property.
    */
    public function setSerie(?CasoLeituraDocumentoDto_dados_ctps_serie $value): void {
        $this->serie = $value;
    }

    /**
     * Sets the uf property value. The uf property
     * @param CasoLeituraDocumentoDto_dados_ctps_uf|null $value Value to set for the uf property.
    */
    public function setUf(?CasoLeituraDocumentoDto_dados_ctps_uf $value): void {
        $this->uf = $value;
    }

}
