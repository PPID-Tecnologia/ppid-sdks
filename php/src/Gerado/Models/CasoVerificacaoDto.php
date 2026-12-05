<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CasoVerificacaoDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var CasoVerificacaoDto_estado|null $estado The estado property
    */
    private ?CasoVerificacaoDto_estado $estado = null;
    
    /**
     * @var CasoVerificacaoDto_resultado|null $resultado Resumo do resultado sem dado pessoal nem bruto de fornecedor; `null` sem resultado.
    */
    private ?CasoVerificacaoDto_resultado $resultado = null;
    
    /**
     * @var CasoVerificacaoDto_tipo|null $tipo The tipo property
    */
    private ?CasoVerificacaoDto_tipo $tipo = null;
    
    /**
     * Instantiates a new CasoVerificacaoDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoVerificacaoDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoVerificacaoDto {
        return new CasoVerificacaoDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the estado property value. The estado property
     * @return CasoVerificacaoDto_estado|null
    */
    public function getEstado(): ?CasoVerificacaoDto_estado {
        return $this->estado;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'estado' => fn(ParseNode $n) => $o->setEstado($n->getEnumValue(CasoVerificacaoDto_estado::class)),
            'resultado' => fn(ParseNode $n) => $o->setResultado($n->getObjectValue([CasoVerificacaoDto_resultado::class, 'createFromDiscriminatorValue'])),
            'tipo' => fn(ParseNode $n) => $o->setTipo($n->getEnumValue(CasoVerificacaoDto_tipo::class)),
        ];
    }

    /**
     * Gets the resultado property value. Resumo do resultado sem dado pessoal nem bruto de fornecedor; `null` sem resultado.
     * @return CasoVerificacaoDto_resultado|null
    */
    public function getResultado(): ?CasoVerificacaoDto_resultado {
        return $this->resultado;
    }

    /**
     * Gets the tipo property value. The tipo property
     * @return CasoVerificacaoDto_tipo|null
    */
    public function getTipo(): ?CasoVerificacaoDto_tipo {
        return $this->tipo;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeEnumValue('estado', $this->getEstado());
        $writer->writeObjectValue('resultado', $this->getResultado());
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
     * Sets the estado property value. The estado property
     * @param CasoVerificacaoDto_estado|null $value Value to set for the estado property.
    */
    public function setEstado(?CasoVerificacaoDto_estado $value): void {
        $this->estado = $value;
    }

    /**
     * Sets the resultado property value. Resumo do resultado sem dado pessoal nem bruto de fornecedor; `null` sem resultado.
     * @param CasoVerificacaoDto_resultado|null $value Value to set for the resultado property.
    */
    public function setResultado(?CasoVerificacaoDto_resultado $value): void {
        $this->resultado = $value;
    }

    /**
     * Sets the tipo property value. The tipo property
     * @param CasoVerificacaoDto_tipo|null $value Value to set for the tipo property.
    */
    public function setTipo(?CasoVerificacaoDto_tipo $value): void {
        $this->tipo = $value;
    }

}
