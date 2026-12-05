<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

/**
 * Tipo do documento identificado; `null` sem tipo único.
*/
class DocumentoConsultaDesfechoDto_documento extends DocumentoTipoDto implements Parsable 
{
    /**
     * Instantiates a new DocumentoConsultaDesfechoDto_documento and sets the default values.
    */
    public function __construct() {
        parent::__construct();
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return DocumentoConsultaDesfechoDto_documento
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): DocumentoConsultaDesfechoDto_documento {
        return new DocumentoConsultaDesfechoDto_documento();
    }

    /**
     * The deserialization information for the current model
     * @return array<string, callable(ParseNode): void>
    */
    public function getFieldDeserializers(): array {
        $o = $this;
        return array_merge(parent::getFieldDeserializers(), [
        ]);
    }

    /**
     * Serializes information the current object
     * @param SerializationWriter $writer Serialization writer to use to serialize this model
    */
    public function serialize(SerializationWriter $writer): void {
        parent::serialize($writer);
    }

}
