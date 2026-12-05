<?php

namespace Ppid\Sdk\Gerado\V1\Kyc\Processos\Item\Posicoes\Item\Sessoes;

use Exception;
use Http\Promise\Promise;
use Microsoft\Kiota\Abstractions\BaseRequestBuilder;
use Microsoft\Kiota\Abstractions\HttpMethod;
use Microsoft\Kiota\Abstractions\RequestAdapter;
use Microsoft\Kiota\Abstractions\RequestInformation;
use Ppid\Sdk\Gerado\Models\AbrirSessaoDto;
use Ppid\Sdk\Gerado\Models\ProblemDto;
use Ppid\Sdk\Gerado\Models\SessaoDto;
use Ppid\Sdk\Gerado\Models\ValidationProblemDto;

/**
 * Builds and executes requests for operations under /v1/kyc/processos/{id}/posicoes/{kpo}/sessoes
*/
class SessoesRequestBuilder extends BaseRequestBuilder 
{
    /**
     * Instantiates a new SessoesRequestBuilder and sets the default values.
     * @param array<string, mixed>|string $pathParametersOrRawUrl Path parameters for the request or a String representing the raw URL.
     * @param RequestAdapter $requestAdapter The request adapter to use to execute the requests.
    */
    public function __construct($pathParametersOrRawUrl, RequestAdapter $requestAdapter) {
        parent::__construct($requestAdapter, [], '{+baseurl}/v1/kyc/processos/{id}/posicoes/{kpo}/sessoes');
        if (is_array($pathParametersOrRawUrl)) {
            $this->pathParameters = $pathParametersOrRawUrl;
        } else {
            $this->pathParameters = ['request-raw-url' => $pathParametersOrRawUrl];
        }
    }

    /**
     * A 1ª sessão e as retentativas grátis não reservam nada; a partir de `1 + retentativasGratis` sessões consumidas, a sessão é paga e reserva o preço de retentativa fixado na admissão. O link nunca termina depois do prazo do processo.
     * @param AbrirSessaoDto $body The request body
     * @param SessoesRequestBuilderPostRequestConfiguration|null $requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return Promise<SessaoDto|null>
     * @throws Exception
    */
    public function post(AbrirSessaoDto $body, ?SessoesRequestBuilderPostRequestConfiguration $requestConfiguration = null): Promise {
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
        return $this->requestAdapter->sendAsync($requestInfo, [SessaoDto::class, 'createFromDiscriminatorValue'], $errorMappings);
    }

    /**
     * A 1ª sessão e as retentativas grátis não reservam nada; a partir de `1 + retentativasGratis` sessões consumidas, a sessão é paga e reserva o preço de retentativa fixado na admissão. O link nunca termina depois do prazo do processo.
     * @param AbrirSessaoDto $body The request body
     * @param SessoesRequestBuilderPostRequestConfiguration|null $requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return RequestInformation
    */
    public function toPostRequestInformation(AbrirSessaoDto $body, ?SessoesRequestBuilderPostRequestConfiguration $requestConfiguration = null): RequestInformation {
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
     * @return SessoesRequestBuilder
    */
    public function withUrl(string $rawUrl): SessoesRequestBuilder {
        return new SessoesRequestBuilder($rawUrl, $this->requestAdapter);
    }

}
