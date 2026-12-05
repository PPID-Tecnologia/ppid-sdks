<?php

namespace Ppid\Sdk\Gerado\V1\Products;

use Exception;
use Http\Promise\Promise;
use Microsoft\Kiota\Abstractions\BaseRequestBuilder;
use Microsoft\Kiota\Abstractions\HttpMethod;
use Microsoft\Kiota\Abstractions\RequestAdapter;
use Microsoft\Kiota\Abstractions\RequestInformation;
use Ppid\Sdk\Gerado\Models\EnabledProductListDto;
use Ppid\Sdk\Gerado\Models\ProblemDto;

/**
 * Builds and executes requests for operations under /v1/products
*/
class ProductsRequestBuilder extends BaseRequestBuilder 
{
    /**
     * Instantiates a new ProductsRequestBuilder and sets the default values.
     * @param array<string, mixed>|string $pathParametersOrRawUrl Path parameters for the request or a String representing the raw URL.
     * @param RequestAdapter $requestAdapter The request adapter to use to execute the requests.
    */
    public function __construct($pathParametersOrRawUrl, RequestAdapter $requestAdapter) {
        parent::__construct($requestAdapter, [], '{+baseurl}/v1/products');
        if (is_array($pathParametersOrRawUrl)) {
            $this->pathParameters = $pathParametersOrRawUrl;
        } else {
            $this->pathParameters = ['request-raw-url' => $pathParametersOrRawUrl];
        }
    }

    /**
     * Produtos habilitados para a empresa no ambiente da credencial
     * @param ProductsRequestBuilderGetRequestConfiguration|null $requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return Promise<EnabledProductListDto|null>
     * @throws Exception
    */
    public function get(?ProductsRequestBuilderGetRequestConfiguration $requestConfiguration = null): Promise {
        $requestInfo = $this->toGetRequestInformation($requestConfiguration);
        $errorMappings = [
                '401' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '403' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '503' => [ProblemDto::class, 'createFromDiscriminatorValue'],
        ];
        return $this->requestAdapter->sendAsync($requestInfo, [EnabledProductListDto::class, 'createFromDiscriminatorValue'], $errorMappings);
    }

    /**
     * Produtos habilitados para a empresa no ambiente da credencial
     * @param ProductsRequestBuilderGetRequestConfiguration|null $requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return RequestInformation
    */
    public function toGetRequestInformation(?ProductsRequestBuilderGetRequestConfiguration $requestConfiguration = null): RequestInformation {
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
     * @return ProductsRequestBuilder
    */
    public function withUrl(string $rawUrl): ProductsRequestBuilder {
        return new ProductsRequestBuilder($rawUrl, $this->requestAdapter);
    }

}
