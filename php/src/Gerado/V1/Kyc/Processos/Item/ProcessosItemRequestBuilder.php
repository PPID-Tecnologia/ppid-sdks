<?php

namespace Ppid\Sdk\Gerado\V1\Kyc\Processos\Item;

use Exception;
use Http\Promise\Promise;
use Microsoft\Kiota\Abstractions\BaseRequestBuilder;
use Microsoft\Kiota\Abstractions\HttpMethod;
use Microsoft\Kiota\Abstractions\RequestAdapter;
use Microsoft\Kiota\Abstractions\RequestInformation;
use Ppid\Sdk\Gerado\Models\ProblemDto;
use Ppid\Sdk\Gerado\Models\ProcessoDto;
use Ppid\Sdk\Gerado\V1\Kyc\Processos\Item\Cancelar\CancelarRequestBuilder;
use Ppid\Sdk\Gerado\V1\Kyc\Processos\Item\Posicoes\PosicoesRequestBuilder;
use Ppid\Sdk\Gerado\V1\Kyc\Processos\Item\Sessoes\SessoesRequestBuilder;

/**
 * Builds and executes requests for operations under /v1/kyc/processos/{id}
*/
class ProcessosItemRequestBuilder extends BaseRequestBuilder 
{
    /**
     * The cancelar property
    */
    public function cancelar(): CancelarRequestBuilder {
        return new CancelarRequestBuilder($this->pathParameters, $this->requestAdapter);
    }
    
    /**
     * The posicoes property
    */
    public function posicoes(): PosicoesRequestBuilder {
        return new PosicoesRequestBuilder($this->pathParameters, $this->requestAdapter);
    }
    
    /**
     * The sessoes property
    */
    public function sessoes(): SessoesRequestBuilder {
        return new SessoesRequestBuilder($this->pathParameters, $this->requestAdapter);
    }
    
    /**
     * Instantiates a new ProcessosItemRequestBuilder and sets the default values.
     * @param array<string, mixed>|string $pathParametersOrRawUrl Path parameters for the request or a String representing the raw URL.
     * @param RequestAdapter $requestAdapter The request adapter to use to execute the requests.
    */
    public function __construct($pathParametersOrRawUrl, RequestAdapter $requestAdapter) {
        parent::__construct($requestAdapter, [], '{+baseurl}/v1/kyc/processos/{id}');
        if (is_array($pathParametersOrRawUrl)) {
            $this->pathParameters = $pathParametersOrRawUrl;
        } else {
            $this->pathParameters = ['request-raw-url' => $pathParametersOrRawUrl];
        }
    }

    /**
     * Processo da empresa no ambiente da credencial: posições, sessões e cobrança
     * @param ProcessosItemRequestBuilderGetRequestConfiguration|null $requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return Promise<ProcessoDto|null>
     * @throws Exception
    */
    public function get(?ProcessosItemRequestBuilderGetRequestConfiguration $requestConfiguration = null): Promise {
        $requestInfo = $this->toGetRequestInformation($requestConfiguration);
        $errorMappings = [
                '401' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '403' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '404' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '503' => [ProblemDto::class, 'createFromDiscriminatorValue'],
        ];
        return $this->requestAdapter->sendAsync($requestInfo, [ProcessoDto::class, 'createFromDiscriminatorValue'], $errorMappings);
    }

    /**
     * Processo da empresa no ambiente da credencial: posições, sessões e cobrança
     * @param ProcessosItemRequestBuilderGetRequestConfiguration|null $requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return RequestInformation
    */
    public function toGetRequestInformation(?ProcessosItemRequestBuilderGetRequestConfiguration $requestConfiguration = null): RequestInformation {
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
     * @return ProcessosItemRequestBuilder
    */
    public function withUrl(string $rawUrl): ProcessosItemRequestBuilder {
        return new ProcessosItemRequestBuilder($rawUrl, $this->requestAdapter);
    }

}
