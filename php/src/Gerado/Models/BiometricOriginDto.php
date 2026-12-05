<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class BiometricOriginDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $credencial Nome da credencial de API; só em `api`.
    */
    private ?string $credencial = null;
    
    /**
     * @var BiometricOriginDto_tipo|null $tipo The tipo property
    */
    private ?BiometricOriginDto_tipo $tipo = null;
    
    /**
     * Instantiates a new BiometricOriginDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return BiometricOriginDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): BiometricOriginDto {
        return new BiometricOriginDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the credencial property value. Nome da credencial de API; só em `api`.
     * @return string|null
    */
    public function getCredencial(): ?string {
        return $this->credencial;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'credencial' => fn(ParseNode $n) => $o->setCredencial($n->getStringValue()),
            'tipo' => fn(ParseNode $n) => $o->setTipo($n->getEnumValue(BiometricOriginDto_tipo::class)),
        ];
    }

    /**
     * Gets the tipo property value. The tipo property
     * @return BiometricOriginDto_tipo|null
    */
    public function getTipo(): ?BiometricOriginDto_tipo {
        return $this->tipo;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('credencial', $this->getCredencial());
        $writer->writeEnumValue('tipo', $this->getTipo());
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
     * Sets the credencial property value. Nome da credencial de API; só em `api`.
     * @param string|null $value Value to set for the credencial property.
    */
    public function setCredencial(?string $value): void {
        $this->credencial = $value;
    }

    /**
     * Sets the tipo property value. The tipo property
     * @param BiometricOriginDto_tipo|null $value Value to set for the tipo property.
    */
    public function setTipo(?BiometricOriginDto_tipo $value): void {
        $this->tipo = $value;
    }

}
