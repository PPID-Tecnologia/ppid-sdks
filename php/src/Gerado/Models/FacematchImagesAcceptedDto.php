<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class FacematchImagesAcceptedDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var FacematchImagesAcceptedDto_estado|null $estado Imagens recebidas; o resultado sai pelo GET da operação.
    */
    private ?FacematchImagesAcceptedDto_estado $estado = null;
    
    /**
     * @var string|null $id The id property
    */
    private ?string $id = null;
    
    /**
     * Instantiates a new FacematchImagesAcceptedDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return FacematchImagesAcceptedDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): FacematchImagesAcceptedDto {
        return new FacematchImagesAcceptedDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the estado property value. Imagens recebidas; o resultado sai pelo GET da operação.
     * @return FacematchImagesAcceptedDto_estado|null
    */
    public function getEstado(): ?FacematchImagesAcceptedDto_estado {
        return $this->estado;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'estado' => fn(ParseNode $n) => $o->setEstado($n->getEnumValue(FacematchImagesAcceptedDto_estado::class)),
            'id' => fn(ParseNode $n) => $o->setId($n->getStringValue()),
        ];
    }

    /**
     * Gets the id property value. The id property
     * @return string|null
    */
    public function getId(): ?string {
        return $this->id;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeEnumValue('estado', $this->getEstado());
        $writer->writeStringValue('id', $this->getId());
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
     * Sets the estado property value. Imagens recebidas; o resultado sai pelo GET da operação.
     * @param FacematchImagesAcceptedDto_estado|null $value Value to set for the estado property.
    */
    public function setEstado(?FacematchImagesAcceptedDto_estado $value): void {
        $this->estado = $value;
    }

    /**
     * Sets the id property value. The id property
     * @param string|null $value Value to set for the id property.
    */
    public function setId(?string $value): void {
        $this->id = $value;
    }

}
