<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class OpenLivenessDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $estiloId Estilo da página de captura (cor principal e logo) criado pela empresa no portal (página Estilos da captura); vale a versão vigente na criação, mesmo que o estilo mude depois. Removido, inexistente ou de outra empresa ⇒ 422 `CAPTURE_STYLE_NOT_FOUND`. Ausente: o estilo padrão da empresa (sem padrão, o visual da PPID).
    */
    private ?string $estiloId = null;
    
    /**
     * @var bool|null $permitirPularCores Permite que a pessoa pule a etapa de cores. Ignorado quando o ambiente tem escolha da etapa de cores nas configurações da biometria (`etapaCores` em `/v1/biometria/configuracao`: ela vale); sem escolha, vale o pedido; ausente ⇒ a etapa é obrigatória.
    */
    private ?bool $permitirPularCores = null;
    
    /**
     * @var string|null $returnUrl Para onde a página de captura volta. Depois de normalizada, precisa ser igual a uma entrada da lista de URLs de retorno do Cliente no ambiente da credencial ou começar por uma entrada terminada em `/`; senão 422 `RETURN_URL_NOT_ALLOWED`. Ausente: volta para a entrada padrão da lista (sem padrão, sem retorno).
    */
    private ?string $returnUrl = null;
    
    /**
     * Instantiates a new OpenLivenessDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return OpenLivenessDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): OpenLivenessDto {
        return new OpenLivenessDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the estiloId property value. Estilo da página de captura (cor principal e logo) criado pela empresa no portal (página Estilos da captura); vale a versão vigente na criação, mesmo que o estilo mude depois. Removido, inexistente ou de outra empresa ⇒ 422 `CAPTURE_STYLE_NOT_FOUND`. Ausente: o estilo padrão da empresa (sem padrão, o visual da PPID).
     * @return string|null
    */
    public function getEstiloId(): ?string {
        return $this->estiloId;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'estiloId' => fn(ParseNode $n) => $o->setEstiloId($n->getStringValue()),
            'permitirPularCores' => fn(ParseNode $n) => $o->setPermitirPularCores($n->getBooleanValue()),
            'returnUrl' => fn(ParseNode $n) => $o->setReturnUrl($n->getStringValue()),
        ];
    }

    /**
     * Gets the permitirPularCores property value. Permite que a pessoa pule a etapa de cores. Ignorado quando o ambiente tem escolha da etapa de cores nas configurações da biometria (`etapaCores` em `/v1/biometria/configuracao`: ela vale); sem escolha, vale o pedido; ausente ⇒ a etapa é obrigatória.
     * @return bool|null
    */
    public function getPermitirPularCores(): ?bool {
        return $this->permitirPularCores;
    }

    /**
     * Gets the returnUrl property value. Para onde a página de captura volta. Depois de normalizada, precisa ser igual a uma entrada da lista de URLs de retorno do Cliente no ambiente da credencial ou começar por uma entrada terminada em `/`; senão 422 `RETURN_URL_NOT_ALLOWED`. Ausente: volta para a entrada padrão da lista (sem padrão, sem retorno).
     * @return string|null
    */
    public function getReturnUrl(): ?string {
        return $this->returnUrl;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('estiloId', $this->getEstiloId());
        $writer->writeBooleanValue('permitirPularCores', $this->getPermitirPularCores());
        $writer->writeStringValue('returnUrl', $this->getReturnUrl());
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
     * Sets the estiloId property value. Estilo da página de captura (cor principal e logo) criado pela empresa no portal (página Estilos da captura); vale a versão vigente na criação, mesmo que o estilo mude depois. Removido, inexistente ou de outra empresa ⇒ 422 `CAPTURE_STYLE_NOT_FOUND`. Ausente: o estilo padrão da empresa (sem padrão, o visual da PPID).
     * @param string|null $value Value to set for the estiloId property.
    */
    public function setEstiloId(?string $value): void {
        $this->estiloId = $value;
    }

    /**
     * Sets the permitirPularCores property value. Permite que a pessoa pule a etapa de cores. Ignorado quando o ambiente tem escolha da etapa de cores nas configurações da biometria (`etapaCores` em `/v1/biometria/configuracao`: ela vale); sem escolha, vale o pedido; ausente ⇒ a etapa é obrigatória.
     * @param bool|null $value Value to set for the permitirPularCores property.
    */
    public function setPermitirPularCores(?bool $value): void {
        $this->permitirPularCores = $value;
    }

    /**
     * Sets the returnUrl property value. Para onde a página de captura volta. Depois de normalizada, precisa ser igual a uma entrada da lista de URLs de retorno do Cliente no ambiente da credencial ou começar por uma entrada terminada em `/`; senão 422 `RETURN_URL_NOT_ALLOWED`. Ausente: volta para a entrada padrão da lista (sem padrão, sem retorno).
     * @param string|null $value Value to set for the returnUrl property.
    */
    public function setReturnUrl(?string $value): void {
        $this->returnUrl = $value;
    }

}
