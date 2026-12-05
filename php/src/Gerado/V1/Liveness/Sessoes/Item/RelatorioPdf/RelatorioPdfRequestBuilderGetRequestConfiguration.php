<?php

namespace Ppid\Sdk\Gerado\V1\Liveness\Sessoes\Item\RelatorioPdf;

use Microsoft\Kiota\Abstractions\BaseRequestConfiguration;
use Microsoft\Kiota\Abstractions\RequestOption;

/**
 * Configuration for the request such as headers, query parameters, and middleware options.
*/
class RelatorioPdfRequestBuilderGetRequestConfiguration extends BaseRequestConfiguration 
{
    /**
     * @var RelatorioPdfRequestBuilderGetQueryParameters|null $queryParameters Request query parameters
    */
    public ?RelatorioPdfRequestBuilderGetQueryParameters $queryParameters = null;
    
    /**
     * Instantiates a new RelatorioPdfRequestBuilderGetRequestConfiguration and sets the default values.
     * @param array<string, array<string>|string>|null $headers Request headers
     * @param array<RequestOption>|null $options Request options
     * @param RelatorioPdfRequestBuilderGetQueryParameters|null $queryParameters Request query parameters
    */
    public function __construct(?array $headers = null, ?array $options = null, ?RelatorioPdfRequestBuilderGetQueryParameters $queryParameters = null) {
        parent::__construct($headers ?? [], $options ?? []);
        $this->queryParameters = $queryParameters;
    }

    /**
     * Instantiates a new RelatorioPdfRequestBuilderGetQueryParameters.
     * @param GetIncluirEvidenciasQueryParameterType|null $incluirEvidencias Embute as imagens das evidências disponíveis (exige também `evidencia_biometrica:ler`).
     * @return RelatorioPdfRequestBuilderGetQueryParameters
    */
    public static function createQueryParameters(?GetIncluirEvidenciasQueryParameterType $incluirEvidencias = null): RelatorioPdfRequestBuilderGetQueryParameters {
        return new RelatorioPdfRequestBuilderGetQueryParameters($incluirEvidencias);
    }

}
