<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CasoLeituraDocumentoDto_dados_cnh implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var CasoLeituraDocumentoDto_dados_cnh_categoria|null $categoria The categoria property
    */
    private ?CasoLeituraDocumentoDto_dados_cnh_categoria $categoria = null;
    
    /**
     * @var CasoLeituraDocumentoDto_dados_cnh_espelho|null $espelho The espelho property
    */
    private ?CasoLeituraDocumentoDto_dados_cnh_espelho $espelho = null;
    
    /**
     * @var CasoLeituraDocumentoDto_dados_cnh_numeroRegistro|null $numeroRegistro The numeroRegistro property
    */
    private ?CasoLeituraDocumentoDto_dados_cnh_numeroRegistro $numeroRegistro = null;
    
    /**
     * @var CasoLeituraDocumentoDto_dados_cnh_observacoes|null $observacoes The observacoes property
    */
    private ?CasoLeituraDocumentoDto_dados_cnh_observacoes $observacoes = null;
    
    /**
     * @var CasoLeituraDocumentoDto_dados_cnh_primeiraHabilitacao|null $primeiraHabilitacao The primeiraHabilitacao property
    */
    private ?CasoLeituraDocumentoDto_dados_cnh_primeiraHabilitacao $primeiraHabilitacao = null;
    
    /**
     * @var CasoLeituraDocumentoDto_dados_cnh_renach|null $renach The renach property
    */
    private ?CasoLeituraDocumentoDto_dados_cnh_renach $renach = null;
    
    /**
     * Instantiates a new CasoLeituraDocumentoDto_dados_cnh and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoLeituraDocumentoDto_dados_cnh
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoLeituraDocumentoDto_dados_cnh {
        return new CasoLeituraDocumentoDto_dados_cnh();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the categoria property value. The categoria property
     * @return CasoLeituraDocumentoDto_dados_cnh_categoria|null
    */
    public function getCategoria(): ?CasoLeituraDocumentoDto_dados_cnh_categoria {
        return $this->categoria;
    }

    /**
     * Gets the espelho property value. The espelho property
     * @return CasoLeituraDocumentoDto_dados_cnh_espelho|null
    */
    public function getEspelho(): ?CasoLeituraDocumentoDto_dados_cnh_espelho {
        return $this->espelho;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'categoria' => fn(ParseNode $n) => $o->setCategoria($n->getObjectValue([CasoLeituraDocumentoDto_dados_cnh_categoria::class, 'createFromDiscriminatorValue'])),
            'espelho' => fn(ParseNode $n) => $o->setEspelho($n->getObjectValue([CasoLeituraDocumentoDto_dados_cnh_espelho::class, 'createFromDiscriminatorValue'])),
            'numeroRegistro' => fn(ParseNode $n) => $o->setNumeroRegistro($n->getObjectValue([CasoLeituraDocumentoDto_dados_cnh_numeroRegistro::class, 'createFromDiscriminatorValue'])),
            'observacoes' => fn(ParseNode $n) => $o->setObservacoes($n->getObjectValue([CasoLeituraDocumentoDto_dados_cnh_observacoes::class, 'createFromDiscriminatorValue'])),
            'primeiraHabilitacao' => fn(ParseNode $n) => $o->setPrimeiraHabilitacao($n->getObjectValue([CasoLeituraDocumentoDto_dados_cnh_primeiraHabilitacao::class, 'createFromDiscriminatorValue'])),
            'renach' => fn(ParseNode $n) => $o->setRenach($n->getObjectValue([CasoLeituraDocumentoDto_dados_cnh_renach::class, 'createFromDiscriminatorValue'])),
        ];
    }

    /**
     * Gets the numeroRegistro property value. The numeroRegistro property
     * @return CasoLeituraDocumentoDto_dados_cnh_numeroRegistro|null
    */
    public function getNumeroRegistro(): ?CasoLeituraDocumentoDto_dados_cnh_numeroRegistro {
        return $this->numeroRegistro;
    }

    /**
     * Gets the observacoes property value. The observacoes property
     * @return CasoLeituraDocumentoDto_dados_cnh_observacoes|null
    */
    public function getObservacoes(): ?CasoLeituraDocumentoDto_dados_cnh_observacoes {
        return $this->observacoes;
    }

    /**
     * Gets the primeiraHabilitacao property value. The primeiraHabilitacao property
     * @return CasoLeituraDocumentoDto_dados_cnh_primeiraHabilitacao|null
    */
    public function getPrimeiraHabilitacao(): ?CasoLeituraDocumentoDto_dados_cnh_primeiraHabilitacao {
        return $this->primeiraHabilitacao;
    }

    /**
     * Gets the renach property value. The renach property
     * @return CasoLeituraDocumentoDto_dados_cnh_renach|null
    */
    public function getRenach(): ?CasoLeituraDocumentoDto_dados_cnh_renach {
        return $this->renach;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeObjectValue('categoria', $this->getCategoria());
        $writer->writeObjectValue('espelho', $this->getEspelho());
        $writer->writeObjectValue('numeroRegistro', $this->getNumeroRegistro());
        $writer->writeObjectValue('observacoes', $this->getObservacoes());
        $writer->writeObjectValue('primeiraHabilitacao', $this->getPrimeiraHabilitacao());
        $writer->writeObjectValue('renach', $this->getRenach());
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
     * Sets the categoria property value. The categoria property
     * @param CasoLeituraDocumentoDto_dados_cnh_categoria|null $value Value to set for the categoria property.
    */
    public function setCategoria(?CasoLeituraDocumentoDto_dados_cnh_categoria $value): void {
        $this->categoria = $value;
    }

    /**
     * Sets the espelho property value. The espelho property
     * @param CasoLeituraDocumentoDto_dados_cnh_espelho|null $value Value to set for the espelho property.
    */
    public function setEspelho(?CasoLeituraDocumentoDto_dados_cnh_espelho $value): void {
        $this->espelho = $value;
    }

    /**
     * Sets the numeroRegistro property value. The numeroRegistro property
     * @param CasoLeituraDocumentoDto_dados_cnh_numeroRegistro|null $value Value to set for the numeroRegistro property.
    */
    public function setNumeroRegistro(?CasoLeituraDocumentoDto_dados_cnh_numeroRegistro $value): void {
        $this->numeroRegistro = $value;
    }

    /**
     * Sets the observacoes property value. The observacoes property
     * @param CasoLeituraDocumentoDto_dados_cnh_observacoes|null $value Value to set for the observacoes property.
    */
    public function setObservacoes(?CasoLeituraDocumentoDto_dados_cnh_observacoes $value): void {
        $this->observacoes = $value;
    }

    /**
     * Sets the primeiraHabilitacao property value. The primeiraHabilitacao property
     * @param CasoLeituraDocumentoDto_dados_cnh_primeiraHabilitacao|null $value Value to set for the primeiraHabilitacao property.
    */
    public function setPrimeiraHabilitacao(?CasoLeituraDocumentoDto_dados_cnh_primeiraHabilitacao $value): void {
        $this->primeiraHabilitacao = $value;
    }

    /**
     * Sets the renach property value. The renach property
     * @param CasoLeituraDocumentoDto_dados_cnh_renach|null $value Value to set for the renach property.
    */
    public function setRenach(?CasoLeituraDocumentoDto_dados_cnh_renach $value): void {
        $this->renach = $value;
    }

}
