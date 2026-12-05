<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class DocumentoConsultaDesfechoDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var DocumentoConsultaDesfechoDto_desfecho|null $desfecho Desfecho sem dados do documento.
    */
    private ?DocumentoConsultaDesfechoDto_desfecho $desfecho = null;
    
    /**
     * @var DocumentoConsultaDesfechoDto_diagnostico|null $diagnostico Só com `incluirDiagnostico=true`, em sandbox: o diagnóstico gravado, inteiro (`motivo`, `sandbox.cenario`, `documento` sintético nos cenários concluídos e `tentativas`).
    */
    private ?DocumentoConsultaDesfechoDto_diagnostico $diagnostico = null;
    
    /**
     * @var DocumentoConsultaDesfechoDto_documento|null $documento Tipo do documento identificado; `null` sem tipo único.
    */
    private ?DocumentoConsultaDesfechoDto_documento $documento = null;
    
    /**
     * @var DocumentoConsultaDesfechoDto_estado|null $estado The estado property
    */
    private ?DocumentoConsultaDesfechoDto_estado $estado = null;
    
    /**
     * @var string|null $id The id property
    */
    private ?string $id = null;
    
    /**
     * @var array<DocumentoImagemDto>|null $imagens Só com `incluirImagens=true` e fora do sandbox (no sandbox nenhuma imagem é guardada).
    */
    private ?array $imagens = null;
    
    /**
     * Instantiates a new DocumentoConsultaDesfechoDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return DocumentoConsultaDesfechoDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): DocumentoConsultaDesfechoDto {
        return new DocumentoConsultaDesfechoDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the desfecho property value. Desfecho sem dados do documento.
     * @return DocumentoConsultaDesfechoDto_desfecho|null
    */
    public function getDesfecho(): ?DocumentoConsultaDesfechoDto_desfecho {
        return $this->desfecho;
    }

    /**
     * Gets the diagnostico property value. Só com `incluirDiagnostico=true`, em sandbox: o diagnóstico gravado, inteiro (`motivo`, `sandbox.cenario`, `documento` sintético nos cenários concluídos e `tentativas`).
     * @return DocumentoConsultaDesfechoDto_diagnostico|null
    */
    public function getDiagnostico(): ?DocumentoConsultaDesfechoDto_diagnostico {
        return $this->diagnostico;
    }

    /**
     * Gets the documento property value. Tipo do documento identificado; `null` sem tipo único.
     * @return DocumentoConsultaDesfechoDto_documento|null
    */
    public function getDocumento(): ?DocumentoConsultaDesfechoDto_documento {
        return $this->documento;
    }

    /**
     * Gets the estado property value. The estado property
     * @return DocumentoConsultaDesfechoDto_estado|null
    */
    public function getEstado(): ?DocumentoConsultaDesfechoDto_estado {
        return $this->estado;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'desfecho' => fn(ParseNode $n) => $o->setDesfecho($n->getEnumValue(DocumentoConsultaDesfechoDto_desfecho::class)),
            'diagnostico' => fn(ParseNode $n) => $o->setDiagnostico($n->getObjectValue([DocumentoConsultaDesfechoDto_diagnostico::class, 'createFromDiscriminatorValue'])),
            'documento' => fn(ParseNode $n) => $o->setDocumento($n->getObjectValue([DocumentoConsultaDesfechoDto_documento::class, 'createFromDiscriminatorValue'])),
            'estado' => fn(ParseNode $n) => $o->setEstado($n->getEnumValue(DocumentoConsultaDesfechoDto_estado::class)),
            'id' => fn(ParseNode $n) => $o->setId($n->getStringValue()),
            'imagens' => fn(ParseNode $n) => $o->setImagens($n->getCollectionOfObjectValues([DocumentoImagemDto::class, 'createFromDiscriminatorValue'])),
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
     * Gets the imagens property value. Só com `incluirImagens=true` e fora do sandbox (no sandbox nenhuma imagem é guardada).
     * @return array<DocumentoImagemDto>|null
    */
    public function getImagens(): ?array {
        return $this->imagens;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeEnumValue('desfecho', $this->getDesfecho());
        $writer->writeObjectValue('diagnostico', $this->getDiagnostico());
        $writer->writeObjectValue('documento', $this->getDocumento());
        $writer->writeEnumValue('estado', $this->getEstado());
        $writer->writeStringValue('id', $this->getId());
        $writer->writeCollectionOfObjectValues('imagens', $this->getImagens());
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
     * Sets the desfecho property value. Desfecho sem dados do documento.
     * @param DocumentoConsultaDesfechoDto_desfecho|null $value Value to set for the desfecho property.
    */
    public function setDesfecho(?DocumentoConsultaDesfechoDto_desfecho $value): void {
        $this->desfecho = $value;
    }

    /**
     * Sets the diagnostico property value. Só com `incluirDiagnostico=true`, em sandbox: o diagnóstico gravado, inteiro (`motivo`, `sandbox.cenario`, `documento` sintético nos cenários concluídos e `tentativas`).
     * @param DocumentoConsultaDesfechoDto_diagnostico|null $value Value to set for the diagnostico property.
    */
    public function setDiagnostico(?DocumentoConsultaDesfechoDto_diagnostico $value): void {
        $this->diagnostico = $value;
    }

    /**
     * Sets the documento property value. Tipo do documento identificado; `null` sem tipo único.
     * @param DocumentoConsultaDesfechoDto_documento|null $value Value to set for the documento property.
    */
    public function setDocumento(?DocumentoConsultaDesfechoDto_documento $value): void {
        $this->documento = $value;
    }

    /**
     * Sets the estado property value. The estado property
     * @param DocumentoConsultaDesfechoDto_estado|null $value Value to set for the estado property.
    */
    public function setEstado(?DocumentoConsultaDesfechoDto_estado $value): void {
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
     * Sets the imagens property value. Só com `incluirImagens=true` e fora do sandbox (no sandbox nenhuma imagem é guardada).
     * @param array<DocumentoImagemDto>|null $value Value to set for the imagens property.
    */
    public function setImagens(?array $value): void {
        $this->imagens = $value;
    }

}
