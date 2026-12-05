<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class DocumentoItemDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $admitidoEm The admitidoEm property
    */
    private ?string $admitidoEm = null;
    
    /**
     * @var string|null $concluidoEm The concluidoEm property
    */
    private ?string $concluidoEm = null;
    
    /**
     * @var DocumentoItemDto_desfecho|null $desfecho The desfecho property
    */
    private ?DocumentoItemDto_desfecho $desfecho = null;
    
    /**
     * @var DocumentoItemDto_estado|null $estado The estado property
    */
    private ?DocumentoItemDto_estado $estado = null;
    
    /**
     * @var string|null $id The id property
    */
    private ?string $id = null;
    
    /**
     * @var DocumentoItemDto_tipo|null $tipo The tipo property
    */
    private ?DocumentoItemDto_tipo $tipo = null;
    
    /**
     * Instantiates a new DocumentoItemDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return DocumentoItemDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): DocumentoItemDto {
        return new DocumentoItemDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the admitidoEm property value. The admitidoEm property
     * @return string|null
    */
    public function getAdmitidoEm(): ?string {
        return $this->admitidoEm;
    }

    /**
     * Gets the concluidoEm property value. The concluidoEm property
     * @return string|null
    */
    public function getConcluidoEm(): ?string {
        return $this->concluidoEm;
    }

    /**
     * Gets the desfecho property value. The desfecho property
     * @return DocumentoItemDto_desfecho|null
    */
    public function getDesfecho(): ?DocumentoItemDto_desfecho {
        return $this->desfecho;
    }

    /**
     * Gets the estado property value. The estado property
     * @return DocumentoItemDto_estado|null
    */
    public function getEstado(): ?DocumentoItemDto_estado {
        return $this->estado;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'admitidoEm' => fn(ParseNode $n) => $o->setAdmitidoEm($n->getStringValue()),
            'concluidoEm' => fn(ParseNode $n) => $o->setConcluidoEm($n->getStringValue()),
            'desfecho' => fn(ParseNode $n) => $o->setDesfecho($n->getEnumValue(DocumentoItemDto_desfecho::class)),
            'estado' => fn(ParseNode $n) => $o->setEstado($n->getEnumValue(DocumentoItemDto_estado::class)),
            'id' => fn(ParseNode $n) => $o->setId($n->getStringValue()),
            'tipo' => fn(ParseNode $n) => $o->setTipo($n->getEnumValue(DocumentoItemDto_tipo::class)),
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
     * Gets the tipo property value. The tipo property
     * @return DocumentoItemDto_tipo|null
    */
    public function getTipo(): ?DocumentoItemDto_tipo {
        return $this->tipo;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('admitidoEm', $this->getAdmitidoEm());
        $writer->writeStringValue('concluidoEm', $this->getConcluidoEm());
        $writer->writeEnumValue('desfecho', $this->getDesfecho());
        $writer->writeEnumValue('estado', $this->getEstado());
        $writer->writeStringValue('id', $this->getId());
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
     * Sets the admitidoEm property value. The admitidoEm property
     * @param string|null $value Value to set for the admitidoEm property.
    */
    public function setAdmitidoEm(?string $value): void {
        $this->admitidoEm = $value;
    }

    /**
     * Sets the concluidoEm property value. The concluidoEm property
     * @param string|null $value Value to set for the concluidoEm property.
    */
    public function setConcluidoEm(?string $value): void {
        $this->concluidoEm = $value;
    }

    /**
     * Sets the desfecho property value. The desfecho property
     * @param DocumentoItemDto_desfecho|null $value Value to set for the desfecho property.
    */
    public function setDesfecho(?DocumentoItemDto_desfecho $value): void {
        $this->desfecho = $value;
    }

    /**
     * Sets the estado property value. The estado property
     * @param DocumentoItemDto_estado|null $value Value to set for the estado property.
    */
    public function setEstado(?DocumentoItemDto_estado $value): void {
        $this->estado = $value;
    }

    /**
     * Sets the id property value. The id property
     * @param string|null $value Value to set for the id property.
    */
    public function setId(?string $value): void {
        $this->id = $value;
    }

    /**
     * Sets the tipo property value. The tipo property
     * @param DocumentoItemDto_tipo|null $value Value to set for the tipo property.
    */
    public function setTipo(?DocumentoItemDto_tipo $value): void {
        $this->tipo = $value;
    }

}
