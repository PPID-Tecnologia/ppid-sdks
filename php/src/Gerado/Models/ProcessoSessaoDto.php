<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class ProcessoSessaoDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var bool|null $ativa The ativa property
    */
    private ?bool $ativa = null;
    
    /**
     * @var bool|null $consumida Nulo até a sessão concluir.
    */
    private ?bool $consumida = null;
    
    /**
     * @var string|null $id O caso KYC da sessão.
    */
    private ?string $id = null;
    
    /**
     * @var float|null $ordinal Ordem da sessão na posição (inclui as vazias).
    */
    private ?float $ordinal = null;
    
    /**
     * @var bool|null $paga Retentativa paga além das grátis.
    */
    private ?bool $paga = null;
    
    /**
     * @var float|null $tentativa Ordem entre as consumidas da posição.
    */
    private ?float $tentativa = null;
    
    /**
     * Instantiates a new ProcessoSessaoDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return ProcessoSessaoDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): ProcessoSessaoDto {
        return new ProcessoSessaoDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the ativa property value. The ativa property
     * @return bool|null
    */
    public function getAtiva(): ?bool {
        return $this->ativa;
    }

    /**
     * Gets the consumida property value. Nulo até a sessão concluir.
     * @return bool|null
    */
    public function getConsumida(): ?bool {
        return $this->consumida;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'ativa' => fn(ParseNode $n) => $o->setAtiva($n->getBooleanValue()),
            'consumida' => fn(ParseNode $n) => $o->setConsumida($n->getBooleanValue()),
            'id' => fn(ParseNode $n) => $o->setId($n->getStringValue()),
            'ordinal' => fn(ParseNode $n) => $o->setOrdinal($n->getFloatValue()),
            'paga' => fn(ParseNode $n) => $o->setPaga($n->getBooleanValue()),
            'tentativa' => fn(ParseNode $n) => $o->setTentativa($n->getFloatValue()),
        ];
    }

    /**
     * Gets the id property value. O caso KYC da sessão.
     * @return string|null
    */
    public function getId(): ?string {
        return $this->id;
    }

    /**
     * Gets the ordinal property value. Ordem da sessão na posição (inclui as vazias).
     * @return float|null
    */
    public function getOrdinal(): ?float {
        return $this->ordinal;
    }

    /**
     * Gets the paga property value. Retentativa paga além das grátis.
     * @return bool|null
    */
    public function getPaga(): ?bool {
        return $this->paga;
    }

    /**
     * Gets the tentativa property value. Ordem entre as consumidas da posição.
     * @return float|null
    */
    public function getTentativa(): ?float {
        return $this->tentativa;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeBooleanValue('ativa', $this->getAtiva());
        $writer->writeBooleanValue('consumida', $this->getConsumida());
        $writer->writeStringValue('id', $this->getId());
        $writer->writeFloatValue('ordinal', $this->getOrdinal());
        $writer->writeBooleanValue('paga', $this->getPaga());
        $writer->writeFloatValue('tentativa', $this->getTentativa());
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
     * Sets the ativa property value. The ativa property
     * @param bool|null $value Value to set for the ativa property.
    */
    public function setAtiva(?bool $value): void {
        $this->ativa = $value;
    }

    /**
     * Sets the consumida property value. Nulo até a sessão concluir.
     * @param bool|null $value Value to set for the consumida property.
    */
    public function setConsumida(?bool $value): void {
        $this->consumida = $value;
    }

    /**
     * Sets the id property value. O caso KYC da sessão.
     * @param string|null $value Value to set for the id property.
    */
    public function setId(?string $value): void {
        $this->id = $value;
    }

    /**
     * Sets the ordinal property value. Ordem da sessão na posição (inclui as vazias).
     * @param float|null $value Value to set for the ordinal property.
    */
    public function setOrdinal(?float $value): void {
        $this->ordinal = $value;
    }

    /**
     * Sets the paga property value. Retentativa paga além das grátis.
     * @param bool|null $value Value to set for the paga property.
    */
    public function setPaga(?bool $value): void {
        $this->paga = $value;
    }

    /**
     * Sets the tentativa property value. Ordem entre as consumidas da posição.
     * @param float|null $value Value to set for the tentativa property.
    */
    public function setTentativa(?float $value): void {
        $this->tentativa = $value;
    }

}
