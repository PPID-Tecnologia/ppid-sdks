<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class LivenessAttemptItemDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var LivenessAttemptItemDto_categoria|null $categoria Categoria da nova tentativa (também no esgotamento: `tentativas_esgotadas` e `tentativas_esgotadas_sem_decisao`); `rede` = queda por rede que não consumiu tentativa.
    */
    private ?LivenessAttemptItemDto_categoria $categoria = null;
    
    /**
     * @var string|null $concluidaEm The concluidaEm property
    */
    private ?string $concluidaEm = null;
    
    /**
     * @var string|null $decisao Decisão da tentativa (`aprovada`, `reprovada`, `inconclusiva`, `nova_tentativa`, `falha_tecnica`, `expirada`).
    */
    private ?string $decisao = null;
    
    /**
     * @var LivenessAttemptItemDto_estado|null $estado The estado property
    */
    private ?LivenessAttemptItemDto_estado $estado = null;
    
    /**
     * @var string|null $motivo The motivo property
    */
    private ?string $motivo = null;
    
    /**
     * @var float|null $n Número da tentativa na sessão (1…).
    */
    private ?float $n = null;
    
    /**
     * @var LivenessAttemptItemDto_resultado|null $resultado The resultado property
    */
    private ?LivenessAttemptItemDto_resultado $resultado = null;
    
    /**
     * Instantiates a new LivenessAttemptItemDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return LivenessAttemptItemDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): LivenessAttemptItemDto {
        return new LivenessAttemptItemDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the categoria property value. Categoria da nova tentativa (também no esgotamento: `tentativas_esgotadas` e `tentativas_esgotadas_sem_decisao`); `rede` = queda por rede que não consumiu tentativa.
     * @return LivenessAttemptItemDto_categoria|null
    */
    public function getCategoria(): ?LivenessAttemptItemDto_categoria {
        return $this->categoria;
    }

    /**
     * Gets the concluidaEm property value. The concluidaEm property
     * @return string|null
    */
    public function getConcluidaEm(): ?string {
        return $this->concluidaEm;
    }

    /**
     * Gets the decisao property value. Decisão da tentativa (`aprovada`, `reprovada`, `inconclusiva`, `nova_tentativa`, `falha_tecnica`, `expirada`).
     * @return string|null
    */
    public function getDecisao(): ?string {
        return $this->decisao;
    }

    /**
     * Gets the estado property value. The estado property
     * @return LivenessAttemptItemDto_estado|null
    */
    public function getEstado(): ?LivenessAttemptItemDto_estado {
        return $this->estado;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'categoria' => fn(ParseNode $n) => $o->setCategoria($n->getEnumValue(LivenessAttemptItemDto_categoria::class)),
            'concluidaEm' => fn(ParseNode $n) => $o->setConcluidaEm($n->getStringValue()),
            'decisao' => fn(ParseNode $n) => $o->setDecisao($n->getStringValue()),
            'estado' => fn(ParseNode $n) => $o->setEstado($n->getEnumValue(LivenessAttemptItemDto_estado::class)),
            'motivo' => fn(ParseNode $n) => $o->setMotivo($n->getStringValue()),
            'n' => fn(ParseNode $n) => $o->setN($n->getFloatValue()),
            'resultado' => fn(ParseNode $n) => $o->setResultado($n->getEnumValue(LivenessAttemptItemDto_resultado::class)),
        ];
    }

    /**
     * Gets the motivo property value. The motivo property
     * @return string|null
    */
    public function getMotivo(): ?string {
        return $this->motivo;
    }

    /**
     * Gets the n property value. Número da tentativa na sessão (1…).
     * @return float|null
    */
    public function getN(): ?float {
        return $this->n;
    }

    /**
     * Gets the resultado property value. The resultado property
     * @return LivenessAttemptItemDto_resultado|null
    */
    public function getResultado(): ?LivenessAttemptItemDto_resultado {
        return $this->resultado;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeEnumValue('categoria', $this->getCategoria());
        $writer->writeStringValue('concluidaEm', $this->getConcluidaEm());
        $writer->writeStringValue('decisao', $this->getDecisao());
        $writer->writeEnumValue('estado', $this->getEstado());
        $writer->writeStringValue('motivo', $this->getMotivo());
        $writer->writeFloatValue('n', $this->getN());
        $writer->writeEnumValue('resultado', $this->getResultado());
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
     * Sets the categoria property value. Categoria da nova tentativa (também no esgotamento: `tentativas_esgotadas` e `tentativas_esgotadas_sem_decisao`); `rede` = queda por rede que não consumiu tentativa.
     * @param LivenessAttemptItemDto_categoria|null $value Value to set for the categoria property.
    */
    public function setCategoria(?LivenessAttemptItemDto_categoria $value): void {
        $this->categoria = $value;
    }

    /**
     * Sets the concluidaEm property value. The concluidaEm property
     * @param string|null $value Value to set for the concluidaEm property.
    */
    public function setConcluidaEm(?string $value): void {
        $this->concluidaEm = $value;
    }

    /**
     * Sets the decisao property value. Decisão da tentativa (`aprovada`, `reprovada`, `inconclusiva`, `nova_tentativa`, `falha_tecnica`, `expirada`).
     * @param string|null $value Value to set for the decisao property.
    */
    public function setDecisao(?string $value): void {
        $this->decisao = $value;
    }

    /**
     * Sets the estado property value. The estado property
     * @param LivenessAttemptItemDto_estado|null $value Value to set for the estado property.
    */
    public function setEstado(?LivenessAttemptItemDto_estado $value): void {
        $this->estado = $value;
    }

    /**
     * Sets the motivo property value. The motivo property
     * @param string|null $value Value to set for the motivo property.
    */
    public function setMotivo(?string $value): void {
        $this->motivo = $value;
    }

    /**
     * Sets the n property value. Número da tentativa na sessão (1…).
     * @param float|null $value Value to set for the n property.
    */
    public function setN(?float $value): void {
        $this->n = $value;
    }

    /**
     * Sets the resultado property value. The resultado property
     * @param LivenessAttemptItemDto_resultado|null $value Value to set for the resultado property.
    */
    public function setResultado(?LivenessAttemptItemDto_resultado $value): void {
        $this->resultado = $value;
    }

}
