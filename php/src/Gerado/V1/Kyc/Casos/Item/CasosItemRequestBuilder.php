<?php

namespace Ppid\Sdk\Gerado\V1\Kyc\Casos\Item;

use Exception;
use Http\Promise\Promise;
use Microsoft\Kiota\Abstractions\BaseRequestBuilder;
use Microsoft\Kiota\Abstractions\HttpMethod;
use Microsoft\Kiota\Abstractions\RequestAdapter;
use Microsoft\Kiota\Abstractions\RequestInformation;
use Ppid\Sdk\Gerado\Models\CasoDetalheDto;
use Ppid\Sdk\Gerado\Models\ProblemDto;
use Ppid\Sdk\Gerado\Models\ValidationProblemDto;
use Ppid\Sdk\Gerado\V1\Kyc\Casos\Item\Link\LinkRequestBuilder;
use Ppid\Sdk\Gerado\V1\Kyc\Casos\Item\Reabrir\ReabrirRequestBuilder;

/**
 * Builds and executes requests for operations under /v1/kyc/casos/{id}
*/
class CasosItemRequestBuilder extends BaseRequestBuilder 
{
    /**
     * The link property
    */
    public function link(): LinkRequestBuilder {
        return new LinkRequestBuilder($this->pathParameters, $this->requestAdapter);
    }
    
    /**
     * The reabrir property
    */
    public function reabrir(): ReabrirRequestBuilder {
        return new ReabrirRequestBuilder($this->pathParameters, $this->requestAdapter);
    }
    
    /**
     * Instantiates a new CasosItemRequestBuilder and sets the default values.
     * @param array<string, mixed>|string $pathParametersOrRawUrl Path parameters for the request or a String representing the raw URL.
     * @param RequestAdapter $requestAdapter The request adapter to use to execute the requests.
    */
    public function __construct($pathParametersOrRawUrl, RequestAdapter $requestAdapter) {
        parent::__construct($requestAdapter, [], '{+baseurl}/v1/kyc/casos/{id}{?evidencias*}');
        if (is_array($pathParametersOrRawUrl)) {
            $this->pathParameters = $pathParametersOrRawUrl;
        } else {
            $this->pathParameters = ['request-raw-url' => $pathParametersOrRawUrl];
        }
    }

    /**
     * Um caso de KYC do ambiente da credencial, com verificações, mesa, linha do tempo e, com `?evidencias=`, as imagens (no documento, também a leitura completa do OCR)
     * @param CasosItemRequestBuilderGetRequestConfiguration|null $requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return Promise<CasoDetalheDto|null>
     * @throws Exception
    */
    public function get(?CasosItemRequestBuilderGetRequestConfiguration $requestConfiguration = null): Promise {
        $requestInfo = $this->toGetRequestInformation($requestConfiguration);
        $errorMappings = [
                '400' => [ValidationProblemDto::class, 'createFromDiscriminatorValue'],
                '401' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '403' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '404' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '503' => [ProblemDto::class, 'createFromDiscriminatorValue'],
        ];
        return $this->requestAdapter->sendAsync($requestInfo, [CasoDetalheDto::class, 'createFromDiscriminatorValue'], $errorMappings);
    }

    /**
     * Um caso de KYC do ambiente da credencial, com verificações, mesa, linha do tempo e, com `?evidencias=`, as imagens (no documento, também a leitura completa do OCR)
     * @param CasosItemRequestBuilderGetRequestConfiguration|null $requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return RequestInformation
    */
    public function toGetRequestInformation(?CasosItemRequestBuilderGetRequestConfiguration $requestConfiguration = null): RequestInformation {
        $requestInfo = new RequestInformation();
        $requestInfo->urlTemplate = $this->urlTemplate;
        $requestInfo->pathParameters = $this->pathParameters;
        $requestInfo->httpMethod = HttpMethod::GET;
        if ($requestConfiguration !== null) {
            $requestInfo->addHeaders($requestConfiguration->headers);
            if ($requestConfiguration->queryParameters !== null) {
                $requestInfo->setQueryParameters($requestConfiguration->queryParameters);
            }
            $requestInfo->addRequestOptions(...$requestConfiguration->options);
        }
        $requestInfo->tryAddHeader('Accept', "application/json");
        return $requestInfo;
    }

    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param string $rawUrl The raw URL to use for the request builder.
     * @return CasosItemRequestBuilder
    */
    public function withUrl(string $rawUrl): CasosItemRequestBuilder {
        return new CasosItemRequestBuilder($rawUrl, $this->requestAdapter);
    }

}
