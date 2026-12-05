<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CasoLeituraDocumentoDto_dados implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var CasoLeituraDocumentoDto_dados_certidao|null $certidao The certidao property
    */
    private ?CasoLeituraDocumentoDto_dados_certidao $certidao = null;
    
    /**
     * @var CasoLeituraDocumentoDto_dados_cin|null $cin The cin property
    */
    private ?CasoLeituraDocumentoDto_dados_cin $cin = null;
    
    /**
     * @var CasoLeituraDocumentoDto_dados_cnh|null $cnh The cnh property
    */
    private ?CasoLeituraDocumentoDto_dados_cnh $cnh = null;
    
    /**
     * @var CasoLeituraDocumentoDto_dados_cns|null $cns The cns property
    */
    private ?CasoLeituraDocumentoDto_dados_cns $cns = null;
    
    /**
     * @var CasoLeituraDocumentoDto_dados_cpf|null $cpf The cpf property
    */
    private ?CasoLeituraDocumentoDto_dados_cpf $cpf = null;
    
    /**
     * @var CasoLeituraDocumentoDto_dados_ctps|null $ctps The ctps property
    */
    private ?CasoLeituraDocumentoDto_dados_ctps $ctps = null;
    
    /**
     * @var CasoLeituraDocumentoDto_dados_dataNascimento|null $dataNascimento The dataNascimento property
    */
    private ?CasoLeituraDocumentoDto_dados_dataNascimento $dataNascimento = null;
    
    /**
     * @var CasoLeituraDocumentoDto_dados_emissao|null $emissao The emissao property
    */
    private ?CasoLeituraDocumentoDto_dados_emissao $emissao = null;
    
    /**
     * @var CasoLeituraDocumentoDto_dados_estrangeiro|null $estrangeiro The estrangeiro property
    */
    private ?CasoLeituraDocumentoDto_dados_estrangeiro $estrangeiro = null;
    
    /**
     * @var CasoLeituraDocumentoDto_dados_filiacao|null $filiacao The filiacao property
    */
    private ?CasoLeituraDocumentoDto_dados_filiacao $filiacao = null;
    
    /**
     * @var CasoLeituraDocumentoDto_dados_nacionalidade|null $nacionalidade The nacionalidade property
    */
    private ?CasoLeituraDocumentoDto_dados_nacionalidade $nacionalidade = null;
    
    /**
     * @var CasoLeituraDocumentoDto_dados_naturalidade|null $naturalidade The naturalidade property
    */
    private ?CasoLeituraDocumentoDto_dados_naturalidade $naturalidade = null;
    
    /**
     * @var CasoLeituraDocumentoDto_dados_nome|null $nome The nome property
    */
    private ?CasoLeituraDocumentoDto_dados_nome $nome = null;
    
    /**
     * @var CasoLeituraDocumentoDto_dados_nomeSocial|null $nomeSocial The nomeSocial property
    */
    private ?CasoLeituraDocumentoDto_dados_nomeSocial $nomeSocial = null;
    
    /**
     * @var CasoLeituraDocumentoDto_dados_pisPasepNit|null $pisPasepNit The pisPasepNit property
    */
    private ?CasoLeituraDocumentoDto_dados_pisPasepNit $pisPasepNit = null;
    
    /**
     * @var CasoLeituraDocumentoDto_dados_rg|null $rg The rg property
    */
    private ?CasoLeituraDocumentoDto_dados_rg $rg = null;
    
    /**
     * @var CasoLeituraDocumentoDto_dados_sexo|null $sexo The sexo property
    */
    private ?CasoLeituraDocumentoDto_dados_sexo $sexo = null;
    
    /**
     * @var CasoLeituraDocumentoDto_dados_tituloEleitor|null $tituloEleitor The tituloEleitor property
    */
    private ?CasoLeituraDocumentoDto_dados_tituloEleitor $tituloEleitor = null;
    
    /**
     * Instantiates a new CasoLeituraDocumentoDto_dados and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoLeituraDocumentoDto_dados
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoLeituraDocumentoDto_dados {
        return new CasoLeituraDocumentoDto_dados();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the certidao property value. The certidao property
     * @return CasoLeituraDocumentoDto_dados_certidao|null
    */
    public function getCertidao(): ?CasoLeituraDocumentoDto_dados_certidao {
        return $this->certidao;
    }

    /**
     * Gets the cin property value. The cin property
     * @return CasoLeituraDocumentoDto_dados_cin|null
    */
    public function getCin(): ?CasoLeituraDocumentoDto_dados_cin {
        return $this->cin;
    }

    /**
     * Gets the cnh property value. The cnh property
     * @return CasoLeituraDocumentoDto_dados_cnh|null
    */
    public function getCnh(): ?CasoLeituraDocumentoDto_dados_cnh {
        return $this->cnh;
    }

    /**
     * Gets the cns property value. The cns property
     * @return CasoLeituraDocumentoDto_dados_cns|null
    */
    public function getCns(): ?CasoLeituraDocumentoDto_dados_cns {
        return $this->cns;
    }

    /**
     * Gets the cpf property value. The cpf property
     * @return CasoLeituraDocumentoDto_dados_cpf|null
    */
    public function getCpf(): ?CasoLeituraDocumentoDto_dados_cpf {
        return $this->cpf;
    }

    /**
     * Gets the ctps property value. The ctps property
     * @return CasoLeituraDocumentoDto_dados_ctps|null
    */
    public function getCtps(): ?CasoLeituraDocumentoDto_dados_ctps {
        return $this->ctps;
    }

    /**
     * Gets the dataNascimento property value. The dataNascimento property
     * @return CasoLeituraDocumentoDto_dados_dataNascimento|null
    */
    public function getDataNascimento(): ?CasoLeituraDocumentoDto_dados_dataNascimento {
        return $this->dataNascimento;
    }

    /**
     * Gets the emissao property value. The emissao property
     * @return CasoLeituraDocumentoDto_dados_emissao|null
    */
    public function getEmissao(): ?CasoLeituraDocumentoDto_dados_emissao {
        return $this->emissao;
    }

    /**
     * Gets the estrangeiro property value. The estrangeiro property
     * @return CasoLeituraDocumentoDto_dados_estrangeiro|null
    */
    public function getEstrangeiro(): ?CasoLeituraDocumentoDto_dados_estrangeiro {
        return $this->estrangeiro;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'certidao' => fn(ParseNode $n) => $o->setCertidao($n->getObjectValue([CasoLeituraDocumentoDto_dados_certidao::class, 'createFromDiscriminatorValue'])),
            'cin' => fn(ParseNode $n) => $o->setCin($n->getObjectValue([CasoLeituraDocumentoDto_dados_cin::class, 'createFromDiscriminatorValue'])),
            'cnh' => fn(ParseNode $n) => $o->setCnh($n->getObjectValue([CasoLeituraDocumentoDto_dados_cnh::class, 'createFromDiscriminatorValue'])),
            'cns' => fn(ParseNode $n) => $o->setCns($n->getObjectValue([CasoLeituraDocumentoDto_dados_cns::class, 'createFromDiscriminatorValue'])),
            'cpf' => fn(ParseNode $n) => $o->setCpf($n->getObjectValue([CasoLeituraDocumentoDto_dados_cpf::class, 'createFromDiscriminatorValue'])),
            'ctps' => fn(ParseNode $n) => $o->setCtps($n->getObjectValue([CasoLeituraDocumentoDto_dados_ctps::class, 'createFromDiscriminatorValue'])),
            'dataNascimento' => fn(ParseNode $n) => $o->setDataNascimento($n->getObjectValue([CasoLeituraDocumentoDto_dados_dataNascimento::class, 'createFromDiscriminatorValue'])),
            'emissao' => fn(ParseNode $n) => $o->setEmissao($n->getObjectValue([CasoLeituraDocumentoDto_dados_emissao::class, 'createFromDiscriminatorValue'])),
            'estrangeiro' => fn(ParseNode $n) => $o->setEstrangeiro($n->getObjectValue([CasoLeituraDocumentoDto_dados_estrangeiro::class, 'createFromDiscriminatorValue'])),
            'filiacao' => fn(ParseNode $n) => $o->setFiliacao($n->getObjectValue([CasoLeituraDocumentoDto_dados_filiacao::class, 'createFromDiscriminatorValue'])),
            'nacionalidade' => fn(ParseNode $n) => $o->setNacionalidade($n->getObjectValue([CasoLeituraDocumentoDto_dados_nacionalidade::class, 'createFromDiscriminatorValue'])),
            'naturalidade' => fn(ParseNode $n) => $o->setNaturalidade($n->getObjectValue([CasoLeituraDocumentoDto_dados_naturalidade::class, 'createFromDiscriminatorValue'])),
            'nome' => fn(ParseNode $n) => $o->setNome($n->getObjectValue([CasoLeituraDocumentoDto_dados_nome::class, 'createFromDiscriminatorValue'])),
            'nomeSocial' => fn(ParseNode $n) => $o->setNomeSocial($n->getObjectValue([CasoLeituraDocumentoDto_dados_nomeSocial::class, 'createFromDiscriminatorValue'])),
            'pisPasepNit' => fn(ParseNode $n) => $o->setPisPasepNit($n->getObjectValue([CasoLeituraDocumentoDto_dados_pisPasepNit::class, 'createFromDiscriminatorValue'])),
            'rg' => fn(ParseNode $n) => $o->setRg($n->getObjectValue([CasoLeituraDocumentoDto_dados_rg::class, 'createFromDiscriminatorValue'])),
            'sexo' => fn(ParseNode $n) => $o->setSexo($n->getObjectValue([CasoLeituraDocumentoDto_dados_sexo::class, 'createFromDiscriminatorValue'])),
            'tituloEleitor' => fn(ParseNode $n) => $o->setTituloEleitor($n->getObjectValue([CasoLeituraDocumentoDto_dados_tituloEleitor::class, 'createFromDiscriminatorValue'])),
        ];
    }

    /**
     * Gets the filiacao property value. The filiacao property
     * @return CasoLeituraDocumentoDto_dados_filiacao|null
    */
    public function getFiliacao(): ?CasoLeituraDocumentoDto_dados_filiacao {
        return $this->filiacao;
    }

    /**
     * Gets the nacionalidade property value. The nacionalidade property
     * @return CasoLeituraDocumentoDto_dados_nacionalidade|null
    */
    public function getNacionalidade(): ?CasoLeituraDocumentoDto_dados_nacionalidade {
        return $this->nacionalidade;
    }

    /**
     * Gets the naturalidade property value. The naturalidade property
     * @return CasoLeituraDocumentoDto_dados_naturalidade|null
    */
    public function getNaturalidade(): ?CasoLeituraDocumentoDto_dados_naturalidade {
        return $this->naturalidade;
    }

    /**
     * Gets the nome property value. The nome property
     * @return CasoLeituraDocumentoDto_dados_nome|null
    */
    public function getNome(): ?CasoLeituraDocumentoDto_dados_nome {
        return $this->nome;
    }

    /**
     * Gets the nomeSocial property value. The nomeSocial property
     * @return CasoLeituraDocumentoDto_dados_nomeSocial|null
    */
    public function getNomeSocial(): ?CasoLeituraDocumentoDto_dados_nomeSocial {
        return $this->nomeSocial;
    }

    /**
     * Gets the pisPasepNit property value. The pisPasepNit property
     * @return CasoLeituraDocumentoDto_dados_pisPasepNit|null
    */
    public function getPisPasepNit(): ?CasoLeituraDocumentoDto_dados_pisPasepNit {
        return $this->pisPasepNit;
    }

    /**
     * Gets the rg property value. The rg property
     * @return CasoLeituraDocumentoDto_dados_rg|null
    */
    public function getRg(): ?CasoLeituraDocumentoDto_dados_rg {
        return $this->rg;
    }

    /**
     * Gets the sexo property value. The sexo property
     * @return CasoLeituraDocumentoDto_dados_sexo|null
    */
    public function getSexo(): ?CasoLeituraDocumentoDto_dados_sexo {
        return $this->sexo;
    }

    /**
     * Gets the tituloEleitor property value. The tituloEleitor property
     * @return CasoLeituraDocumentoDto_dados_tituloEleitor|null
    */
    public function getTituloEleitor(): ?CasoLeituraDocumentoDto_dados_tituloEleitor {
        return $this->tituloEleitor;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeObjectValue('certidao', $this->getCertidao());
        $writer->writeObjectValue('cin', $this->getCin());
        $writer->writeObjectValue('cnh', $this->getCnh());
        $writer->writeObjectValue('cns', $this->getCns());
        $writer->writeObjectValue('cpf', $this->getCpf());
        $writer->writeObjectValue('ctps', $this->getCtps());
        $writer->writeObjectValue('dataNascimento', $this->getDataNascimento());
        $writer->writeObjectValue('emissao', $this->getEmissao());
        $writer->writeObjectValue('estrangeiro', $this->getEstrangeiro());
        $writer->writeObjectValue('filiacao', $this->getFiliacao());
        $writer->writeObjectValue('nacionalidade', $this->getNacionalidade());
        $writer->writeObjectValue('naturalidade', $this->getNaturalidade());
        $writer->writeObjectValue('nome', $this->getNome());
        $writer->writeObjectValue('nomeSocial', $this->getNomeSocial());
        $writer->writeObjectValue('pisPasepNit', $this->getPisPasepNit());
        $writer->writeObjectValue('rg', $this->getRg());
        $writer->writeObjectValue('sexo', $this->getSexo());
        $writer->writeObjectValue('tituloEleitor', $this->getTituloEleitor());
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
     * Sets the certidao property value. The certidao property
     * @param CasoLeituraDocumentoDto_dados_certidao|null $value Value to set for the certidao property.
    */
    public function setCertidao(?CasoLeituraDocumentoDto_dados_certidao $value): void {
        $this->certidao = $value;
    }

    /**
     * Sets the cin property value. The cin property
     * @param CasoLeituraDocumentoDto_dados_cin|null $value Value to set for the cin property.
    */
    public function setCin(?CasoLeituraDocumentoDto_dados_cin $value): void {
        $this->cin = $value;
    }

    /**
     * Sets the cnh property value. The cnh property
     * @param CasoLeituraDocumentoDto_dados_cnh|null $value Value to set for the cnh property.
    */
    public function setCnh(?CasoLeituraDocumentoDto_dados_cnh $value): void {
        $this->cnh = $value;
    }

    /**
     * Sets the cns property value. The cns property
     * @param CasoLeituraDocumentoDto_dados_cns|null $value Value to set for the cns property.
    */
    public function setCns(?CasoLeituraDocumentoDto_dados_cns $value): void {
        $this->cns = $value;
    }

    /**
     * Sets the cpf property value. The cpf property
     * @param CasoLeituraDocumentoDto_dados_cpf|null $value Value to set for the cpf property.
    */
    public function setCpf(?CasoLeituraDocumentoDto_dados_cpf $value): void {
        $this->cpf = $value;
    }

    /**
     * Sets the ctps property value. The ctps property
     * @param CasoLeituraDocumentoDto_dados_ctps|null $value Value to set for the ctps property.
    */
    public function setCtps(?CasoLeituraDocumentoDto_dados_ctps $value): void {
        $this->ctps = $value;
    }

    /**
     * Sets the dataNascimento property value. The dataNascimento property
     * @param CasoLeituraDocumentoDto_dados_dataNascimento|null $value Value to set for the dataNascimento property.
    */
    public function setDataNascimento(?CasoLeituraDocumentoDto_dados_dataNascimento $value): void {
        $this->dataNascimento = $value;
    }

    /**
     * Sets the emissao property value. The emissao property
     * @param CasoLeituraDocumentoDto_dados_emissao|null $value Value to set for the emissao property.
    */
    public function setEmissao(?CasoLeituraDocumentoDto_dados_emissao $value): void {
        $this->emissao = $value;
    }

    /**
     * Sets the estrangeiro property value. The estrangeiro property
     * @param CasoLeituraDocumentoDto_dados_estrangeiro|null $value Value to set for the estrangeiro property.
    */
    public function setEstrangeiro(?CasoLeituraDocumentoDto_dados_estrangeiro $value): void {
        $this->estrangeiro = $value;
    }

    /**
     * Sets the filiacao property value. The filiacao property
     * @param CasoLeituraDocumentoDto_dados_filiacao|null $value Value to set for the filiacao property.
    */
    public function setFiliacao(?CasoLeituraDocumentoDto_dados_filiacao $value): void {
        $this->filiacao = $value;
    }

    /**
     * Sets the nacionalidade property value. The nacionalidade property
     * @param CasoLeituraDocumentoDto_dados_nacionalidade|null $value Value to set for the nacionalidade property.
    */
    public function setNacionalidade(?CasoLeituraDocumentoDto_dados_nacionalidade $value): void {
        $this->nacionalidade = $value;
    }

    /**
     * Sets the naturalidade property value. The naturalidade property
     * @param CasoLeituraDocumentoDto_dados_naturalidade|null $value Value to set for the naturalidade property.
    */
    public function setNaturalidade(?CasoLeituraDocumentoDto_dados_naturalidade $value): void {
        $this->naturalidade = $value;
    }

    /**
     * Sets the nome property value. The nome property
     * @param CasoLeituraDocumentoDto_dados_nome|null $value Value to set for the nome property.
    */
    public function setNome(?CasoLeituraDocumentoDto_dados_nome $value): void {
        $this->nome = $value;
    }

    /**
     * Sets the nomeSocial property value. The nomeSocial property
     * @param CasoLeituraDocumentoDto_dados_nomeSocial|null $value Value to set for the nomeSocial property.
    */
    public function setNomeSocial(?CasoLeituraDocumentoDto_dados_nomeSocial $value): void {
        $this->nomeSocial = $value;
    }

    /**
     * Sets the pisPasepNit property value. The pisPasepNit property
     * @param CasoLeituraDocumentoDto_dados_pisPasepNit|null $value Value to set for the pisPasepNit property.
    */
    public function setPisPasepNit(?CasoLeituraDocumentoDto_dados_pisPasepNit $value): void {
        $this->pisPasepNit = $value;
    }

    /**
     * Sets the rg property value. The rg property
     * @param CasoLeituraDocumentoDto_dados_rg|null $value Value to set for the rg property.
    */
    public function setRg(?CasoLeituraDocumentoDto_dados_rg $value): void {
        $this->rg = $value;
    }

    /**
     * Sets the sexo property value. The sexo property
     * @param CasoLeituraDocumentoDto_dados_sexo|null $value Value to set for the sexo property.
    */
    public function setSexo(?CasoLeituraDocumentoDto_dados_sexo $value): void {
        $this->sexo = $value;
    }

    /**
     * Sets the tituloEleitor property value. The tituloEleitor property
     * @param CasoLeituraDocumentoDto_dados_tituloEleitor|null $value Value to set for the tituloEleitor property.
    */
    public function setTituloEleitor(?CasoLeituraDocumentoDto_dados_tituloEleitor $value): void {
        $this->tituloEleitor = $value;
    }

}
