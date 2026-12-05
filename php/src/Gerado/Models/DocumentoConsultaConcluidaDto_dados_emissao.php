<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class DocumentoConsultaConcluidaDto_dados_emissao implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var DocumentoConsultaConcluidaDto_dados_emissao_dataEmissao|null $dataEmissao The dataEmissao property
    */
    private ?DocumentoConsultaConcluidaDto_dados_emissao_dataEmissao $dataEmissao = null;
    
    /**
     * @var DocumentoConsultaConcluidaDto_dados_emissao_local|null $local The local property
    */
    private ?DocumentoConsultaConcluidaDto_dados_emissao_local $local = null;
    
    /**
     * @var DocumentoConsultaConcluidaDto_dados_emissao_validade|null $validade The validade property
    */
    private ?DocumentoConsultaConcluidaDto_dados_emissao_validade $validade = null;
    
    /**
     * @var DocumentoConsultaConcluidaDto_dados_emissao_via|null $via The via property
    */
    private ?DocumentoConsultaConcluidaDto_dados_emissao_via $via = null;
    
    /**
     * Instantiates a new DocumentoConsultaConcluidaDto_dados_emissao and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return DocumentoConsultaConcluidaDto_dados_emissao
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): DocumentoConsultaConcluidaDto_dados_emissao {
        return new DocumentoConsultaConcluidaDto_dados_emissao();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the dataEmissao property value. The dataEmissao property
     * @return DocumentoConsultaConcluidaDto_dados_emissao_dataEmissao|null
    */
    public function getDataEmissao(): ?DocumentoConsultaConcluidaDto_dados_emissao_dataEmissao {
        return $this->dataEmissao;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'dataEmissao' => fn(ParseNode $n) => $o->setDataEmissao($n->getObjectValue([DocumentoConsultaConcluidaDto_dados_emissao_dataEmissao::class, 'createFromDiscriminatorValue'])),
            'local' => fn(ParseNode $n) => $o->setLocal($n->getObjectValue([DocumentoConsultaConcluidaDto_dados_emissao_local::class, 'createFromDiscriminatorValue'])),
            'validade' => fn(ParseNode $n) => $o->setValidade($n->getObjectValue([DocumentoConsultaConcluidaDto_dados_emissao_validade::class, 'createFromDiscriminatorValue'])),
            'via' => fn(ParseNode $n) => $o->setVia($n->getObjectValue([DocumentoConsultaConcluidaDto_dados_emissao_via::class, 'createFromDiscriminatorValue'])),
        ];
    }

    /**
     * Gets the local property value. The local property
     * @return DocumentoConsultaConcluidaDto_dados_emissao_local|null
    */
    public function getLocal(): ?DocumentoConsultaConcluidaDto_dados_emissao_local {
        return $this->local;
    }

    /**
     * Gets the validade property value. The validade property
     * @return DocumentoConsultaConcluidaDto_dados_emissao_validade|null
    */
    public function getValidade(): ?DocumentoConsultaConcluidaDto_dados_emissao_validade {
        return $this->validade;
    }

    /**
     * Gets the via property value. The via property
     * @return DocumentoConsultaConcluidaDto_dados_emissao_via|null
    */
    public function getVia(): ?DocumentoConsultaConcluidaDto_dados_emissao_via {
        return $this->via;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeObjectValue('dataEmissao', $this->getDataEmissao());
        $writer->writeObjectValue('local', $this->getLocal());
        $writer->writeObjectValue('validade', $this->getValidade());
        $writer->writeObjectValue('via', $this->getVia());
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
     * Sets the dataEmissao property value. The dataEmissao property
     * @param DocumentoConsultaConcluidaDto_dados_emissao_dataEmissao|null $value Value to set for the dataEmissao property.
    */
    public function setDataEmissao(?DocumentoConsultaConcluidaDto_dados_emissao_dataEmissao $value): void {
        $this->dataEmissao = $value;
    }

    /**
     * Sets the local property value. The local property
     * @param DocumentoConsultaConcluidaDto_dados_emissao_local|null $value Value to set for the local property.
    */
    public function setLocal(?DocumentoConsultaConcluidaDto_dados_emissao_local $value): void {
        $this->local = $value;
    }

    /**
     * Sets the validade property value. The validade property
     * @param DocumentoConsultaConcluidaDto_dados_emissao_validade|null $value Value to set for the validade property.
    */
    public function setValidade(?DocumentoConsultaConcluidaDto_dados_emissao_validade $value): void {
        $this->validade = $value;
    }

    /**
     * Sets the via property value. The via property
     * @param DocumentoConsultaConcluidaDto_dados_emissao_via|null $value Value to set for the via property.
    */
    public function setVia(?DocumentoConsultaConcluidaDto_dados_emissao_via $value): void {
        $this->via = $value;
    }

}
