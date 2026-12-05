<?php

namespace Ppid\Sdk\Gerado\V1\Documentoscopia;

use Exception;
use Http\Promise\Promise;
use Microsoft\Kiota\Abstractions\BaseRequestBuilder;
use Microsoft\Kiota\Abstractions\HttpMethod;
use Microsoft\Kiota\Abstractions\RequestAdapter;
use Microsoft\Kiota\Abstractions\RequestInformation;
use Ppid\Sdk\Gerado\Models\DocumentoscopiaListaDto;
use Ppid\Sdk\Gerado\Models\DocumentoscopiaOperationDto;
use Ppid\Sdk\Gerado\Models\OpenDocumentoscopiaDto;
use Ppid\Sdk\Gerado\Models\ProblemDto;
use Ppid\Sdk\Gerado\Models\ValidationProblemDto;
use Ppid\Sdk\Gerado\V1\Documentoscopia\Item\DocumentoscopiaItemRequestBuilder;

/**
 * Builds and executes requests for operations under /v1/documentoscopia
*/
class DocumentoscopiaRequestBuilder extends BaseRequestBuilder 
{
    /**
     * Gets an item from the Ppid/Sdk/Gerado.v1.documentoscopia.item collection
     * @param string $id `dcs_`; outro identificador é o mesmo 404 de inexistente.
     * @return DocumentoscopiaItemRequestBuilder
    */
    public function byId(string $id): DocumentoscopiaItemRequestBuilder {
        $urlTplParams = $this->pathParameters;
        $urlTplParams['id'] = $id;
        return new DocumentoscopiaItemRequestBuilder($urlTplParams, $this->requestAdapter);
    }

    /**
     * Instantiates a new DocumentoscopiaRequestBuilder and sets the default values.
     * @param array<string, mixed>|string $pathParametersOrRawUrl Path parameters for the request or a String representing the raw URL.
     * @param RequestAdapter $requestAdapter The request adapter to use to execute the requests.
    */
    public function __construct($pathParametersOrRawUrl, RequestAdapter $requestAdapter) {
        parent::__construct($requestAdapter, [], '{+baseurl}/v1/documentoscopia{?cursor*,desfecho*,estado*,limit*}');
        if (is_array($pathParametersOrRawUrl)) {
            $this->pathParameters = $pathParametersOrRawUrl;
        } else {
            $this->pathParameters = ['request-raw-url' => $pathParametersOrRawUrl];
        }
    }

    /**
     * Lista as documentoscopias do ambiente da credencial, da mais recente à mais antiga
     * @param DocumentoscopiaRequestBuilderGetRequestConfiguration|null $requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return Promise<DocumentoscopiaListaDto|null>
     * @throws Exception
    */
    public function get(?DocumentoscopiaRequestBuilderGetRequestConfiguration $requestConfiguration = null): Promise {
        $requestInfo = $this->toGetRequestInformation($requestConfiguration);
        $errorMappings = [
                '400' => [ValidationProblemDto::class, 'createFromDiscriminatorValue'],
                '401' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '403' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '503' => [ProblemDto::class, 'createFromDiscriminatorValue'],
        ];
        return $this->requestAdapter->sendAsync($requestInfo, [DocumentoscopiaListaDto::class, 'createFromDiscriminatorValue'], $errorMappings);
    }

    /**
     * Admite uma documentoscopia: idempotente pela chave do ator no ambiente da credencial (produção só com habilitação)
     * @param OpenDocumentoscopiaDto $body The request body
     * @param DocumentoscopiaRequestBuilderPostRequestConfiguration|null $requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return Promise<DocumentoscopiaOperationDto|null>
     * @throws Exception
    */
    public function post(OpenDocumentoscopiaDto $body, ?DocumentoscopiaRequestBuilderPostRequestConfiguration $requestConfiguration = null): Promise {
        $requestInfo = $this->toPostRequestInformation($body, $requestConfiguration);
        $errorMappings = [
                '400' => [ValidationProblemDto::class, 'createFromDiscriminatorValue'],
                '401' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '402' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '403' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '404' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '409' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '422' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '503' => [ProblemDto::class, 'createFromDiscriminatorValue'],
        ];
        return $this->requestAdapter->sendAsync($requestInfo, [DocumentoscopiaOperationDto::class, 'createFromDiscriminatorValue'], $errorMappings);
    }

    /**
     * Lista as documentoscopias do ambiente da credencial, da mais recente à mais antiga
     * @param DocumentoscopiaRequestBuilderGetRequestConfiguration|null $requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return RequestInformation
    */
    public function toGetRequestInformation(?DocumentoscopiaRequestBuilderGetRequestConfiguration $requestConfiguration = null): RequestInformation {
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
     * Admite uma documentoscopia: idempotente pela chave do ator no ambiente da credencial (produção só com habilitação)
     * @param OpenDocumentoscopiaDto $body The request body
     * @param DocumentoscopiaRequestBuilderPostRequestConfiguration|null $requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return RequestInformation
    */
    public function toPostRequestInformation(OpenDocumentoscopiaDto $body, ?DocumentoscopiaRequestBuilderPostRequestConfiguration $requestConfiguration = null): RequestInformation {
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
     * @return DocumentoscopiaRequestBuilder
    */
    public function withUrl(string $rawUrl): DocumentoscopiaRequestBuilder {
        return new DocumentoscopiaRequestBuilder($rawUrl, $this->requestAdapter);
    }

}
