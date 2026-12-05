<?php

namespace Ppid\Sdk\Gerado\V1\Kyc;

use Microsoft\Kiota\Abstractions\BaseRequestBuilder;
use Microsoft\Kiota\Abstractions\RequestAdapter;
use Ppid\Sdk\Gerado\V1\Kyc\Casos\CasosRequestBuilder;
use Ppid\Sdk\Gerado\V1\Kyc\Processos\ProcessosRequestBuilder;

/**
 * Builds and executes requests for operations under /v1/kyc
*/
class KycRequestBuilder extends BaseRequestBuilder 
{
    /**
     * The casos property
    */
    public function casos(): CasosRequestBuilder {
        return new CasosRequestBuilder($this->pathParameters, $this->requestAdapter);
    }
    
    /**
     * The processos property
    */
    public function processos(): ProcessosRequestBuilder {
        return new ProcessosRequestBuilder($this->pathParameters, $this->requestAdapter);
    }
    
    /**
     * Instantiates a new KycRequestBuilder and sets the default values.
     * @param array<string, mixed>|string $pathParametersOrRawUrl Path parameters for the request or a String representing the raw URL.
     * @param RequestAdapter $requestAdapter The request adapter to use to execute the requests.
    */
    public function __construct($pathParametersOrRawUrl, RequestAdapter $requestAdapter) {
        parent::__construct($requestAdapter, [], '{+baseurl}/v1/kyc');
        if (is_array($pathParametersOrRawUrl)) {
            $this->pathParameters = $pathParametersOrRawUrl;
        } else {
            $this->pathParameters = ['request-raw-url' => $pathParametersOrRawUrl];
        }
    }

}
