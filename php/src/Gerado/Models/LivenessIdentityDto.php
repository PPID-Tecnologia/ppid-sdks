<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;
use Microsoft\Kiota\Abstractions\Types\TypeUtils;

class LivenessIdentityDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var float|null $limiar Limiar de similaridade.
    */
    private ?float $limiar = null;
    
    /**
     * @var array<float>|null $rostosChave Rostos detectados em cada quadro-chave (o frontal primeiro).
    */
    private ?array $rostosChave = null;
    
    /**
     * @var array<float>|null $similaridades Similaridade de cada quadro-chave com o frontal.
    */
    private ?array $similaridades = null;
    
    /**
     * Instantiates a new LivenessIdentityDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return LivenessIdentityDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): LivenessIdentityDto {
        return new LivenessIdentityDto();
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
            'limiar' => fn(ParseNode $n) => $o->setLimiar($n->getFloatValue()),
            'rostosChave' => function (ParseNode $n) {
                $val = $n->getCollectionOfPrimitiveValues();
                if (is_array($val)) {
                    TypeUtils::validateCollectionValues($val, 'float');
                }
                /** @var array<float>|null $val */
                $this->setRostosChave($val);
            },
            'similaridades' => function (ParseNode $n) {
                $val = $n->getCollectionOfPrimitiveValues();
                if (is_array($val)) {
                    TypeUtils::validateCollectionValues($val, 'float');
                }
                /** @var array<float>|null $val */
                $this->setSimilaridades($val);
            },
        ];
    }

    /**
     * Gets the limiar property value. Limiar de similaridade.
     * @return float|null
    */
    public function getLimiar(): ?float {
        return $this->limiar;
    }

    /**
     * Gets the rostosChave property value. Rostos detectados em cada quadro-chave (o frontal primeiro).
     * @return array<float>|null
    */
    public function getRostosChave(): ?array {
        return $this->rostosChave;
    }

    /**
     * Gets the similaridades property value. Similaridade de cada quadro-chave com o frontal.
     * @return array<float>|null
    */
    public function getSimilaridades(): ?array {
        return $this->similaridades;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeFloatValue('limiar', $this->getLimiar());
        $writer->writeCollectionOfPrimitiveValues('rostosChave', $this->getRostosChave());
        $writer->writeCollectionOfPrimitiveValues('similaridades', $this->getSimilaridades());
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
     * Sets the limiar property value. Limiar de similaridade.
     * @param float|null $value Value to set for the limiar property.
    */
    public function setLimiar(?float $value): void {
        $this->limiar = $value;
    }

    /**
     * Sets the rostosChave property value. Rostos detectados em cada quadro-chave (o frontal primeiro).
     * @param array<float>|null $value Value to set for the rostosChave property.
    */
    public function setRostosChave(?array $value): void {
        $this->rostosChave = $value;
    }

    /**
     * Sets the similaridades property value. Similaridade de cada quadro-chave com o frontal.
     * @param array<float>|null $value Value to set for the similaridades property.
    */
    public function setSimilaridades(?array $value): void {
        $this->similaridades = $value;
    }

}
