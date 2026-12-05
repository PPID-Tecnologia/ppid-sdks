<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class BiometricOperationListItemDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $admitidaEm The admitidaEm property
    */
    private ?string $admitidaEm = null;
    
    /**
     * @var string|null $concluidaEm The concluidaEm property
    */
    private ?string $concluidaEm = null;
    
    /**
     * @var string|null $decisao The decisao property
    */
    private ?string $decisao = null;
    
    /**
     * @var BiometricOperationListItemDto_estado|null $estado The estado property
    */
    private ?BiometricOperationListItemDto_estado $estado = null;
    
    /**
     * @var string|null $id The id property
    */
    private ?string $id = null;
    
    /**
     * @var BiometricOperationListItemDto_origem|null $origem The origem property
    */
    private ?BiometricOperationListItemDto_origem $origem = null;
    
    /**
     * @var BiometricOperationListItemDto_produto|null $produto The produto property
    */
    private ?BiometricOperationListItemDto_produto $produto = null;
    
    /**
     * Instantiates a new BiometricOperationListItemDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return BiometricOperationListItemDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): BiometricOperationListItemDto {
        return new BiometricOperationListItemDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the admitidaEm property value. The admitidaEm property
     * @return string|null
    */
    public function getAdmitidaEm(): ?string {
        return $this->admitidaEm;
    }

    /**
     * Gets the concluidaEm property value. The concluidaEm property
     * @return string|null
    */
    public function getConcluidaEm(): ?string {
        return $this->concluidaEm;
    }

    /**
     * Gets the decisao property value. The decisao property
     * @return string|null
    */
    public function getDecisao(): ?string {
        return $this->decisao;
    }

    /**
     * Gets the estado property value. The estado property
     * @return BiometricOperationListItemDto_estado|null
    */
    public function getEstado(): ?BiometricOperationListItemDto_estado {
        return $this->estado;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'admitidaEm' => fn(ParseNode $n) => $o->setAdmitidaEm($n->getStringValue()),
            'concluidaEm' => fn(ParseNode $n) => $o->setConcluidaEm($n->getStringValue()),
            'decisao' => fn(ParseNode $n) => $o->setDecisao($n->getStringValue()),
            'estado' => fn(ParseNode $n) => $o->setEstado($n->getEnumValue(BiometricOperationListItemDto_estado::class)),
            'id' => fn(ParseNode $n) => $o->setId($n->getStringValue()),
            'origem' => fn(ParseNode $n) => $o->setOrigem($n->getObjectValue([BiometricOperationListItemDto_origem::class, 'createFromDiscriminatorValue'])),
            'produto' => fn(ParseNode $n) => $o->setProduto($n->getEnumValue(BiometricOperationListItemDto_produto::class)),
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
     * Gets the origem property value. The origem property
     * @return BiometricOperationListItemDto_origem|null
    */
    public function getOrigem(): ?BiometricOperationListItemDto_origem {
        return $this->origem;
    }

    /**
     * Gets the produto property value. The produto property
     * @return BiometricOperationListItemDto_produto|null
    */
    public function getProduto(): ?BiometricOperationListItemDto_produto {
        return $this->produto;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('admitidaEm', $this->getAdmitidaEm());
        $writer->writeStringValue('concluidaEm', $this->getConcluidaEm());
        $writer->writeStringValue('decisao', $this->getDecisao());
        $writer->writeEnumValue('estado', $this->getEstado());
        $writer->writeStringValue('id', $this->getId());
        $writer->writeObjectValue('origem', $this->getOrigem());
        $writer->writeEnumValue('produto', $this->getProduto());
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
     * Sets the admitidaEm property value. The admitidaEm property
     * @param string|null $value Value to set for the admitidaEm property.
    */
    public function setAdmitidaEm(?string $value): void {
        $this->admitidaEm = $value;
    }

    /**
     * Sets the concluidaEm property value. The concluidaEm property
     * @param string|null $value Value to set for the concluidaEm property.
    */
    public function setConcluidaEm(?string $value): void {
        $this->concluidaEm = $value;
    }

    /**
     * Sets the decisao property value. The decisao property
     * @param string|null $value Value to set for the decisao property.
    */
    public function setDecisao(?string $value): void {
        $this->decisao = $value;
    }

    /**
     * Sets the estado property value. The estado property
     * @param BiometricOperationListItemDto_estado|null $value Value to set for the estado property.
    */
    public function setEstado(?BiometricOperationListItemDto_estado $value): void {
        $this->estado = $value;
    }

    /**
     * Sets the id property value. The id property
     * @param string|null $value Value to set for the id property.
    */
    public function setId(?string $value): void {
        $this->id = $value;
    }

    /**
     * Sets the origem property value. The origem property
     * @param BiometricOperationListItemDto_origem|null $value Value to set for the origem property.
    */
    public function setOrigem(?BiometricOperationListItemDto_origem $value): void {
        $this->origem = $value;
    }

    /**
     * Sets the produto property value. The produto property
     * @param BiometricOperationListItemDto_produto|null $value Value to set for the produto property.
    */
    public function setProduto(?BiometricOperationListItemDto_produto $value): void {
        $this->produto = $value;
    }

}
