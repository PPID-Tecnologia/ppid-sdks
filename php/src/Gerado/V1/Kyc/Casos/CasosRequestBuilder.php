<?php

namespace Ppid\Sdk\Gerado\V1\Kyc\Casos;

use Exception;
use Http\Promise\Promise;
use Microsoft\Kiota\Abstractions\BaseRequestBuilder;
use Microsoft\Kiota\Abstractions\HttpMethod;
use Microsoft\Kiota\Abstractions\RequestAdapter;
use Microsoft\Kiota\Abstractions\RequestInformation;
use Ppid\Sdk\Gerado\Models\CasosListaDto;
use Ppid\Sdk\Gerado\Models\CreateKycCaseDto;
use Ppid\Sdk\Gerado\Models\KycCaseLinkDto;
use Ppid\Sdk\Gerado\Models\ProblemDto;
use Ppid\Sdk\Gerado\Models\ValidationProblemDto;
use Ppid\Sdk\Gerado\V1\Kyc\Casos\Item\CasosItemRequestBuilder;

/**
 * Builds and executes requests for operations under /v1/kyc/casos
*/
class CasosRequestBuilder extends BaseRequestBuilder 
{
    /**
     * Gets an item from the Ppid/Sdk/Gerado.v1.kyc.casos.item collection
     * @param string $id `kyc_`; qualquer outro valor é o mesmo 404 de inexistente.
     * @return CasosItemRequestBuilder
    */
    public function byId(string $id): CasosItemRequestBuilder {
        $urlTplParams = $this->pathParameters;
        $urlTplParams['id'] = $id;
        return new CasosItemRequestBuilder($urlTplParams, $this->requestAdapter);
    }

    /**
     * Instantiates a new CasosRequestBuilder and sets the default values.
     * @param array<string, mixed>|string $pathParametersOrRawUrl Path parameters for the request or a String representing the raw URL.
     * @param RequestAdapter $requestAdapter The request adapter to use to execute the requests.
    */
    public function __construct($pathParametersOrRawUrl, RequestAdapter $requestAdapter) {
        parent::__construct($requestAdapter, [], '{+baseurl}/v1/kyc/casos{?ate*,coleta*,cpf*,cursor*,decisao*,desde*,limite*,referenciaExterna*}');
        if (is_array($pathParametersOrRawUrl)) {
            $this->pathParameters = $pathParametersOrRawUrl;
        } else {
            $this->pathParameters = ['request-raw-url' => $pathParametersOrRawUrl];
        }
    }

    /**
     * Lista os casos de KYC do ambiente da credencial, do mais recente ao mais antigo
     * @param CasosRequestBuilderGetRequestConfiguration|null $requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return Promise<CasosListaDto|null>
     * @throws Exception
    */
    public function get(?CasosRequestBuilderGetRequestConfiguration $requestConfiguration = null): Promise {
        $requestInfo = $this->toGetRequestInformation($requestConfiguration);
        $errorMappings = [
                '400' => [ValidationProblemDto::class, 'createFromDiscriminatorValue'],
                '401' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '403' => [ProblemDto::class, 'createFromDiscriminatorValue'],
                '503' => [ProblemDto::class, 'createFromDiscriminatorValue'],
        ];
        return $this->requestAdapter->sendAsync($requestInfo, [CasosListaDto::class, 'createFromDiscriminatorValue'], $errorMappings);
    }

    /**
     * Sandbox ou produção pela habilitação ativa do produto do template no ambiente da credencial; sem ela ⇒ 404 RESOURCE_NOT_FOUND (o mesmo do produto inexistente).
     * @param CreateKycCaseDto $body The request body
     * @param CasosRequestBuilderPostRequestConfiguration|null $requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return Promise<KycCaseLinkDto|null>
     * @throws Exception
    */
    public function post(CreateKycCaseDto $body, ?CasosRequestBuilderPostRequestConfiguration $requestConfiguration = null): Promise {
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
        return $this->requestAdapter->sendAsync($requestInfo, [KycCaseLinkDto::class, 'createFromDiscriminatorValue'], $errorMappings);
    }

    /**
     * Lista os casos de KYC do ambiente da credencial, do mais recente ao mais antigo
     * @param CasosRequestBuilderGetRequestConfiguration|null $requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return RequestInformation
    */
    public function toGetRequestInformation(?CasosRequestBuilderGetRequestConfiguration $requestConfiguration = null): RequestInformation {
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
     * Sandbox ou produção pela habilitação ativa do produto do template no ambiente da credencial; sem ela ⇒ 404 RESOURCE_NOT_FOUND (o mesmo do produto inexistente).
     * @param CreateKycCaseDto $body The request body
     * @param CasosRequestBuilderPostRequestConfiguration|null $requestConfiguration Configuration for the request such as headers, query parameters, and middleware options.
     * @return RequestInformation
    */
    public function toPostRequestInformation(CreateKycCaseDto $body, ?CasosRequestBuilderPostRequestConfiguration $requestConfiguration = null): RequestInformation {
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
     * @return CasosRequestBuilder
    */
    public function withUrl(string $rawUrl): CasosRequestBuilder {
        return new CasosRequestBuilder($rawUrl, $this->requestAdapter);
    }

}
