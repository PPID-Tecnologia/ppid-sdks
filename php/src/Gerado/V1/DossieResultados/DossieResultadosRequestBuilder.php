<?php

namespace Ppid\Sdk\Gerado\V1\DossieResultados;

use Microsoft\Kiota\Abstractions\BaseRequestBuilder;
use Microsoft\Kiota\Abstractions\RequestAdapter;
use Ppid\Sdk\Gerado\V1\DossieResultados\Item\WithDosItemRequestBuilder;

/**
 * Builds and executes requests for operations under /v1/dossie-resultados
*/
class DossieResultadosRequestBuilder extends BaseRequestBuilder 
{
    /**
     * Gets an item from the Ppid/Sdk/Gerado.v1.dossieResultados.item collection
     * @param string $dos Operação de dossiê (`dos_`)
     * @return WithDosItemRequestBuilder
    */
    public function byDos(string $dos): WithDosItemRequestBuilder {
        $urlTplParams = $this->pathParameters;
        $urlTplParams['dos'] = $dos;
        return new WithDosItemRequestBuilder($urlTplParams, $this->requestAdapter);
    }

    /**
     * Instantiates a new DossieResultadosRequestBuilder and sets the default values.
     * @param array<string, mixed>|string $pathParametersOrRawUrl Path parameters for the request or a String representing the raw URL.
     * @param RequestAdapter $requestAdapter The request adapter to use to execute the requests.
    */
    public function __construct($pathParametersOrRawUrl, RequestAdapter $requestAdapter) {
        parent::__construct($requestAdapter, [], '{+baseurl}/v1/dossie-resultados');
        if (is_array($pathParametersOrRawUrl)) {
            $this->pathParameters = $pathParametersOrRawUrl;
        } else {
            $this->pathParameters = ['request-raw-url' => $pathParametersOrRawUrl];
        }
    }

}
