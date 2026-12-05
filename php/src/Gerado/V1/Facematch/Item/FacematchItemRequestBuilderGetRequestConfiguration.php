<?php

namespace Ppid\Sdk\Gerado\V1\Facematch\Item;

use Microsoft\Kiota\Abstractions\BaseRequestConfiguration;
use Microsoft\Kiota\Abstractions\RequestOption;

/**
 * Configuration for the request such as headers, query parameters, and middleware options.
*/
class FacematchItemRequestBuilderGetRequestConfiguration extends BaseRequestConfiguration 
{
    /**
     * @var FacematchItemRequestBuilderGetQueryParameters|null $queryParameters Request query parameters
    */
    public ?FacematchItemRequestBuilderGetQueryParameters $queryParameters = null;
    
    /**
     * Instantiates a new FacematchItemRequestBuilderGetRequestConfiguration and sets the default values.
     * @param array<string, array<string>|string>|null $headers Request headers
     * @param array<RequestOption>|null $options Request options
     * @param FacematchItemRequestBuilderGetQueryParameters|null $queryParameters Request query parameters
    */
    public function __construct(?array $headers = null, ?array $options = null, ?FacematchItemRequestBuilderGetQueryParameters $queryParameters = null) {
        parent::__construct($headers ?? [], $options ?? []);
        $this->queryParameters = $queryParameters;
    }

    /**
     * Instantiates a new FacematchItemRequestBuilderGetQueryParameters.
     * @param GetIncluirEvidenciasQueryParameterType|null $incluirEvidencias Devolve URLs assinadas das imagens (exige também `evidencia_biometrica:ler`).
     * @return FacematchItemRequestBuilderGetQueryParameters
    */
    public static function createQueryParameters(?GetIncluirEvidenciasQueryParameterType $incluirEvidencias = null): FacematchItemRequestBuilderGetQueryParameters {
        return new FacematchItemRequestBuilderGetQueryParameters($incluirEvidencias);
    }

}
