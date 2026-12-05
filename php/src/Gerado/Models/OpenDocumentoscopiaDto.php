<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class OpenDocumentoscopiaDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var array<OpenDocumentoscopiaDto_adicionais>|null $adicionais Adicionais da análise, sem repetição: `multas` (consulta de multas) e `face` (busca da face). Cada um é reservado e cobrado à parte, pelo preço da oferta vigente; adicional fora da oferta ⇒ 422.
    */
    private ?array $adicionais = null;
    
    /**
     * Instantiates a new OpenDocumentoscopiaDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return OpenDocumentoscopiaDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): OpenDocumentoscopiaDto {
        return new OpenDocumentoscopiaDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the adicionais property value. Adicionais da análise, sem repetição: `multas` (consulta de multas) e `face` (busca da face). Cada um é reservado e cobrado à parte, pelo preço da oferta vigente; adicional fora da oferta ⇒ 422.
     * @return array<OpenDocumentoscopiaDto_adicionais>|null
    */
    public function getAdicionais(): ?array {
        return $this->adicionais;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'adicionais' => fn(ParseNode $n) => $o->setAdicionais($n->getCollectionOfEnumValues(OpenDocumentoscopiaDto_adicionais::class)),
        ];
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeCollectionOfEnumValues('adicionais', $this->getAdicionais());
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
     * Sets the adicionais property value. Adicionais da análise, sem repetição: `multas` (consulta de multas) e `face` (busca da face). Cada um é reservado e cobrado à parte, pelo preço da oferta vigente; adicional fora da oferta ⇒ 422.
     * @param array<OpenDocumentoscopiaDto_adicionais>|null $value Value to set for the adicionais property.
    */
    public function setAdicionais(?array $value): void {
        $this->adicionais = $value;
    }

}
