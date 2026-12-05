<?php

namespace Ppid\Sdk\Gerado\V1\Kyc\Processos\Item\Cancelar;

use Exception;
use Http\Promise\Promise;
use Microsoft\Kiota\Abstractions\BaseRequestBuilder;
use Microsoft\Kiota\Abstractions\HttpMethod;
use Microsoft\Kiota\Abstractions\RequestAdapter;
use Microsoft\Kiota\Abstractions\RequestInformation;
use Ppid\Sdk\Gerado\Models\ProblemDto;
use Ppid\Sdk\Gerado\Models\ProcessoDto;
use Ppid\Sdk\Gerado\Models\ValidationProblemDto;

/**
 * Builds and executes requests for operations under /v1/kyc/processos/{id}/cancelar
*/
class CancelarRequestBuilder extends BaseRequestBuilder 
{
    /**
     * Instantiates a new CancelarRequestBuilder and sets the default values.
     * @param array<string, mixed>|string $pathParametersOrRawUrl Path parameters for the request or a String representing the raw URL.
     * @param RequestAdapter $requestAdapter The request adapter to use to execute the requests.
    */
    public function __construct($pathParametersOrRawUrl, RequestAdapter $requestAdapter) {
        parent::__construct($requestAdapter, [], '{+baseurl}/v1/kyc/processos/{id}/cancelar');
        if (is_array($pathParametersOrRawUrl)) {
            $this->pathParameters = $pathParametersOrRawUrl;
        } else {
            $this->pathParameters = ['request-raw-url' => $pathParametersOrRawUrl];
        }
    }

    /**
     * O processo vai a `encerrando` (`processo_cancelado`) e cada sessão ativa recebe o comando de encerramento; o desfecho `cancelado` sai quando o KYC confirma a última (o que já foi executado é cobrado). Sem sessão ativa, conclui na hora. Processo `encerrando` ou `concluido` ⇒ 409 `KYC_PROCESSO_NAO_ABERTO`.
     * @param CancelarRequestBuilderPostRequestConfiguration|null $requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return Promise<ProcessoDto|null>
     * @throws Exception
    */
    public function post(?CancelarRequestBuilderPostRequestConfiguration $requestConfiguration = null): Promise {
        $requestInfo = $this->toPostRequestInformation($requestConfiguration);
        $errorMappings = [
                '400' => [ValidationProblemDto::class, 'createFromDiscriminatorValue'],
                '401' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '403' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '404' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '409' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '503' => [ProblemDto::class, 'createFromDiscriminatorValue'],
        ];
        return $this->requestAdapter->sendAsync($requestInfo, [ProcessoDto::class, 'createFromDiscriminatorValue'], $errorMappings);
    }

    /**
     * O processo vai a `encerrando` (`processo_cancelado`) e cada sessão ativa recebe o comando de encerramento; o desfecho `cancelado` sai quando o KYC confirma a última (o que já foi executado é cobrado). Sem sessão ativa, conclui na hora. Processo `encerrando` ou `concluido` ⇒ 409 `KYC_PROCESSO_NAO_ABERTO`.
     * @param CancelarRequestBuilderPostRequestConfiguration|null $requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return RequestInformation
    */
    public function toPostRequestInformation(?CancelarRequestBuilderPostRequestConfiguration $requestConfiguration = null): RequestInformation {
        $requestInfo = new RequestInformation();
        $requestInfo->urlTemplate = $this->urlTemplate;
        $requestInfo->pathParameters = $this->pathParameters;
        $requestInfo->httpMethod = HttpMethod::POST;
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
     * @return CancelarRequestBuilder
    */
    public function withUrl(string $rawUrl): CancelarRequestBuilder {
        return new CancelarRequestBuilder($rawUrl, $this->requestAdapter);
    }

}
