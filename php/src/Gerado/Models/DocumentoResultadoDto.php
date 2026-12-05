<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class DocumentoResultadoDto implements AdditionalDataHolder, Parsable 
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
     * @var DocumentoResultadoDto_dados|null $dados Catálogo inteiro de campos (`{ valor, confianca }`), com `null` no que falta ou não se aplica.
    */
    private ?DocumentoResultadoDto_dados $dados = null;
    
    /**
     * @var DocumentoIdentificadoDto|null $documento The documento property
    */
    private ?DocumentoIdentificadoDto $documento = null;
    
    /**
     * @var DocumentoResultadoDto_estado|null $estado The estado property
    */
    private ?DocumentoResultadoDto_estado $estado = null;
    
    /**
     * @var string|null $id The id property
    */
    private ?string $id = null;
    
    /**
     * @var array<DocumentoResultadoDto_obrigatoriosAusentes>|null $obrigatoriosAusentes Campos obrigatórios do tipo que faltaram.
    */
    private ?array $obrigatoriosAusentes = null;
    
    /**
     * @var DocumentoResultadoDto_validacaoCadastral|null $validacaoCadastral Validação cadastral; `null` sem validação pedida (a validação entra no OCR-05).
    */
    private ?DocumentoResultadoDto_validacaoCadastral $validacaoCadastral = null;
    
    /**
     * Instantiates a new DocumentoResultadoDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return DocumentoResultadoDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): DocumentoResultadoDto {
        return new DocumentoResultadoDto();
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
     * @return DocumentoResultadoDto_dados|null
    */
    public function getDados(): ?DocumentoResultadoDto_dados {
        return $this->dados;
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
     * @return DocumentoResultadoDto_estado|null
    */
    public function getEstado(): ?DocumentoResultadoDto_estado {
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
            'dados' => fn(ParseNode $n) => $o->setDados($n->getObjectValue([DocumentoResultadoDto_dados::class, 'createFromDiscriminatorValue'])),
            'documento' => fn(ParseNode $n) => $o->setDocumento($n->getObjectValue([DocumentoIdentificadoDto::class, 'createFromDiscriminatorValue'])),
            'estado' => fn(ParseNode $n) => $o->setEstado($n->getEnumValue(DocumentoResultadoDto_estado::class)),
            'id' => fn(ParseNode $n) => $o->setId($n->getStringValue()),
            'obrigatoriosAusentes' => fn(ParseNode $n) => $o->setObrigatoriosAusentes($n->getCollectionOfEnumValues(DocumentoResultadoDto_obrigatoriosAusentes::class)),
            'validacaoCadastral' => fn(ParseNode $n) => $o->setValidacaoCadastral($n->getObjectValue([DocumentoResultadoDto_validacaoCadastral::class, 'createFromDiscriminatorValue'])),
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
     * Gets the obrigatoriosAusentes property value. Campos obrigatórios do tipo que faltaram.
     * @return array<DocumentoResultadoDto_obrigatoriosAusentes>|null
    */
    public function getObrigatoriosAusentes(): ?array {
        return $this->obrigatoriosAusentes;
    }

    /**
     * Gets the validacaoCadastral property value. Validação cadastral; `null` sem validação pedida (a validação entra no OCR-05).
     * @return DocumentoResultadoDto_validacaoCadastral|null
    */
    public function getValidacaoCadastral(): ?DocumentoResultadoDto_validacaoCadastral {
        return $this->validacaoCadastral;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeBooleanValue('completo', $this->getCompleto());
        $writer->writeObjectValue('dados', $this->getDados());
        $writer->writeObjectValue('documento', $this->getDocumento());
        $writer->writeEnumValue('estado', $this->getEstado());
        $writer->writeStringValue('id', $this->getId());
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
     * @param DocumentoResultadoDto_dados|null $value Value to set for the dados property.
    */
    public function setDados(?DocumentoResultadoDto_dados $value): void {
        $this->dados = $value;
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
     * @param DocumentoResultadoDto_estado|null $value Value to set for the estado property.
    */
    public function setEstado(?DocumentoResultadoDto_estado $value): void {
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
     * Sets the obrigatoriosAusentes property value. Campos obrigatórios do tipo que faltaram.
     * @param array<DocumentoResultadoDto_obrigatoriosAusentes>|null $value Value to set for the obrigatoriosAusentes property.
    */
    public function setObrigatoriosAusentes(?array $value): void {
        $this->obrigatoriosAusentes = $value;
    }

    /**
     * Sets the validacaoCadastral property value. Validação cadastral; `null` sem validação pedida (a validação entra no OCR-05).
     * @param DocumentoResultadoDto_validacaoCadastral|null $value Value to set for the validacaoCadastral property.
    */
    public function setValidacaoCadastral(?DocumentoResultadoDto_validacaoCadastral $value): void {
        $this->validacaoCadastral = $value;
    }

}
