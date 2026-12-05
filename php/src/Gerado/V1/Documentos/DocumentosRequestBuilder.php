<?php

namespace Ppid\Sdk\Gerado\V1\Documentos;

use Exception;
use Http\Promise\Promise;
use Microsoft\Kiota\Abstractions\BaseRequestBuilder;
use Microsoft\Kiota\Abstractions\HttpMethod;
use Microsoft\Kiota\Abstractions\RequestAdapter;
use Microsoft\Kiota\Abstractions\RequestInformation;
use Ppid\Sdk\Gerado\Models\DocumentoListaDto;
use Ppid\Sdk\Gerado\Models\DocumentoOperationDto;
use Ppid\Sdk\Gerado\Models\OpenDocumentoDto;
use Ppid\Sdk\Gerado\Models\ProblemDto;
use Ppid\Sdk\Gerado\Models\ValidationProblemDto;
use Ppid\Sdk\Gerado\V1\Documentos\Item\DocumentosItemRequestBuilder;

/**
 * Builds and executes requests for operations under /v1/documentos
*/
class DocumentosRequestBuilder extends BaseRequestBuilder 
{
    /**
     * Gets an item from the Ppid/Sdk/Gerado.v1.documentos.item collection
     * @param string $id Unique identifier of the item
     * @return DocumentosItemRequestBuilder
    */
    public function byId(string $id): DocumentosItemRequestBuilder {
        $urlTplParams = $this->pathParameters;
        $urlTplParams['id'] = $id;
        return new DocumentosItemRequestBuilder($urlTplParams, $this->requestAdapter);
    }

    /**
     * Instantiates a new DocumentosRequestBuilder and sets the default values.
     * @param array<string, mixed>|string $pathParametersOrRawUrl Path parameters for the request or a String representing the raw URL.
     * @param RequestAdapter $requestAdapter The request adapter to use to execute the requests.
    */
    public function __construct($pathParametersOrRawUrl, RequestAdapter $requestAdapter) {
        parent::__construct($requestAdapter, [], '{+baseurl}/v1/documentos{?ate*,cursor*,de*,desfecho*,estado*,limit*,tipo*}');
        if (is_array($pathParametersOrRawUrl)) {
            $this->pathParameters = $pathParametersOrRawUrl;
        } else {
            $this->pathParameters = ['request-raw-url' => $pathParametersOrRawUrl];
        }
    }

    /**
     * Lista os documentos do ambiente da credencial, do mais recente ao mais antigo
     * @param DocumentosRequestBuilderGetRequestConfiguration|null $requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return Promise<DocumentoListaDto|null>
     * @throws Exception
    */
    public function get(?DocumentosRequestBuilderGetRequestConfiguration $requestConfiguration = null): Promise {
        $requestInfo = $this->toGetRequestInformation($requestConfiguration);
        $errorMappings = [
                '400' => [ValidationProblemDto::class, 'createFromDiscriminatorValue'],
                '401' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '403' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '503' => [ProblemDto::class, 'createFromDiscriminatorValue'],
        ];
        return $this->requestAdapter->sendAsync($requestInfo, [DocumentoListaDto::class, 'createFromDiscriminatorValue'], $errorMappings);
    }

    /**
     * Admite um documento avulso: idempotente pela chave do ator no ambiente da credencial (produção só com habilitação)
     * @param OpenDocumentoDto $body The request body
     * @param DocumentosRequestBuilderPostRequestConfiguration|null $requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return Promise<DocumentoOperationDto|null>
     * @throws Exception
    */
    public function post(OpenDocumentoDto $body, ?DocumentosRequestBuilderPostRequestConfiguration $requestConfiguration = null): Promise {
        $requestInfo = $this->toPostRequestInformation($body, $requestConfiguration);
        $errorMappings = [
                '400' => [ValidationProblemDto::class, 'createFromDiscriminatorValue'],
                '401' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '402' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '403' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '404' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '409' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '503' => [ProblemDto::class, 'createFromDiscriminatorValue'],
        ];
        return $this->requestAdapter->sendAsync($requestInfo, [DocumentoOperationDto::class, 'createFromDiscriminatorValue'], $errorMappings);
    }

    /**
     * Lista os documentos do ambiente da credencial, do mais recente ao mais antigo
     * @param DocumentosRequestBuilderGetRequestConfiguration|null $requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return RequestInformation
    */
    public function toGetRequestInformation(?DocumentosRequestBuilderGetRequestConfiguration $requestConfiguration = null): RequestInformation {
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
     * Admite um documento avulso: idempotente pela chave do ator no ambiente da credencial (produção só com habilitação)
     * @param OpenDocumentoDto $body The request body
     * @param DocumentosRequestBuilderPostRequestConfiguration|null $requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return RequestInformation
    */
    public function toPostRequestInformation(OpenDocumentoDto $body, ?DocumentosRequestBuilderPostRequestConfiguration $requestConfiguration = null): RequestInformation {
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
     * @return DocumentosRequestBuilder
    */
    public function withUrl(string $rawUrl): DocumentosRequestBuilder {
        return new DocumentosRequestBuilder($rawUrl, $this->requestAdapter);
    }

}
