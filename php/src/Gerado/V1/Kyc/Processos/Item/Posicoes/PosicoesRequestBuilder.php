<?php

namespace Ppid\Sdk\Gerado\V1\Kyc\Processos\Item\Posicoes;

use Microsoft\Kiota\Abstractions\BaseRequestBuilder;
use Microsoft\Kiota\Abstractions\RequestAdapter;
use Ppid\Sdk\Gerado\V1\Kyc\Processos\Item\Posicoes\Item\WithKpoItemRequestBuilder;

/**
 * Builds and executes requests for operations under /v1/kyc/processos/{id}/posicoes
*/
class PosicoesRequestBuilder extends BaseRequestBuilder 
{
    /**
     * Gets an item from the Ppid/Sdk/Gerado.v1.kyc.processos.item.posicoes.item collection
     * @param string $kpo Unique identifier of the item
     * @return WithKpoItemRequestBuilder
    */
    public function byKpo(string $kpo): WithKpoItemRequestBuilder {
        $urlTplParams = $this->pathParameters;
        $urlTplParams['kpo'] = $kpo;
        return new WithKpoItemRequestBuilder($urlTplParams, $this->requestAdapter);
    }

    /**
     * Instantiates a new PosicoesRequestBuilder and sets the default values.
     * @param array<string, mixed>|string $pathParametersOrRawUrl Path parameters for the request or a String representing the raw URL.
     * @param RequestAdapter $requestAdapter The request adapter to use to execute the requests.
    */
    public function __construct($pathParametersOrRawUrl, RequestAdapter $requestAdapter) {
        parent::__construct($requestAdapter, [], '{+baseurl}/v1/kyc/processos/{id}/posicoes');
        if (is_array($pathParametersOrRawUrl)) {
            $this->pathParameters = $pathParametersOrRawUrl;
        } else {
            $this->pathParameters = ['request-raw-url' => $pathParametersOrRawUrl];
        }
    }

}
