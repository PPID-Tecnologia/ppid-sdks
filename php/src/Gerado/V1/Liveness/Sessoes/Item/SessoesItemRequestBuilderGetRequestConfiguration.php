<?php

namespace Ppid\Sdk\Gerado\V1\Liveness\Sessoes\Item;

use Microsoft\Kiota\Abstractions\BaseRequestConfiguration;
use Microsoft\Kiota\Abstractions\RequestOption;

/**
 * Configuration for the request such as headers, query parameters, and middleware options.
*/
class SessoesItemRequestBuilderGetRequestConfiguration extends BaseRequestConfiguration 
{
    /**
     * @var SessoesItemRequestBuilderGetQueryParameters|null $queryParameters Request query parameters
    */
    public ?SessoesItemRequestBuilderGetQueryParameters $queryParameters = null;
    
    /**
     * Instantiates a new SessoesItemRequestBuilderGetRequestConfiguration and sets the default values.
     * @param array<string, array<string>|string>|null $headers Request headers
     * @param array<RequestOption>|null $options Request options
     * @param SessoesItemRequestBuilderGetQueryParameters|null $queryParameters Request query parameters
    */
    public function __construct(?array $headers = null, ?array $options = null, ?SessoesItemRequestBuilderGetQueryParameters $queryParameters = null) {
        parent::__construct($headers ?? [], $options ?? []);
        $this->queryParameters = $queryParameters;
    }

    /**
     * Instantiates a new SessoesItemRequestBuilderGetQueryParameters.
     * @param GetIncluirEvidenciasQueryParameterType|null $incluirEvidencias Devolve URLs assinadas dos quadros-chave (exige também `evidencia_biometrica:ler`).
     * @return SessoesItemRequestBuilderGetQueryParameters
    */
    public static function createQueryParameters(?GetIncluirEvidenciasQueryParameterType $incluirEvidencias = null): SessoesItemRequestBuilderGetQueryParameters {
        return new SessoesItemRequestBuilderGetQueryParameters($incluirEvidencias);
    }

}
