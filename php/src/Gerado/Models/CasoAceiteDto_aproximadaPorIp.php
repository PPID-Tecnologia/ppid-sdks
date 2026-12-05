<?php

namespace Ppid\Sdk\Gerado\Models;

use Microsoft\Kiota\Abstractions\Serialization\Parsable;
use Microsoft\Kiota\Abstractions\Serialization\ParseNode;
use Microsoft\Kiota\Abstractions\Serialization\SerializationWriter;

/**
 * Localização aproximada pelo IP, quando a borda a repassou; `null` sem ela ou depois do descarte.
*/
class CasoAceiteDto_aproximadaPorIp extends CasoAceiteAproximadaPorIpDto implements Parsable 
{
    /**
     * Instantiates a new CasoAceiteDto_aproximadaPorIp and sets the default values.
    */
    public function __construct() {
        parent::__construct();
    }

    /**
     * Creates a new instance of the appropriate class based on discriminator value
     * @param ParseNode $parseNode The parse node to use to read the discriminator value and create the object
     * @return CasoAceiteDto_aproximadaPorIp
    */
    public static function createFromDiscriminatorValue(ParseNode $parseNode): CasoAceiteDto_aproximadaPorIp {
        return new CasoAceiteDto_aproximadaPorIp();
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
