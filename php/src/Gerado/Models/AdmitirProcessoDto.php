<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class AdmitirProcessoDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var array<PosicaoPedidaDto>|null $posicoes Uma posição por pessoa, na ordem declarada; a quantidade por vaga respeita `min..max` do template. Vazio ⇒ 422 `KYC_PROCESSO_SEM_POSICOES`.
    */
    private ?array $posicoes = null;
    
    /**
     * @var float|null $prazoDias Prazo do processo em dias, de 1 até o máximo do template; fora disso 422 `KYC_PRAZO_FORA_DO_LIMITE`. Ausente: o padrão do template.
    */
    private ?float $prazoDias = null;
    
    /**
     * @var string|null $produto Chave do produto `kyc_composto` habilitado.
    */
    private ?string $produto = null;
    
    /**
     * @var string|null $referenciaExterna Referência da empresa.
    */
    private ?string $referenciaExterna = null;
    
    /**
     * Instantiates a new AdmitirProcessoDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return AdmitirProcessoDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): AdmitirProcessoDto {
        return new AdmitirProcessoDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'posicoes' => fn(ParseNode $n) => $o->setPosicoes($n->getCollectionOfObjectValues([PosicaoPedidaDto::class, 'createFromDiscriminatorValue'])),
            'prazoDias' => fn(ParseNode $n) => $o->setPrazoDias($n->getFloatValue()),
            'produto' => fn(ParseNode $n) => $o->setProduto($n->getStringValue()),
            'referenciaExterna' => fn(ParseNode $n) => $o->setReferenciaExterna($n->getStringValue()),
        ];
    }

    /**
     * Gets the posicoes property value. Uma posição por pessoa, na ordem declarada; a quantidade por vaga respeita `min..max` do template. Vazio ⇒ 422 `KYC_PROCESSO_SEM_POSICOES`.
     * @return array<PosicaoPedidaDto>|null
    */
    public function getPosicoes(): ?array {
        return $this->posicoes;
    }

    /**
     * Gets the prazoDias property value. Prazo do processo em dias, de 1 até o máximo do template; fora disso 422 `KYC_PRAZO_FORA_DO_LIMITE`. Ausente: o padrão do template.
     * @return float|null
    */
    public function getPrazoDias(): ?float {
        return $this->prazoDias;
    }

    /**
     * Gets the produto property value. Chave do produto `kyc_composto` habilitado.
     * @return string|null
    */
    public function getProduto(): ?string {
        return $this->produto;
    }

    /**
     * Gets the referenciaExterna property value. Referência da empresa.
     * @return string|null
    */
    public function getReferenciaExterna(): ?string {
        return $this->referenciaExterna;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeCollectionOfObjectValues('posicoes', $this->getPosicoes());
        $writer->writeFloatValue('prazoDias', $this->getPrazoDias());
        $writer->writeStringValue('produto', $this->getProduto());
        $writer->writeStringValue('referenciaExterna', $this->getReferenciaExterna());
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
     * Sets the posicoes property value. Uma posição por pessoa, na ordem declarada; a quantidade por vaga respeita `min..max` do template. Vazio ⇒ 422 `KYC_PROCESSO_SEM_POSICOES`.
     * @param array<PosicaoPedidaDto>|null $value Value to set for the posicoes property.
    */
    public function setPosicoes(?array $value): void {
        $this->posicoes = $value;
    }

    /**
     * Sets the prazoDias property value. Prazo do processo em dias, de 1 até o máximo do template; fora disso 422 `KYC_PRAZO_FORA_DO_LIMITE`. Ausente: o padrão do template.
     * @param float|null $value Value to set for the prazoDias property.
    */
    public function setPrazoDias(?float $value): void {
        $this->prazoDias = $value;
    }

    /**
     * Sets the produto property value. Chave do produto `kyc_composto` habilitado.
     * @param string|null $value Value to set for the produto property.
    */
    public function setProduto(?string $value): void {
        $this->produto = $value;
    }

    /**
     * Sets the referenciaExterna property value. Referência da empresa.
     * @param string|null $value Value to set for the referenciaExterna property.
    */
    public function setReferenciaExterna(?string $value): void {
        $this->referenciaExterna = $value;
    }

}
