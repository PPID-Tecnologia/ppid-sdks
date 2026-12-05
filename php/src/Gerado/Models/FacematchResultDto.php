<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class FacematchResultDto implements AdditionalDataHolder, Parsable 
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
     * @var FacematchResultDto_decisao|null $decisao Desfecho; nulo enquanto a operação não conclui.
    */
    private ?FacematchResultDto_decisao $decisao = null;
    
    /**
     * @var FacematchResultDto_estado|null $estado The estado property
    */
    private ?FacematchResultDto_estado $estado = null;
    
    /**
     * @var array<FacematchEvidenceDto>|null $evidencias Só com `incluirEvidencias=true`.
    */
    private ?array $evidencias = null;
    
    /**
     * @var string|null $id The id property
    */
    private ?string $id = null;
    
    /**
     * @var float|null $limiar The limiar property
    */
    private ?float $limiar = null;
    
    /**
     * @var string|null $livenessSessionId Liveness de referência cujo quadro frontal foi a selfie; `null` quando a selfie foi enviada.
    */
    private ?string $livenessSessionId = null;
    
    /**
     * @var string|null $motivo Motivo da entrada inválida, imagem inadequada ou falha.
    */
    private ?string $motivo = null;
    
    /**
     * @var FacematchResultDto_origem|null $origem Origem da operação (portal, API com o nome da credencial, backoffice); `null` se desconhecida.
    */
    private ?FacematchResultDto_origem $origem = null;
    
    /**
     * @var FacematchResultDto_qualidade|null $qualidade The qualidade property
    */
    private ?FacematchResultDto_qualidade $qualidade = null;
    
    /**
     * @var float|null $score The score property
    */
    private ?float $score = null;
    
    /**
     * @var float|null $tentativas Tentativas de envio de imagens recebidas na operação.
    */
    private ?float $tentativas = null;
    
    /**
     * Instantiates a new FacematchResultDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return FacematchResultDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): FacematchResultDto {
        return new FacematchResultDto();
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
     * Gets the decisao property value. Desfecho; nulo enquanto a operação não conclui.
     * @return FacematchResultDto_decisao|null
    */
    public function getDecisao(): ?FacematchResultDto_decisao {
        return $this->decisao;
    }

    /**
     * Gets the estado property value. The estado property
     * @return FacematchResultDto_estado|null
    */
    public function getEstado(): ?FacematchResultDto_estado {
        return $this->estado;
    }

    /**
     * Gets the evidencias property value. Só com `incluirEvidencias=true`.
     * @return array<FacematchEvidenceDto>|null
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
            'decisao' => fn(ParseNode $n) => $o->setDecisao($n->getEnumValue(FacematchResultDto_decisao::class)),
            'estado' => fn(ParseNode $n) => $o->setEstado($n->getEnumValue(FacematchResultDto_estado::class)),
            'evidencias' => fn(ParseNode $n) => $o->setEvidencias($n->getCollectionOfObjectValues([FacematchEvidenceDto::class, 'createFromDiscriminatorValue'])),
            'id' => fn(ParseNode $n) => $o->setId($n->getStringValue()),
            'limiar' => fn(ParseNode $n) => $o->setLimiar($n->getFloatValue()),
            'livenessSessionId' => fn(ParseNode $n) => $o->setLivenessSessionId($n->getStringValue()),
            'motivo' => fn(ParseNode $n) => $o->setMotivo($n->getStringValue()),
            'origem' => fn(ParseNode $n) => $o->setOrigem($n->getObjectValue([FacematchResultDto_origem::class, 'createFromDiscriminatorValue'])),
            'qualidade' => fn(ParseNode $n) => $o->setQualidade($n->getObjectValue([FacematchResultDto_qualidade::class, 'createFromDiscriminatorValue'])),
            'score' => fn(ParseNode $n) => $o->setScore($n->getFloatValue()),
            'tentativas' => fn(ParseNode $n) => $o->setTentativas($n->getFloatValue()),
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
     * Gets the limiar property value. The limiar property
     * @return float|null
    */
    public function getLimiar(): ?float {
        return $this->limiar;
    }

    /**
     * Gets the livenessSessionId property value. Liveness de referência cujo quadro frontal foi a selfie; `null` quando a selfie foi enviada.
     * @return string|null
    */
    public function getLivenessSessionId(): ?string {
        return $this->livenessSessionId;
    }

    /**
     * Gets the motivo property value. Motivo da entrada inválida, imagem inadequada ou falha.
     * @return string|null
    */
    public function getMotivo(): ?string {
        return $this->motivo;
    }

    /**
     * Gets the origem property value. Origem da operação (portal, API com o nome da credencial, backoffice); `null` se desconhecida.
     * @return FacematchResultDto_origem|null
    */
    public function getOrigem(): ?FacematchResultDto_origem {
        return $this->origem;
    }

    /**
     * Gets the qualidade property value. The qualidade property
     * @return FacematchResultDto_qualidade|null
    */
    public function getQualidade(): ?FacematchResultDto_qualidade {
        return $this->qualidade;
    }

    /**
     * Gets the score property value. The score property
     * @return float|null
    */
    public function getScore(): ?float {
        return $this->score;
    }

    /**
     * Gets the tentativas property value. Tentativas de envio de imagens recebidas na operação.
     * @return float|null
    */
    public function getTentativas(): ?float {
        return $this->tentativas;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('cenario', $this->getCenario());
        $writer->writeStringValue('concluidoEm', $this->getConcluidoEm());
        $writer->writeEnumValue('decisao', $this->getDecisao());
        $writer->writeEnumValue('estado', $this->getEstado());
        $writer->writeCollectionOfObjectValues('evidencias', $this->getEvidencias());
        $writer->writeStringValue('id', $this->getId());
        $writer->writeFloatValue('limiar', $this->getLimiar());
        $writer->writeStringValue('livenessSessionId', $this->getLivenessSessionId());
        $writer->writeStringValue('motivo', $this->getMotivo());
        $writer->writeObjectValue('origem', $this->getOrigem());
        $writer->writeObjectValue('qualidade', $this->getQualidade());
        $writer->writeFloatValue('score', $this->getScore());
        $writer->writeFloatValue('tentativas', $this->getTentativas());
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
     * Sets the decisao property value. Desfecho; nulo enquanto a operação não conclui.
     * @param FacematchResultDto_decisao|null $value Value to set for the decisao property.
    */
    public function setDecisao(?FacematchResultDto_decisao $value): void {
        $this->decisao = $value;
    }

    /**
     * Sets the estado property value. The estado property
     * @param FacematchResultDto_estado|null $value Value to set for the estado property.
    */
    public function setEstado(?FacematchResultDto_estado $value): void {
        $this->estado = $value;
    }

    /**
     * Sets the evidencias property value. Só com `incluirEvidencias=true`.
     * @param array<FacematchEvidenceDto>|null $value Value to set for the evidencias property.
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
     * Sets the limiar property value. The limiar property
     * @param float|null $value Value to set for the limiar property.
    */
    public function setLimiar(?float $value): void {
        $this->limiar = $value;
    }

    /**
     * Sets the livenessSessionId property value. Liveness de referência cujo quadro frontal foi a selfie; `null` quando a selfie foi enviada.
     * @param string|null $value Value to set for the livenessSessionId property.
    */
    public function setLivenessSessionId(?string $value): void {
        $this->livenessSessionId = $value;
    }

    /**
     * Sets the motivo property value. Motivo da entrada inválida, imagem inadequada ou falha.
     * @param string|null $value Value to set for the motivo property.
    */
    public function setMotivo(?string $value): void {
        $this->motivo = $value;
    }

    /**
     * Sets the origem property value. Origem da operação (portal, API com o nome da credencial, backoffice); `null` se desconhecida.
     * @param FacematchResultDto_origem|null $value Value to set for the origem property.
    */
    public function setOrigem(?FacematchResultDto_origem $value): void {
        $this->origem = $value;
    }

    /**
     * Sets the qualidade property value. The qualidade property
     * @param FacematchResultDto_qualidade|null $value Value to set for the qualidade property.
    */
    public function setQualidade(?FacematchResultDto_qualidade $value): void {
        $this->qualidade = $value;
    }

    /**
     * Sets the score property value. The score property
     * @param float|null $value Value to set for the score property.
    */
    public function setScore(?float $value): void {
        $this->score = $value;
    }

    /**
     * Sets the tentativas property value. Tentativas de envio de imagens recebidas na operação.
     * @param float|null $value Value to set for the tentativas property.
    */
    public function setTentativas(?float $value): void {
        $this->tentativas = $value;
    }

}
