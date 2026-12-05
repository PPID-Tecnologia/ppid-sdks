<?php

namespace Ppid\Sdk\Gerado\V1\Documentos\Item;

use Microsoft\Kiota\Abstractions\Serialization\ComposedTypeWrapper;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;
use Ppid\Sdk\Gerado\Models\DocumentoConsultaDescartadoDto;
use Ppid\Sdk\Gerado\Models\DocumentoConsultaPendenteDto;

/**
 * Composed type wrapper for classes DocumentoConsultaConcluidaDto, DocumentoConsultaDescartadoDto, DocumentoConsultaDesfechoDto, DocumentoConsultaPendenteDto
*/
class DocumentosGetResponse implements ComposedTypeWrapper, Parsable 
{
    /**
     * @var DocumentoConsultaConcluidaDto|null $documentoConsultaConcluidaDto Composed type representation for type DocumentoConsultaConcluidaDto
    */
    private ?DocumentoConsultaConcluidaDto $documentoConsultaConcluidaDto = null;
    
    /**
     * @var DocumentoConsultaDescartadoDto|null $documentoConsultaDescartadoDto Composed type representation for type DocumentoConsultaDescartadoDto
    */
    private ?DocumentoConsultaDescartadoDto $documentoConsultaDescartadoDto = null;
    
    /**
     * @var DocumentoConsultaDesfechoDto|null $documentoConsultaDesfechoDto Composed type representation for type DocumentoConsultaDesfechoDto
    */
    private ?DocumentoConsultaDesfechoDto $documentoConsultaDesfechoDto = null;
    
    /**
     * @var DocumentoConsultaPendenteDto|null $documentoConsultaPendenteDto Composed type representation for type DocumentoConsultaPendenteDto
    */
    private ?DocumentoConsultaPendenteDto $documentoConsultaPendenteDto = null;
    
    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return DocumentosGetResponse
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): DocumentosGetResponse {
        $result = new DocumentosGetResponse();
        return $result;
    }

    /**
     * Gets the DocumentoConsultaConcluidaDto property value. Composed type representation for type DocumentoConsultaConcluidaDto
     * @return DocumentoConsultaConcluidaDto|null
    */
    public function getDocumentoConsultaConcluidaDto(): ?DocumentoConsultaConcluidaDto {
        return $this->documentoConsultaConcluidaDto;
    }

    /**
     * Gets the DocumentoConsultaDescartadoDto property value. Composed type representation for type DocumentoConsultaDescartadoDto
     * @return DocumentoConsultaDescartadoDto|null
    */
    public function getDocumentoConsultaDescartadoDto(): ?DocumentoConsultaDescartadoDto {
        return $this->documentoConsultaDescartadoDto;
    }

    /**
     * Gets the DocumentoConsultaDesfechoDto property value. Composed type representation for type DocumentoConsultaDesfechoDto
     * @return DocumentoConsultaDesfechoDto|null
    */
    public function getDocumentoConsultaDesfechoDto(): ?DocumentoConsultaDesfechoDto {
        return $this->documentoConsultaDesfechoDto;
    }

    /**
     * Gets the DocumentoConsultaPendenteDto property value. Composed type representation for type DocumentoConsultaPendenteDto
     * @return DocumentoConsultaPendenteDto|null
    */
    public function getDocumentoConsultaPendenteDto(): ?DocumentoConsultaPendenteDto {
        return $this->documentoConsultaPendenteDto;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        if ($this->getDocumentoConsultaConcluidaDto() !== null) {
            return $this->getDocumentoConsultaConcluidaDto()->getFieldDeserializers();
        } else if ($this->getDocumentoConsultaDescartadoDto() !== null) {
            return $this->getDocumentoConsultaDescartadoDto()->getFieldDeserializers();
        } else if ($this->getDocumentoConsultaDesfechoDto() !== null) {
            return $this->getDocumentoConsultaDesfechoDto()->getFieldDeserializers();
        } else if ($this->getDocumentoConsultaPendenteDto() !== null) {
            return $this->getDocumentoConsultaPendenteDto()->getFieldDeserializers();
        }
        return [];
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        if ($this->getDocumentoConsultaConcluidaDto() !== null) {
            $writer->writeObjectValue(null, $this->getDocumentoConsultaConcluidaDto());
        } else if ($this->getDocumentoConsultaDescartadoDto() !== null) {
            $writer->writeObjectValue(null, $this->getDocumentoConsultaDescartadoDto());
        } else if ($this->getDocumentoConsultaDesfechoDto() !== null) {
            $writer->writeObjectValue(null, $this->getDocumentoConsultaDesfechoDto());
        } else if ($this->getDocumentoConsultaPendenteDto() !== null) {
            $writer->writeObjectValue(null, $this->getDocumentoConsultaPendenteDto());
        }
    }

    /**
     * Sets the DocumentoConsultaConcluidaDto property value. Composed type representation for type DocumentoConsultaConcluidaDto
     * @param DocumentoConsultaConcluidaDto|null $value Value to set for the DocumentoConsultaConcluidaDto property.
    */
    public function setDocumentoConsultaConcluidaDto(?DocumentoConsultaConcluidaDto $value): void {
        $this->documentoConsultaConcluidaDto = $value;
    }

    /**
     * Sets the DocumentoConsultaDescartadoDto property value. Composed type representation for type DocumentoConsultaDescartadoDto
     * @param DocumentoConsultaDescartadoDto|null $value Value to set for the DocumentoConsultaDescartadoDto property.
    */
    public function setDocumentoConsultaDescartadoDto(?DocumentoConsultaDescartadoDto $value): void {
        $this->documentoConsultaDescartadoDto = $value;
    }

    /**
     * Sets the DocumentoConsultaDesfechoDto property value. Composed type representation for type DocumentoConsultaDesfechoDto
     * @param DocumentoConsultaDesfechoDto|null $value Value to set for the DocumentoConsultaDesfechoDto property.
    */
    public function setDocumentoConsultaDesfechoDto(?DocumentoConsultaDesfechoDto $value): void {
        $this->documentoConsultaDesfechoDto = $value;
    }

    /**
     * Sets the DocumentoConsultaPendenteDto property value. Composed type representation for type DocumentoConsultaPendenteDto
     * @param DocumentoConsultaPendenteDto|null $value Value to set for the DocumentoConsultaPendenteDto property.
    */
    public function setDocumentoConsultaPendenteDto(?DocumentoConsultaPendenteDto $value): void {
        $this->documentoConsultaPendenteDto = $value;
    }

}
