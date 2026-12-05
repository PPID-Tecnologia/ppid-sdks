<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CasoLinhaDoTempoDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var CasoLinhaDoTempoDto_decididoPor|null $decididoPor The decididoPor property
    */
    private ?CasoLinhaDoTempoDto_decididoPor $decididoPor = null;
    
    /**
     * @var CasoLinhaDoTempoDto_decisao|null $decisao The decisao property
    */
    private ?CasoLinhaDoTempoDto_decisao $decisao = null;
    
    /**
     * @var string|null $em The em property
    */
    private ?string $em = null;
    
    /**
     * @var CasoLinhaDoTempoDto_etapa|null $etapa The etapa property
    */
    private ?CasoLinhaDoTempoDto_etapa $etapa = null;
    
    /**
     * @var CasoLinhaDoTempoDto_evento|null $evento The evento property
    */
    private ?CasoLinhaDoTempoDto_evento $evento = null;
    
    /**
     * @var bool|null $porMim O ato foi de quem consulta; `null` se não foi de uma pessoa. Sem leitor pessoal (credencial de API, backoffice) os atos de analista dão `false`.
    */
    private ?bool $porMim = null;
    
    /**
     * Instantiates a new CasoLinhaDoTempoDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoLinhaDoTempoDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoLinhaDoTempoDto {
        return new CasoLinhaDoTempoDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the decididoPor property value. The decididoPor property
     * @return CasoLinhaDoTempoDto_decididoPor|null
    */
    public function getDecididoPor(): ?CasoLinhaDoTempoDto_decididoPor {
        return $this->decididoPor;
    }

    /**
     * Gets the decisao property value. The decisao property
     * @return CasoLinhaDoTempoDto_decisao|null
    */
    public function getDecisao(): ?CasoLinhaDoTempoDto_decisao {
        return $this->decisao;
    }

    /**
     * Gets the em property value. The em property
     * @return string|null
    */
    public function getEm(): ?string {
        return $this->em;
    }

    /**
     * Gets the etapa property value. The etapa property
     * @return CasoLinhaDoTempoDto_etapa|null
    */
    public function getEtapa(): ?CasoLinhaDoTempoDto_etapa {
        return $this->etapa;
    }

    /**
     * Gets the evento property value. The evento property
     * @return CasoLinhaDoTempoDto_evento|null
    */
    public function getEvento(): ?CasoLinhaDoTempoDto_evento {
        return $this->evento;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'decididoPor' => fn(ParseNode $n) => $o->setDecididoPor($n->getEnumValue(CasoLinhaDoTempoDto_decididoPor::class)),
            'decisao' => fn(ParseNode $n) => $o->setDecisao($n->getEnumValue(CasoLinhaDoTempoDto_decisao::class)),
            'em' => fn(ParseNode $n) => $o->setEm($n->getStringValue()),
            'etapa' => fn(ParseNode $n) => $o->setEtapa($n->getEnumValue(CasoLinhaDoTempoDto_etapa::class)),
            'evento' => fn(ParseNode $n) => $o->setEvento($n->getEnumValue(CasoLinhaDoTempoDto_evento::class)),
            'porMim' => fn(ParseNode $n) => $o->setPorMim($n->getBooleanValue()),
        ];
    }

    /**
     * Gets the porMim property value. O ato foi de quem consulta; `null` se não foi de uma pessoa. Sem leitor pessoal (credencial de API, backoffice) os atos de analista dão `false`.
     * @return bool|null
    */
    public function getPorMim(): ?bool {
        return $this->porMim;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeEnumValue('decididoPor', $this->getDecididoPor());
        $writer->writeEnumValue('decisao', $this->getDecisao());
        $writer->writeStringValue('em', $this->getEm());
        $writer->writeEnumValue('etapa', $this->getEtapa());
        $writer->writeEnumValue('evento', $this->getEvento());
        $writer->writeBooleanValue('porMim', $this->getPorMim());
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
     * Sets the decididoPor property value. The decididoPor property
     * @param CasoLinhaDoTempoDto_decididoPor|null $value Value to set for the decididoPor property.
    */
    public function setDecididoPor(?CasoLinhaDoTempoDto_decididoPor $value): void {
        $this->decididoPor = $value;
    }

    /**
     * Sets the decisao property value. The decisao property
     * @param CasoLinhaDoTempoDto_decisao|null $value Value to set for the decisao property.
    */
    public function setDecisao(?CasoLinhaDoTempoDto_decisao $value): void {
        $this->decisao = $value;
    }

    /**
     * Sets the em property value. The em property
     * @param string|null $value Value to set for the em property.
    */
    public function setEm(?string $value): void {
        $this->em = $value;
    }

    /**
     * Sets the etapa property value. The etapa property
     * @param CasoLinhaDoTempoDto_etapa|null $value Value to set for the etapa property.
    */
    public function setEtapa(?CasoLinhaDoTempoDto_etapa $value): void {
        $this->etapa = $value;
    }

    /**
     * Sets the evento property value. The evento property
     * @param CasoLinhaDoTempoDto_evento|null $value Value to set for the evento property.
    */
    public function setEvento(?CasoLinhaDoTempoDto_evento $value): void {
        $this->evento = $value;
    }

    /**
     * Sets the porMim property value. O ato foi de quem consulta; `null` se não foi de uma pessoa. Sem leitor pessoal (credencial de API, backoffice) os atos de analista dão `false`.
     * @param bool|null $value Value to set for the porMim property.
    */
    public function setPorMim(?bool $value): void {
        $this->porMim = $value;
    }

}
