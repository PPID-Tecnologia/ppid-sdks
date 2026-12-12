<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class LivenessPassivaResultadoDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $concluidoEm The concluidoEm property
    */
    private ?string $concluidoEm = null;
    
    /**
     * @var string|null $criadoEm The criadoEm property
    */
    private ?string $criadoEm = null;
    
    /**
     * @var LivenessPassivaResultadoDto_desfecho|null $desfecho The desfecho property
    */
    private ?LivenessPassivaResultadoDto_desfecho $desfecho = null;
    
    /**
     * @var LivenessPassivaResultadoDto_estado|null $estado The estado property
    */
    private ?LivenessPassivaResultadoDto_estado $estado = null;
    
    /**
     * @var string|null $id The id property
    */
    private ?string $id = null;
    
    /**
     * @var string|null $nota Nota da análise (texto decimal de 4 casas, 0–1); presente quando o fornecedor avaliou a captura; pode ser nula em `reprovada`.
    */
    private ?string $nota = null;
    
    /**
     * Instantiates a new LivenessPassivaResultadoDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return LivenessPassivaResultadoDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): LivenessPassivaResultadoDto {
        return new LivenessPassivaResultadoDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the concluidoEm property value. The concluidoEm property
     * @return string|null
    */
    public function getConcluidoEm(): ?string {
        return $this->concluidoEm;
    }

    /**
     * Gets the criadoEm property value. The criadoEm property
     * @return string|null
    */
    public function getCriadoEm(): ?string {
        return $this->criadoEm;
    }

    /**
     * Gets the desfecho property value. The desfecho property
     * @return LivenessPassivaResultadoDto_desfecho|null
    */
    public function getDesfecho(): ?LivenessPassivaResultadoDto_desfecho {
        return $this->desfecho;
    }

    /**
     * Gets the estado property value. The estado property
     * @return LivenessPassivaResultadoDto_estado|null
    */
    public function getEstado(): ?LivenessPassivaResultadoDto_estado {
        return $this->estado;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'concluidoEm' => fn(ParseNode $n) => $o->setConcluidoEm($n->getStringValue()),
            'criadoEm' => fn(ParseNode $n) => $o->setCriadoEm($n->getStringValue()),
            'desfecho' => fn(ParseNode $n) => $o->setDesfecho($n->getEnumValue(LivenessPassivaResultadoDto_desfecho::class)),
            'estado' => fn(ParseNode $n) => $o->setEstado($n->getEnumValue(LivenessPassivaResultadoDto_estado::class)),
            'id' => fn(ParseNode $n) => $o->setId($n->getStringValue()),
            'nota' => fn(ParseNode $n) => $o->setNota($n->getStringValue()),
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
     * Gets the nota property value. Nota da análise (texto decimal de 4 casas, 0–1); presente quando o fornecedor avaliou a captura; pode ser nula em `reprovada`.
     * @return string|null
    */
    public function getNota(): ?string {
        return $this->nota;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('concluidoEm', $this->getConcluidoEm());
        $writer->writeStringValue('criadoEm', $this->getCriadoEm());
        $writer->writeEnumValue('desfecho', $this->getDesfecho());
        $writer->writeEnumValue('estado', $this->getEstado());
        $writer->writeStringValue('id', $this->getId());
        $writer->writeStringValue('nota', $this->getNota());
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
     * Sets the concluidoEm property value. The concluidoEm property
     * @param string|null $value Value to set for the concluidoEm property.
    */
    public function setConcluidoEm(?string $value): void {
        $this->concluidoEm = $value;
    }

    /**
     * Sets the criadoEm property value. The criadoEm property
     * @param string|null $value Value to set for the criadoEm property.
    */
    public function setCriadoEm(?string $value): void {
        $this->criadoEm = $value;
    }

    /**
     * Sets the desfecho property value. The desfecho property
     * @param LivenessPassivaResultadoDto_desfecho|null $value Value to set for the desfecho property.
    */
    public function setDesfecho(?LivenessPassivaResultadoDto_desfecho $value): void {
        $this->desfecho = $value;
    }

    /**
     * Sets the estado property value. The estado property
     * @param LivenessPassivaResultadoDto_estado|null $value Value to set for the estado property.
    */
    public function setEstado(?LivenessPassivaResultadoDto_estado $value): void {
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
     * Sets the nota property value. Nota da análise (texto decimal de 4 casas, 0–1); presente quando o fornecedor avaliou a captura; pode ser nula em `reprovada`.
     * @param string|null $value Value to set for the nota property.
    */
    public function setNota(?string $value): void {
        $this->nota = $value;
    }

}
