<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class CasoLeituraDocumentoDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var bool|null $completo Todos os obrigatórios do tipo lidos; só na concluída.
    */
    private ?bool $completo = null;
    
    /**
     * @var CasoLeituraDocumentoDto_dados|null $dados Catálogo inteiro de campos (`{ valor, confianca }`, `null` no que falta); só na leitura concluída.
    */
    private ?CasoLeituraDocumentoDto_dados $dados = null;
    
    /**
     * @var bool|null $descartado Conteúdo do documento descartado ou do caso vencido: nenhum dado extraído.
    */
    private ?bool $descartado = null;
    
    /**
     * @var CasoLeituraDocumentoDto_desfecho|null $desfecho `null` enquanto a leitura não terminou.
    */
    private ?CasoLeituraDocumentoDto_desfecho $desfecho = null;
    
    /**
     * @var CasoLeituraDocumentoDto_documento|null $documento Só na leitura concluída.
    */
    private ?CasoLeituraDocumentoDto_documento $documento = null;
    
    /**
     * @var CasoLeituraDocumentoDto_estado|null $estado The estado property
    */
    private ?CasoLeituraDocumentoDto_estado $estado = null;
    
    /**
     * @var CasoLeituraDocumentoDto_motivo|null $motivo Por que a imagem foi recusada no preparo (`imagem_inadequada`); `null` nos demais.
    */
    private ?CasoLeituraDocumentoDto_motivo $motivo = null;
    
    /**
     * @var array<CasoLeituraDocumentoDto_obrigatoriosAusentes>|null $obrigatoriosAusentes Campos obrigatórios do tipo que faltaram.
    */
    private ?array $obrigatoriosAusentes = null;
    
    /**
     * @var CasoLeituraDocumentoDto_tipo|null $tipo Tipo do documento, quando identificado.
    */
    private ?CasoLeituraDocumentoDto_tipo $tipo = null;
    
    /**
     * Instantiates a new CasoLeituraDocumentoDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoLeituraDocumentoDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoLeituraDocumentoDto {
        return new CasoLeituraDocumentoDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the completo property value. Todos os obrigatórios do tipo lidos; só na concluída.
     * @return bool|null
    */
    public function getCompleto(): ?bool {
        return $this->completo;
    }

    /**
     * Gets the dados property value. Catálogo inteiro de campos (`{ valor, confianca }`, `null` no que falta); só na leitura concluída.
     * @return CasoLeituraDocumentoDto_dados|null
    */
    public function getDados(): ?CasoLeituraDocumentoDto_dados {
        return $this->dados;
    }

    /**
     * Gets the descartado property value. Conteúdo do documento descartado ou do caso vencido: nenhum dado extraído.
     * @return bool|null
    */
    public function getDescartado(): ?bool {
        return $this->descartado;
    }

    /**
     * Gets the desfecho property value. `null` enquanto a leitura não terminou.
     * @return CasoLeituraDocumentoDto_desfecho|null
    */
    public function getDesfecho(): ?CasoLeituraDocumentoDto_desfecho {
        return $this->desfecho;
    }

    /**
     * Gets the documento property value. Só na leitura concluída.
     * @return CasoLeituraDocumentoDto_documento|null
    */
    public function getDocumento(): ?CasoLeituraDocumentoDto_documento {
        return $this->documento;
    }

    /**
     * Gets the estado property value. The estado property
     * @return CasoLeituraDocumentoDto_estado|null
    */
    public function getEstado(): ?CasoLeituraDocumentoDto_estado {
        return $this->estado;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'completo' => fn(ParseNode $n) => $o->setCompleto($n->getBooleanValue()),
            'dados' => fn(ParseNode $n) => $o->setDados($n->getObjectValue([CasoLeituraDocumentoDto_dados::class, 'createFromDiscriminatorValue'])),
            'descartado' => fn(ParseNode $n) => $o->setDescartado($n->getBooleanValue()),
            'desfecho' => fn(ParseNode $n) => $o->setDesfecho($n->getEnumValue(CasoLeituraDocumentoDto_desfecho::class)),
            'documento' => fn(ParseNode $n) => $o->setDocumento($n->getObjectValue([CasoLeituraDocumentoDto_documento::class, 'createFromDiscriminatorValue'])),
            'estado' => fn(ParseNode $n) => $o->setEstado($n->getEnumValue(CasoLeituraDocumentoDto_estado::class)),
            'motivo' => fn(ParseNode $n) => $o->setMotivo($n->getEnumValue(CasoLeituraDocumentoDto_motivo::class)),
            'obrigatoriosAusentes' => fn(ParseNode $n) => $o->setObrigatoriosAusentes($n->getCollectionOfEnumValues(CasoLeituraDocumentoDto_obrigatoriosAusentes::class)),
            'tipo' => fn(ParseNode $n) => $o->setTipo($n->getEnumValue(CasoLeituraDocumentoDto_tipo::class)),
        ];
    }

    /**
     * Gets the motivo property value. Por que a imagem foi recusada no preparo (`imagem_inadequada`); `null` nos demais.
     * @return CasoLeituraDocumentoDto_motivo|null
    */
    public function getMotivo(): ?CasoLeituraDocumentoDto_motivo {
        return $this->motivo;
    }

    /**
     * Gets the obrigatoriosAusentes property value. Campos obrigatórios do tipo que faltaram.
     * @return array<CasoLeituraDocumentoDto_obrigatoriosAusentes>|null
    */
    public function getObrigatoriosAusentes(): ?array {
        return $this->obrigatoriosAusentes;
    }

    /**
     * Gets the tipo property value. Tipo do documento, quando identificado.
     * @return CasoLeituraDocumentoDto_tipo|null
    */
    public function getTipo(): ?CasoLeituraDocumentoDto_tipo {
        return $this->tipo;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeBooleanValue('completo', $this->getCompleto());
        $writer->writeObjectValue('dados', $this->getDados());
        $writer->writeBooleanValue('descartado', $this->getDescartado());
        $writer->writeEnumValue('desfecho', $this->getDesfecho());
        $writer->writeObjectValue('documento', $this->getDocumento());
        $writer->writeEnumValue('estado', $this->getEstado());
        $writer->writeEnumValue('motivo', $this->getMotivo());
        $writer->writeCollectionOfEnumValues('obrigatoriosAusentes', $this->getObrigatoriosAusentes());
        $writer->writeEnumValue('tipo', $this->getTipo());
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
     * Sets the completo property value. Todos os obrigatórios do tipo lidos; só na concluída.
     * @param bool|null $value Value to set for the completo property.
    */
    public function setCompleto(?bool $value): void {
        $this->completo = $value;
    }

    /**
     * Sets the dados property value. Catálogo inteiro de campos (`{ valor, confianca }`, `null` no que falta); só na leitura concluída.
     * @param CasoLeituraDocumentoDto_dados|null $value Value to set for the dados property.
    */
    public function setDados(?CasoLeituraDocumentoDto_dados $value): void {
        $this->dados = $value;
    }

    /**
     * Sets the descartado property value. Conteúdo do documento descartado ou do caso vencido: nenhum dado extraído.
     * @param bool|null $value Value to set for the descartado property.
    */
    public function setDescartado(?bool $value): void {
        $this->descartado = $value;
    }

    /**
     * Sets the desfecho property value. `null` enquanto a leitura não terminou.
     * @param CasoLeituraDocumentoDto_desfecho|null $value Value to set for the desfecho property.
    */
    public function setDesfecho(?CasoLeituraDocumentoDto_desfecho $value): void {
        $this->desfecho = $value;
    }

    /**
     * Sets the documento property value. Só na leitura concluída.
     * @param CasoLeituraDocumentoDto_documento|null $value Value to set for the documento property.
    */
    public function setDocumento(?CasoLeituraDocumentoDto_documento $value): void {
        $this->documento = $value;
    }

    /**
     * Sets the estado property value. The estado property
     * @param CasoLeituraDocumentoDto_estado|null $value Value to set for the estado property.
    */
    public function setEstado(?CasoLeituraDocumentoDto_estado $value): void {
        $this->estado = $value;
    }

    /**
     * Sets the motivo property value. Por que a imagem foi recusada no preparo (`imagem_inadequada`); `null` nos demais.
     * @param CasoLeituraDocumentoDto_motivo|null $value Value to set for the motivo property.
    */
    public function setMotivo(?CasoLeituraDocumentoDto_motivo $value): void {
        $this->motivo = $value;
    }

    /**
     * Sets the obrigatoriosAusentes property value. Campos obrigatórios do tipo que faltaram.
     * @param array<CasoLeituraDocumentoDto_obrigatoriosAusentes>|null $value Value to set for the obrigatoriosAusentes property.
    */
    public function setObrigatoriosAusentes(?array $value): void {
        $this->obrigatoriosAusentes = $value;
    }

    /**
     * Sets the tipo property value. Tipo do documento, quando identificado.
     * @param CasoLeituraDocumentoDto_tipo|null $value Value to set for the tipo property.
    */
    public function setTipo(?CasoLeituraDocumentoDto_tipo $value): void {
        $this->tipo = $value;
    }

}
