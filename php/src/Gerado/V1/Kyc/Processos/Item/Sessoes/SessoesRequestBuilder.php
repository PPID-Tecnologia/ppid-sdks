<?php

namespace Ppid\Sdk\Gerado\V1\Kyc\Processos\Item\Sessoes;

use Microsoft\Kiota\Abstractions\BaseRequestBuilder;
use Microsoft\Kiota\Abstractions\RequestAdapter;
use Ppid\Sdk\Gerado\V1\Kyc\Processos\Item\Sessoes\Item\WithKycItemRequestBuilder;

/**
 * Builds and executes requests for operations under /v1/kyc/processos/{id}/sessoes
*/
class SessoesRequestBuilder extends BaseRequestBuilder 
{
    /**
     * Gets an item from the Ppid/Sdk/Gerado.v1.kyc.processos.item.sessoes.item collection
     * @param string $kyc Unique identifier of the item
     * @return WithKycItemRequestBuilder
    */
    public function byKyc(string $kyc): WithKycItemRequestBuilder {
        $urlTplParams = $this->pathParameters;
        $urlTplParams['kyc'] = $kyc;
        return new WithKycItemRequestBuilder($urlTplParams, $this->requestAdapter);
    }

    /**
     * Instantiates a new SessoesRequestBuilder and sets the default values.
     * @param array<string, mixed>|string $pathParametersOrRawUrl Path parameters for the request or a String representing the raw URL.
     * @param RequestAdapter $requestAdapter The request adapter to use to execute the requests.
    */
    public function __construct($pathParametersOrRawUrl, RequestAdapter $requestAdapter) {
        parent::__construct($requestAdapter, [], '{+baseurl}/v1/kyc/processos/{id}/sessoes');
        if (is_array($pathParametersOrRawUrl)) {
            $this->pathParameters = $pathParametersOrRawUrl;
        } else {
            $this->pathParameters = ['request-raw-url' => $pathParametersOrRawUrl];
        }
    }

}
