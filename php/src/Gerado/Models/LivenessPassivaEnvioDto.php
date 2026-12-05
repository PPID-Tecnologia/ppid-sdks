<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;
use Psr\Http\Message\StreamInterface;

class LivenessPassivaEnvioDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var StreamInterface|null $imagem Foto do rosto em base64 (JPEG, PNG ou WebP, pelos magic bytes; PDF não é aceito).
    */
    private ?StreamInterface $imagem = null;
    
    /**
     * @var LivenessPassivaEnvioDto_modo|null $modo Modo do envio (entra na identidade do envio; ausente = sincrono). `sincrono`: 200 com o resultado se o desfecho sai dentro da espera, senão 202 e o processamento continua; `assincrono`: 202.
    */
    private ?LivenessPassivaEnvioDto_modo $modo = null;
    
    /**
     * Instantiates a new LivenessPassivaEnvioDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return LivenessPassivaEnvioDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): LivenessPassivaEnvioDto {
        return new LivenessPassivaEnvioDto();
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
            'imagem' => fn(ParseNode $n) => $o->setImagem($n->getBinaryContent()),
            'modo' => fn(ParseNode $n) => $o->setModo($n->getEnumValue(LivenessPassivaEnvioDto_modo::class)),
        ];
    }

    /**
     * Gets the imagem property value. Foto do rosto em base64 (JPEG, PNG ou WebP, pelos magic bytes; PDF não é aceito).
     * @return StreamInterface|null
    */
    public function getImagem(): ?StreamInterface {
        return $this->imagem;
    }

    /**
     * Gets the modo property value. Modo do envio (entra na identidade do envio; ausente = sincrono). `sincrono`: 200 com o resultado se o desfecho sai dentro da espera, senão 202 e o processamento continua; `assincrono`: 202.
     * @return LivenessPassivaEnvioDto_modo|null
    */
    public function getModo(): ?LivenessPassivaEnvioDto_modo {
        return $this->modo;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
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
     * Sets the imagem property value. Foto do rosto em base64 (JPEG, PNG ou WebP, pelos magic bytes; PDF não é aceito).
     * @param StreamInterface|null $value Value to set for the imagem property.
    */
    public function setImagem(?StreamInterface $value): void {
        $this->imagem = $value;
    }

    /**
     * Sets the modo property value. Modo do envio (entra na identidade do envio; ausente = sincrono). `sincrono`: 200 com o resultado se o desfecho sai dentro da espera, senão 202 e o processamento continua; `assincrono`: 202.
     * @param LivenessPassivaEnvioDto_modo|null $value Value to set for the modo property.
    */
    public function setModo(?LivenessPassivaEnvioDto_modo $value): void {
        $this->modo = $value;
    }

}
