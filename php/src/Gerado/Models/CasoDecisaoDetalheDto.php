<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CasoDecisaoDetalheDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $decididoEm The decididoEm property
    */
    private ?string $decididoEm = null;
    
    /**
     * @var CasoDecisaoDetalheDto_decididoPor|null $decididoPor The decididoPor property
    */
    private ?CasoDecisaoDetalheDto_decididoPor $decididoPor = null;
    
    /**
     * @var CasoDecisaoDetalheDto_estado|null $estado The estado property
    */
    private ?CasoDecisaoDetalheDto_estado $estado = null;
    
    /**
     * @var string|null $justificativa Texto do analista que decidiu o caso na mesa; só para quem tem `kyc_mesa:operar` (ausente para os demais). `null` sem decisão da mesa.
    */
    private ?string $justificativa = null;
    
    /**
     * @var string|null $motivo The motivo property
    */
    private ?string $motivo = null;
    
    /**
     * @var array<CasoDecisaoDetalheDto_motivos>|null $motivos Motivos da decisão da política, o principal primeiro (`decisao.motivo`); vazio sem decisão dela.
    */
    private ?array $motivos = null;
    
    /**
     * Instantiates a new CasoDecisaoDetalheDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoDecisaoDetalheDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoDecisaoDetalheDto {
        return new CasoDecisaoDetalheDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the decididoEm property value. The decididoEm property
     * @return string|null
    */
    public function getDecididoEm(): ?string {
        return $this->decididoEm;
    }

    /**
     * Gets the decididoPor property value. The decididoPor property
     * @return CasoDecisaoDetalheDto_decididoPor|null
    */
    public function getDecididoPor(): ?CasoDecisaoDetalheDto_decididoPor {
        return $this->decididoPor;
    }

    /**
     * Gets the estado property value. The estado property
     * @return CasoDecisaoDetalheDto_estado|null
    */
    public function getEstado(): ?CasoDecisaoDetalheDto_estado {
        return $this->estado;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'decididoEm' => fn(ParseNode $n) => $o->setDecididoEm($n->getStringValue()),
            'decididoPor' => fn(ParseNode $n) => $o->setDecididoPor($n->getEnumValue(CasoDecisaoDetalheDto_decididoPor::class)),
            'estado' => fn(ParseNode $n) => $o->setEstado($n->getEnumValue(CasoDecisaoDetalheDto_estado::class)),
            'justificativa' => fn(ParseNode $n) => $o->setJustificativa($n->getStringValue()),
            'motivo' => fn(ParseNode $n) => $o->setMotivo($n->getStringValue()),
            'motivos' => fn(ParseNode $n) => $o->setMotivos($n->getCollectionOfEnumValues(CasoDecisaoDetalheDto_motivos::class)),
        ];
    }

    /**
     * Gets the justificativa property value. Texto do analista que decidiu o caso na mesa; só para quem tem `kyc_mesa:operar` (ausente para os demais). `null` sem decisão da mesa.
     * @return string|null
    */
    public function getJustificativa(): ?string {
        return $this->justificativa;
    }

    /**
     * Gets the motivo property value. The motivo property
     * @return string|null
    */
    public function getMotivo(): ?string {
        return $this->motivo;
    }

    /**
     * Gets the motivos property value. Motivos da decisão da política, o principal primeiro (`decisao.motivo`); vazio sem decisão dela.
     * @return array<CasoDecisaoDetalheDto_motivos>|null
    */
    public function getMotivos(): ?array {
        return $this->motivos;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('decididoEm', $this->getDecididoEm());
        $writer->writeEnumValue('decididoPor', $this->getDecididoPor());
        $writer->writeEnumValue('estado', $this->getEstado());
        $writer->writeStringValue('justificativa', $this->getJustificativa());
        $writer->writeStringValue('motivo', $this->getMotivo());
        $writer->writeCollectionOfEnumValues('motivos', $this->getMotivos());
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
     * Sets the decididoEm property value. The decididoEm property
     * @param string|null $value Value to set for the decididoEm property.
    */
    public function setDecididoEm(?string $value): void {
        $this->decididoEm = $value;
    }

    /**
     * Sets the decididoPor property value. The decididoPor property
     * @param CasoDecisaoDetalheDto_decididoPor|null $value Value to set for the decididoPor property.
    */
    public function setDecididoPor(?CasoDecisaoDetalheDto_decididoPor $value): void {
        $this->decididoPor = $value;
    }

    /**
     * Sets the estado property value. The estado property
     * @param CasoDecisaoDetalheDto_estado|null $value Value to set for the estado property.
    */
    public function setEstado(?CasoDecisaoDetalheDto_estado $value): void {
        $this->estado = $value;
    }

    /**
     * Sets the justificativa property value. Texto do analista que decidiu o caso na mesa; só para quem tem `kyc_mesa:operar` (ausente para os demais). `null` sem decisão da mesa.
     * @param string|null $value Value to set for the justificativa property.
    */
    public function setJustificativa(?string $value): void {
        $this->justificativa = $value;
    }

    /**
     * Sets the motivo property value. The motivo property
     * @param string|null $value Value to set for the motivo property.
    */
    public function setMotivo(?string $value): void {
        $this->motivo = $value;
    }

    /**
     * Sets the motivos property value. Motivos da decisão da política, o principal primeiro (`decisao.motivo`); vazio sem decisão dela.
     * @param array<CasoDecisaoDetalheDto_motivos>|null $value Value to set for the motivos property.
    */
    public function setMotivos(?array $value): void {
        $this->motivos = $value;
    }

}
