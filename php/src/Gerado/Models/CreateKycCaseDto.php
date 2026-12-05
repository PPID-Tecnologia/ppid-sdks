<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CreateKycCaseDto implements AdditionalDataHolder, Parsable 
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
     * @var bool|null $permitirPularCores Permite que a pessoa pule a etapa de cores; ausente ⇒ a configuração do ambiente
    */
    private ?bool $permitirPularCores = null;
    
    /**
     * @var KycPersonDto|null $pessoa Dados da pessoa conhecidos pela empresa (ao menos um).
    */
    private ?KycPersonDto $pessoa = null;
    
    /**
     * @var float|null $prazoLinkHoras Prazo do link em horas, só se o template autoriza o ajuste e dentro do limite dele; senão 422. Ausente: o padrão do template.
    */
    private ?float $prazoLinkHoras = null;
    
    /**
     * @var string|null $referenciaExterna Referência da empresa.
    */
    private ?string $referenciaExterna = null;
    
    /**
     * @var string|null $returnUrl Para onde a página de captura volta ao fim. Depois de normalizada, precisa ser igual a uma entrada da lista de URLs de retorno do Cliente no ambiente da credencial ou começar por uma entrada terminada em `/`; senão 422 `RETURN_URL_NOT_ALLOWED`. Ausente: volta para a entrada padrão da lista (sem padrão, sem retorno).
    */
    private ?string $returnUrl = null;
    
    /**
     * @var string|null $templateId Template do caso (a chave do produto `kyc` habilitado).
    */
    private ?string $templateId = null;
    
    /**
     * Instantiates a new CreateKycCaseDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CreateKycCaseDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CreateKycCaseDto {
        return new CreateKycCaseDto();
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
            'pessoa' => fn(ParseNode $n) => $o->setPessoa($n->getObjectValue([KycPersonDto::class, 'createFromDiscriminatorValue'])),
            'prazoLinkHoras' => fn(ParseNode $n) => $o->setPrazoLinkHoras($n->getFloatValue()),
            'referenciaExterna' => fn(ParseNode $n) => $o->setReferenciaExterna($n->getStringValue()),
            'returnUrl' => fn(ParseNode $n) => $o->setReturnUrl($n->getStringValue()),
            'templateId' => fn(ParseNode $n) => $o->setTemplateId($n->getStringValue()),
        ];
    }

    /**
     * Gets the permitirPularCores property value. Permite que a pessoa pule a etapa de cores; ausente ⇒ a configuração do ambiente
     * @return bool|null
    */
    public function getPermitirPularCores(): ?bool {
        return $this->permitirPularCores;
    }

    /**
     * Gets the pessoa property value. Dados da pessoa conhecidos pela empresa (ao menos um).
     * @return KycPersonDto|null
    */
    public function getPessoa(): ?KycPersonDto {
        return $this->pessoa;
    }

    /**
     * Gets the prazoLinkHoras property value. Prazo do link em horas, só se o template autoriza o ajuste e dentro do limite dele; senão 422. Ausente: o padrão do template.
     * @return float|null
    */
    public function getPrazoLinkHoras(): ?float {
        return $this->prazoLinkHoras;
    }

    /**
     * Gets the referenciaExterna property value. Referência da empresa.
     * @return string|null
    */
    public function getReferenciaExterna(): ?string {
        return $this->referenciaExterna;
    }

    /**
     * Gets the returnUrl property value. Para onde a página de captura volta ao fim. Depois de normalizada, precisa ser igual a uma entrada da lista de URLs de retorno do Cliente no ambiente da credencial ou começar por uma entrada terminada em `/`; senão 422 `RETURN_URL_NOT_ALLOWED`. Ausente: volta para a entrada padrão da lista (sem padrão, sem retorno).
     * @return string|null
    */
    public function getReturnUrl(): ?string {
        return $this->returnUrl;
    }

    /**
     * Gets the templateId property value. Template do caso (a chave do produto `kyc` habilitado).
     * @return string|null
    */
    public function getTemplateId(): ?string {
        return $this->templateId;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('estiloId', $this->getEstiloId());
        $writer->writeBooleanValue('permitirPularCores', $this->getPermitirPularCores());
        $writer->writeObjectValue('pessoa', $this->getPessoa());
        $writer->writeFloatValue('prazoLinkHoras', $this->getPrazoLinkHoras());
        $writer->writeStringValue('referenciaExterna', $this->getReferenciaExterna());
        $writer->writeStringValue('returnUrl', $this->getReturnUrl());
        $writer->writeStringValue('templateId', $this->getTemplateId());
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
     * Sets the permitirPularCores property value. Permite que a pessoa pule a etapa de cores; ausente ⇒ a configuração do ambiente
     * @param bool|null $value Value to set for the permitirPularCores property.
    */
    public function setPermitirPularCores(?bool $value): void {
        $this->permitirPularCores = $value;
    }

    /**
     * Sets the pessoa property value. Dados da pessoa conhecidos pela empresa (ao menos um).
     * @param KycPersonDto|null $value Value to set for the pessoa property.
    */
    public function setPessoa(?KycPersonDto $value): void {
        $this->pessoa = $value;
    }

    /**
     * Sets the prazoLinkHoras property value. Prazo do link em horas, só se o template autoriza o ajuste e dentro do limite dele; senão 422. Ausente: o padrão do template.
     * @param float|null $value Value to set for the prazoLinkHoras property.
    */
    public function setPrazoLinkHoras(?float $value): void {
        $this->prazoLinkHoras = $value;
    }

    /**
     * Sets the referenciaExterna property value. Referência da empresa.
     * @param string|null $value Value to set for the referenciaExterna property.
    */
    public function setReferenciaExterna(?string $value): void {
        $this->referenciaExterna = $value;
    }

    /**
     * Sets the returnUrl property value. Para onde a página de captura volta ao fim. Depois de normalizada, precisa ser igual a uma entrada da lista de URLs de retorno do Cliente no ambiente da credencial ou começar por uma entrada terminada em `/`; senão 422 `RETURN_URL_NOT_ALLOWED`. Ausente: volta para a entrada padrão da lista (sem padrão, sem retorno).
     * @param string|null $value Value to set for the returnUrl property.
    */
    public function setReturnUrl(?string $value): void {
        $this->returnUrl = $value;
    }

    /**
     * Sets the templateId property value. Template do caso (a chave do produto `kyc` habilitado).
     * @param string|null $value Value to set for the templateId property.
    */
    public function setTemplateId(?string $value): void {
        $this->templateId = $value;
    }

}
