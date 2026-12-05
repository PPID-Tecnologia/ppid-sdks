<?php

namespace Ppid\Sdk\Gerado\V1\DossieResultados\Item;

use Exception;
use Http\Promise\Promise;
use Microsoft\Kiota\Abstractions\BaseRequestBuilder;
use Microsoft\Kiota\Abstractions\HttpMethod;
use Microsoft\Kiota\Abstractions\RequestAdapter;
use Microsoft\Kiota\Abstractions\RequestInformation;
use Ppid\Sdk\Gerado\Models\DossierResultDto;
use Ppid\Sdk\Gerado\Models\ProblemDto;

/**
 * Builds and executes requests for operations under /v1/dossie-resultados/{dos}
*/
class WithDosItemRequestBuilder extends BaseRequestBuilder 
{
    /**
     * Instantiates a new WithDosItemRequestBuilder and sets the default values.
     * @param array<string, mixed>|string $pathParametersOrRawUrl Path parameters for the request or a String representing the raw URL.
     * @param RequestAdapter $requestAdapter The request adapter to use to execute the requests.
    */
    public function __construct($pathParametersOrRawUrl, RequestAdapter $requestAdapter) {
        parent::__construct($requestAdapter, [], '{+baseurl}/v1/dossie-resultados/{dos}');
        if (is_array($pathParametersOrRawUrl)) {
            $this->pathParameters = $pathParametersOrRawUrl;
        } else {
            $this->pathParameters = ['request-raw-url' => $pathParametersOrRawUrl];
        }
    }

    /**
     * Resultado de um dossiê assentado, por blocos, com o estado de cada campo
     * @param WithDosItemRequestBuilderGetRequestConfiguration|null $requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return Promise<DossierResultDto|null>
     * @throws Exception
    */
    public function get(?WithDosItemRequestBuilderGetRequestConfiguration $requestConfiguration = null): Promise {
        $requestInfo = $this->toGetRequestInformation($requestConfiguration);
        $errorMappings = [
                '401' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '403' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '404' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '409' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '503' => [ProblemDto::class, 'createFromDiscriminatorValue'],
        ];
        return $this->requestAdapter->sendAsync($requestInfo, [DossierResultDto::class, 'createFromDiscriminatorValue'], $errorMappings);
    }

    /**
     * Resultado de um dossiê assentado, por blocos, com o estado de cada campo
     * @param WithDosItemRequestBuilderGetRequestConfiguration|null $requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return RequestInformation
    */
    public function toGetRequestInformation(?WithDosItemRequestBuilderGetRequestConfiguration $requestConfiguration = null): RequestInformation {
        $requestInfo = new RequestInformation();
        $requestInfo->urlTemplate = $this->urlTemplate;
        $requestInfo->pathParameters = $this->pathParameters;
        $requestInfo->httpMethod = HttpMethod::GET;
        if ($requestConfiguration !== null) {
            $requestInfo->addHeaders($requestConfiguration->headers);
            $requestInfo->addRequestOptions(...$requestConfiguration->options);
        }
        $requestInfo->tryAddHeader('Accept', "application/json");
        return $requestInfo;
    }

    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param string $rawUrl The raw URL to use for the request builder.
     * @return WithDosItemRequestBuilder
    */
    public function withUrl(string $rawUrl): WithDosItemRequestBuilder {
        return new WithDosItemRequestBuilder($rawUrl, $this->requestAdapter);
    }

}
