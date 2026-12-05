<?php

namespace Ppid\Sdk\Gerado\Models;

use DateTime;
use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class KycCaseLinkDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var DateTime|null $expiraEm Fim do link (e da validade do token).
    */
    private ?DateTime $expiraEm = null;
    
    /**
     * @var string|null $id The id property
    */
    private ?string $id = null;
    
    /**
     * @var string|null $link Link de captura do caso, com o token no fragmento; o link anterior deixa de valer.
    */
    private ?string $link = null;
    
    /**
     * @var string|null $reabertoDe Caso original, quando este foi aberto pela reabertura; senão `null`.
    */
    private ?string $reabertoDe = null;
    
    /**
     * Instantiates a new KycCaseLinkDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return KycCaseLinkDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): KycCaseLinkDto {
        return new KycCaseLinkDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the expiraEm property value. Fim do link (e da validade do token).
     * @return DateTime|null
    */
    public function getExpiraEm(): ?DateTime {
        return $this->expiraEm;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'expiraEm' => fn(ParseNode $n) => $o->setExpiraEm($n->getDateTimeValue()),
            'id' => fn(ParseNode $n) => $o->setId($n->getStringValue()),
            'link' => fn(ParseNode $n) => $o->setLink($n->getStringValue()),
            'reabertoDe' => fn(ParseNode $n) => $o->setReabertoDe($n->getStringValue()),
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
     * Gets the link property value. Link de captura do caso, com o token no fragmento; o link anterior deixa de valer.
     * @return string|null
    */
    public function getLink(): ?string {
        return $this->link;
    }

    /**
     * Gets the reabertoDe property value. Caso original, quando este foi aberto pela reabertura; senão `null`.
     * @return string|null
    */
    public function getReabertoDe(): ?string {
        return $this->reabertoDe;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeDateTimeValue('expiraEm', $this->getExpiraEm());
        $writer->writeStringValue('id', $this->getId());
        $writer->writeStringValue('link', $this->getLink());
        $writer->writeStringValue('reabertoDe', $this->getReabertoDe());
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
     * Sets the expiraEm property value. Fim do link (e da validade do token).
     * @param DateTime|null $value Value to set for the expiraEm property.
    */
    public function setExpiraEm(?DateTime $value): void {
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
     * Sets the link property value. Link de captura do caso, com o token no fragmento; o link anterior deixa de valer.
     * @param string|null $value Value to set for the link property.
    */
    public function setLink(?string $value): void {
        $this->link = $value;
    }

    /**
     * Sets the reabertoDe property value. Caso original, quando este foi aberto pela reabertura; senão `null`.
     * @param string|null $value Value to set for the reabertoDe property.
    */
    public function setReabertoDe(?string $value): void {
        $this->reabertoDe = $value;
    }

}
