<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

class DocumentoEnvioDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var array<DocumentoArquivoDto>|null $imagens 1 ou 2 imagens (frente e verso) ou 1 PDF sozinho de até 2 páginas.
    */
    private ?array $imagens = null;
    
    /**
     * @var DocumentoEnvioDto_modo|null $modo Modo do envio (entra na identidade do envio; ausente = sincrono). `sincrono`: 200 com o resultado se o desfecho sai dentro da espera, senão 202 e o processamento continua; `assincrono`: 202.
    */
    private ?DocumentoEnvioDto_modo $modo = null;
    
    /**
     * Instantiates a new DocumentoEnvioDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return DocumentoEnvioDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): DocumentoEnvioDto {
        return new DocumentoEnvioDto();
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
            'imagens' => fn(ParseNode $n) => $o->setImagens($n->getCollectionOfObjectValues([DocumentoArquivoDto::class, 'createFromDiscriminatorValue'])),
            'modo' => fn(ParseNode $n) => $o->setModo($n->getEnumValue(DocumentoEnvioDto_modo::class)),
        ];
    }

    /**
     * Gets the imagens property value. 1 ou 2 imagens (frente e verso) ou 1 PDF sozinho de até 2 páginas.
     * @return array<DocumentoArquivoDto>|null
    */
    public function getImagens(): ?array {
        return $this->imagens;
    }

    /**
     * Gets the modo property value. Modo do envio (entra na identidade do envio; ausente = sincrono). `sincrono`: 200 com o resultado se o desfecho sai dentro da espera, senão 202 e o processamento continua; `assincrono`: 202.
     * @return DocumentoEnvioDto_modo|null
    */
    public function getModo(): ?DocumentoEnvioDto_modo {
        return $this->modo;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeCollectionOfObjectValues('imagens', $this->getImagens());
        $writer->writeEnumValue('modo', $this->getModo());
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
     * Sets the imagens property value. 1 ou 2 imagens (frente e verso) ou 1 PDF sozinho de até 2 páginas.
     * @param array<DocumentoArquivoDto>|null $value Value to set for the imagens property.
    */
    public function setImagens(?array $value): void {
        $this->imagens = $value;
    }

    /**
     * Sets the modo property value. Modo do envio (entra na identidade do envio; ausente = sincrono). `sincrono`: 200 com o resultado se o desfecho sai dentro da espera, senão 202 e o processamento continua; `assincrono`: 202.
     * @param DocumentoEnvioDto_modo|null $value Value to set for the modo property.
    */
    public function setModo(?DocumentoEnvioDto_modo $value): void {
        $this->modo = $value;
    }

}
