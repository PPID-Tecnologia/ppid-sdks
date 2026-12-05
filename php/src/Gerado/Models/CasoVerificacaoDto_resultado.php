<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

/**
 * Resumo do resultado sem dado pessoal nem bruto de fornecedor; `null` sem resultado.
*/
class CasoVerificacaoDto_resultado extends CasoVerificacaoResultadoDto implements Parsable 
{
    /**
     * Instantiates a new CasoVerificacaoDto_resultado and sets the default values.
    */
    public function __construct() {
        parent::__construct();
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoVerificacaoDto_resultado
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoVerificacaoDto_resultado {
        return new CasoVerificacaoDto_resultado();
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
