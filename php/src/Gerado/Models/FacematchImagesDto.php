<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\AdditionalDataHolder;
use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;
use Psr\Http\Message\StreamInterface;

class FacematchImagesDto implements AdditionalDataHolder, Parsable 
{
    /**
     * @var array<string, mixed>|null $additionalData Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
    */
    private ?array $additionalData = null;
    
    /**
     * @var StreamInterface|null $documento Foto do documento em base64 (JPEG, PNG ou WebP). Limites de bytes e de pixels.
    */
    private ?StreamInterface $documento = null;
    
    /**
     * @var StreamInterface|null $selfie Selfie em base64 (JPEG, PNG ou WebP). Obrigatória sem Liveness de referência; com ela, proibida (a selfie é o quadro frontal da Liveness aprovada). Limites de bytes e de pixels.
    */
    private ?StreamInterface $selfie = null;
    
    /**
     * Instantiates a new FacematchImagesDto and sets the default values.
    */
    public function __construct() {
        $this->setAdditionalData([]);
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return FacematchImagesDto
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): FacematchImagesDto {
        return new FacematchImagesDto();
    }

    /**
     * Gets the AdditionalData property value. Stores additional data not described in the OpenAPI description found when deserializing. Can be used for serialization as well.
     * @return array<string, mixed>|null
    */
    public function getAdditionalData(): ?array {
        return $this->additionalData;
    }

    /**
     * Gets the documento property value. Foto do documento em base64 (JPEG, PNG ou WebP). Limites de bytes e de pixels.
     * @return StreamInterface|null
    */
    public function getDocumento(): ?StreamInterface {
        return $this->documento;
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return  [
            'documento' => fn(ParseNode $n) => $o->setDocumento($n->getBinaryContent()),
            'selfie' => fn(ParseNode $n) => $o->setSelfie($n->getBinaryContent()),
        ];
    }

    /**
     * Gets the selfie property value. Selfie em base64 (JPEG, PNG ou WebP). Obrigatória sem Liveness de referência; com ela, proibida (a selfie é o quadro frontal da Liveness aprovada). Limites de bytes e de pixels.
     * @return StreamInterface|null
    */
    public function getSelfie(): ?StreamInterface {
        return $this->selfie;
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        $writer->writeBinaryContent('documento', $this->getDocumento());
        $writer->writeBinaryContent('selfie', $this->getSelfie());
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
     * Sets the documento property value. Foto do documento em base64 (JPEG, PNG ou WebP). Limites de bytes e de pixels.
     * @param StreamInterface|null $value Value to set for the documento property.
    */
    public function setDocumento(?StreamInterface $value): void {
        $this->documento = $value;
    }

    /**
     * Sets the selfie property value. Selfie em base64 (JPEG, PNG ou WebP). Obrigatória sem Liveness de referência; com ela, proibida (a selfie é o quadro frontal da Liveness aprovada). Limites de bytes e de pixels.
     * @param StreamInterface|null $value Value to set for the selfie property.
    */
    public function setSelfie(?StreamInterface $value): void {
        $this->selfie = $value;
    }

}
