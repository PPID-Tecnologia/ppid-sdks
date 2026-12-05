<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CasoLeituraDocumentoDto_dados_tituloEleitor implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var CasoLeituraDocumentoDto_dados_tituloEleitor_numero|null $numero The numero property
    */
    private ?CasoLeituraDocumentoDto_dados_tituloEleitor_numero $numero = null;
    
    /**
     * @var CasoLeituraDocumentoDto_dados_tituloEleitor_secao|null $secao The secao property
    */
    private ?CasoLeituraDocumentoDto_dados_tituloEleitor_secao $secao = null;
    
    /**
     * @var CasoLeituraDocumentoDto_dados_tituloEleitor_zona|null $zona The zona property
    */
    private ?CasoLeituraDocumentoDto_dados_tituloEleitor_zona $zona = null;
    
    /**
     * Instantiates a new CasoLeituraDocumentoDto_dados_tituloEleitor and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoLeituraDocumentoDto_dados_tituloEleitor
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoLeituraDocumentoDto_dados_tituloEleitor {
        return new CasoLeituraDocumentoDto_dados_tituloEleitor();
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
            'numero' => fn(ParseNode $n) => $o->setNumero($n->getObjectValue([CasoLeituraDocumentoDto_dados_tituloEleitor_numero::class, 'createFromDiscriminatorValue'])),
            'secao' => fn(ParseNode $n) => $o->setSecao($n->getObjectValue([CasoLeituraDocumentoDto_dados_tituloEleitor_secao::class, 'createFromDiscriminatorValue'])),
            'zona' => fn(ParseNode $n) => $o->setZona($n->getObjectValue([CasoLeituraDocumentoDto_dados_tituloEleitor_zona::class, 'createFromDiscriminatorValue'])),
        ];
    }

    /**
     * Gets the numero property value. The numero property
     * @return CasoLeituraDocumentoDto_dados_tituloEleitor_numero|null
    */
    public function getNumero(): ?CasoLeituraDocumentoDto_dados_tituloEleitor_numero {
        return $this->numero;
    }

    /**
     * Gets the secao property value. The secao property
     * @return CasoLeituraDocumentoDto_dados_tituloEleitor_secao|null
    */
    public function getSecao(): ?CasoLeituraDocumentoDto_dados_tituloEleitor_secao {
        return $this->secao;
    }

    /**
     * Gets the zona property value. The zona property
     * @return CasoLeituraDocumentoDto_dados_tituloEleitor_zona|null
    */
    public function getZona(): ?CasoLeituraDocumentoDto_dados_tituloEleitor_zona {
        return $this->zona;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeObjectValue('numero', $this->getNumero());
        $writer->writeObjectValue('secao', $this->getSecao());
        $writer->writeObjectValue('zona', $this->getZona());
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
     * @param CasoLeituraDocumentoDto_dados_tituloEleitor_numero|null $value Value to set for the numero property.
    */
    public function setNumero(?CasoLeituraDocumentoDto_dados_tituloEleitor_numero $value): void {
        $this->numero = $value;
    }

    /**
     * Sets the secao property value. The secao property
     * @param CasoLeituraDocumentoDto_dados_tituloEleitor_secao|null $value Value to set for the secao property.
    */
    public function setSecao(?CasoLeituraDocumentoDto_dados_tituloEleitor_secao $value): void {
        $this->secao = $value;
    }

    /**
     * Sets the zona property value. The zona property
     * @param CasoLeituraDocumentoDto_dados_tituloEleitor_zona|null $value Value to set for the zona property.
    */
    public function setZona(?CasoLeituraDocumentoDto_dados_tituloEleitor_zona $value): void {
        $this->zona = $value;
    }

}
