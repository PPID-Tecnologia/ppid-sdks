<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CasoFinanceiroDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var CasoFinanceiroDto_adicional|null $adicional Adicional da validação facial na base governamental; `null` no template que não o usa.
    */
    private ?CasoFinanceiroDto_adicional $adicional = null;
    
    /**
     * @var CasoFinanceiroDto_base|null $base The base property
    */
    private ?CasoFinanceiroDto_base $base = null;
    
    /**
     * Instantiates a new CasoFinanceiroDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoFinanceiroDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoFinanceiroDto {
        return new CasoFinanceiroDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the adicional property value. Adicional da validação facial na base governamental; `null` no template que não o usa.
     * @return CasoFinanceiroDto_adicional|null
    */
    public function getAdicional(): ?CasoFinanceiroDto_adicional {
        return $this->adicional;
    }

    /**
     * Gets the base property value. The base property
     * @return CasoFinanceiroDto_base|null
    */
    public function getBase(): ?CasoFinanceiroDto_base {
        return $this->base;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'adicional' => fn(ParseNode $n) => $o->setAdicional($n->getEnumValue(CasoFinanceiroDto_adicional::class)),
            'base' => fn(ParseNode $n) => $o->setBase($n->getEnumValue(CasoFinanceiroDto_base::class)),
        ];
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeEnumValue('adicional', $this->getAdicional());
        $writer->writeEnumValue('base', $this->getBase());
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
     * Sets the adicional property value. Adicional da validação facial na base governamental; `null` no template que não o usa.
     * @param CasoFinanceiroDto_adicional|null $value Value to set for the adicional property.
    */
    public function setAdicional(?CasoFinanceiroDto_adicional $value): void {
        $this->adicional = $value;
    }

    /**
     * Sets the base property value. The base property
     * @param CasoFinanceiroDto_base|null $value Value to set for the base property.
    */
    public function setBase(?CasoFinanceiroDto_base $value): void {
        $this->base = $value;
    }

}
