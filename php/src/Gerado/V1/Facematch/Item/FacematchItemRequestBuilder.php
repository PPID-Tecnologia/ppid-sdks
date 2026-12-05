<?php

namespace Ppid\Sdk\Gerado\V1\Facematch\Item;

use Exception;
use Http\Promise\Promise;
use Microsoft\Kiota\Abstractions\BaseRequestBuilder;
use Microsoft\Kiota\Abstractions\HttpMethod;
use Microsoft\Kiota\Abstractions\RequestAdapter;
use Microsoft\Kiota\Abstractions\RequestInformation;
use Ppid\Sdk\Gerado\Models\FacematchResultDto;
use Ppid\Sdk\Gerado\Models\ProblemDto;
use Ppid\Sdk\Gerado\Models\ValidationProblemDto;
use Ppid\Sdk\Gerado\V1\Facematch\Item\Imagens\ImagensRequestBuilder;
use Ppid\Sdk\Gerado\V1\Facematch\Item\RelatorioPdf\RelatorioPdfRequestBuilder;

/**
 * Builds and executes requests for operations under /v1/facematch/{id}
*/
class FacematchItemRequestBuilder extends BaseRequestBuilder 
{
    /**
     * The imagens property
    */
    public function imagens(): ImagensRequestBuilder {
        return new ImagensRequestBuilder($this->pathParameters, $this->requestAdapter);
    }
    
    /**
     * The relatorioPdf property
    */
    public function relatorioPdf(): RelatorioPdfRequestBuilder {
        return new RelatorioPdfRequestBuilder($this->pathParameters, $this->requestAdapter);
    }
    
    /**
     * Instantiates a new FacematchItemRequestBuilder and sets the default values.
     * @param array<string, mixed>|string $pathParametersOrRawUrl Path parameters for the request or a String representing the raw URL.
     * @param RequestAdapter $requestAdapter The request adapter to use to execute the requests.
    */
    public function __construct($pathParametersOrRawUrl, RequestAdapter $requestAdapter) {
        parent::__construct($requestAdapter, [], '{+baseurl}/v1/facematch/{id}{?incluirEvidencias*}');
        if (is_array($pathParametersOrRawUrl)) {
            $this->pathParameters = $pathParametersOrRawUrl;
        } else {
            $this->pathParameters = ['request-raw-url' => $pathParametersOrRawUrl];
        }
    }

    /**
     * Resultado de um FaceMatch; com `incluirEvidencias`, as imagens por URL assinada
     * @param FacematchItemRequestBuilderGetRequestConfiguration|null $requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return Promise<FacematchResultDto|null>
     * @throws Exception
    */
    public function get(?FacematchItemRequestBuilderGetRequestConfiguration $requestConfiguration = null): Promise {
        $requestInfo = $this->toGetRequestInformation($requestConfiguration);
        $errorMappings = [
                '400' => [ValidationProblemDto::class, 'createFromDiscriminatorValue'],
                '401' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '403' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '404' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '503' => [ProblemDto::class, 'createFromDiscriminatorValue'],
        ];
        return $this->requestAdapter->sendAsync($requestInfo, [FacematchResultDto::class, 'createFromDiscriminatorValue'], $errorMappings);
    }

    /**
     * Resultado de um FaceMatch; com `incluirEvidencias`, as imagens por URL assinada
     * @param FacematchItemRequestBuilderGetRequestConfiguration|null $requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return RequestInformation
    */
    public function toGetRequestInformation(?FacematchItemRequestBuilderGetRequestConfiguration $requestConfiguration = null): RequestInformation {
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
     * @return FacematchItemRequestBuilder
    */
    public function withUrl(string $rawUrl): FacematchItemRequestBuilder {
        return new FacematchItemRequestBuilder($rawUrl, $this->requestAdapter);
    }

}
