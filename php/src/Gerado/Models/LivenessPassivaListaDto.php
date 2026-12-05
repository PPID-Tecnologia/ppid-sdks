<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class LivenessPassivaListaDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var array<LivenessPassivaResultadoDto>|null $itens The itens property
    */
    private ?array $itens = null;
    
    /**
     * @var string|null $nextCursor Cursor da próxima página; `null` na última.
    */
    private ?string $nextCursor = null;
    
    /**
     * @var float|null $total Total com os filtros; só na primeira página (sem cursor).
    */
    private ?float $total = null;
    
    /**
     * Instantiates a new LivenessPassivaListaDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return LivenessPassivaListaDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): LivenessPassivaListaDto {
        return new LivenessPassivaListaDto();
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
            'itens' => fn(ParseNode $n) => $o->setItens($n->getCollectionOfObjectValues([LivenessPassivaResultadoDto::class, 'createFromDiscriminatorValue'])),
            'nextCursor' => fn(ParseNode $n) => $o->setNextCursor($n->getStringValue()),
            'total' => fn(ParseNode $n) => $o->setTotal($n->getFloatValue()),
        ];
    }

    /**
     * Gets the itens property value. The itens property
     * @return array<LivenessPassivaResultadoDto>|null
    */
    public function getItens(): ?array {
        return $this->itens;
    }

    /**
     * Gets the nextCursor property value. Cursor da próxima página; `null` na última.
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
        $writer->writeCollectionOfObjectValues('itens', $this->getItens());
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
     * Sets the itens property value. The itens property
     * @param array<LivenessPassivaResultadoDto>|null $value Value to set for the itens property.
    */
    public function setItens(?array $value): void {
        $this->itens = $value;
    }

    /**
     * Sets the nextCursor property value. Cursor da próxima página; `null` na última.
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
