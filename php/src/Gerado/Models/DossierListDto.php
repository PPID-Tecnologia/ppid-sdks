<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class DossierListDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var array<DossierDto>|null $items Com `idempotencyKey`: zero ou uma operação (a da chave, do ator). Sem: a página, mais novas primeiro.
    */
    private ?array $items = null;
    
    /**
     * @var string|null $nextCursor Cursor da próxima página; `null` na última (e na consulta pela chave).
    */
    private ?string $nextCursor = null;
    
    /**
     * @var float|null $total Total com os filtros; só na primeira página (sem cursor).
    */
    private ?float $total = null;
    
    /**
     * Instantiates a new DossierListDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return DossierListDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): DossierListDto {
        return new DossierListDto();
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
            'items' => fn(ParseNode $n) => $o->setItems($n->getCollectionOfObjectValues([DossierDto::class, 'createFromDiscriminatorValue'])),
            'nextCursor' => fn(ParseNode $n) => $o->setNextCursor($n->getStringValue()),
            'total' => fn(ParseNode $n) => $o->setTotal($n->getFloatValue()),
        ];
    }

    /**
     * Gets the items property value. Com `idempotencyKey`: zero ou uma operação (a da chave, do ator). Sem: a página, mais novas primeiro.
     * @return array<DossierDto>|null
    */
    public function getItems(): ?array {
        return $this->items;
    }

    /**
     * Gets the nextCursor property value. Cursor da próxima página; `null` na última (e na consulta pela chave).
     * @return string|null
    */
    public function getNextCursor(): ?string {
        return $this->nextCursor;
    }

    /**
     * Gets the total property value. Total com os filtros; só na primeira página (sem cursor).
     * @return float|null
    */
    public function getTotal(): ?float {
        return $this->total;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeCollectionOfObjectValues('items', $this->getItems());
        $writer->writeStringValue('nextCursor', $this->getNextCursor());
        $writer->writeFloatValue('total', $this->getTotal());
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
     * Sets the items property value. Com `idempotencyKey`: zero ou uma operação (a da chave, do ator). Sem: a página, mais novas primeiro.
     * @param array<DossierDto>|null $value Value to set for the items property.
    */
    public function setItems(?array $value): void {
        $this->items = $value;
    }

    /**
     * Sets the nextCursor property value. Cursor da próxima página; `null` na última (e na consulta pela chave).
     * @param string|null $value Value to set for the nextCursor property.
    */
    public function setNextCursor(?string $value): void {
        $this->nextCursor = $value;
    }

    /**
     * Sets the total property value. Total com os filtros; só na primeira página (sem cursor).
     * @param float|null $value Value to set for the total property.
    */
    public function setTotal(?float $value): void {
        $this->total = $value;
    }

}
