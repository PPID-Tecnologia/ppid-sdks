<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class AbrirSessaoDto implements AdditionalDataHolder, Parsable 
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
     * @var KycPersonDto|null $pessoa Dados da pessoa (ao menos um). CPF obrigatório na vaga que o exige (senão 422 `KYC_CPF_OBRIGATORIO`); com a pessoa já vinculada à posição, outro CPF ⇒ 409 `KYC_POSICAO_PESSOA_DIVERGENTE`.
    */
    private ?KycPersonDto $pessoa = null;
    
    /**
     * @var float|null $prazoLinkHoras Prazo do link em horas, só se o template KYC da vaga autoriza o ajuste e dentro do limite dele; senão 422. Ausente: o padrão do template. O link nunca termina depois do prazo do processo.
    */
    private ?float $prazoLinkHoras = null;
    
    /**
     * @var string|null $returnUrl Para onde a página de captura volta ao fim; mesmas regras do caso avulso (lista de URLs de retorno da empresa no ambiente; senão 422 `RETURN_URL_NOT_ALLOWED`).
    */
    private ?string $returnUrl = null;
    
    /**
     * Instantiates a new AbrirSessaoDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return AbrirSessaoDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): AbrirSessaoDto {
        return new AbrirSessaoDto();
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
            'pessoa' => fn(ParseNode $n) => $o->setPessoa($n->getObjectValue([KycPersonDto::class, 'createFromDiscriminatorValue'])),
            'prazoLinkHoras' => fn(ParseNode $n) => $o->setPrazoLinkHoras($n->getFloatValue()),
            'returnUrl' => fn(ParseNode $n) => $o->setReturnUrl($n->getStringValue()),
        ];
    }

    /**
     * Gets the pessoa property value. Dados da pessoa (ao menos um). CPF obrigatório na vaga que o exige (senão 422 `KYC_CPF_OBRIGATORIO`); com a pessoa já vinculada à posição, outro CPF ⇒ 409 `KYC_POSICAO_PESSOA_DIVERGENTE`.
     * @return KycPersonDto|null
    */
    public function getPessoa(): ?KycPersonDto {
        return $this->pessoa;
    }

    /**
     * Gets the prazoLinkHoras property value. Prazo do link em horas, só se o template KYC da vaga autoriza o ajuste e dentro do limite dele; senão 422. Ausente: o padrão do template. O link nunca termina depois do prazo do processo.
     * @return float|null
    */
    public function getPrazoLinkHoras(): ?float {
        return $this->prazoLinkHoras;
    }

    /**
     * Gets the returnUrl property value. Para onde a página de captura volta ao fim; mesmas regras do caso avulso (lista de URLs de retorno da empresa no ambiente; senão 422 `RETURN_URL_NOT_ALLOWED`).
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
        $writer->writeObjectValue('pessoa', $this->getPessoa());
        $writer->writeFloatValue('prazoLinkHoras', $this->getPrazoLinkHoras());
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
     * Sets the pessoa property value. Dados da pessoa (ao menos um). CPF obrigatório na vaga que o exige (senão 422 `KYC_CPF_OBRIGATORIO`); com a pessoa já vinculada à posição, outro CPF ⇒ 409 `KYC_POSICAO_PESSOA_DIVERGENTE`.
     * @param KycPersonDto|null $value Value to set for the pessoa property.
    */
    public function setPessoa(?KycPersonDto $value): void {
        $this->pessoa = $value;
    }

    /**
     * Sets the prazoLinkHoras property value. Prazo do link em horas, só se o template KYC da vaga autoriza o ajuste e dentro do limite dele; senão 422. Ausente: o padrão do template. O link nunca termina depois do prazo do processo.
     * @param float|null $value Value to set for the prazoLinkHoras property.
    */
    public function setPrazoLinkHoras(?float $value): void {
        $this->prazoLinkHoras = $value;
    }

    /**
     * Sets the returnUrl property value. Para onde a página de captura volta ao fim; mesmas regras do caso avulso (lista de URLs de retorno da empresa no ambiente; senão 422 `RETURN_URL_NOT_ALLOWED`).
     * @param string|null $value Value to set for the returnUrl property.
    */
    public function setReturnUrl(?string $value): void {
        $this->returnUrl = $value;
    }

}
