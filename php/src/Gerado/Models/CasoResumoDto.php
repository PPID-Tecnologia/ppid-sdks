<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CasoResumoDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var CasoResumoDto_ambiente|null $ambiente The ambiente property
    */
    private ?CasoResumoDto_ambiente $ambiente = null;
    
    /**
     * @var CasoColetaDto|null $coleta The coleta property
    */
    private ?CasoColetaDto $coleta = null;
    
    /**
     * @var string|null $concluidoEm The concluidoEm property
    */
    private ?string $concluidoEm = null;
    
    /**
     * @var string|null $criadoEm The criadoEm property
    */
    private ?string $criadoEm = null;
    
    /**
     * @var CasoDecisaoDto|null $decisao The decisao property
    */
    private ?CasoDecisaoDto $decisao = null;
    
    /**
     * @var CasoResumoDto_desfecho|null $desfecho The desfecho property
    */
    private ?CasoResumoDto_desfecho $desfecho = null;
    
    /**
     * @var string|null $expiraEm Fim do link de captura vigente.
    */
    private ?string $expiraEm = null;
    
    /**
     * @var CasoFinanceiroDto|null $financeiro The financeiro property
    */
    private ?CasoFinanceiroDto $financeiro = null;
    
    /**
     * @var string|null $id The id property
    */
    private ?string $id = null;
    
    /**
     * @var bool|null $pessoaInformada A admissão trouxe a pessoa (CPF, nome, nascimento); os dados nunca saem aqui.
    */
    private ?bool $pessoaInformada = null;
    
    /**
     * @var string|null $referenciaExterna The referenciaExterna property
    */
    private ?string $referenciaExterna = null;
    
    /**
     * @var string|null $templateId Chave do template fixado no caso.
    */
    private ?string $templateId = null;
    
    /**
     * @var float|null $templateVersao The templateVersao property
    */
    private ?float $templateVersao = null;
    
    /**
     * Instantiates a new CasoResumoDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoResumoDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoResumoDto {
        return new CasoResumoDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the ambiente property value. The ambiente property
     * @return CasoResumoDto_ambiente|null
    */
    public function getAmbiente(): ?CasoResumoDto_ambiente {
        return $this->ambiente;
    }

    /**
     * Gets the coleta property value. The coleta property
     * @return CasoColetaDto|null
    */
    public function getColeta(): ?CasoColetaDto {
        return $this->coleta;
    }

    /**
     * Gets the concluidoEm property value. The concluidoEm property
     * @return string|null
    */
    public function getConcluidoEm(): ?string {
        return $this->concluidoEm;
    }

    /**
     * Gets the criadoEm property value. The criadoEm property
     * @return string|null
    */
    public function getCriadoEm(): ?string {
        return $this->criadoEm;
    }

    /**
     * Gets the decisao property value. The decisao property
     * @return CasoDecisaoDto|null
    */
    public function getDecisao(): ?CasoDecisaoDto {
        return $this->decisao;
    }

    /**
     * Gets the desfecho property value. The desfecho property
     * @return CasoResumoDto_desfecho|null
    */
    public function getDesfecho(): ?CasoResumoDto_desfecho {
        return $this->desfecho;
    }

    /**
     * Gets the expiraEm property value. Fim do link de captura vigente.
     * @return string|null
    */
    public function getExpiraEm(): ?string {
        return $this->expiraEm;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'ambiente' => fn(ParseNode $n) => $o->setAmbiente($n->getEnumValue(CasoResumoDto_ambiente::class)),
            'coleta' => fn(ParseNode $n) => $o->setColeta($n->getObjectValue([CasoColetaDto::class, 'createFromDiscriminatorValue'])),
            'concluidoEm' => fn(ParseNode $n) => $o->setConcluidoEm($n->getStringValue()),
            'criadoEm' => fn(ParseNode $n) => $o->setCriadoEm($n->getStringValue()),
            'decisao' => fn(ParseNode $n) => $o->setDecisao($n->getObjectValue([CasoDecisaoDto::class, 'createFromDiscriminatorValue'])),
            'desfecho' => fn(ParseNode $n) => $o->setDesfecho($n->getEnumValue(CasoResumoDto_desfecho::class)),
            'expiraEm' => fn(ParseNode $n) => $o->setExpiraEm($n->getStringValue()),
            'financeiro' => fn(ParseNode $n) => $o->setFinanceiro($n->getObjectValue([CasoFinanceiroDto::class, 'createFromDiscriminatorValue'])),
            'id' => fn(ParseNode $n) => $o->setId($n->getStringValue()),
            'pessoaInformada' => fn(ParseNode $n) => $o->setPessoaInformada($n->getBooleanValue()),
            'referenciaExterna' => fn(ParseNode $n) => $o->setReferenciaExterna($n->getStringValue()),
            'templateId' => fn(ParseNode $n) => $o->setTemplateId($n->getStringValue()),
            'templateVersao' => fn(ParseNode $n) => $o->setTemplateVersao($n->getFloatValue()),
        ];
    }

    /**
     * Gets the financeiro property value. The financeiro property
     * @return CasoFinanceiroDto|null
    */
    public function getFinanceiro(): ?CasoFinanceiroDto {
        return $this->financeiro;
    }

    /**
     * Gets the id property value. The id property
     * @return string|null
    */
    public function getId(): ?string {
        return $this->id;
    }

    /**
     * Gets the pessoaInformada property value. A admissão trouxe a pessoa (CPF, nome, nascimento); os dados nunca saem aqui.
     * @return bool|null
    */
    public function getPessoaInformada(): ?bool {
        return $this->pessoaInformada;
    }

    /**
     * Gets the referenciaExterna property value. The referenciaExterna property
     * @return string|null
    */
    public function getReferenciaExterna(): ?string {
        return $this->referenciaExterna;
    }

    /**
     * Gets the templateId property value. Chave do template fixado no caso.
     * @return string|null
    */
    public function getTemplateId(): ?string {
        return $this->templateId;
    }

    /**
     * Gets the templateVersao property value. The templateVersao property
     * @return float|null
    */
    public function getTemplateVersao(): ?float {
        return $this->templateVersao;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeEnumValue('ambiente', $this->getAmbiente());
        $writer->writeObjectValue('coleta', $this->getColeta());
        $writer->writeStringValue('concluidoEm', $this->getConcluidoEm());
        $writer->writeStringValue('criadoEm', $this->getCriadoEm());
        $writer->writeObjectValue('decisao', $this->getDecisao());
        $writer->writeEnumValue('desfecho', $this->getDesfecho());
        $writer->writeStringValue('expiraEm', $this->getExpiraEm());
        $writer->writeObjectValue('financeiro', $this->getFinanceiro());
        $writer->writeStringValue('id', $this->getId());
        $writer->writeBooleanValue('pessoaInformada', $this->getPessoaInformada());
        $writer->writeStringValue('referenciaExterna', $this->getReferenciaExterna());
        $writer->writeStringValue('templateId', $this->getTemplateId());
        $writer->writeFloatValue('templateVersao', $this->getTemplateVersao());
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
     * Sets the ambiente property value. The ambiente property
     * @param CasoResumoDto_ambiente|null $value Value to set for the ambiente property.
    */
    public function setAmbiente(?CasoResumoDto_ambiente $value): void {
        $this->ambiente = $value;
    }

    /**
     * Sets the coleta property value. The coleta property
     * @param CasoColetaDto|null $value Value to set for the coleta property.
    */
    public function setColeta(?CasoColetaDto $value): void {
        $this->coleta = $value;
    }

    /**
     * Sets the concluidoEm property value. The concluidoEm property
     * @param string|null $value Value to set for the concluidoEm property.
    */
    public function setConcluidoEm(?string $value): void {
        $this->concluidoEm = $value;
    }

    /**
     * Sets the criadoEm property value. The criadoEm property
     * @param string|null $value Value to set for the criadoEm property.
    */
    public function setCriadoEm(?string $value): void {
        $this->criadoEm = $value;
    }

    /**
     * Sets the decisao property value. The decisao property
     * @param CasoDecisaoDto|null $value Value to set for the decisao property.
    */
    public function setDecisao(?CasoDecisaoDto $value): void {
        $this->decisao = $value;
    }

    /**
     * Sets the desfecho property value. The desfecho property
     * @param CasoResumoDto_desfecho|null $value Value to set for the desfecho property.
    */
    public function setDesfecho(?CasoResumoDto_desfecho $value): void {
        $this->desfecho = $value;
    }

    /**
     * Sets the expiraEm property value. Fim do link de captura vigente.
     * @param string|null $value Value to set for the expiraEm property.
    */
    public function setExpiraEm(?string $value): void {
        $this->expiraEm = $value;
    }

    /**
     * Sets the financeiro property value. The financeiro property
     * @param CasoFinanceiroDto|null $value Value to set for the financeiro property.
    */
    public function setFinanceiro(?CasoFinanceiroDto $value): void {
        $this->financeiro = $value;
    }

    /**
     * Sets the id property value. The id property
     * @param string|null $value Value to set for the id property.
    */
    public function setId(?string $value): void {
        $this->id = $value;
    }

    /**
     * Sets the pessoaInformada property value. A admissão trouxe a pessoa (CPF, nome, nascimento); os dados nunca saem aqui.
     * @param bool|null $value Value to set for the pessoaInformada property.
    */
    public function setPessoaInformada(?bool $value): void {
        $this->pessoaInformada = $value;
    }

    /**
     * Sets the referenciaExterna property value. The referenciaExterna property
     * @param string|null $value Value to set for the referenciaExterna property.
    */
    public function setReferenciaExterna(?string $value): void {
        $this->referenciaExterna = $value;
    }

    /**
     * Sets the templateId property value. Chave do template fixado no caso.
     * @param string|null $value Value to set for the templateId property.
    */
    public function setTemplateId(?string $value): void {
        $this->templateId = $value;
    }

    /**
     * Sets the templateVersao property value. The templateVersao property
     * @param float|null $value Value to set for the templateVersao property.
    */
    public function setTemplateVersao(?float $value): void {
        $this->templateVersao = $value;
    }

}
