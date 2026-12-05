<?php

namespace Ppid\Sdk\Gerado\Models;

use DateTime;
use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class SessaoDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $id A sessão (o caso KYC filho).
    */
    private ?string $id = null;
    
    /**
     * @var string|null $link Link de captura da sessão, com o token no fragmento; o link anterior deixa de valer.
    */
    private ?string $link = null;
    
    /**
     * @var DateTime|null $linkExpiraEm Fim do link (e da validade do token).
    */
    private ?DateTime $linkExpiraEm = null;
    
    /**
     * @var float|null $ordinal Ordem da sessão na posição (inclui as sessões vazias).
    */
    private ?float $ordinal = null;
    
    /**
     * @var bool|null $paga Retentativa paga (cobrada se consumir).
    */
    private ?bool $paga = null;
    
    /**
     * @var string|null $posicao The posicao property
    */
    private ?string $posicao = null;
    
    /**
     * Instantiates a new SessaoDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return SessaoDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): SessaoDto {
        return new SessaoDto();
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
            'id' => fn(ParseNode $n) => $o->setId($n->getStringValue()),
            'link' => fn(ParseNode $n) => $o->setLink($n->getStringValue()),
            'linkExpiraEm' => fn(ParseNode $n) => $o->setLinkExpiraEm($n->getDateTimeValue()),
            'ordinal' => fn(ParseNode $n) => $o->setOrdinal($n->getFloatValue()),
            'paga' => fn(ParseNode $n) => $o->setPaga($n->getBooleanValue()),
            'posicao' => fn(ParseNode $n) => $o->setPosicao($n->getStringValue()),
        ];
    }

    /**
     * Gets the id property value. A sessão (o caso KYC filho).
     * @return string|null
    */
    public function getId(): ?string {
        return $this->id;
    }

    /**
     * Gets the link property value. Link de captura da sessão, com o token no fragmento; o link anterior deixa de valer.
     * @return string|null
    */
    public function getLink(): ?string {
        return $this->link;
    }

    /**
     * Gets the linkExpiraEm property value. Fim do link (e da validade do token).
     * @return DateTime|null
    */
    public function getLinkExpiraEm(): ?DateTime {
        return $this->linkExpiraEm;
    }

    /**
     * Gets the ordinal property value. Ordem da sessão na posição (inclui as sessões vazias).
     * @return float|null
    */
    public function getOrdinal(): ?float {
        return $this->ordinal;
    }

    /**
     * Gets the paga property value. Retentativa paga (cobrada se consumir).
     * @return bool|null
    */
    public function getPaga(): ?bool {
        return $this->paga;
    }

    /**
     * Gets the posicao property value. The posicao property
     * @return string|null
    */
    public function getPosicao(): ?string {
        return $this->posicao;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('id', $this->getId());
        $writer->writeStringValue('link', $this->getLink());
        $writer->writeDateTimeValue('linkExpiraEm', $this->getLinkExpiraEm());
        $writer->writeFloatValue('ordinal', $this->getOrdinal());
        $writer->writeBooleanValue('paga', $this->getPaga());
        $writer->writeStringValue('posicao', $this->getPosicao());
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
     * Sets the id property value. A sessão (o caso KYC filho).
     * @param string|null $value Value to set for the id property.
    */
    public function setId(?string $value): void {
        $this->id = $value;
    }

    /**
     * Sets the link property value. Link de captura da sessão, com o token no fragmento; o link anterior deixa de valer.
     * @param string|null $value Value to set for the link property.
    */
    public function setLink(?string $value): void {
        $this->link = $value;
    }

    /**
     * Sets the linkExpiraEm property value. Fim do link (e da validade do token).
     * @param DateTime|null $value Value to set for the linkExpiraEm property.
    */
    public function setLinkExpiraEm(?DateTime $value): void {
        $this->linkExpiraEm = $value;
    }

    /**
     * Sets the ordinal property value. Ordem da sessão na posição (inclui as sessões vazias).
     * @param float|null $value Value to set for the ordinal property.
    */
    public function setOrdinal(?float $value): void {
        $this->ordinal = $value;
    }

    /**
     * Sets the paga property value. Retentativa paga (cobrada se consumir).
     * @param bool|null $value Value to set for the paga property.
    */
    public function setPaga(?bool $value): void {
        $this->paga = $value;
    }

    /**
     * Sets the posicao property value. The posicao property
     * @param string|null $value Value to set for the posicao property.
    */
    public function setPosicao(?string $value): void {
        $this->posicao = $value;
    }

}
