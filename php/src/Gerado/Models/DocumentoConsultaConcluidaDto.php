<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class DocumentoConsultaConcluidaDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var bool|null $completo Todos os campos obrigatórios do tipo foram lidos.
    */
    private ?bool $completo = null;
    
    /**
     * @var DocumentoConsultaConcluidaDto_dados|null $dados Catálogo inteiro de campos (`{ valor, confianca }`), com `null` no que falta ou não se aplica.
    */
    private ?DocumentoConsultaConcluidaDto_dados $dados = null;
    
    /**
     * @var DocumentoConsultaConcluidaDto_desfecho|null $desfecho Desfecho com a resposta de produção.
    */
    private ?DocumentoConsultaConcluidaDto_desfecho $desfecho = null;
    
    /**
     * @var DocumentoConsultaConcluidaDto_diagnostico|null $diagnostico Só com `incluirDiagnostico=true`, em sandbox: o diagnóstico gravado, inteiro (`motivo`, `sandbox.cenario`, `documento` sintético nos cenários concluídos e `tentativas`).
    */
    private ?DocumentoConsultaConcluidaDto_diagnostico $diagnostico = null;
    
    /**
     * @var DocumentoIdentificadoDto|null $documento The documento property
    */
    private ?DocumentoIdentificadoDto $documento = null;
    
    /**
     * @var DocumentoConsultaConcluidaDto_estado|null $estado The estado property
    */
    private ?DocumentoConsultaConcluidaDto_estado $estado = null;
    
    /**
     * @var string|null $id The id property
    */
    private ?string $id = null;
    
    /**
     * @var array<DocumentoImagemDto>|null $imagens Só com `incluirImagens=true` e fora do sandbox (no sandbox nenhuma imagem é guardada).
    */
    private ?array $imagens = null;
    
    /**
     * @var array<DocumentoConsultaConcluidaDto_obrigatoriosAusentes>|null $obrigatoriosAusentes Campos obrigatórios do tipo que faltaram.
    */
    private ?array $obrigatoriosAusentes = null;
    
    /**
     * @var DocumentoConsultaConcluidaDto_validacaoCadastral|null $validacaoCadastral Validação cadastral; `null` sem validação pedida (a validação entra no OCR-05).
    */
    private ?DocumentoConsultaConcluidaDto_validacaoCadastral $validacaoCadastral = null;
    
    /**
     * Instantiates a new DocumentoConsultaConcluidaDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return DocumentoConsultaConcluidaDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): DocumentoConsultaConcluidaDto {
        return new DocumentoConsultaConcluidaDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the completo property value. Todos os campos obrigatórios do tipo foram lidos.
     * @return bool|null
    */
    public function getCompleto(): ?bool {
        return $this->completo;
    }

    /**
     * Gets the dados property value. Catálogo inteiro de campos (`{ valor, confianca }`), com `null` no que falta ou não se aplica.
     * @return DocumentoConsultaConcluidaDto_dados|null
    */
    public function getDados(): ?DocumentoConsultaConcluidaDto_dados {
        return $this->dados;
    }

    /**
     * Gets the desfecho property value. Desfecho com a resposta de produção.
     * @return DocumentoConsultaConcluidaDto_desfecho|null
    */
    public function getDesfecho(): ?DocumentoConsultaConcluidaDto_desfecho {
        return $this->desfecho;
    }

    /**
     * Gets the diagnostico property value. Só com `incluirDiagnostico=true`, em sandbox: o diagnóstico gravado, inteiro (`motivo`, `sandbox.cenario`, `documento` sintético nos cenários concluídos e `tentativas`).
     * @return DocumentoConsultaConcluidaDto_diagnostico|null
    */
    public function getDiagnostico(): ?DocumentoConsultaConcluidaDto_diagnostico {
        return $this->diagnostico;
    }

    /**
     * Gets the documento property value. The documento property
     * @return DocumentoIdentificadoDto|null
    */
    public function getDocumento(): ?DocumentoIdentificadoDto {
        return $this->documento;
    }

    /**
     * Gets the estado property value. The estado property
     * @return DocumentoConsultaConcluidaDto_estado|null
    */
    public function getEstado(): ?DocumentoConsultaConcluidaDto_estado {
        return $this->estado;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'completo' => fn(ParseNode $n) => $o->setCompleto($n->getBooleanValue()),
            'dados' => fn(ParseNode $n) => $o->setDados($n->getObjectValue([DocumentoConsultaConcluidaDto_dados::class, 'createFromDiscriminatorValue'])),
            'desfecho' => fn(ParseNode $n) => $o->setDesfecho($n->getEnumValue(DocumentoConsultaConcluidaDto_desfecho::class)),
            'diagnostico' => fn(ParseNode $n) => $o->setDiagnostico($n->getObjectValue([DocumentoConsultaConcluidaDto_diagnostico::class, 'createFromDiscriminatorValue'])),
            'documento' => fn(ParseNode $n) => $o->setDocumento($n->getObjectValue([DocumentoIdentificadoDto::class, 'createFromDiscriminatorValue'])),
            'estado' => fn(ParseNode $n) => $o->setEstado($n->getEnumValue(DocumentoConsultaConcluidaDto_estado::class)),
            'id' => fn(ParseNode $n) => $o->setId($n->getStringValue()),
            'imagens' => fn(ParseNode $n) => $o->setImagens($n->getCollectionOfObjectValues([DocumentoImagemDto::class, 'createFromDiscriminatorValue'])),
            'obrigatoriosAusentes' => fn(ParseNode $n) => $o->setObrigatoriosAusentes($n->getCollectionOfEnumValues(DocumentoConsultaConcluidaDto_obrigatoriosAusentes::class)),
            'validacaoCadastral' => fn(ParseNode $n) => $o->setValidacaoCadastral($n->getObjectValue([DocumentoConsultaConcluidaDto_validacaoCadastral::class, 'createFromDiscriminatorValue'])),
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
     * Gets the obrigatoriosAusentes property value. Campos obrigatórios do tipo que faltaram.
     * @return array<DocumentoConsultaConcluidaDto_obrigatoriosAusentes>|null
    */
    public function getObrigatoriosAusentes(): ?array {
        return $this->obrigatoriosAusentes;
    }

    /**
     * Gets the validacaoCadastral property value. Validação cadastral; `null` sem validação pedida (a validação entra no OCR-05).
     * @return DocumentoConsultaConcluidaDto_validacaoCadastral|null
    */
    public function getValidacaoCadastral(): ?DocumentoConsultaConcluidaDto_validacaoCadastral {
        return $this->validacaoCadastral;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeBooleanValue('completo', $this->getCompleto());
        $writer->writeObjectValue('dados', $this->getDados());
        $writer->writeEnumValue('desfecho', $this->getDesfecho());
        $writer->writeObjectValue('diagnostico', $this->getDiagnostico());
        $writer->writeObjectValue('documento', $this->getDocumento());
        $writer->writeEnumValue('estado', $this->getEstado());
        $writer->writeStringValue('id', $this->getId());
        $writer->writeCollectionOfObjectValues('imagens', $this->getImagens());
        $writer->writeCollectionOfEnumValues('obrigatoriosAusentes', $this->getObrigatoriosAusentes());
        $writer->writeObjectValue('validacaoCadastral', $this->getValidacaoCadastral());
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
     * Sets the completo property value. Todos os campos obrigatórios do tipo foram lidos.
     * @param bool|null $value Value to set for the completo property.
    */
    public function setCompleto(?bool $value): void {
        $this->completo = $value;
    }

    /**
     * Sets the dados property value. Catálogo inteiro de campos (`{ valor, confianca }`), com `null` no que falta ou não se aplica.
     * @param DocumentoConsultaConcluidaDto_dados|null $value Value to set for the dados property.
    */
    public function setDados(?DocumentoConsultaConcluidaDto_dados $value): void {
        $this->dados = $value;
    }

    /**
     * Sets the desfecho property value. Desfecho com a resposta de produção.
     * @param DocumentoConsultaConcluidaDto_desfecho|null $value Value to set for the desfecho property.
    */
    public function setDesfecho(?DocumentoConsultaConcluidaDto_desfecho $value): void {
        $this->desfecho = $value;
    }

    /**
     * Sets the diagnostico property value. Só com `incluirDiagnostico=true`, em sandbox: o diagnóstico gravado, inteiro (`motivo`, `sandbox.cenario`, `documento` sintético nos cenários concluídos e `tentativas`).
     * @param DocumentoConsultaConcluidaDto_diagnostico|null $value Value to set for the diagnostico property.
    */
    public function setDiagnostico(?DocumentoConsultaConcluidaDto_diagnostico $value): void {
        $this->diagnostico = $value;
    }

    /**
     * Sets the documento property value. The documento property
     * @param DocumentoIdentificadoDto|null $value Value to set for the documento property.
    */
    public function setDocumento(?DocumentoIdentificadoDto $value): void {
        $this->documento = $value;
    }

    /**
     * Sets the estado property value. The estado property
     * @param DocumentoConsultaConcluidaDto_estado|null $value Value to set for the estado property.
    */
    public function setEstado(?DocumentoConsultaConcluidaDto_estado $value): void {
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

    /**
     * Sets the obrigatoriosAusentes property value. Campos obrigatórios do tipo que faltaram.
     * @param array<DocumentoConsultaConcluidaDto_obrigatoriosAusentes>|null $value Value to set for the obrigatoriosAusentes property.
    */
    public function setObrigatoriosAusentes(?array $value): void {
        $this->obrigatoriosAusentes = $value;
    }

    /**
     * Sets the validacaoCadastral property value. Validação cadastral; `null` sem validação pedida (a validação entra no OCR-05).
     * @param DocumentoConsultaConcluidaDto_validacaoCadastral|null $value Value to set for the validacaoCadastral property.
    */
    public function setValidacaoCadastral(?DocumentoConsultaConcluidaDto_validacaoCadastral $value): void {
        $this->validacaoCadastral = $value;
    }

}
