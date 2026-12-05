<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CasoMesaDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var bool|null $atrasado Na fila há mais que o alerta configurado; falso fora da fila.
    */
    private ?bool $atrasado = null;
    
    /**
     * @var string|null $atribuidoA The atribuidoA property
    */
    private ?string $atribuidoA = null;
    
    /**
     * @var bool|null $atribuidoAMim O caso está atribuído a quem consulta.
    */
    private ?bool $atribuidoAMim = null;
    
    /**
     * @var string|null $atribuidoEm The atribuidoEm property
    */
    private ?string $atribuidoEm = null;
    
    /**
     * @var string|null $emRevisaoDesde Entrada vigente na fila (RFC 3339, UTC).
    */
    private ?string $emRevisaoDesde = null;
    
    /**
     * @var CasoMesaDto_estado|null $estado Estado da decisão do caso; `em_revisao` ou `atribuido` na fila.
    */
    private ?CasoMesaDto_estado $estado = null;
    
    /**
     * @var CasoMesaDto_novaColeta|null $novaColeta The novaColeta property
    */
    private ?CasoMesaDto_novaColeta $novaColeta = null;
    
    /**
     * @var CasoMesaDto_retencao|null $retencao Retenção do caso ainda sem desfecho; `null` no caso decidido.
    */
    private ?CasoMesaDto_retencao $retencao = null;
    
    /**
     * Instantiates a new CasoMesaDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoMesaDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoMesaDto {
        return new CasoMesaDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the atrasado property value. Na fila há mais que o alerta configurado; falso fora da fila.
     * @return bool|null
    */
    public function getAtrasado(): ?bool {
        return $this->atrasado;
    }

    /**
     * Gets the atribuidoA property value. The atribuidoA property
     * @return string|null
    */
    public function getAtribuidoA(): ?string {
        return $this->atribuidoA;
    }

    /**
     * Gets the atribuidoAMim property value. O caso está atribuído a quem consulta.
     * @return bool|null
    */
    public function getAtribuidoAMim(): ?bool {
        return $this->atribuidoAMim;
    }

    /**
     * Gets the atribuidoEm property value. The atribuidoEm property
     * @return string|null
    */
    public function getAtribuidoEm(): ?string {
        return $this->atribuidoEm;
    }

    /**
     * Gets the emRevisaoDesde property value. Entrada vigente na fila (RFC 3339, UTC).
     * @return string|null
    */
    public function getEmRevisaoDesde(): ?string {
        return $this->emRevisaoDesde;
    }

    /**
     * Gets the estado property value. Estado da decisão do caso; `em_revisao` ou `atribuido` na fila.
     * @return CasoMesaDto_estado|null
    */
    public function getEstado(): ?CasoMesaDto_estado {
        return $this->estado;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'atrasado' => fn(ParseNode $n) => $o->setAtrasado($n->getBooleanValue()),
            'atribuidoA' => fn(ParseNode $n) => $o->setAtribuidoA($n->getStringValue()),
            'atribuidoAMim' => fn(ParseNode $n) => $o->setAtribuidoAMim($n->getBooleanValue()),
            'atribuidoEm' => fn(ParseNode $n) => $o->setAtribuidoEm($n->getStringValue()),
            'emRevisaoDesde' => fn(ParseNode $n) => $o->setEmRevisaoDesde($n->getStringValue()),
            'estado' => fn(ParseNode $n) => $o->setEstado($n->getEnumValue(CasoMesaDto_estado::class)),
            'novaColeta' => fn(ParseNode $n) => $o->setNovaColeta($n->getObjectValue([CasoMesaDto_novaColeta::class, 'createFromDiscriminatorValue'])),
            'retencao' => fn(ParseNode $n) => $o->setRetencao($n->getObjectValue([CasoMesaDto_retencao::class, 'createFromDiscriminatorValue'])),
        ];
    }

    /**
     * Gets the novaColeta property value. The novaColeta property
     * @return CasoMesaDto_novaColeta|null
    */
    public function getNovaColeta(): ?CasoMesaDto_novaColeta {
        return $this->novaColeta;
    }

    /**
     * Gets the retencao property value. Retenção do caso ainda sem desfecho; `null` no caso decidido.
     * @return CasoMesaDto_retencao|null
    */
    public function getRetencao(): ?CasoMesaDto_retencao {
        return $this->retencao;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeBooleanValue('atrasado', $this->getAtrasado());
        $writer->writeStringValue('atribuidoA', $this->getAtribuidoA());
        $writer->writeBooleanValue('atribuidoAMim', $this->getAtribuidoAMim());
        $writer->writeStringValue('atribuidoEm', $this->getAtribuidoEm());
        $writer->writeStringValue('emRevisaoDesde', $this->getEmRevisaoDesde());
        $writer->writeEnumValue('estado', $this->getEstado());
        $writer->writeObjectValue('novaColeta', $this->getNovaColeta());
        $writer->writeObjectValue('retencao', $this->getRetencao());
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
     * Sets the atrasado property value. Na fila há mais que o alerta configurado; falso fora da fila.
     * @param bool|null $value Value to set for the atrasado property.
    */
    public function setAtrasado(?bool $value): void {
        $this->atrasado = $value;
    }

    /**
     * Sets the atribuidoA property value. The atribuidoA property
     * @param string|null $value Value to set for the atribuidoA property.
    */
    public function setAtribuidoA(?string $value): void {
        $this->atribuidoA = $value;
    }

    /**
     * Sets the atribuidoAMim property value. O caso está atribuído a quem consulta.
     * @param bool|null $value Value to set for the atribuidoAMim property.
    */
    public function setAtribuidoAMim(?bool $value): void {
        $this->atribuidoAMim = $value;
    }

    /**
     * Sets the atribuidoEm property value. The atribuidoEm property
     * @param string|null $value Value to set for the atribuidoEm property.
    */
    public function setAtribuidoEm(?string $value): void {
        $this->atribuidoEm = $value;
    }

    /**
     * Sets the emRevisaoDesde property value. Entrada vigente na fila (RFC 3339, UTC).
     * @param string|null $value Value to set for the emRevisaoDesde property.
    */
    public function setEmRevisaoDesde(?string $value): void {
        $this->emRevisaoDesde = $value;
    }

    /**
     * Sets the estado property value. Estado da decisão do caso; `em_revisao` ou `atribuido` na fila.
     * @param CasoMesaDto_estado|null $value Value to set for the estado property.
    */
    public function setEstado(?CasoMesaDto_estado $value): void {
        $this->estado = $value;
    }

    /**
     * Sets the novaColeta property value. The novaColeta property
     * @param CasoMesaDto_novaColeta|null $value Value to set for the novaColeta property.
    */
    public function setNovaColeta(?CasoMesaDto_novaColeta $value): void {
        $this->novaColeta = $value;
    }

    /**
     * Sets the retencao property value. Retenção do caso ainda sem desfecho; `null` no caso decidido.
     * @param CasoMesaDto_retencao|null $value Value to set for the retencao property.
    */
    public function setRetencao(?CasoMesaDto_retencao $value): void {
        $this->retencao = $value;
    }

}
