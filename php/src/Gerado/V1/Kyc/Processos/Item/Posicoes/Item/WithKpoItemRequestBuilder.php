<?php

namespace Ppid\Sdk\Gerado\V1\Kyc\Processos\Item\Posicoes\Item;

use Microsoft\Kiota\Abstractions\BaseRequestBuilder;
use Microsoft\Kiota\Abstractions\RequestAdapter;
use Ppid\Sdk\Gerado\V1\Kyc\Processos\Item\Posicoes\Item\Sessoes\SessoesRequestBuilder;

/**
 * Builds and executes requests for operations under /v1/kyc/processos/{id}/posicoes/{kpo}
*/
class WithKpoItemRequestBuilder extends BaseRequestBuilder 
{
    /**
     * The sessoes property
    */
    public function sessoes(): SessoesRequestBuilder {
        return new SessoesRequestBuilder($this->pathParameters, $this->requestAdapter);
    }
    
    /**
     * Instantiates a new WithKpoItemRequestBuilder and sets the default values.
     * @param array<string, mixed>|string $pathParametersOrRawUrl Path parameters for the request or a String representing the raw URL.
     * @param RequestAdapter $requestAdapter The request adapter to use to execute the requests.
    */
    public function __construct($pathParametersOrRawUrl, RequestAdapter $requestAdapter) {
        parent::__construct($requestAdapter, [], '{+baseurl}/v1/kyc/processos/{id}/posicoes/{kpo}');
        if (is_array($pathParametersOrRawUrl)) {
            $this->pathParameters = $pathParametersOrRawUrl;
        } else {
            $this->pathParameters = ['request-raw-url' => $pathParametersOrRawUrl];
        }
    }

}
