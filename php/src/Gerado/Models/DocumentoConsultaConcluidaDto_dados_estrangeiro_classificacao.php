<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class DocumentoConsultaConcluidaDto_dados_estrangeiro_classificacao implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var float|null $confianca Confiança de 0 a 1.
    */
    private ?float $confianca = null;
    
    /**
     * @var string|null $valor Valor normalizado; `null` quando não lido.
    */
    private ?string $valor = null;
    
    /**
     * Instantiates a new DocumentoConsultaConcluidaDto_dados_estrangeiro_classificacao and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return DocumentoConsultaConcluidaDto_dados_estrangeiro_classificacao
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): DocumentoConsultaConcluidaDto_dados_estrangeiro_classificacao {
        return new DocumentoConsultaConcluidaDto_dados_estrangeiro_classificacao();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the confianca property value. Confiança de 0 a 1.
     * @return float|null
    */
    public function getConfianca(): ?float {
        return $this->confianca;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'confianca' => fn(ParseNode $n) => $o->setConfianca($n->getFloatValue()),
            'valor' => fn(ParseNode $n) => $o->setValor($n->getStringValue()),
        ];
    }

    /**
     * Gets the valor property value. Valor normalizado; `null` quando não lido.
     * @return string|null
    */
    public function getValor(): ?string {
        return $this->valor;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeFloatValue('confianca', $this->getConfianca());
        $writer->writeStringValue('valor', $this->getValor());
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
     * Sets the confianca property value. Confiança de 0 a 1.
     * @param float|null $value Value to set for the confianca property.
    */
    public function setConfianca(?float $value): void {
        $this->confianca = $value;
    }

    /**
     * Sets the valor property value. Valor normalizado; `null` quando não lido.
     * @param string|null $value Value to set for the valor property.
    */
    public function setValor(?string $value): void {
        $this->valor = $value;
    }

}
