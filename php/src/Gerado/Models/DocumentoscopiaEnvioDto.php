<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;
use Psr\Http\Message\StreamInterface;

class DocumentoscopiaEnvioDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var DocumentoscopiaConferirDto|null $conferir Campos a conferir contra o documento (entram na identidade do envio; apagados no descarte).
    */
    private ?DocumentoscopiaConferirDto $conferir = null;
    
    /**
     * @var StreamInterface|null $imagem Imagem do documento em base64 (JPEG, PNG ou WebP, pelos magic bytes; PDF não é aceito).
    */
    private ?StreamInterface $imagem = null;
    
    /**
     * @var DocumentoscopiaEnvioDto_modo|null $modo Modo do envio (entra na identidade do envio; ausente = sincrono). `sincrono`: 200 com o resultado se o desfecho sai dentro da espera, senão 202 e o processamento continua; `assincrono`: 202.
    */
    private ?DocumentoscopiaEnvioDto_modo $modo = null;
    
    /**
     * Instantiates a new DocumentoscopiaEnvioDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return DocumentoscopiaEnvioDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): DocumentoscopiaEnvioDto {
        return new DocumentoscopiaEnvioDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the conferir property value. Campos a conferir contra o documento (entram na identidade do envio; apagados no descarte).
     * @return DocumentoscopiaConferirDto|null
    */
    public function getConferir(): ?DocumentoscopiaConferirDto {
        return $this->conferir;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'conferir' => fn(ParseNode $n) => $o->setConferir($n->getObjectValue([DocumentoscopiaConferirDto::class, 'createFromDiscriminatorValue'])),
            'imagem' => fn(ParseNode $n) => $o->setImagem($n->getBinaryContent()),
            'modo' => fn(ParseNode $n) => $o->setModo($n->getEnumValue(DocumentoscopiaEnvioDto_modo::class)),
        ];
    }

    /**
     * Gets the imagem property value. Imagem do documento em base64 (JPEG, PNG ou WebP, pelos magic bytes; PDF não é aceito).
     * @return StreamInterface|null
    */
    public function getImagem(): ?StreamInterface {
        return $this->imagem;
    }

    /**
     * Gets the modo property value. Modo do envio (entra na identidade do envio; ausente = sincrono). `sincrono`: 200 com o resultado se o desfecho sai dentro da espera, senão 202 e o processamento continua; `assincrono`: 202.
     * @return DocumentoscopiaEnvioDto_modo|null
    */
    public function getModo(): ?DocumentoscopiaEnvioDto_modo {
        return $this->modo;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeObjectValue('conferir', $this->getConferir());
        $writer->writeBinaryContent('imagem', $this->getImagem());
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
     * Sets the conferir property value. Campos a conferir contra o documento (entram na identidade do envio; apagados no descarte).
     * @param DocumentoscopiaConferirDto|null $value Value to set for the conferir property.
    */
    public function setConferir(?DocumentoscopiaConferirDto $value): void {
        $this->conferir = $value;
    }

    /**
     * Sets the imagem property value. Imagem do documento em base64 (JPEG, PNG ou WebP, pelos magic bytes; PDF não é aceito).
     * @param StreamInterface|null $value Value to set for the imagem property.
    */
    public function setImagem(?StreamInterface $value): void {
        $this->imagem = $value;
    }

    /**
     * Sets the modo property value. Modo do envio (entra na identidade do envio; ausente = sincrono). `sincrono`: 200 com o resultado se o desfecho sai dentro da espera, senão 202 e o processamento continua; `assincrono`: 202.
     * @param DocumentoscopiaEnvioDto_modo|null $value Value to set for the modo property.
    */
    public function setModo(?DocumentoscopiaEnvioDto_modo $value): void {
        $this->modo = $value;
    }

}
