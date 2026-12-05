<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CasoDetalheDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var CasoDetalheDto_aceite|null $aceite Aceite do termo da coleta, com a posição quando houve; `null` enquanto a pessoa não aceitou.
    */
    private ?CasoDetalheDto_aceite $aceite = null;
    
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var CasoDetalheDto_ambiente|null $ambiente The ambiente property
    */
    private ?CasoDetalheDto_ambiente $ambiente = null;
    
    /**
     * @var CasoDetalheDto_auditoriaLiveness|null $auditoriaLiveness Só com `?evidencias=biometria`: auditoria da Liveness; `null` sem tentativa com resultado.
    */
    private ?CasoDetalheDto_auditoriaLiveness $auditoriaLiveness = null;
    
    /**
     * @var CasoColetaDto|null $coleta The coleta property
    */
    private ?CasoColetaDto $coleta = null;
    
    /**
     * @var string|null $concluidoEm The concluidoEm property
    */
    private ?string $concluidoEm = null;
    
    /**
     * @var CasoDetalheDto_conferenciaDados|null $conferenciaDados Só com `?evidencias=documento`: cada dado informado na abertura contra o lido; `null` sem dados informados.
    */
    private ?CasoDetalheDto_conferenciaDados $conferenciaDados = null;
    
    /**
     * @var string|null $criadoEm The criadoEm property
    */
    private ?string $criadoEm = null;
    
    /**
     * @var CasoDetalheDto_dadosDocumento|null $dadosDocumento Só com `?evidencias=documento`: dados extraídos do documento; `null` sem documento lido ou com o conteúdo do caso vencido.
    */
    private ?CasoDetalheDto_dadosDocumento $dadosDocumento = null;
    
    /**
     * @var CasoDecisaoDetalheDto|null $decisao The decisao property
    */
    private ?CasoDecisaoDetalheDto $decisao = null;
    
    /**
     * @var string|null $descartadoEm Fim da retenção do conteúdo do caso decidido (prazo vencido): a pessoa, o texto do analista e os resultados brutos saíram ou estão saindo; a decisão, os estados e o resumo das verificações ficam. `null` enquanto o conteúdo vale, inclusive na mesa.
    */
    private ?string $descartadoEm = null;
    
    /**
     * @var CasoDetalheDto_desfecho|null $desfecho The desfecho property
    */
    private ?CasoDetalheDto_desfecho $desfecho = null;
    
    /**
     * @var array<CasoEvidenciaDto>|null $evidencias Só com `?evidencias=`: documento e recorte, ou selfie (os quadros da Liveness vão em `auditoriaLiveness`).
    */
    private ?array $evidencias = null;
    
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
     * @var CasoDetalheDto_leituraDocumento|null $leituraDocumento Só com `?evidencias=documento`: tudo o que o OCR extraiu do último envio, com qualquer desfecho; `null` sem envio.
    */
    private ?CasoDetalheDto_leituraDocumento $leituraDocumento = null;
    
    /**
     * @var array<CasoLinhaDoTempoDto>|null $linhaDoTempo Em ordem crescente; sem texto do analista.
    */
    private ?array $linhaDoTempo = null;
    
    /**
     * @var CasoDetalheDto_liveness|null $liveness The liveness property
    */
    private ?CasoDetalheDto_liveness $liveness = null;
    
    /**
     * @var CasoDetalheDto_mesa|null $mesa The mesa property
    */
    private ?CasoDetalheDto_mesa $mesa = null;
    
    /**
     * @var bool|null $pessoaInformada A admissão trouxe a pessoa (CPF, nome, nascimento); os dados nunca saem aqui.
    */
    private ?bool $pessoaInformada = null;
    
    /**
     * @var string|null $reabertoDe Caso de que este é a reabertura.
    */
    private ?string $reabertoDe = null;
    
    /**
     * @var string|null $reabertoPor Caso criado pela reabertura deste.
    */
    private ?string $reabertoPor = null;
    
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
     * @var array<CasoVerificacaoDto>|null $verificacoes Tipo, estado e o resumo do resultado; nunca o bruto.
    */
    private ?array $verificacoes = null;
    
    /**
     * Instantiates a new CasoDetalheDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoDetalheDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoDetalheDto {
        return new CasoDetalheDto();
    }

    /**
     * Gets the aceite property value. Aceite do termo da coleta, com a posição quando houve; `null` enquanto a pessoa não aceitou.
     * @return CasoDetalheDto_aceite|null
    */
    public function getAceite(): ?CasoDetalheDto_aceite {
        return $this->aceite;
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
     * @return CasoDetalheDto_ambiente|null
    */
    public function getAmbiente(): ?CasoDetalheDto_ambiente {
        return $this->ambiente;
    }

    /**
     * Gets the auditoriaLiveness property value. Só com `?evidencias=biometria`: auditoria da Liveness; `null` sem tentativa com resultado.
     * @return CasoDetalheDto_auditoriaLiveness|null
    */
    public function getAuditoriaLiveness(): ?CasoDetalheDto_auditoriaLiveness {
        return $this->auditoriaLiveness;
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
     * Gets the conferenciaDados property value. Só com `?evidencias=documento`: cada dado informado na abertura contra o lido; `null` sem dados informados.
     * @return CasoDetalheDto_conferenciaDados|null
    */
    public function getConferenciaDados(): ?CasoDetalheDto_conferenciaDados {
        return $this->conferenciaDados;
    }

    /**
     * Gets the criadoEm property value. The criadoEm property
     * @return string|null
    */
    public function getCriadoEm(): ?string {
        return $this->criadoEm;
    }

    /**
     * Gets the dadosDocumento property value. Só com `?evidencias=documento`: dados extraídos do documento; `null` sem documento lido ou com o conteúdo do caso vencido.
     * @return CasoDetalheDto_dadosDocumento|null
    */
    public function getDadosDocumento(): ?CasoDetalheDto_dadosDocumento {
        return $this->dadosDocumento;
    }

    /**
     * Gets the decisao property value. The decisao property
     * @return CasoDecisaoDetalheDto|null
    */
    public function getDecisao(): ?CasoDecisaoDetalheDto {
        return $this->decisao;
    }

    /**
     * Gets the descartadoEm property value. Fim da retenção do conteúdo do caso decidido (prazo vencido): a pessoa, o texto do analista e os resultados brutos saíram ou estão saindo; a decisão, os estados e o resumo das verificações ficam. `null` enquanto o conteúdo vale, inclusive na mesa.
     * @return string|null
    */
    public function getDescartadoEm(): ?string {
        return $this->descartadoEm;
    }

    /**
     * Gets the desfecho property value. The desfecho property
     * @return CasoDetalheDto_desfecho|null
    */
    public function getDesfecho(): ?CasoDetalheDto_desfecho {
        return $this->desfecho;
    }

    /**
     * Gets the evidencias property value. Só com `?evidencias=`: documento e recorte, ou selfie (os quadros da Liveness vão em `auditoriaLiveness`).
     * @return array<CasoEvidenciaDto>|null
    */
    public function getEvidencias(): ?array {
        return $this->evidencias;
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
            'aceite' => fn(ParseNode $n) => $o->setAceite($n->getObjectValue([CasoDetalheDto_aceite::class, 'createFromDiscriminatorValue'])),
            'ambiente' => fn(ParseNode $n) => $o->setAmbiente($n->getEnumValue(CasoDetalheDto_ambiente::class)),
            'auditoriaLiveness' => fn(ParseNode $n) => $o->setAuditoriaLiveness($n->getObjectValue([CasoDetalheDto_auditoriaLiveness::class, 'createFromDiscriminatorValue'])),
            'coleta' => fn(ParseNode $n) => $o->setColeta($n->getObjectValue([CasoColetaDto::class, 'createFromDiscriminatorValue'])),
            'concluidoEm' => fn(ParseNode $n) => $o->setConcluidoEm($n->getStringValue()),
            'conferenciaDados' => fn(ParseNode $n) => $o->setConferenciaDados($n->getObjectValue([CasoDetalheDto_conferenciaDados::class, 'createFromDiscriminatorValue'])),
            'criadoEm' => fn(ParseNode $n) => $o->setCriadoEm($n->getStringValue()),
            'dadosDocumento' => fn(ParseNode $n) => $o->setDadosDocumento($n->getObjectValue([CasoDetalheDto_dadosDocumento::class, 'createFromDiscriminatorValue'])),
            'decisao' => fn(ParseNode $n) => $o->setDecisao($n->getObjectValue([CasoDecisaoDetalheDto::class, 'createFromDiscriminatorValue'])),
            'descartadoEm' => fn(ParseNode $n) => $o->setDescartadoEm($n->getStringValue()),
            'desfecho' => fn(ParseNode $n) => $o->setDesfecho($n->getEnumValue(CasoDetalheDto_desfecho::class)),
            'evidencias' => fn(ParseNode $n) => $o->setEvidencias($n->getCollectionOfObjectValues([CasoEvidenciaDto::class, 'createFromDiscriminatorValue'])),
            'expiraEm' => fn(ParseNode $n) => $o->setExpiraEm($n->getStringValue()),
            'financeiro' => fn(ParseNode $n) => $o->setFinanceiro($n->getObjectValue([CasoFinanceiroDto::class, 'createFromDiscriminatorValue'])),
            'id' => fn(ParseNode $n) => $o->setId($n->getStringValue()),
            'leituraDocumento' => fn(ParseNode $n) => $o->setLeituraDocumento($n->getObjectValue([CasoDetalheDto_leituraDocumento::class, 'createFromDiscriminatorValue'])),
            'linhaDoTempo' => fn(ParseNode $n) => $o->setLinhaDoTempo($n->getCollectionOfObjectValues([CasoLinhaDoTempoDto::class, 'createFromDiscriminatorValue'])),
            'liveness' => fn(ParseNode $n) => $o->setLiveness($n->getObjectValue([CasoDetalheDto_liveness::class, 'createFromDiscriminatorValue'])),
            'mesa' => fn(ParseNode $n) => $o->setMesa($n->getObjectValue([CasoDetalheDto_mesa::class, 'createFromDiscriminatorValue'])),
            'pessoaInformada' => fn(ParseNode $n) => $o->setPessoaInformada($n->getBooleanValue()),
            'reabertoDe' => fn(ParseNode $n) => $o->setReabertoDe($n->getStringValue()),
            'reabertoPor' => fn(ParseNode $n) => $o->setReabertoPor($n->getStringValue()),
            'referenciaExterna' => fn(ParseNode $n) => $o->setReferenciaExterna($n->getStringValue()),
            'templateId' => fn(ParseNode $n) => $o->setTemplateId($n->getStringValue()),
            'templateVersao' => fn(ParseNode $n) => $o->setTemplateVersao($n->getFloatValue()),
            'verificacoes' => fn(ParseNode $n) => $o->setVerificacoes($n->getCollectionOfObjectValues([CasoVerificacaoDto::class, 'createFromDiscriminatorValue'])),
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
     * Gets the leituraDocumento property value. Só com `?evidencias=documento`: tudo o que o OCR extraiu do último envio, com qualquer desfecho; `null` sem envio.
     * @return CasoDetalheDto_leituraDocumento|null
    */
    public function getLeituraDocumento(): ?CasoDetalheDto_leituraDocumento {
        return $this->leituraDocumento;
    }

    /**
     * Gets the linhaDoTempo property value. Em ordem crescente; sem texto do analista.
     * @return array<CasoLinhaDoTempoDto>|null
    */
    public function getLinhaDoTempo(): ?array {
        return $this->linhaDoTempo;
    }

    /**
     * Gets the liveness property value. The liveness property
     * @return CasoDetalheDto_liveness|null
    */
    public function getLiveness(): ?CasoDetalheDto_liveness {
        return $this->liveness;
    }

    /**
     * Gets the mesa property value. The mesa property
     * @return CasoDetalheDto_mesa|null
    */
    public function getMesa(): ?CasoDetalheDto_mesa {
        return $this->mesa;
    }

    /**
     * Gets the pessoaInformada property value. A admissão trouxe a pessoa (CPF, nome, nascimento); os dados nunca saem aqui.
     * @return bool|null
    */
    public function getPessoaInformada(): ?bool {
        return $this->pessoaInformada;
    }

    /**
     * Gets the reabertoDe property value. Caso de que este é a reabertura.
     * @return string|null
    */
    public function getReabertoDe(): ?string {
        return $this->reabertoDe;
    }

    /**
     * Gets the reabertoPor property value. Caso criado pela reabertura deste.
     * @return string|null
    */
    public function getReabertoPor(): ?string {
        return $this->reabertoPor;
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
     * Gets the verificacoes property value. Tipo, estado e o resumo do resultado; nunca o bruto.
     * @return array<CasoVerificacaoDto>|null
    */
    public function getVerificacoes(): ?array {
        return $this->verificacoes;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeObjectValue('aceite', $this->getAceite());
        $writer->writeEnumValue('ambiente', $this->getAmbiente());
        $writer->writeObjectValue('auditoriaLiveness', $this->getAuditoriaLiveness());
        $writer->writeObjectValue('coleta', $this->getColeta());
        $writer->writeStringValue('concluidoEm', $this->getConcluidoEm());
        $writer->writeObjectValue('conferenciaDados', $this->getConferenciaDados());
        $writer->writeStringValue('criadoEm', $this->getCriadoEm());
        $writer->writeObjectValue('dadosDocumento', $this->getDadosDocumento());
        $writer->writeObjectValue('decisao', $this->getDecisao());
        $writer->writeStringValue('descartadoEm', $this->getDescartadoEm());
        $writer->writeEnumValue('desfecho', $this->getDesfecho());
        $writer->writeCollectionOfObjectValues('evidencias', $this->getEvidencias());
        $writer->writeStringValue('expiraEm', $this->getExpiraEm());
        $writer->writeObjectValue('financeiro', $this->getFinanceiro());
        $writer->writeStringValue('id', $this->getId());
        $writer->writeObjectValue('leituraDocumento', $this->getLeituraDocumento());
        $writer->writeCollectionOfObjectValues('linhaDoTempo', $this->getLinhaDoTempo());
        $writer->writeObjectValue('liveness', $this->getLiveness());
        $writer->writeObjectValue('mesa', $this->getMesa());
        $writer->writeBooleanValue('pessoaInformada', $this->getPessoaInformada());
        $writer->writeStringValue('reabertoDe', $this->getReabertoDe());
        $writer->writeStringValue('reabertoPor', $this->getReabertoPor());
        $writer->writeStringValue('referenciaExterna', $this->getReferenciaExterna());
        $writer->writeStringValue('templateId', $this->getTemplateId());
        $writer->writeFloatValue('templateVersao', $this->getTemplateVersao());
        $writer->writeCollectionOfObjectValues('verificacoes', $this->getVerificacoes());
        $writer->writeAdditionalData($this->getAdditionalData());
    }

    /**
     * Sets the aceite property value. Aceite do termo da coleta, com a posição quando houve; `null` enquanto a pessoa não aceitou.
     * @param CasoDetalheDto_aceite|null $value Value to set for the aceite property.
    */
    public function setAceite(?CasoDetalheDto_aceite $value): void {
        $this->aceite = $value;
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
     * @param CasoDetalheDto_ambiente|null $value Value to set for the ambiente property.
    */
    public function setAmbiente(?CasoDetalheDto_ambiente $value): void {
        $this->ambiente = $value;
    }

    /**
     * Sets the auditoriaLiveness property value. Só com `?evidencias=biometria`: auditoria da Liveness; `null` sem tentativa com resultado.
     * @param CasoDetalheDto_auditoriaLiveness|null $value Value to set for the auditoriaLiveness property.
    */
    public function setAuditoriaLiveness(?CasoDetalheDto_auditoriaLiveness $value): void {
        $this->auditoriaLiveness = $value;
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
     * Sets the conferenciaDados property value. Só com `?evidencias=documento`: cada dado informado na abertura contra o lido; `null` sem dados informados.
     * @param CasoDetalheDto_conferenciaDados|null $value Value to set for the conferenciaDados property.
    */
    public function setConferenciaDados(?CasoDetalheDto_conferenciaDados $value): void {
        $this->conferenciaDados = $value;
    }

    /**
     * Sets the criadoEm property value. The criadoEm property
     * @param string|null $value Value to set for the criadoEm property.
    */
    public function setCriadoEm(?string $value): void {
        $this->criadoEm = $value;
    }

    /**
     * Sets the dadosDocumento property value. Só com `?evidencias=documento`: dados extraídos do documento; `null` sem documento lido ou com o conteúdo do caso vencido.
     * @param CasoDetalheDto_dadosDocumento|null $value Value to set for the dadosDocumento property.
    */
    public function setDadosDocumento(?CasoDetalheDto_dadosDocumento $value): void {
        $this->dadosDocumento = $value;
    }

    /**
     * Sets the decisao property value. The decisao property
     * @param CasoDecisaoDetalheDto|null $value Value to set for the decisao property.
    */
    public function setDecisao(?CasoDecisaoDetalheDto $value): void {
        $this->decisao = $value;
    }

    /**
     * Sets the descartadoEm property value. Fim da retenção do conteúdo do caso decidido (prazo vencido): a pessoa, o texto do analista e os resultados brutos saíram ou estão saindo; a decisão, os estados e o resumo das verificações ficam. `null` enquanto o conteúdo vale, inclusive na mesa.
     * @param string|null $value Value to set for the descartadoEm property.
    */
    public function setDescartadoEm(?string $value): void {
        $this->descartadoEm = $value;
    }

    /**
     * Sets the desfecho property value. The desfecho property
     * @param CasoDetalheDto_desfecho|null $value Value to set for the desfecho property.
    */
    public function setDesfecho(?CasoDetalheDto_desfecho $value): void {
        $this->desfecho = $value;
    }

    /**
     * Sets the evidencias property value. Só com `?evidencias=`: documento e recorte, ou selfie (os quadros da Liveness vão em `auditoriaLiveness`).
     * @param array<CasoEvidenciaDto>|null $value Value to set for the evidencias property.
    */
    public function setEvidencias(?array $value): void {
        $this->evidencias = $value;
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
     * Sets the leituraDocumento property value. Só com `?evidencias=documento`: tudo o que o OCR extraiu do último envio, com qualquer desfecho; `null` sem envio.
     * @param CasoDetalheDto_leituraDocumento|null $value Value to set for the leituraDocumento property.
    */
    public function setLeituraDocumento(?CasoDetalheDto_leituraDocumento $value): void {
        $this->leituraDocumento = $value;
    }

    /**
     * Sets the linhaDoTempo property value. Em ordem crescente; sem texto do analista.
     * @param array<CasoLinhaDoTempoDto>|null $value Value to set for the linhaDoTempo property.
    */
    public function setLinhaDoTempo(?array $value): void {
        $this->linhaDoTempo = $value;
    }

    /**
     * Sets the liveness property value. The liveness property
     * @param CasoDetalheDto_liveness|null $value Value to set for the liveness property.
    */
    public function setLiveness(?CasoDetalheDto_liveness $value): void {
        $this->liveness = $value;
    }

    /**
     * Sets the mesa property value. The mesa property
     * @param CasoDetalheDto_mesa|null $value Value to set for the mesa property.
    */
    public function setMesa(?CasoDetalheDto_mesa $value): void {
        $this->mesa = $value;
    }

    /**
     * Sets the pessoaInformada property value. A admissão trouxe a pessoa (CPF, nome, nascimento); os dados nunca saem aqui.
     * @param bool|null $value Value to set for the pessoaInformada property.
    */
    public function setPessoaInformada(?bool $value): void {
        $this->pessoaInformada = $value;
    }

    /**
     * Sets the reabertoDe property value. Caso de que este é a reabertura.
     * @param string|null $value Value to set for the reabertoDe property.
    */
    public function setReabertoDe(?string $value): void {
        $this->reabertoDe = $value;
    }

    /**
     * Sets the reabertoPor property value. Caso criado pela reabertura deste.
     * @param string|null $value Value to set for the reabertoPor property.
    */
    public function setReabertoPor(?string $value): void {
        $this->reabertoPor = $value;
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

    /**
     * Sets the verificacoes property value. Tipo, estado e o resumo do resultado; nunca o bruto.
     * @param array<CasoVerificacaoDto>|null $value Value to set for the verificacoes property.
    */
    public function setVerificacoes(?array $value): void {
        $this->verificacoes = $value;
    }

}
