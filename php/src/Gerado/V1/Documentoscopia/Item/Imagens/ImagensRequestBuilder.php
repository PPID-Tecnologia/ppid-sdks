<?php

namespace Ppid\Sdk\Gerado\V1\Documentoscopia\Item\Imagens;

use Exception;
use Http\Promise\Promise;
use Microsoft\Kiota\Abstractions\BaseRequestBuilder;
use Microsoft\Kiota\Abstractions\HttpMethod;
use Microsoft\Kiota\Abstractions\RequestAdapter;
use Microsoft\Kiota\Abstractions\RequestInformation;
use Ppid\Sdk\Gerado\Models\DocumentoscopiaEnvioDto;
use Ppid\Sdk\Gerado\Models\DocumentoscopiaResultadoDto;
use Ppid\Sdk\Gerado\Models\ProblemDto;
use Ppid\Sdk\Gerado\Models\ValidationProblemDto;

/**
 * Builds and executes requests for operations under /v1/documentoscopia/{id}/imagens
*/
class ImagensRequestBuilder extends BaseRequestBuilder 
{
    /**
     * Instantiates a new ImagensRequestBuilder and sets the default values.
     * @param array<string, mixed>|string $pathParametersOrRawUrl Path parameters for the request or a String representing the raw URL.
     * @param RequestAdapter $requestAdapter The request adapter to use to execute the requests.
    */
    public function __construct($pathParametersOrRawUrl, RequestAdapter $requestAdapter) {
        parent::__construct($requestAdapter, [], '{+baseurl}/v1/documentoscopia/{id}/imagens');
        if (is_array($pathParametersOrRawUrl)) {
            $this->pathParameters = $pathParametersOrRawUrl;
        } else {
            $this->pathParameters = ['request-raw-url' => $pathParametersOrRawUrl];
        }
    }

    /**
     * Envia a imagem de um documento para a documentoscopia (token de envio da operação)
     * @param DocumentoscopiaEnvioDto $body The request body
     * @param ImagensRequestBuilderPostRequestConfiguration|null $requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return Promise<DocumentoscopiaResultadoDto|null>
     * @throws Exception
    */
    public function post(DocumentoscopiaEnvioDto $body, ?ImagensRequestBuilderPostRequestConfiguration $requestConfiguration = null): Promise {
        $requestInfo = $this->toPostRequestInformation($body, $requestConfiguration);
        $errorMappings = [
                '400' => [ValidationProblemDto::class, 'createFromDiscriminatorValue'],
                '401' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '403' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '404' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '409' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '410' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '413' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '422' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '503' => [ProblemDto::class, 'createFromDiscriminatorValue'],
        ];
        return $this->requestAdapter->sendAsync($requestInfo, [DocumentoscopiaResultadoDto::class, 'createFromDiscriminatorValue'], $errorMappings);
    }

    /**
     * Envia a imagem de um documento para a documentoscopia (token de envio da operação)
     * @param DocumentoscopiaEnvioDto $body The request body
     * @param ImagensRequestBuilderPostRequestConfiguration|null $requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return RequestInformation
    */
    public function toPostRequestInformation(DocumentoscopiaEnvioDto $body, ?ImagensRequestBuilderPostRequestConfiguration $requestConfiguration = null): RequestInformation {
        $requestInfo = new RequestInformation();
        $requestInfo->urlTemplate = $this->urlTemplate;
        $requestInfo->pathParameters = $this->pathParameters;
        $requestInfo->httpMethod = HttpMethod::POST;
        if ($requestConfiguration !== null) {
            $requestInfo->addHeaders($requestConfiguration->headers);
            $requestInfo->addRequestOptions(...$requestConfiguration->options);
        }
        $requestInfo->tryAddHeader('Accept', "application/json");
        $requestInfo->setContentFromParsable($this->requestAdapter, "application/json", $body);
        return $requestInfo;
    }

    /**
     * Returns a request builder with the provided arbitrary URL. Using this method means any other path or query parameters are ignored.
     * @param string $rawUrl The raw URL to use for the request builder.
     * @return ImagensRequestBuilder
    */
    public function withUrl(string $rawUrl): ImagensRequestBuilder {
        return new ImagensRequestBuilder($rawUrl, $this->requestAdapter);
    }

}
