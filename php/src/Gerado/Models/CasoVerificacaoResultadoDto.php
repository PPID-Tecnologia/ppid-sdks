<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CasoVerificacaoResultadoDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var string|null $causa Código da própria verificação; `null` nas demais. Liveness: o motivo do resultado — na reprovação, `ataque_spoof`, `identidade_divergente`, `luz_reprovada`, `luz_parcial`, `tentativas_esgotadas` ou, na Liveness passiva, `fornecedor_reprovou` (o fornecedor da análise reprovou; conclusivo como os demais); no sandbox, sem métricas, também vem a causa da reprovação. Documento: o motivo do preparo (ex.: `resolucao`).
    */
    private ?string $causa = null;
    
    /**
     * @var CasoVerificacaoResultadoDto_desfecho|null $desfecho Desfecho categórico da verificação (documento, Liveness, FaceMatch, consulta à base governamental ou `confere|diverge|nao_conferido` dos dados informados).
    */
    private ?CasoVerificacaoResultadoDto_desfecho $desfecho = null;
    
    /**
     * @var CasoVerificacaoResultadoDto_luz|null $luz Etapa de cores da Liveness (`pulada` quando o Cliente a permitiu pular); `null` nas demais.
    */
    private ?CasoVerificacaoResultadoDto_luz $luz = null;
    
    /**
     * @var array<CasoMetricaDto>|null $metricas Pontuações contra a meta da última tentativa concluída; vazio quando não há (ex.: sandbox).
    */
    private ?array $metricas = null;
    
    /**
     * @var CasoVerificacaoResultadoDto_motivo|null $motivo Motivo da política ligado a esta verificação; `null` se nenhum.
    */
    private ?CasoVerificacaoResultadoDto_motivo $motivo = null;
    
    /**
     * @var string|null $pontuacao Score do FaceMatch ou similaridade da validação facial na base governamental, em texto com 4 casas; `null` nas demais.
    */
    private ?string $pontuacao = null;
    
    /**
     * Instantiates a new CasoVerificacaoResultadoDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoVerificacaoResultadoDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoVerificacaoResultadoDto {
        return new CasoVerificacaoResultadoDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the causa property value. Código da própria verificação; `null` nas demais. Liveness: o motivo do resultado — na reprovação, `ataque_spoof`, `identidade_divergente`, `luz_reprovada`, `luz_parcial`, `tentativas_esgotadas` ou, na Liveness passiva, `fornecedor_reprovou` (o fornecedor da análise reprovou; conclusivo como os demais); no sandbox, sem métricas, também vem a causa da reprovação. Documento: o motivo do preparo (ex.: `resolucao`).
     * @return string|null
    */
    public function getCausa(): ?string {
        return $this->causa;
    }

    /**
     * Gets the desfecho property value. Desfecho categórico da verificação (documento, Liveness, FaceMatch, consulta à base governamental ou `confere|diverge|nao_conferido` dos dados informados).
     * @return CasoVerificacaoResultadoDto_desfecho|null
    */
    public function getDesfecho(): ?CasoVerificacaoResultadoDto_desfecho {
        return $this->desfecho;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'causa' => fn(ParseNode $n) => $o->setCausa($n->getStringValue()),
            'desfecho' => fn(ParseNode $n) => $o->setDesfecho($n->getEnumValue(CasoVerificacaoResultadoDto_desfecho::class)),
            'luz' => fn(ParseNode $n) => $o->setLuz($n->getEnumValue(CasoVerificacaoResultadoDto_luz::class)),
            'metricas' => fn(ParseNode $n) => $o->setMetricas($n->getCollectionOfObjectValues([CasoMetricaDto::class, 'createFromDiscriminatorValue'])),
            'motivo' => fn(ParseNode $n) => $o->setMotivo($n->getEnumValue(CasoVerificacaoResultadoDto_motivo::class)),
            'pontuacao' => fn(ParseNode $n) => $o->setPontuacao($n->getStringValue()),
        ];
    }

    /**
     * Gets the luz property value. Etapa de cores da Liveness (`pulada` quando o Cliente a permitiu pular); `null` nas demais.
     * @return CasoVerificacaoResultadoDto_luz|null
    */
    public function getLuz(): ?CasoVerificacaoResultadoDto_luz {
        return $this->luz;
    }

    /**
     * Gets the metricas property value. Pontuações contra a meta da última tentativa concluída; vazio quando não há (ex.: sandbox).
     * @return array<CasoMetricaDto>|null
    */
    public function getMetricas(): ?array {
        return $this->metricas;
    }

    /**
     * Gets the motivo property value. Motivo da política ligado a esta verificação; `null` se nenhum.
     * @return CasoVerificacaoResultadoDto_motivo|null
    */
    public function getMotivo(): ?CasoVerificacaoResultadoDto_motivo {
        return $this->motivo;
    }

    /**
     * Gets the pontuacao property value. Score do FaceMatch ou similaridade da validação facial na base governamental, em texto com 4 casas; `null` nas demais.
     * @return string|null
    */
    public function getPontuacao(): ?string {
        return $this->pontuacao;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeStringValue('causa', $this->getCausa());
        $writer->writeEnumValue('desfecho', $this->getDesfecho());
        $writer->writeEnumValue('luz', $this->getLuz());
        $writer->writeCollectionOfObjectValues('metricas', $this->getMetricas());
        $writer->writeEnumValue('motivo', $this->getMotivo());
        $writer->writeStringValue('pontuacao', $this->getPontuacao());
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
     * Sets the causa property value. Código da própria verificação; `null` nas demais. Liveness: o motivo do resultado — na reprovação, `ataque_spoof`, `identidade_divergente`, `luz_reprovada`, `luz_parcial`, `tentativas_esgotadas` ou, na Liveness passiva, `fornecedor_reprovou` (o fornecedor da análise reprovou; conclusivo como os demais); no sandbox, sem métricas, também vem a causa da reprovação. Documento: o motivo do preparo (ex.: `resolucao`).
     * @param string|null $value Value to set for the causa property.
    */
    public function setCausa(?string $value): void {
        $this->causa = $value;
    }

    /**
     * Sets the desfecho property value. Desfecho categórico da verificação (documento, Liveness, FaceMatch, consulta à base governamental ou `confere|diverge|nao_conferido` dos dados informados).
     * @param CasoVerificacaoResultadoDto_desfecho|null $value Value to set for the desfecho property.
    */
    public function setDesfecho(?CasoVerificacaoResultadoDto_desfecho $value): void {
        $this->desfecho = $value;
    }

    /**
     * Sets the luz property value. Etapa de cores da Liveness (`pulada` quando o Cliente a permitiu pular); `null` nas demais.
     * @param CasoVerificacaoResultadoDto_luz|null $value Value to set for the luz property.
    */
    public function setLuz(?CasoVerificacaoResultadoDto_luz $value): void {
        $this->luz = $value;
    }

    /**
     * Sets the metricas property value. Pontuações contra a meta da última tentativa concluída; vazio quando não há (ex.: sandbox).
     * @param array<CasoMetricaDto>|null $value Value to set for the metricas property.
    */
    public function setMetricas(?array $value): void {
        $this->metricas = $value;
    }

    /**
     * Sets the motivo property value. Motivo da política ligado a esta verificação; `null` se nenhum.
     * @param CasoVerificacaoResultadoDto_motivo|null $value Value to set for the motivo property.
    */
    public function setMotivo(?CasoVerificacaoResultadoDto_motivo $value): void {
        $this->motivo = $value;
    }

    /**
     * Sets the pontuacao property value. Score do FaceMatch ou similaridade da validação facial na base governamental, em texto com 4 casas; `null` nas demais.
     * @param string|null $value Value to set for the pontuacao property.
    */
    public function setPontuacao(?string $value): void {
        $this->pontuacao = $value;
    }

}
