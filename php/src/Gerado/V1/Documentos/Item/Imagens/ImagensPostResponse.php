<?php

namespace Ppid\Sdk\Gerado\V1\Documentos\Item\Imagens;

use Microsoft\Kiota\Abstractions\Serialization\ComposedTypeWrapper;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;
use Ppid\Sdk\Gerado\Models\DocumentoDescartadoDto;
use Ppid\Sdk\Gerado\Models\DocumentoDesfechoDto;
use Ppid\Sdk\Gerado\Models\DocumentoResultadoDto;

/**
 * Composed type wrapper for classes DocumentoDescartadoDto, DocumentoDesfechoDto, DocumentoResultadoDto
*/
class ImagensPostResponse implements ComposedTypeWrapper, Parsable 
{
    /**
     * @var DocumentoDescartadoDto|null $documentoDescartadoDto Composed type representation for type DocumentoDescartadoDto
    */
    private ?DocumentoDescartadoDto $documentoDescartadoDto = null;
    
    /**
     * @var DocumentoDesfechoDto|null $documentoDesfechoDto Composed type representation for type DocumentoDesfechoDto
    */
    private ?DocumentoDesfechoDto $documentoDesfechoDto = null;
    
    /**
     * @var DocumentoResultadoDto|null $documentoResultadoDto Composed type representation for type DocumentoResultadoDto
    */
    private ?DocumentoResultadoDto $documentoResultadoDto = null;
    
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return ImagensPostResponse
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): ImagensPostResponse {
        $result = new ImagensPostResponse();
        return $result;
    }

    /**
     * Gets the DocumentoDescartadoDto property value. Composed type representation for type DocumentoDescartadoDto
     * @return DocumentoDescartadoDto|null
    */
    public function getDocumentoDescartadoDto(): ?DocumentoDescartadoDto {
        return $this->documentoDescartadoDto;
    }

    /**
     * Gets the DocumentoDesfechoDto property value. Composed type representation for type DocumentoDesfechoDto
     * @return DocumentoDesfechoDto|null
    */
    public function getDocumentoDesfechoDto(): ?DocumentoDesfechoDto {
        return $this->documentoDesfechoDto;
    }

    /**
     * Gets the DocumentoResultadoDto property value. Composed type representation for type DocumentoResultadoDto
     * @return DocumentoResultadoDto|null
    */
    public function getDocumentoResultadoDto(): ?DocumentoResultadoDto {
        return $this->documentoResultadoDto;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        if ($this->getDocumentoDescartadoDto() !== null) {
            return $this->getDocumentoDescartadoDto()->getFieldDeserializers();
        } else if ($this->getDocumentoDesfechoDto() !== null) {
            return $this->getDocumentoDesfechoDto()->getFieldDeserializers();
        } else if ($this->getDocumentoResultadoDto() !== null) {
            return $this->getDocumentoResultadoDto()->getFieldDeserializers();
        }
        return [];
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        if ($this->getDocumentoDescartadoDto() !== null) {
            $writer->writeObjectValue(null, $this->getDocumentoDescartadoDto());
        } else if ($this->getDocumentoDesfechoDto() !== null) {
            $writer->writeObjectValue(null, $this->getDocumentoDesfechoDto());
        } else if ($this->getDocumentoResultadoDto() !== null) {
            $writer->writeObjectValue(null, $this->getDocumentoResultadoDto());
        }
    }

    /**
     * Sets the DocumentoDescartadoDto property value. Composed type representation for type DocumentoDescartadoDto
     * @param DocumentoDescartadoDto|null $value Value to set for the DocumentoDescartadoDto property.
    */
    public function setDocumentoDescartadoDto(?DocumentoDescartadoDto $value): void {
        $this->documentoDescartadoDto = $value;
    }

    /**
     * Sets the DocumentoDesfechoDto property value. Composed type representation for type DocumentoDesfechoDto
     * @param DocumentoDesfechoDto|null $value Value to set for the DocumentoDesfechoDto property.
    */
    public function setDocumentoDesfechoDto(?DocumentoDesfechoDto $value): void {
        $this->documentoDesfechoDto = $value;
    }

    /**
     * Sets the DocumentoResultadoDto property value. Composed type representation for type DocumentoResultadoDto
     * @param DocumentoResultadoDto|null $value Value to set for the DocumentoResultadoDto property.
    */
    public function setDocumentoResultadoDto(?DocumentoResultadoDto $value): void {
        $this->documentoResultadoDto = $value;
    }

}
