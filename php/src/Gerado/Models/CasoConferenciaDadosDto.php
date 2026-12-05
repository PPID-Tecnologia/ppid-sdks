<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CasoConferenciaDadosDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var CasoConferenciaDadosDto_cpf|null $cpf Só se o CPF foi informado (só dígitos).
    */
    private ?CasoConferenciaDadosDto_cpf $cpf = null;
    
    /**
     * @var CasoConferenciaDadosDto_dataNascimento|null $dataNascimento Só se o nascimento foi informado (data civil).
    */
    private ?CasoConferenciaDadosDto_dataNascimento $dataNascimento = null;
    
    /**
     * @var CasoConferenciaDadosDto_nome|null $nome Só se o nome foi informado (similaridade do OCR).
    */
    private ?CasoConferenciaDadosDto_nome $nome = null;
    
    /**
     * Instantiates a new CasoConferenciaDadosDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoConferenciaDadosDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoConferenciaDadosDto {
        return new CasoConferenciaDadosDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the cpf property value. Só se o CPF foi informado (só dígitos).
     * @return CasoConferenciaDadosDto_cpf|null
    */
    public function getCpf(): ?CasoConferenciaDadosDto_cpf {
        return $this->cpf;
    }

    /**
     * Gets the dataNascimento property value. Só se o nascimento foi informado (data civil).
     * @return CasoConferenciaDadosDto_dataNascimento|null
    */
    public function getDataNascimento(): ?CasoConferenciaDadosDto_dataNascimento {
        return $this->dataNascimento;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'cpf' => fn(ParseNode $n) => $o->setCpf($n->getEnumValue(CasoConferenciaDadosDto_cpf::class)),
            'dataNascimento' => fn(ParseNode $n) => $o->setDataNascimento($n->getEnumValue(CasoConferenciaDadosDto_dataNascimento::class)),
            'nome' => fn(ParseNode $n) => $o->setNome($n->getEnumValue(CasoConferenciaDadosDto_nome::class)),
        ];
    }

    /**
     * Gets the nome property value. Só se o nome foi informado (similaridade do OCR).
     * @return CasoConferenciaDadosDto_nome|null
    */
    public function getNome(): ?CasoConferenciaDadosDto_nome {
        return $this->nome;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeEnumValue('cpf', $this->getCpf());
        $writer->writeEnumValue('dataNascimento', $this->getDataNascimento());
        $writer->writeEnumValue('nome', $this->getNome());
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
     * Sets the cpf property value. Só se o CPF foi informado (só dígitos).
     * @param CasoConferenciaDadosDto_cpf|null $value Value to set for the cpf property.
    */
    public function setCpf(?CasoConferenciaDadosDto_cpf $value): void {
        $this->cpf = $value;
    }

    /**
     * Sets the dataNascimento property value. Só se o nascimento foi informado (data civil).
     * @param CasoConferenciaDadosDto_dataNascimento|null $value Value to set for the dataNascimento property.
    */
    public function setDataNascimento(?CasoConferenciaDadosDto_dataNascimento $value): void {
        $this->dataNascimento = $value;
    }

    /**
     * Sets the nome property value. Só se o nome foi informado (similaridade do OCR).
     * @param CasoConferenciaDadosDto_nome|null $value Value to set for the nome property.
    */
    public function setNome(?CasoConferenciaDadosDto_nome $value): void {
        $this->nome = $value;
    }

}
