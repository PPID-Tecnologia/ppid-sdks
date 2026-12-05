<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CasoLeituraDocumentoDto_dados_estrangeiro implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var CasoLeituraDocumentoDto_dados_estrangeiro_classificacao|null $classificacao The classificacao property
    */
    private ?CasoLeituraDocumentoDto_dados_estrangeiro_classificacao $classificacao = null;
    
    /**
     * @var CasoLeituraDocumentoDto_dados_estrangeiro_passaporte|null $passaporte The passaporte property
    */
    private ?CasoLeituraDocumentoDto_dados_estrangeiro_passaporte $passaporte = null;
    
    /**
     * @var CasoLeituraDocumentoDto_dados_estrangeiro_rnm|null $rnm The rnm property
    */
    private ?CasoLeituraDocumentoDto_dados_estrangeiro_rnm $rnm = null;
    
    /**
     * Instantiates a new CasoLeituraDocumentoDto_dados_estrangeiro and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoLeituraDocumentoDto_dados_estrangeiro
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoLeituraDocumentoDto_dados_estrangeiro {
        return new CasoLeituraDocumentoDto_dados_estrangeiro();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the classificacao property value. The classificacao property
     * @return CasoLeituraDocumentoDto_dados_estrangeiro_classificacao|null
    */
    public function getClassificacao(): ?CasoLeituraDocumentoDto_dados_estrangeiro_classificacao {
        return $this->classificacao;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'classificacao' => fn(ParseNode $n) => $o->setClassificacao($n->getObjectValue([CasoLeituraDocumentoDto_dados_estrangeiro_classificacao::class, 'createFromDiscriminatorValue'])),
            'passaporte' => fn(ParseNode $n) => $o->setPassaporte($n->getObjectValue([CasoLeituraDocumentoDto_dados_estrangeiro_passaporte::class, 'createFromDiscriminatorValue'])),
            'rnm' => fn(ParseNode $n) => $o->setRnm($n->getObjectValue([CasoLeituraDocumentoDto_dados_estrangeiro_rnm::class, 'createFromDiscriminatorValue'])),
        ];
    }

    /**
     * Gets the passaporte property value. The passaporte property
     * @return CasoLeituraDocumentoDto_dados_estrangeiro_passaporte|null
    */
    public function getPassaporte(): ?CasoLeituraDocumentoDto_dados_estrangeiro_passaporte {
        return $this->passaporte;
    }

    /**
     * Gets the rnm property value. The rnm property
     * @return CasoLeituraDocumentoDto_dados_estrangeiro_rnm|null
    */
    public function getRnm(): ?CasoLeituraDocumentoDto_dados_estrangeiro_rnm {
        return $this->rnm;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeObjectValue('classificacao', $this->getClassificacao());
        $writer->writeObjectValue('passaporte', $this->getPassaporte());
        $writer->writeObjectValue('rnm', $this->getRnm());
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
     * Sets the classificacao property value. The classificacao property
     * @param CasoLeituraDocumentoDto_dados_estrangeiro_classificacao|null $value Value to set for the classificacao property.
    */
    public function setClassificacao(?CasoLeituraDocumentoDto_dados_estrangeiro_classificacao $value): void {
        $this->classificacao = $value;
    }

    /**
     * Sets the passaporte property value. The passaporte property
     * @param CasoLeituraDocumentoDto_dados_estrangeiro_passaporte|null $value Value to set for the passaporte property.
    */
    public function setPassaporte(?CasoLeituraDocumentoDto_dados_estrangeiro_passaporte $value): void {
        $this->passaporte = $value;
    }

    /**
     * Sets the rnm property value. The rnm property
     * @param CasoLeituraDocumentoDto_dados_estrangeiro_rnm|null $value Value to set for the rnm property.
    */
    public function setRnm(?CasoLeituraDocumentoDto_dados_estrangeiro_rnm $value): void {
        $this->rnm = $value;
    }

}
