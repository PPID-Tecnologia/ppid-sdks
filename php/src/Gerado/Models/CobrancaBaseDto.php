<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CobrancaBaseDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var CobrancaBaseDto_efeito|null $efeito Só com o processo concluído; `null` antes.
    */
    private ?CobrancaBaseDto_efeito $efeito = null;
    
    /**
     * @var ValorDto|null $valor Valor reservado da base (total da admissão).
    */
    private ?ValorDto $valor = null;
    
    /**
     * Instantiates a new CobrancaBaseDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CobrancaBaseDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CobrancaBaseDto {
        return new CobrancaBaseDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the efeito property value. Só com o processo concluído; `null` antes.
     * @return CobrancaBaseDto_efeito|null
    */
    public function getEfeito(): ?CobrancaBaseDto_efeito {
        return $this->efeito;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'efeito' => fn(ParseNode $n) => $o->setEfeito($n->getEnumValue(CobrancaBaseDto_efeito::class)),
            'valor' => fn(ParseNode $n) => $o->setValor($n->getObjectValue([ValorDto::class, 'createFromDiscriminatorValue'])),
        ];
    }

    /**
     * Gets the valor property value. Valor reservado da base (total da admissão).
     * @return ValorDto|null
    */
    public function getValor(): ?ValorDto {
        return $this->valor;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeEnumValue('efeito', $this->getEfeito());
        $writer->writeObjectValue('valor', $this->getValor());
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
     * Sets the efeito property value. Só com o processo concluído; `null` antes.
     * @param CobrancaBaseDto_efeito|null $value Value to set for the efeito property.
    */
    public function setEfeito(?CobrancaBaseDto_efeito $value): void {
        $this->efeito = $value;
    }

    /**
     * Sets the valor property value. Valor reservado da base (total da admissão).
     * @param ValorDto|null $value Value to set for the valor property.
    */
    public function setValor(?ValorDto $value): void {
        $this->valor = $value;
    }

}
