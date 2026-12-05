<?php

namespace Ppid\Sdk\Gerado\V1\LivenessPassiva;

use Microsoft\Kiota\Abstractions\BaseRequestConfiguration;
use Microsoft\Kiota\Abstractions\RequestOption;

/**
 * Configuration for the request such as headers, query parameters, and middleware options.
*/
class LivenessPassivaRequestBuilderGetRequestConfiguration extends BaseRequestConfiguration 
{
    /**
     * @var LivenessPassivaRequestBuilderGetQueryParameters|null $queryParameters Request query parameters
    */
    public ?LivenessPassivaRequestBuilderGetQueryParameters $queryParameters = null;
    
    /**
     * Instantiates a new LivenessPassivaRequestBuilderGetRequestConfiguration and sets the default values.
     * @param array<string, array<string>|string>|null $headers Request headers
     * @param array<RequestOption>|null $options Request options
     * @param LivenessPassivaRequestBuilderGetQueryParameters|null $queryParameters Request query parameters
    */
    public function __construct(?array $headers = null, ?array $options = null, ?LivenessPassivaRequestBuilderGetQueryParameters $queryParameters = null) {
        parent::__construct($headers ?? [], $options ?? []);
        $this->queryParameters = $queryParameters;
    }

    /**
     * Instantiates a new LivenessPassivaRequestBuilderGetQueryParameters.
     * @param string|null $cursor `nextCursor` da página anterior (opaco).
     * @param GetDesfechoQueryParameterType|null $desfecho Desfecho (só existe na concluída).
     * @param GetEstadoQueryParameterType|null $estado 
     * @param float|null $limit 
     * @return LivenessPassivaRequestBuilderGetQueryParameters
    */
    public static function createQueryParameters(?string $cursor = null, ?GetDesfechoQueryParameterType $desfecho = null, ?GetEstadoQueryParameterType $estado = null, ?float $limit = null): LivenessPassivaRequestBuilderGetQueryParameters {
        return new LivenessPassivaRequestBuilderGetQueryParameters($cursor, $desfecho, $estado, $limit);
    }

}
