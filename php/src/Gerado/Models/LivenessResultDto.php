<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class LivenessResultDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $cenario Cenário do sandbox; só em sandbox.
    */
    private ?string $cenario = null;
    
    /**
     * @var string|null $concluidoEm The concluidoEm property
    */
    private ?string $concluidoEm = null;
    
    /**
     * @var LivenessResultDto_decisao|null $decisao Desfecho; nulo enquanto a sessão não conclui. `inconclusiva` quando o Cliente escolheu concluir assim a falha da luz (`luz_reprovada`) ou dos desafios (`tentativas_esgotadas`), e sempre na luz parcial (`luz_parcial`).
    */
    private ?LivenessResultDto_decisao $decisao = null;
    
    /**
     * @var array<LivenessChallengeTelemetryDto>|null $desafios Telemetria dos desafios.
    */
    private ?array $desafios = null;
    
    /**
     * @var LivenessResultDto_estado|null $estado `em_captura` só com uma tentativa em captura; a sessão aberta sem tentativa em captura (nenhuma ainda, ou reaberta para nova tentativa) é `criada`.
    */
    private ?LivenessResultDto_estado $estado = null;
    
    /**
     * @var array<LivenessEvidenceDto>|null $evidencias Só com `incluirEvidencias=true`.
    */
    private ?array $evidencias = null;
    
    /**
     * @var string|null $id The id property
    */
    private ?string $id = null;
    
    /**
     * @var LivenessResultDto_identidade|null $identidade The identidade property
    */
    private ?LivenessResultDto_identidade $identidade = null;
    
    /**
     * @var LivenessResultDto_luz|null $luz The luz property
    */
    private ?LivenessResultDto_luz $luz = null;
    
    /**
     * @var string|null $motivo Motivo da reprovação, da inconclusão, da expiração ou da falha (`ataque_spoof`, `identidade_divergente`, `luz_reprovada`, `luz_parcial` — menos cores boas que o mínimo na última tentativa —, `tentativas_esgotadas`, `tentativas_esgotadas_sem_decisao` — última tentativa sem decisão biométrica, sem cobrança —, `sessao_expirada`, …).
    */
    private ?string $motivo = null;
    
    /**
     * @var LivenessResultDto_origem|null $origem Origem da sessão (portal, API com o nome da credencial, backoffice); `null` se desconhecida.
    */
    private ?LivenessResultDto_origem $origem = null;
    
    /**
     * @var bool|null $semLuz A tentativa final foi feita sem o teste de luz.
    */
    private ?bool $semLuz = null;
    
    /**
     * @var LivenessResultDto_spoof|null $spoof The spoof property
    */
    private ?LivenessResultDto_spoof $spoof = null;
    
    /**
     * @var LivenessAttemptsDto|null $tentativas The tentativas property
    */
    private ?LivenessAttemptsDto $tentativas = null;
    
    /**
     * @var LivenessResultDto_versoes|null $versoes The versoes property
    */
    private ?LivenessResultDto_versoes $versoes = null;
    
    /**
     * Instantiates a new LivenessResultDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return LivenessResultDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): LivenessResultDto {
        return new LivenessResultDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the cenario property value. Cenário do sandbox; só em sandbox.
     * @return string|null
    */
    public function getCenario(): ?string {
        return $this->cenario;
    }

    /**
     * Gets the concluidoEm property value. The concluidoEm property
     * @return string|null
    */
    public function getConcluidoEm(): ?string {
        return $this->concluidoEm;
    }

    /**
     * Gets the decisao property value. Desfecho; nulo enquanto a sessão não conclui. `inconclusiva` quando o Cliente escolheu concluir assim a falha da luz (`luz_reprovada`) ou dos desafios (`tentativas_esgotadas`), e sempre na luz parcial (`luz_parcial`).
     * @return LivenessResultDto_decisao|null
    */
    public function getDecisao(): ?LivenessResultDto_decisao {
        return $this->decisao;
    }

    /**
     * Gets the desafios property value. Telemetria dos desafios.
     * @return array<LivenessChallengeTelemetryDto>|null
    */
    public function getDesafios(): ?array {
        return $this->desafios;
    }

    /**
     * Gets the estado property value. `em_captura` só com uma tentativa em captura; a sessão aberta sem tentativa em captura (nenhuma ainda, ou reaberta para nova tentativa) é `criada`.
     * @return LivenessResultDto_estado|null
    */
    public function getEstado(): ?LivenessResultDto_estado {
        return $this->estado;
    }

    /**
     * Gets the evidencias property value. Só com `incluirEvidencias=true`.
     * @return array<LivenessEvidenceDto>|null
    */
    public function getEvidencias(): ?array {
        return $this->evidencias;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'cenario' => fn(ParseNode $n) => $o->setCenario($n->getStringValue()),
            'concluidoEm' => fn(ParseNode $n) => $o->setConcluidoEm($n->getStringValue()),
            'decisao' => fn(ParseNode $n) => $o->setDecisao($n->getEnumValue(LivenessResultDto_decisao::class)),
            'desafios' => fn(ParseNode $n) => $o->setDesafios($n->getCollectionOfObjectValues([LivenessChallengeTelemetryDto::class, 'createFromDiscriminatorValue'])),
            'estado' => fn(ParseNode $n) => $o->setEstado($n->getEnumValue(LivenessResultDto_estado::class)),
            'evidencias' => fn(ParseNode $n) => $o->setEvidencias($n->getCollectionOfObjectValues([LivenessEvidenceDto::class, 'createFromDiscriminatorValue'])),
            'id' => fn(ParseNode $n) => $o->setId($n->getStringValue()),
            'identidade' => fn(ParseNode $n) => $o->setIdentidade($n->getObjectValue([LivenessResultDto_identidade::class, 'createFromDiscriminatorValue'])),
            'luz' => fn(ParseNode $n) => $o->setLuz($n->getObjectValue([LivenessResultDto_luz::class, 'createFromDiscriminatorValue'])),
            'motivo' => fn(ParseNode $n) => $o->setMotivo($n->getStringValue()),
            'origem' => fn(ParseNode $n) => $o->setOrigem($n->getObjectValue([LivenessResultDto_origem::class, 'createFromDiscriminatorValue'])),
            'semLuz' => fn(ParseNode $n) => $o->setSemLuz($n->getBooleanValue()),
            'spoof' => fn(ParseNode $n) => $o->setSpoof($n->getObjectValue([LivenessResultDto_spoof::class, 'createFromDiscriminatorValue'])),
            'tentativas' => fn(ParseNode $n) => $o->setTentativas($n->getObjectValue([LivenessAttemptsDto::class, 'createFromDiscriminatorValue'])),
            'versoes' => fn(ParseNode $n) => $o->setVersoes($n->getObjectValue([LivenessResultDto_versoes::class, 'createFromDiscriminatorValue'])),
        ];
    }

    /**
     * Gets the id property value. The id property
     * @return string|null
    */
    public function getId(): ?string {
        return $this->id;
    }

    /**
     * Gets the identidade property value. The identidade property
     * @return LivenessResultDto_identidade|null
    */
    public function getIdentidade(): ?LivenessResultDto_identidade {
        return $this->identidade;
    }

    /**
     * Gets the luz property value. The luz property
     * @return LivenessResultDto_luz|null
    */
    public function getLuz(): ?LivenessResultDto_luz {
        return $this->luz;
    }

    /**
     * Gets the motivo property value. Motivo da reprovação, da inconclusão, da expiração ou da falha (`ataque_spoof`, `identidade_divergente`, `luz_reprovada`, `luz_parcial` — menos cores boas que o mínimo na última tentativa —, `tentativas_esgotadas`, `tentativas_esgotadas_sem_decisao` — última tentativa sem decisão biométrica, sem cobrança —, `sessao_expirada`, …).
     * @return string|null
    */
    public function getMotivo(): ?string {
        return $this->motivo;
    }

    /**
     * Gets the origem property value. Origem da sessão (portal, API com o nome da credencial, backoffice); `null` se desconhecida.
     * @return LivenessResultDto_origem|null
    */
    public function getOrigem(): ?LivenessResultDto_origem {
        return $this->origem;
    }

    /**
     * Gets the semLuz property value. A tentativa final foi feita sem o teste de luz.
     * @return bool|null
    */
    public function getSemLuz(): ?bool {
        return $this->semLuz;
    }

    /**
     * Gets the spoof property value. The spoof property
     * @return LivenessResultDto_spoof|null
    */
    public function getSpoof(): ?LivenessResultDto_spoof {
        return $this->spoof;
    }

    /**
     * Gets the tentativas property value. The tentativas property
     * @return LivenessAttemptsDto|null
    */
    public function getTentativas(): ?LivenessAttemptsDto {
        return $this->tentativas;
    }

    /**
     * Gets the versoes property value. The versoes property
     * @return LivenessResultDto_versoes|null
    */
    public function getVersoes(): ?LivenessResultDto_versoes {
        return $this->versoes;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('cenario', $this->getCenario());
        $writer->writeStringValue('concluidoEm', $this->getConcluidoEm());
        $writer->writeEnumValue('decisao', $this->getDecisao());
        $writer->writeCollectionOfObjectValues('desafios', $this->getDesafios());
        $writer->writeEnumValue('estado', $this->getEstado());
        $writer->writeCollectionOfObjectValues('evidencias', $this->getEvidencias());
        $writer->writeStringValue('id', $this->getId());
        $writer->writeObjectValue('identidade', $this->getIdentidade());
        $writer->writeObjectValue('luz', $this->getLuz());
        $writer->writeStringValue('motivo', $this->getMotivo());
        $writer->writeObjectValue('origem', $this->getOrigem());
        $writer->writeBooleanValue('semLuz', $this->getSemLuz());
        $writer->writeObjectValue('spoof', $this->getSpoof());
        $writer->writeObjectValue('tentativas', $this->getTentativas());
        $writer->writeObjectValue('versoes', $this->getVersoes());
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
     * Sets the cenario property value. Cenário do sandbox; só em sandbox.
     * @param string|null $value Value to set for the cenario property.
    */
    public function setCenario(?string $value): void {
        $this->cenario = $value;
    }

    /**
     * Sets the concluidoEm property value. The concluidoEm property
     * @param string|null $value Value to set for the concluidoEm property.
    */
    public function setConcluidoEm(?string $value): void {
        $this->concluidoEm = $value;
    }

    /**
     * Sets the decisao property value. Desfecho; nulo enquanto a sessão não conclui. `inconclusiva` quando o Cliente escolheu concluir assim a falha da luz (`luz_reprovada`) ou dos desafios (`tentativas_esgotadas`), e sempre na luz parcial (`luz_parcial`).
     * @param LivenessResultDto_decisao|null $value Value to set for the decisao property.
    */
    public function setDecisao(?LivenessResultDto_decisao $value): void {
        $this->decisao = $value;
    }

    /**
     * Sets the desafios property value. Telemetria dos desafios.
     * @param array<LivenessChallengeTelemetryDto>|null $value Value to set for the desafios property.
    */
    public function setDesafios(?array $value): void {
        $this->desafios = $value;
    }

    /**
     * Sets the estado property value. `em_captura` só com uma tentativa em captura; a sessão aberta sem tentativa em captura (nenhuma ainda, ou reaberta para nova tentativa) é `criada`.
     * @param LivenessResultDto_estado|null $value Value to set for the estado property.
    */
    public function setEstado(?LivenessResultDto_estado $value): void {
        $this->estado = $value;
    }

    /**
     * Sets the evidencias property value. Só com `incluirEvidencias=true`.
     * @param array<LivenessEvidenceDto>|null $value Value to set for the evidencias property.
    */
    public function setEvidencias(?array $value): void {
        $this->evidencias = $value;
    }

    /**
     * Sets the id property value. The id property
     * @param string|null $value Value to set for the id property.
    */
    public function setId(?string $value): void {
        $this->id = $value;
    }

    /**
     * Sets the identidade property value. The identidade property
     * @param LivenessResultDto_identidade|null $value Value to set for the identidade property.
    */
    public function setIdentidade(?LivenessResultDto_identidade $value): void {
        $this->identidade = $value;
    }

    /**
     * Sets the luz property value. The luz property
     * @param LivenessResultDto_luz|null $value Value to set for the luz property.
    */
    public function setLuz(?LivenessResultDto_luz $value): void {
        $this->luz = $value;
    }

    /**
     * Sets the motivo property value. Motivo da reprovação, da inconclusão, da expiração ou da falha (`ataque_spoof`, `identidade_divergente`, `luz_reprovada`, `luz_parcial` — menos cores boas que o mínimo na última tentativa —, `tentativas_esgotadas`, `tentativas_esgotadas_sem_decisao` — última tentativa sem decisão biométrica, sem cobrança —, `sessao_expirada`, …).
     * @param string|null $value Value to set for the motivo property.
    */
    public function setMotivo(?string $value): void {
        $this->motivo = $value;
    }

    /**
     * Sets the origem property value. Origem da sessão (portal, API com o nome da credencial, backoffice); `null` se desconhecida.
     * @param LivenessResultDto_origem|null $value Value to set for the origem property.
    */
    public function setOrigem(?LivenessResultDto_origem $value): void {
        $this->origem = $value;
    }

    /**
     * Sets the semLuz property value. A tentativa final foi feita sem o teste de luz.
     * @param bool|null $value Value to set for the semLuz property.
    */
    public function setSemLuz(?bool $value): void {
        $this->semLuz = $value;
    }

    /**
     * Sets the spoof property value. The spoof property
     * @param LivenessResultDto_spoof|null $value Value to set for the spoof property.
    */
    public function setSpoof(?LivenessResultDto_spoof $value): void {
        $this->spoof = $value;
    }

    /**
     * Sets the tentativas property value. The tentativas property
     * @param LivenessAttemptsDto|null $value Value to set for the tentativas property.
    */
    public function setTentativas(?LivenessAttemptsDto $value): void {
        $this->tentativas = $value;
    }

    /**
     * Sets the versoes property value. The versoes property
     * @param LivenessResultDto_versoes|null $value Value to set for the versoes property.
    */
    public function setVersoes(?LivenessResultDto_versoes $value): void {
        $this->versoes = $value;
    }

}
