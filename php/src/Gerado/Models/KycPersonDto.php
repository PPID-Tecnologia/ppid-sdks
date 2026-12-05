<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;
use Microsoft\Kiota\Abstractions\Types\Date;

class KycPersonDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $cpf CPF com 11 dígitos, sem máscara.
    */
    private ?string $cpf = null;
    
    /**
     * @var Date|null $dataNascimento Data civil (AAAA-MM-DD) entre 1900-01-01 e hoje em America/Sao_Paulo.
    */
    private ?Date $dataNascimento = null;
    
    /**
     * @var string|null $nome Nome (normalizado: NFC e espaços).
    */
    private ?string $nome = null;
    
    /**
     * Instantiates a new KycPersonDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return KycPersonDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): KycPersonDto {
        return new KycPersonDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the cpf property value. CPF com 11 dígitos, sem máscara.
     * @return string|null
    */
    public function getCpf(): ?string {
        return $this->cpf;
    }

    /**
     * Gets the dataNascimento property value. Data civil (AAAA-MM-DD) entre 1900-01-01 e hoje em America/Sao_Paulo.
     * @return Date|null
    */
    public function getDataNascimento(): ?Date {
        return $this->dataNascimento;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'cpf' => fn(ParseNode $n) => $o->setCpf($n->getStringValue()),
            'dataNascimento' => fn(ParseNode $n) => $o->setDataNascimento($n->getDateValue()),
            'nome' => fn(ParseNode $n) => $o->setNome($n->getStringValue()),
        ];
    }

    /**
     * Gets the nome property value. Nome (normalizado: NFC e espaços).
     * @return string|null
    */
    public function getNome(): ?string {
        return $this->nome;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('cpf', $this->getCpf());
        $writer->writeDateValue('dataNascimento', $this->getDataNascimento());
        $writer->writeStringValue('nome', $this->getNome());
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
     * Sets the cpf property value. CPF com 11 dígitos, sem máscara.
     * @param string|null $value Value to set for the cpf property.
    */
    public function setCpf(?string $value): void {
        $this->cpf = $value;
    }

    /**
     * Sets the dataNascimento property value. Data civil (AAAA-MM-DD) entre 1900-01-01 e hoje em America/Sao_Paulo.
     * @param Date|null $value Value to set for the dataNascimento property.
    */
    public function setDataNascimento(?Date $value): void {
        $this->dataNascimento = $value;
    }

    /**
     * Sets the nome property value. Nome (normalizado: NFC e espaços).
     * @param string|null $value Value to set for the nome property.
    */
    public function setNome(?string $value): void {
        $this->nome = $value;
    }

}
