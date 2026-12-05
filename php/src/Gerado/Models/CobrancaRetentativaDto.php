<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CobrancaRetentativaDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var CobrancaRetentativaDto_efeito|null $efeito The efeito property
    */
    private ?CobrancaRetentativaDto_efeito $efeito = null;
    
    /**
     * @var string|null $reserva The reserva property
    */
    private ?string $reserva = null;
    
    /**
     * @var string|null $sessao The sessao property
    */
    private ?string $sessao = null;
    
    /**
     * @var ValorDto|null $valor The valor property
    */
    private ?ValorDto $valor = null;
    
    /**
     * Instantiates a new CobrancaRetentativaDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CobrancaRetentativaDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CobrancaRetentativaDto {
        return new CobrancaRetentativaDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the efeito property value. The efeito property
     * @return CobrancaRetentativaDto_efeito|null
    */
    public function getEfeito(): ?CobrancaRetentativaDto_efeito {
        return $this->efeito;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'efeito' => fn(ParseNode $n) => $o->setEfeito($n->getEnumValue(CobrancaRetentativaDto_efeito::class)),
            'reserva' => fn(ParseNode $n) => $o->setReserva($n->getStringValue()),
            'sessao' => fn(ParseNode $n) => $o->setSessao($n->getStringValue()),
            'valor' => fn(ParseNode $n) => $o->setValor($n->getObjectValue([ValorDto::class, 'createFromDiscriminatorValue'])),
        ];
    }

    /**
     * Gets the reserva property value. The reserva property
     * @return string|null
    */
    public function getReserva(): ?string {
        return $this->reserva;
    }

    /**
     * Gets the sessao property value. The sessao property
     * @return string|null
    */
    public function getSessao(): ?string {
        return $this->sessao;
    }

    /**
     * Gets the valor property value. The valor property
     * @return ValorDto|null
    */
    public function getValor(): ?ValorDto {
        return $this->valor;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeEnumValue('efeito', $this->getEfeito());
        $writer->writeStringValue('reserva', $this->getReserva());
        $writer->writeStringValue('sessao', $this->getSessao());
        $writer->writeObjectValue('valor', $this->getValor());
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
     * Sets the efeito property value. The efeito property
     * @param CobrancaRetentativaDto_efeito|null $value Value to set for the efeito property.
    */
    public function setEfeito(?CobrancaRetentativaDto_efeito $value): void {
        $this->efeito = $value;
    }

    /**
     * Sets the reserva property value. The reserva property
     * @param string|null $value Value to set for the reserva property.
    */
    public function setReserva(?string $value): void {
        $this->reserva = $value;
    }

    /**
     * Sets the sessao property value. The sessao property
     * @param string|null $value Value to set for the sessao property.
    */
    public function setSessao(?string $value): void {
        $this->sessao = $value;
    }

    /**
     * Sets the valor property value. The valor property
     * @param ValorDto|null $value Value to set for the valor property.
    */
    public function setValor(?ValorDto $value): void {
        $this->valor = $value;
    }

}
