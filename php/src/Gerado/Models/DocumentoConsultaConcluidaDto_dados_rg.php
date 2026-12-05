<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class DocumentoConsultaConcluidaDto_dados_rg implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var DocumentoConsultaConcluidaDto_dados_rg_dataExpedicao|null $dataExpedicao The dataExpedicao property
    */
    private ?DocumentoConsultaConcluidaDto_dados_rg_dataExpedicao $dataExpedicao = null;
    
    /**
     * @var DocumentoConsultaConcluidaDto_dados_rg_numero|null $numero The numero property
    */
    private ?DocumentoConsultaConcluidaDto_dados_rg_numero $numero = null;
    
    /**
     * @var DocumentoConsultaConcluidaDto_dados_rg_orgaoEmissor|null $orgaoEmissor The orgaoEmissor property
    */
    private ?DocumentoConsultaConcluidaDto_dados_rg_orgaoEmissor $orgaoEmissor = null;
    
    /**
     * @var DocumentoConsultaConcluidaDto_dados_rg_uf|null $uf The uf property
    */
    private ?DocumentoConsultaConcluidaDto_dados_rg_uf $uf = null;
    
    /**
     * Instantiates a new DocumentoConsultaConcluidaDto_dados_rg and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return DocumentoConsultaConcluidaDto_dados_rg
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): DocumentoConsultaConcluidaDto_dados_rg {
        return new DocumentoConsultaConcluidaDto_dados_rg();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the dataExpedicao property value. The dataExpedicao property
     * @return DocumentoConsultaConcluidaDto_dados_rg_dataExpedicao|null
    */
    public function getDataExpedicao(): ?DocumentoConsultaConcluidaDto_dados_rg_dataExpedicao {
        return $this->dataExpedicao;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'dataExpedicao' => fn(ParseNode $n) => $o->setDataExpedicao($n->getObjectValue([DocumentoConsultaConcluidaDto_dados_rg_dataExpedicao::class, 'createFromDiscriminatorValue'])),
            'numero' => fn(ParseNode $n) => $o->setNumero($n->getObjectValue([DocumentoConsultaConcluidaDto_dados_rg_numero::class, 'createFromDiscriminatorValue'])),
            'orgaoEmissor' => fn(ParseNode $n) => $o->setOrgaoEmissor($n->getObjectValue([DocumentoConsultaConcluidaDto_dados_rg_orgaoEmissor::class, 'createFromDiscriminatorValue'])),
            'uf' => fn(ParseNode $n) => $o->setUf($n->getObjectValue([DocumentoConsultaConcluidaDto_dados_rg_uf::class, 'createFromDiscriminatorValue'])),
        ];
    }

    /**
     * Gets the numero property value. The numero property
     * @return DocumentoConsultaConcluidaDto_dados_rg_numero|null
    */
    public function getNumero(): ?DocumentoConsultaConcluidaDto_dados_rg_numero {
        return $this->numero;
    }

    /**
     * Gets the orgaoEmissor property value. The orgaoEmissor property
     * @return DocumentoConsultaConcluidaDto_dados_rg_orgaoEmissor|null
    */
    public function getOrgaoEmissor(): ?DocumentoConsultaConcluidaDto_dados_rg_orgaoEmissor {
        return $this->orgaoEmissor;
    }

    /**
     * Gets the uf property value. The uf property
     * @return DocumentoConsultaConcluidaDto_dados_rg_uf|null
    */
    public function getUf(): ?DocumentoConsultaConcluidaDto_dados_rg_uf {
        return $this->uf;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeObjectValue('dataExpedicao', $this->getDataExpedicao());
        $writer->writeObjectValue('numero', $this->getNumero());
        $writer->writeObjectValue('orgaoEmissor', $this->getOrgaoEmissor());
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
     * Sets the dataExpedicao property value. The dataExpedicao property
     * @param DocumentoConsultaConcluidaDto_dados_rg_dataExpedicao|null $value Value to set for the dataExpedicao property.
    */
    public function setDataExpedicao(?DocumentoConsultaConcluidaDto_dados_rg_dataExpedicao $value): void {
        $this->dataExpedicao = $value;
    }

    /**
     * Sets the numero property value. The numero property
     * @param DocumentoConsultaConcluidaDto_dados_rg_numero|null $value Value to set for the numero property.
    */
    public function setNumero(?DocumentoConsultaConcluidaDto_dados_rg_numero $value): void {
        $this->numero = $value;
    }

    /**
     * Sets the orgaoEmissor property value. The orgaoEmissor property
     * @param DocumentoConsultaConcluidaDto_dados_rg_orgaoEmissor|null $value Value to set for the orgaoEmissor property.
    */
    public function setOrgaoEmissor(?DocumentoConsultaConcluidaDto_dados_rg_orgaoEmissor $value): void {
        $this->orgaoEmissor = $value;
    }

    /**
     * Sets the uf property value. The uf property
     * @param DocumentoConsultaConcluidaDto_dados_rg_uf|null $value Value to set for the uf property.
    */
    public function setUf(?DocumentoConsultaConcluidaDto_dados_rg_uf $value): void {
        $this->uf = $value;
    }

}
