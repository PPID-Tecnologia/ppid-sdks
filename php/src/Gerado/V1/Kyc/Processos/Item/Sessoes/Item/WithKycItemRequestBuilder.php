<?php

namespace Ppid\Sdk\Gerado\V1\Kyc\Processos\Item\Sessoes\Item;

use Microsoft\Kiota\Abstractions\BaseRequestBuilder;
use Microsoft\Kiota\Abstractions\RequestAdapter;
use Ppid\Sdk\Gerado\V1\Kyc\Processos\Item\Sessoes\Item\Link\LinkRequestBuilder;

/**
 * Builds and executes requests for operations under /v1/kyc/processos/{id}/sessoes/{kyc}
*/
class WithKycItemRequestBuilder extends BaseRequestBuilder 
{
    /**
     * The link property
    */
    public function link(): LinkRequestBuilder {
        return new LinkRequestBuilder($this->pathParameters, $this->requestAdapter);
    }
    
    /**
     * Instantiates a new WithKycItemRequestBuilder and sets the default values.
     * @param array<string, mixed>|string $pathParametersOrRawUrl Path parameters for the request or a String representing the raw URL.
     * @param RequestAdapter $requestAdapter The request adapter to use to execute the requests.
    */
    public function __construct($pathParametersOrRawUrl, RequestAdapter $requestAdapter) {
        parent::__construct($requestAdapter, [], '{+baseurl}/v1/kyc/processos/{id}/sessoes/{kyc}');
        if (is_array($pathParametersOrRawUrl)) {
            $this->pathParameters = $pathParametersOrRawUrl;
        } else {
            $this->pathParameters = ['request-raw-url' => $pathParametersOrRawUrl];
        }
    }

}
