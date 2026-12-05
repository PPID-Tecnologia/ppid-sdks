<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;
use Psr\Http\Message\StreamInterface;

class DocumentoArquivoDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var StreamInterface|null $conteudo Arquivo em base64 (JPEG, PNG, WebP ou PDF, pelos magic bytes). Limites de bytes e de pixels.
    */
    private ?StreamInterface $conteudo = null;
    
    /**
     * @var string|null $tipoMidia Tipo declarado; informativo (vale o conteúdo).
    */
    private ?string $tipoMidia = null;
    
    /**
     * Instantiates a new DocumentoArquivoDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return DocumentoArquivoDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): DocumentoArquivoDto {
        return new DocumentoArquivoDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the conteudo property value. Arquivo em base64 (JPEG, PNG, WebP ou PDF, pelos magic bytes). Limites de bytes e de pixels.
     * @return StreamInterface|null
    */
    public function getConteudo(): ?StreamInterface {
        return $this->conteudo;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'conteudo' => fn(ParseNode $n) => $o->setConteudo($n->getBinaryContent()),
            'tipoMidia' => fn(ParseNode $n) => $o->setTipoMidia($n->getStringValue()),
        ];
    }

    /**
     * Gets the tipoMidia property value. Tipo declarado; informativo (vale o conteúdo).
     * @return string|null
    */
    public function getTipoMidia(): ?string {
        return $this->tipoMidia;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeBinaryContent('conteudo', $this->getConteudo());
        $writer->writeStringValue('tipoMidia', $this->getTipoMidia());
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
     * Sets the conteudo property value. Arquivo em base64 (JPEG, PNG, WebP ou PDF, pelos magic bytes). Limites de bytes e de pixels.
     * @param StreamInterface|null $value Value to set for the conteudo property.
    */
    public function setConteudo(?StreamInterface $value): void {
        $this->conteudo = $value;
    }

    /**
     * Sets the tipoMidia property value. Tipo declarado; informativo (vale o conteúdo).
     * @param string|null $value Value to set for the tipoMidia property.
    */
    public function setTipoMidia(?string $value): void {
        $this->tipoMidia = $value;
    }

}
