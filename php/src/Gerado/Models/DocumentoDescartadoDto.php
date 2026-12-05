<?php

namespace Ppid\Sdk\Gerado\Models;

use DateTime;
use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class DocumentoDescartadoDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var DateTime|null $descartadoEm Fim do prazo de descarte (admissão + retenção): os dados do documento não são mais devolvidos.
    */
    private ?DateTime $descartadoEm = null;
    
    /**
     * @var DocumentoDescartadoDto_desfecho|null $desfecho Desfecho do documento.
    */
    private ?DocumentoDescartadoDto_desfecho $desfecho = null;
    
    /**
     * @var DocumentoDescartadoDto_documento|null $documento Tipo do documento identificado; `null` sem tipo único.
    */
    private ?DocumentoDescartadoDto_documento $documento = null;
    
    /**
     * @var DocumentoDescartadoDto_estado|null $estado The estado property
    */
    private ?DocumentoDescartadoDto_estado $estado = null;
    
    /**
     * @var string|null $id The id property
    */
    private ?string $id = null;
    
    /**
     * Instantiates a new DocumentoDescartadoDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return DocumentoDescartadoDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): DocumentoDescartadoDto {
        return new DocumentoDescartadoDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the descartadoEm property value. Fim do prazo de descarte (admissão + retenção): os dados do documento não são mais devolvidos.
     * @return DateTime|null
    */
    public function getDescartadoEm(): ?DateTime {
        return $this->descartadoEm;
    }

    /**
     * Gets the desfecho property value. Desfecho do documento.
     * @return DocumentoDescartadoDto_desfecho|null
    */
    public function getDesfecho(): ?DocumentoDescartadoDto_desfecho {
        return $this->desfecho;
    }

    /**
     * Gets the documento property value. Tipo do documento identificado; `null` sem tipo único.
     * @return DocumentoDescartadoDto_documento|null
    */
    public function getDocumento(): ?DocumentoDescartadoDto_documento {
        return $this->documento;
    }

    /**
     * Gets the estado property value. The estado property
     * @return DocumentoDescartadoDto_estado|null
    */
    public function getEstado(): ?DocumentoDescartadoDto_estado {
        return $this->estado;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'descartadoEm' => fn(ParseNode $n) => $o->setDescartadoEm($n->getDateTimeValue()),
            'desfecho' => fn(ParseNode $n) => $o->setDesfecho($n->getEnumValue(DocumentoDescartadoDto_desfecho::class)),
            'documento' => fn(ParseNode $n) => $o->setDocumento($n->getObjectValue([DocumentoDescartadoDto_documento::class, 'createFromDiscriminatorValue'])),
            'estado' => fn(ParseNode $n) => $o->setEstado($n->getEnumValue(DocumentoDescartadoDto_estado::class)),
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
        $writer->writeDateTimeValue('descartadoEm', $this->getDescartadoEm());
        $writer->writeEnumValue('desfecho', $this->getDesfecho());
        $writer->writeObjectValue('documento', $this->getDocumento());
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
     * Sets the descartadoEm property value. Fim do prazo de descarte (admissão + retenção): os dados do documento não são mais devolvidos.
     * @param DateTime|null $value Value to set for the descartadoEm property.
    */
    public function setDescartadoEm(?DateTime $value): void {
        $this->descartadoEm = $value;
    }

    /**
     * Sets the desfecho property value. Desfecho do documento.
     * @param DocumentoDescartadoDto_desfecho|null $value Value to set for the desfecho property.
    */
    public function setDesfecho(?DocumentoDescartadoDto_desfecho $value): void {
        $this->desfecho = $value;
    }

    /**
     * Sets the documento property value. Tipo do documento identificado; `null` sem tipo único.
     * @param DocumentoDescartadoDto_documento|null $value Value to set for the documento property.
    */
    public function setDocumento(?DocumentoDescartadoDto_documento $value): void {
        $this->documento = $value;
    }

    /**
     * Sets the estado property value. The estado property
     * @param DocumentoDescartadoDto_estado|null $value Value to set for the estado property.
    */
    public function setEstado(?DocumentoDescartadoDto_estado $value): void {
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
