<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class DocumentoscopiaBaseOficialDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var bool|null $nascimento Data de nascimento conferida.
    */
    private ?bool $nascimento = null;
    
    /**
     * @var string|null $nome Aderência do nome à base oficial (percentual decimal).
    */
    private ?string $nome = null;
    
    /**
     * @var string|null $nomeMae Aderência do nome da mãe (percentual decimal).
    */
    private ?string $nomeMae = null;
    
    /**
     * Instantiates a new DocumentoscopiaBaseOficialDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return DocumentoscopiaBaseOficialDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): DocumentoscopiaBaseOficialDto {
        return new DocumentoscopiaBaseOficialDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'nascimento' => fn(ParseNode $n) => $o->setNascimento($n->getBooleanValue()),
            'nome' => fn(ParseNode $n) => $o->setNome($n->getStringValue()),
            'nomeMae' => fn(ParseNode $n) => $o->setNomeMae($n->getStringValue()),
        ];
    }

    /**
     * Gets the nascimento property value. Data de nascimento conferida.
     * @return bool|null
    */
    public function getNascimento(): ?bool {
        return $this->nascimento;
    }

    /**
     * Gets the nome property value. Aderência do nome à base oficial (percentual decimal).
     * @return string|null
    */
    public function getNome(): ?string {
        return $this->nome;
    }

    /**
     * Gets the nomeMae property value. Aderência do nome da mãe (percentual decimal).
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
        $writer->writeBooleanValue('nascimento', $this->getNascimento());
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
     * Sets the nascimento property value. Data de nascimento conferida.
     * @param bool|null $value Value to set for the nascimento property.
    */
    public function setNascimento(?bool $value): void {
        $this->nascimento = $value;
    }

    /**
     * Sets the nome property value. Aderência do nome à base oficial (percentual decimal).
     * @param string|null $value Value to set for the nome property.
    */
    public function setNome(?string $value): void {
        $this->nome = $value;
    }

    /**
     * Sets the nomeMae property value. Aderência do nome da mãe (percentual decimal).
     * @param string|null $value Value to set for the nomeMae property.
    */
    public function setNomeMae(?string $value): void {
        $this->nomeMae = $value;
    }

}
