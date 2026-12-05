<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class DocumentoDesfechoDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var DocumentoDesfechoDto_desfecho|null $desfecho Desfecho sem dados do documento (`concluida` só sem resultado de produção gravado).
    */
    private ?DocumentoDesfechoDto_desfecho $desfecho = null;
    
    /**
     * @var DocumentoDesfechoDto_estado|null $estado The estado property
    */
    private ?DocumentoDesfechoDto_estado $estado = null;
    
    /**
     * @var string|null $id The id property
    */
    private ?string $id = null;
    
    /**
     * Instantiates a new DocumentoDesfechoDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return DocumentoDesfechoDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): DocumentoDesfechoDto {
        return new DocumentoDesfechoDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the desfecho property value. Desfecho sem dados do documento (`concluida` só sem resultado de produção gravado).
     * @return DocumentoDesfechoDto_desfecho|null
    */
    public function getDesfecho(): ?DocumentoDesfechoDto_desfecho {
        return $this->desfecho;
    }

    /**
     * Gets the estado property value. The estado property
     * @return DocumentoDesfechoDto_estado|null
    */
    public function getEstado(): ?DocumentoDesfechoDto_estado {
        return $this->estado;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'desfecho' => fn(ParseNode $n) => $o->setDesfecho($n->getEnumValue(DocumentoDesfechoDto_desfecho::class)),
            'estado' => fn(ParseNode $n) => $o->setEstado($n->getEnumValue(DocumentoDesfechoDto_estado::class)),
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
        $writer->writeEnumValue('desfecho', $this->getDesfecho());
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
     * Sets the desfecho property value. Desfecho sem dados do documento (`concluida` só sem resultado de produção gravado).
     * @param DocumentoDesfechoDto_desfecho|null $value Value to set for the desfecho property.
    */
    public function setDesfecho(?DocumentoDesfechoDto_desfecho $value): void {
        $this->desfecho = $value;
    }

    /**
     * Sets the estado property value. The estado property
     * @param DocumentoDesfechoDto_estado|null $value Value to set for the estado property.
    */
    public function setEstado(?DocumentoDesfechoDto_estado $value): void {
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
