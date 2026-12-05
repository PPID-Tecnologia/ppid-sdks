<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;
use Microsoft\Kiota\Abstractions\Types\Date;

class DocumentoscopiaConferirDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $cpf CPF a conferir (11 dígitos, sem pontuação).
    */
    private ?string $cpf = null;
    
    /**
     * @var Date|null $nascimento Data de nascimento (data civil).
    */
    private ?Date $nascimento = null;
    
    /**
     * @var string|null $nome Nome completo a conferir.
    */
    private ?string $nome = null;
    
    /**
     * @var string|null $nomeMae Nome da mãe a conferir.
    */
    private ?string $nomeMae = null;
    
    /**
     * Instantiates a new DocumentoscopiaConferirDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return DocumentoscopiaConferirDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): DocumentoscopiaConferirDto {
        return new DocumentoscopiaConferirDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the cpf property value. CPF a conferir (11 dígitos, sem pontuação).
     * @return string|null
    */
    public function getCpf(): ?string {
        return $this->cpf;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'cpf' => fn(ParseNode $n) => $o->setCpf($n->getStringValue()),
            'nascimento' => fn(ParseNode $n) => $o->setNascimento($n->getDateValue()),
            'nome' => fn(ParseNode $n) => $o->setNome($n->getStringValue()),
            'nomeMae' => fn(ParseNode $n) => $o->setNomeMae($n->getStringValue()),
        ];
    }

    /**
     * Gets the nascimento property value. Data de nascimento (data civil).
     * @return Date|null
    */
    public function getNascimento(): ?Date {
        return $this->nascimento;
    }

    /**
     * Gets the nome property value. Nome completo a conferir.
     * @return string|null
    */
    public function getNome(): ?string {
        return $this->nome;
    }

    /**
     * Gets the nomeMae property value. Nome da mãe a conferir.
     * @return string|null
    */
    public function getNomeMae(): ?string {
        return $this->nomeMae;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('cpf', $this->getCpf());
        $writer->writeDateValue('nascimento', $this->getNascimento());
        $writer->writeStringValue('nome', $this->getNome());
        $writer->writeStringValue('nomeMae', $this->getNomeMae());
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
     * Sets the cpf property value. CPF a conferir (11 dígitos, sem pontuação).
     * @param string|null $value Value to set for the cpf property.
    */
    public function setCpf(?string $value): void {
        $this->cpf = $value;
    }

    /**
     * Sets the nascimento property value. Data de nascimento (data civil).
     * @param Date|null $value Value to set for the nascimento property.
    */
    public function setNascimento(?Date $value): void {
        $this->nascimento = $value;
    }

    /**
     * Sets the nome property value. Nome completo a conferir.
     * @param string|null $value Value to set for the nome property.
    */
    public function setNome(?string $value): void {
        $this->nome = $value;
    }

    /**
     * Sets the nomeMae property value. Nome da mãe a conferir.
     * @param string|null $value Value to set for the nomeMae property.
    */
    public function setNomeMae(?string $value): void {
        $this->nomeMae = $value;
    }

}
