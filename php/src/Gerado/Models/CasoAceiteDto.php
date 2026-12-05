<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CasoAceiteDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var string|null $aceitoEm The aceitoEm property
    */
    private ?string $aceitoEm = null;
    
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var CasoAceiteDto_aparelho|null $aparelho Posição do aparelho, quando a pessoa a concedeu; `null` sem posição ou depois do descarte.
    */
    private ?CasoAceiteDto_aparelho $aparelho = null;
    
    /**
     * @var CasoAceiteDto_aproximadaPorIp|null $aproximadaPorIp Localização aproximada pelo IP, quando a borda a repassou; `null` sem ela ou depois do descarte.
    */
    private ?CasoAceiteDto_aproximadaPorIp $aproximadaPorIp = null;
    
    /**
     * @var bool|null $descartado O caso teve o conteúdo descartado: IP, navegador, sistema e posições já saíram e voltam nulos.
    */
    private ?bool $descartado = null;
    
    /**
     * @var string|null $ip IP do aceite; `null` depois do descarte.
    */
    private ?string $ip = null;
    
    /**
     * @var string|null $navegador The navegador property
    */
    private ?string $navegador = null;
    
    /**
     * @var string|null $sistema The sistema property
    */
    private ?string $sistema = null;
    
    /**
     * @var string|null $termoVersao The termoVersao property
    */
    private ?string $termoVersao = null;
    
    /**
     * @var string|null $versao The versao property
    */
    private ?string $versao = null;
    
    /**
     * Instantiates a new CasoAceiteDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoAceiteDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoAceiteDto {
        return new CasoAceiteDto();
    }

    /**
     * Gets the aceitoEm property value. The aceitoEm property
     * @return string|null
    */
    public function getAceitoEm(): ?string {
        return $this->aceitoEm;
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the aparelho property value. Posição do aparelho, quando a pessoa a concedeu; `null` sem posição ou depois do descarte.
     * @return CasoAceiteDto_aparelho|null
    */
    public function getAparelho(): ?CasoAceiteDto_aparelho {
        return $this->aparelho;
    }

    /**
     * Gets the aproximadaPorIp property value. Localização aproximada pelo IP, quando a borda a repassou; `null` sem ela ou depois do descarte.
     * @return CasoAceiteDto_aproximadaPorIp|null
    */
    public function getAproximadaPorIp(): ?CasoAceiteDto_aproximadaPorIp {
        return $this->aproximadaPorIp;
    }

    /**
     * Gets the descartado property value. O caso teve o conteúdo descartado: IP, navegador, sistema e posições já saíram e voltam nulos.
     * @return bool|null
    */
    public function getDescartado(): ?bool {
        return $this->descartado;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'aceitoEm' => fn(ParseNode $n) => $o->setAceitoEm($n->getStringValue()),
            'aparelho' => fn(ParseNode $n) => $o->setAparelho($n->getObjectValue([CasoAceiteDto_aparelho::class, 'createFromDiscriminatorValue'])),
            'aproximadaPorIp' => fn(ParseNode $n) => $o->setAproximadaPorIp($n->getObjectValue([CasoAceiteDto_aproximadaPorIp::class, 'createFromDiscriminatorValue'])),
            'descartado' => fn(ParseNode $n) => $o->setDescartado($n->getBooleanValue()),
            'ip' => fn(ParseNode $n) => $o->setIp($n->getStringValue()),
            'navegador' => fn(ParseNode $n) => $o->setNavegador($n->getStringValue()),
            'sistema' => fn(ParseNode $n) => $o->setSistema($n->getStringValue()),
            'termoVersao' => fn(ParseNode $n) => $o->setTermoVersao($n->getStringValue()),
            'versao' => fn(ParseNode $n) => $o->setVersao($n->getStringValue()),
        ];
    }

    /**
     * Gets the ip property value. IP do aceite; `null` depois do descarte.
     * @return string|null
    */
    public function getIp(): ?string {
        return $this->ip;
    }

    /**
     * Gets the navegador property value. The navegador property
     * @return string|null
    */
    public function getNavegador(): ?string {
        return $this->navegador;
    }

    /**
     * Gets the sistema property value. The sistema property
     * @return string|null
    */
    public function getSistema(): ?string {
        return $this->sistema;
    }

    /**
     * Gets the termoVersao property value. The termoVersao property
     * @return string|null
    */
    public function getTermoVersao(): ?string {
        return $this->termoVersao;
    }

    /**
     * Gets the versao property value. The versao property
     * @return string|null
    */
    public function getVersao(): ?string {
        return $this->versao;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('aceitoEm', $this->getAceitoEm());
        $writer->writeObjectValue('aparelho', $this->getAparelho());
        $writer->writeObjectValue('aproximadaPorIp', $this->getAproximadaPorIp());
        $writer->writeBooleanValue('descartado', $this->getDescartado());
        $writer->writeStringValue('ip', $this->getIp());
        $writer->writeStringValue('navegador', $this->getNavegador());
        $writer->writeStringValue('sistema', $this->getSistema());
        $writer->writeStringValue('termoVersao', $this->getTermoVersao());
        $writer->writeStringValue('versao', $this->getVersao());
        $writer->writeAdditionalData($this->getAdditionalData());
    }

    /**
     * Sets the aceitoEm property value. The aceitoEm property
     * @param string|null $value Value to set for the aceitoEm property.
    */
    public function setAceitoEm(?string $value): void {
        $this->aceitoEm = $value;
    }

    /**
     * Sets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @param array<string,mixed> $value Value to set for the AdditionalData property.
    */
    public function setAdditionalData(?array $value): void {
        $this->additionalData = $value;
    }

    /**
     * Sets the aparelho property value. Posição do aparelho, quando a pessoa a concedeu; `null` sem posição ou depois do descarte.
     * @param CasoAceiteDto_aparelho|null $value Value to set for the aparelho property.
    */
    public function setAparelho(?CasoAceiteDto_aparelho $value): void {
        $this->aparelho = $value;
    }

    /**
     * Sets the aproximadaPorIp property value. Localização aproximada pelo IP, quando a borda a repassou; `null` sem ela ou depois do descarte.
     * @param CasoAceiteDto_aproximadaPorIp|null $value Value to set for the aproximadaPorIp property.
    */
    public function setAproximadaPorIp(?CasoAceiteDto_aproximadaPorIp $value): void {
        $this->aproximadaPorIp = $value;
    }

    /**
     * Sets the descartado property value. O caso teve o conteúdo descartado: IP, navegador, sistema e posições já saíram e voltam nulos.
     * @param bool|null $value Value to set for the descartado property.
    */
    public function setDescartado(?bool $value): void {
        $this->descartado = $value;
    }

    /**
     * Sets the ip property value. IP do aceite; `null` depois do descarte.
     * @param string|null $value Value to set for the ip property.
    */
    public function setIp(?string $value): void {
        $this->ip = $value;
    }

    /**
     * Sets the navegador property value. The navegador property
     * @param string|null $value Value to set for the navegador property.
    */
    public function setNavegador(?string $value): void {
        $this->navegador = $value;
    }

    /**
     * Sets the sistema property value. The sistema property
     * @param string|null $value Value to set for the sistema property.
    */
    public function setSistema(?string $value): void {
        $this->sistema = $value;
    }

    /**
     * Sets the termoVersao property value. The termoVersao property
     * @param string|null $value Value to set for the termoVersao property.
    */
    public function setTermoVersao(?string $value): void {
        $this->termoVersao = $value;
    }

    /**
     * Sets the versao property value. The versao property
     * @param string|null $value Value to set for the versao property.
    */
    public function setVersao(?string $value): void {
        $this->versao = $value;
    }

}
