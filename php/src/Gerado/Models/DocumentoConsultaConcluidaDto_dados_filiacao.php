<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class DocumentoConsultaConcluidaDto_dados_filiacao implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var DocumentoConsultaConcluidaDto_dados_filiacao_avosMaternos|null $avosMaternos The avosMaternos property
    */
    private ?DocumentoConsultaConcluidaDto_dados_filiacao_avosMaternos $avosMaternos = null;
    
    /**
     * @var DocumentoConsultaConcluidaDto_dados_filiacao_avosPaternos|null $avosPaternos The avosPaternos property
    */
    private ?DocumentoConsultaConcluidaDto_dados_filiacao_avosPaternos $avosPaternos = null;
    
    /**
     * @var DocumentoConsultaConcluidaDto_dados_filiacao_mae|null $mae The mae property
    */
    private ?DocumentoConsultaConcluidaDto_dados_filiacao_mae $mae = null;
    
    /**
     * @var DocumentoConsultaConcluidaDto_dados_filiacao_pai|null $pai The pai property
    */
    private ?DocumentoConsultaConcluidaDto_dados_filiacao_pai $pai = null;
    
    /**
     * Instantiates a new DocumentoConsultaConcluidaDto_dados_filiacao and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return DocumentoConsultaConcluidaDto_dados_filiacao
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): DocumentoConsultaConcluidaDto_dados_filiacao {
        return new DocumentoConsultaConcluidaDto_dados_filiacao();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the avosMaternos property value. The avosMaternos property
     * @return DocumentoConsultaConcluidaDto_dados_filiacao_avosMaternos|null
    */
    public function getAvosMaternos(): ?DocumentoConsultaConcluidaDto_dados_filiacao_avosMaternos {
        return $this->avosMaternos;
    }

    /**
     * Gets the avosPaternos property value. The avosPaternos property
     * @return DocumentoConsultaConcluidaDto_dados_filiacao_avosPaternos|null
    */
    public function getAvosPaternos(): ?DocumentoConsultaConcluidaDto_dados_filiacao_avosPaternos {
        return $this->avosPaternos;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'avosMaternos' => fn(ParseNode $n) => $o->setAvosMaternos($n->getObjectValue([DocumentoConsultaConcluidaDto_dados_filiacao_avosMaternos::class, 'createFromDiscriminatorValue'])),
            'avosPaternos' => fn(ParseNode $n) => $o->setAvosPaternos($n->getObjectValue([DocumentoConsultaConcluidaDto_dados_filiacao_avosPaternos::class, 'createFromDiscriminatorValue'])),
            'mae' => fn(ParseNode $n) => $o->setMae($n->getObjectValue([DocumentoConsultaConcluidaDto_dados_filiacao_mae::class, 'createFromDiscriminatorValue'])),
            'pai' => fn(ParseNode $n) => $o->setPai($n->getObjectValue([DocumentoConsultaConcluidaDto_dados_filiacao_pai::class, 'createFromDiscriminatorValue'])),
        ];
    }

    /**
     * Gets the mae property value. The mae property
     * @return DocumentoConsultaConcluidaDto_dados_filiacao_mae|null
    */
    public function getMae(): ?DocumentoConsultaConcluidaDto_dados_filiacao_mae {
        return $this->mae;
    }

    /**
     * Gets the pai property value. The pai property
     * @return DocumentoConsultaConcluidaDto_dados_filiacao_pai|null
    */
    public function getPai(): ?DocumentoConsultaConcluidaDto_dados_filiacao_pai {
        return $this->pai;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeObjectValue('avosMaternos', $this->getAvosMaternos());
        $writer->writeObjectValue('avosPaternos', $this->getAvosPaternos());
        $writer->writeObjectValue('mae', $this->getMae());
        $writer->writeObjectValue('pai', $this->getPai());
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
     * Sets the avosMaternos property value. The avosMaternos property
     * @param DocumentoConsultaConcluidaDto_dados_filiacao_avosMaternos|null $value Value to set for the avosMaternos property.
    */
    public function setAvosMaternos(?DocumentoConsultaConcluidaDto_dados_filiacao_avosMaternos $value): void {
        $this->avosMaternos = $value;
    }

    /**
     * Sets the avosPaternos property value. The avosPaternos property
     * @param DocumentoConsultaConcluidaDto_dados_filiacao_avosPaternos|null $value Value to set for the avosPaternos property.
    */
    public function setAvosPaternos(?DocumentoConsultaConcluidaDto_dados_filiacao_avosPaternos $value): void {
        $this->avosPaternos = $value;
    }

    /**
     * Sets the mae property value. The mae property
     * @param DocumentoConsultaConcluidaDto_dados_filiacao_mae|null $value Value to set for the mae property.
    */
    public function setMae(?DocumentoConsultaConcluidaDto_dados_filiacao_mae $value): void {
        $this->mae = $value;
    }

    /**
     * Sets the pai property value. The pai property
     * @param DocumentoConsultaConcluidaDto_dados_filiacao_pai|null $value Value to set for the pai property.
    */
    public function setPai(?DocumentoConsultaConcluidaDto_dados_filiacao_pai $value): void {
        $this->pai = $value;
    }

}
