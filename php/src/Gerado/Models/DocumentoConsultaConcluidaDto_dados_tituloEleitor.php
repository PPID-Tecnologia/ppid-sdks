<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class DocumentoConsultaConcluidaDto_dados_tituloEleitor implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var DocumentoConsultaConcluidaDto_dados_tituloEleitor_numero|null $numero The numero property
    */
    private ?DocumentoConsultaConcluidaDto_dados_tituloEleitor_numero $numero = null;
    
    /**
     * @var DocumentoConsultaConcluidaDto_dados_tituloEleitor_secao|null $secao The secao property
    */
    private ?DocumentoConsultaConcluidaDto_dados_tituloEleitor_secao $secao = null;
    
    /**
     * @var DocumentoConsultaConcluidaDto_dados_tituloEleitor_zona|null $zona The zona property
    */
    private ?DocumentoConsultaConcluidaDto_dados_tituloEleitor_zona $zona = null;
    
    /**
     * Instantiates a new DocumentoConsultaConcluidaDto_dados_tituloEleitor and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return DocumentoConsultaConcluidaDto_dados_tituloEleitor
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): DocumentoConsultaConcluidaDto_dados_tituloEleitor {
        return new DocumentoConsultaConcluidaDto_dados_tituloEleitor();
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
            'numero' => fn(ParseNode $n) => $o->setNumero($n->getObjectValue([DocumentoConsultaConcluidaDto_dados_tituloEleitor_numero::class, 'createFromDiscriminatorValue'])),
            'secao' => fn(ParseNode $n) => $o->setSecao($n->getObjectValue([DocumentoConsultaConcluidaDto_dados_tituloEleitor_secao::class, 'createFromDiscriminatorValue'])),
            'zona' => fn(ParseNode $n) => $o->setZona($n->getObjectValue([DocumentoConsultaConcluidaDto_dados_tituloEleitor_zona::class, 'createFromDiscriminatorValue'])),
        ];
    }

    /**
     * Gets the numero property value. The numero property
     * @return DocumentoConsultaConcluidaDto_dados_tituloEleitor_numero|null
    */
    public function getNumero(): ?DocumentoConsultaConcluidaDto_dados_tituloEleitor_numero {
        return $this->numero;
    }

    /**
     * Gets the secao property value. The secao property
     * @return DocumentoConsultaConcluidaDto_dados_tituloEleitor_secao|null
    */
    public function getSecao(): ?DocumentoConsultaConcluidaDto_dados_tituloEleitor_secao {
        return $this->secao;
    }

    /**
     * Gets the zona property value. The zona property
     * @return DocumentoConsultaConcluidaDto_dados_tituloEleitor_zona|null
    */
    public function getZona(): ?DocumentoConsultaConcluidaDto_dados_tituloEleitor_zona {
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
     * @param DocumentoConsultaConcluidaDto_dados_tituloEleitor_numero|null $value Value to set for the numero property.
    */
    public function setNumero(?DocumentoConsultaConcluidaDto_dados_tituloEleitor_numero $value): void {
        $this->numero = $value;
    }

    /**
     * Sets the secao property value. The secao property
     * @param DocumentoConsultaConcluidaDto_dados_tituloEleitor_secao|null $value Value to set for the secao property.
    */
    public function setSecao(?DocumentoConsultaConcluidaDto_dados_tituloEleitor_secao $value): void {
        $this->secao = $value;
    }

    /**
     * Sets the zona property value. The zona property
     * @param DocumentoConsultaConcluidaDto_dados_tituloEleitor_zona|null $value Value to set for the zona property.
    */
    public function setZona(?DocumentoConsultaConcluidaDto_dados_tituloEleitor_zona $value): void {
        $this->zona = $value;
    }

}
