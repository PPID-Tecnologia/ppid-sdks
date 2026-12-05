<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class ProcessoAdmitidoDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var ProcessoAdmitidoDto_estado|null $estado Estado de agora (num replay, não o da primeira resposta).
    */
    private ?ProcessoAdmitidoDto_estado $estado = null;
    
    /**
     * @var string|null $expiraEm Fim do prazo do processo.
    */
    private ?string $expiraEm = null;
    
    /**
     * @var string|null $id The id property
    */
    private ?string $id = null;
    
    /**
     * @var array<PosicaoAdmitidaDto>|null $posicoes The posicoes property
    */
    private ?array $posicoes = null;
    
    /**
     * Instantiates a new ProcessoAdmitidoDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return ProcessoAdmitidoDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): ProcessoAdmitidoDto {
        return new ProcessoAdmitidoDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the estado property value. Estado de agora (num replay, não o da primeira resposta).
     * @return ProcessoAdmitidoDto_estado|null
    */
    public function getEstado(): ?ProcessoAdmitidoDto_estado {
        return $this->estado;
    }

    /**
     * Gets the expiraEm property value. Fim do prazo do processo.
     * @return string|null
    */
    public function getExpiraEm(): ?string {
        return $this->expiraEm;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'estado' => fn(ParseNode $n) => $o->setEstado($n->getEnumValue(ProcessoAdmitidoDto_estado::class)),
            'expiraEm' => fn(ParseNode $n) => $o->setExpiraEm($n->getStringValue()),
            'id' => fn(ParseNode $n) => $o->setId($n->getStringValue()),
            'posicoes' => fn(ParseNode $n) => $o->setPosicoes($n->getCollectionOfObjectValues([PosicaoAdmitidaDto::class, 'createFromDiscriminatorValue'])),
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
     * Gets the posicoes property value. The posicoes property
     * @return array<PosicaoAdmitidaDto>|null
    */
    public function getPosicoes(): ?array {
        return $this->posicoes;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeEnumValue('estado', $this->getEstado());
        $writer->writeStringValue('expiraEm', $this->getExpiraEm());
        $writer->writeStringValue('id', $this->getId());
        $writer->writeCollectionOfObjectValues('posicoes', $this->getPosicoes());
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
     * Sets the estado property value. Estado de agora (num replay, não o da primeira resposta).
     * @param ProcessoAdmitidoDto_estado|null $value Value to set for the estado property.
    */
    public function setEstado(?ProcessoAdmitidoDto_estado $value): void {
        $this->estado = $value;
    }

    /**
     * Sets the expiraEm property value. Fim do prazo do processo.
     * @param string|null $value Value to set for the expiraEm property.
    */
    public function setExpiraEm(?string $value): void {
        $this->expiraEm = $value;
    }

    /**
     * Sets the id property value. The id property
     * @param string|null $value Value to set for the id property.
    */
    public function setId(?string $value): void {
        $this->id = $value;
    }

    /**
     * Sets the posicoes property value. The posicoes property
     * @param array<PosicaoAdmitidaDto>|null $value Value to set for the posicoes property.
    */
    public function setPosicoes(?array $value): void {
        $this->posicoes = $value;
    }

}
