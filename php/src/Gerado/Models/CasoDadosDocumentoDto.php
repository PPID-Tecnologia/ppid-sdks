<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;
use Microsoft\Kiota\Abstractions\Types\TypeUtils;

class CasoDadosDocumentoDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $categoria Categoria da CNH.
    */
    private ?string $categoria = null;
    
    /**
     * @var float|null $confianca Confiança do tipo do documento (0 a 1).
    */
    private ?float $confianca = null;
    
    /**
     * @var string|null $cpf Como a produção do documento o normalizou (só dígitos).
    */
    private ?string $cpf = null;
    
    /**
     * @var string|null $dataNascimento Data civil `AAAA-MM-DD`, sem zona.
    */
    private ?string $dataNascimento = null;
    
    /**
     * @var CasoEmissaoExtraidaDto|null $emissao The emissao property
    */
    private ?CasoEmissaoExtraidaDto $emissao = null;
    
    /**
     * @var CasoFiliacaoExtraidaDto|null $filiacao Filiação lida no documento.
    */
    private ?CasoFiliacaoExtraidaDto $filiacao = null;
    
    /**
     * @var string|null $modelo The modelo property
    */
    private ?string $modelo = null;
    
    /**
     * @var string|null $nome The nome property
    */
    private ?string $nome = null;
    
    /**
     * @var string|null $numero Número ou registro pelo tipo: registro da CNH, número do RG, CIN, RNM ou matrícula da certidão.
    */
    private ?string $numero = null;
    
    /**
     * @var array<string>|null $obrigatoriosAusentes Campos obrigatórios do tipo que o documento não trouxe (caminhos do catálogo).
    */
    private ?array $obrigatoriosAusentes = null;
    
    /**
     * @var string|null $primeiraHabilitacao Primeira habilitação (CNH), data civil.
    */
    private ?string $primeiraHabilitacao = null;
    
    /**
     * @var CasoRgExtraidoDto|null $rg RG citado em outro documento (ex.: na CNH).
    */
    private ?CasoRgExtraidoDto $rg = null;
    
    /**
     * @var CasoDadosDocumentoDto_tipo|null $tipo The tipo property
    */
    private ?CasoDadosDocumentoDto_tipo $tipo = null;
    
    /**
     * @var string|null $validade Validade, data civil `AAAA-MM-DD`, sem zona.
    */
    private ?string $validade = null;
    
    /**
     * @var bool|null $vencido Só com `validade`: a data civil já passou em America/Sao_Paulo (a regra `documento_vencido`).
    */
    private ?bool $vencido = null;
    
    /**
     * Instantiates a new CasoDadosDocumentoDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoDadosDocumentoDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoDadosDocumentoDto {
        return new CasoDadosDocumentoDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the categoria property value. Categoria da CNH.
     * @return string|null
    */
    public function getCategoria(): ?string {
        return $this->categoria;
    }

    /**
     * Gets the confianca property value. Confiança do tipo do documento (0 a 1).
     * @return float|null
    */
    public function getConfianca(): ?float {
        return $this->confianca;
    }

    /**
     * Gets the cpf property value. Como a produção do documento o normalizou (só dígitos).
     * @return string|null
    */
    public function getCpf(): ?string {
        return $this->cpf;
    }

    /**
     * Gets the dataNascimento property value. Data civil `AAAA-MM-DD`, sem zona.
     * @return string|null
    */
    public function getDataNascimento(): ?string {
        return $this->dataNascimento;
    }

    /**
     * Gets the emissao property value. The emissao property
     * @return CasoEmissaoExtraidaDto|null
    */
    public function getEmissao(): ?CasoEmissaoExtraidaDto {
        return $this->emissao;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'categoria' => fn(ParseNode $n) => $o->setCategoria($n->getStringValue()),
            'confianca' => fn(ParseNode $n) => $o->setConfianca($n->getFloatValue()),
            'cpf' => fn(ParseNode $n) => $o->setCpf($n->getStringValue()),
            'dataNascimento' => fn(ParseNode $n) => $o->setDataNascimento($n->getStringValue()),
            'emissao' => fn(ParseNode $n) => $o->setEmissao($n->getObjectValue([CasoEmissaoExtraidaDto::class, 'createFromDiscriminatorValue'])),
            'filiacao' => fn(ParseNode $n) => $o->setFiliacao($n->getObjectValue([CasoFiliacaoExtraidaDto::class, 'createFromDiscriminatorValue'])),
            'modelo' => fn(ParseNode $n) => $o->setModelo($n->getStringValue()),
            'nome' => fn(ParseNode $n) => $o->setNome($n->getStringValue()),
            'numero' => fn(ParseNode $n) => $o->setNumero($n->getStringValue()),
            'obrigatoriosAusentes' => function (ParseNode $n) {
                $val = $n->getCollectionOfPrimitiveValues();
                if (is_array($val)) {
                    TypeUtils::validateCollectionValues($val, 'string');
                }
                /** @var array<string>|null $val */
                $this->setObrigatoriosAusentes($val);
            },
            'primeiraHabilitacao' => fn(ParseNode $n) => $o->setPrimeiraHabilitacao($n->getStringValue()),
            'rg' => fn(ParseNode $n) => $o->setRg($n->getObjectValue([CasoRgExtraidoDto::class, 'createFromDiscriminatorValue'])),
            'tipo' => fn(ParseNode $n) => $o->setTipo($n->getEnumValue(CasoDadosDocumentoDto_tipo::class)),
            'validade' => fn(ParseNode $n) => $o->setValidade($n->getStringValue()),
            'vencido' => fn(ParseNode $n) => $o->setVencido($n->getBooleanValue()),
        ];
    }

    /**
     * Gets the filiacao property value. Filiação lida no documento.
     * @return CasoFiliacaoExtraidaDto|null
    */
    public function getFiliacao(): ?CasoFiliacaoExtraidaDto {
        return $this->filiacao;
    }

    /**
     * Gets the modelo property value. The modelo property
     * @return string|null
    */
    public function getModelo(): ?string {
        return $this->modelo;
    }

    /**
     * Gets the nome property value. The nome property
     * @return string|null
    */
    public function getNome(): ?string {
        return $this->nome;
    }

    /**
     * Gets the numero property value. Número ou registro pelo tipo: registro da CNH, número do RG, CIN, RNM ou matrícula da certidão.
     * @return string|null
    */
    public function getNumero(): ?string {
        return $this->numero;
    }

    /**
     * Gets the obrigatoriosAusentes property value. Campos obrigatórios do tipo que o documento não trouxe (caminhos do catálogo).
     * @return array<string>|null
    */
    public function getObrigatoriosAusentes(): ?array {
        return $this->obrigatoriosAusentes;
    }

    /**
     * Gets the primeiraHabilitacao property value. Primeira habilitação (CNH), data civil.
     * @return string|null
    */
    public function getPrimeiraHabilitacao(): ?string {
        return $this->primeiraHabilitacao;
    }

    /**
     * Gets the rg property value. RG citado em outro documento (ex.: na CNH).
     * @return CasoRgExtraidoDto|null
    */
    public function getRg(): ?CasoRgExtraidoDto {
        return $this->rg;
    }

    /**
     * Gets the tipo property value. The tipo property
     * @return CasoDadosDocumentoDto_tipo|null
    */
    public function getTipo(): ?CasoDadosDocumentoDto_tipo {
        return $this->tipo;
    }

    /**
     * Gets the validade property value. Validade, data civil `AAAA-MM-DD`, sem zona.
     * @return string|null
    */
    public function getValidade(): ?string {
        return $this->validade;
    }

    /**
     * Gets the vencido property value. Só com `validade`: a data civil já passou em America/Sao_Paulo (a regra `documento_vencido`).
     * @return bool|null
    */
    public function getVencido(): ?bool {
        return $this->vencido;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('categoria', $this->getCategoria());
        $writer->writeFloatValue('confianca', $this->getConfianca());
        $writer->writeStringValue('cpf', $this->getCpf());
        $writer->writeStringValue('dataNascimento', $this->getDataNascimento());
        $writer->writeObjectValue('emissao', $this->getEmissao());
        $writer->writeObjectValue('filiacao', $this->getFiliacao());
        $writer->writeStringValue('modelo', $this->getModelo());
        $writer->writeStringValue('nome', $this->getNome());
        $writer->writeStringValue('numero', $this->getNumero());
        $writer->writeCollectionOfPrimitiveValues('obrigatoriosAusentes', $this->getObrigatoriosAusentes());
        $writer->writeStringValue('primeiraHabilitacao', $this->getPrimeiraHabilitacao());
        $writer->writeObjectValue('rg', $this->getRg());
        $writer->writeEnumValue('tipo', $this->getTipo());
        $writer->writeStringValue('validade', $this->getValidade());
        $writer->writeBooleanValue('vencido', $this->getVencido());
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
     * Sets the categoria property value. Categoria da CNH.
     * @param string|null $value Value to set for the categoria property.
    */
    public function setCategoria(?string $value): void {
        $this->categoria = $value;
    }

    /**
     * Sets the confianca property value. Confiança do tipo do documento (0 a 1).
     * @param float|null $value Value to set for the confianca property.
    */
    public function setConfianca(?float $value): void {
        $this->confianca = $value;
    }

    /**
     * Sets the cpf property value. Como a produção do documento o normalizou (só dígitos).
     * @param string|null $value Value to set for the cpf property.
    */
    public function setCpf(?string $value): void {
        $this->cpf = $value;
    }

    /**
     * Sets the dataNascimento property value. Data civil `AAAA-MM-DD`, sem zona.
     * @param string|null $value Value to set for the dataNascimento property.
    */
    public function setDataNascimento(?string $value): void {
        $this->dataNascimento = $value;
    }

    /**
     * Sets the emissao property value. The emissao property
     * @param CasoEmissaoExtraidaDto|null $value Value to set for the emissao property.
    */
    public function setEmissao(?CasoEmissaoExtraidaDto $value): void {
        $this->emissao = $value;
    }

    /**
     * Sets the filiacao property value. Filiação lida no documento.
     * @param CasoFiliacaoExtraidaDto|null $value Value to set for the filiacao property.
    */
    public function setFiliacao(?CasoFiliacaoExtraidaDto $value): void {
        $this->filiacao = $value;
    }

    /**
     * Sets the modelo property value. The modelo property
     * @param string|null $value Value to set for the modelo property.
    */
    public function setModelo(?string $value): void {
        $this->modelo = $value;
    }

    /**
     * Sets the nome property value. The nome property
     * @param string|null $value Value to set for the nome property.
    */
    public function setNome(?string $value): void {
        $this->nome = $value;
    }

    /**
     * Sets the numero property value. Número ou registro pelo tipo: registro da CNH, número do RG, CIN, RNM ou matrícula da certidão.
     * @param string|null $value Value to set for the numero property.
    */
    public function setNumero(?string $value): void {
        $this->numero = $value;
    }

    /**
     * Sets the obrigatoriosAusentes property value. Campos obrigatórios do tipo que o documento não trouxe (caminhos do catálogo).
     * @param array<string>|null $value Value to set for the obrigatoriosAusentes property.
    */
    public function setObrigatoriosAusentes(?array $value): void {
        $this->obrigatoriosAusentes = $value;
    }

    /**
     * Sets the primeiraHabilitacao property value. Primeira habilitação (CNH), data civil.
     * @param string|null $value Value to set for the primeiraHabilitacao property.
    */
    public function setPrimeiraHabilitacao(?string $value): void {
        $this->primeiraHabilitacao = $value;
    }

    /**
     * Sets the rg property value. RG citado em outro documento (ex.: na CNH).
     * @param CasoRgExtraidoDto|null $value Value to set for the rg property.
    */
    public function setRg(?CasoRgExtraidoDto $value): void {
        $this->rg = $value;
    }

    /**
     * Sets the tipo property value. The tipo property
     * @param CasoDadosDocumentoDto_tipo|null $value Value to set for the tipo property.
    */
    public function setTipo(?CasoDadosDocumentoDto_tipo $value): void {
        $this->tipo = $value;
    }

    /**
     * Sets the validade property value. Validade, data civil `AAAA-MM-DD`, sem zona.
     * @param string|null $value Value to set for the validade property.
    */
    public function setValidade(?string $value): void {
        $this->validade = $value;
    }

    /**
     * Sets the vencido property value. Só com `validade`: a data civil já passou em America/Sao_Paulo (a regra `documento_vencido`).
     * @param bool|null $value Value to set for the vencido property.
    */
    public function setVencido(?bool $value): void {
        $this->vencido = $value;
    }

}
