<?php

namespace Ppid\Sdk\Gerado\V1;

use Microsoft\Kiota\Abstractions\BaseRequestBuilder;
use Microsoft\Kiota\Abstractions\RequestAdapter;
use Ppid\Sdk\Gerado\V1\Biometria\BiometriaRequestBuilder;
use Ppid\Sdk\Gerado\V1\Documentos\DocumentosRequestBuilder;
use Ppid\Sdk\Gerado\V1\Documentoscopia\DocumentoscopiaRequestBuilder;
use Ppid\Sdk\Gerado\V1\DossieResultados\DossieResultadosRequestBuilder;
use Ppid\Sdk\Gerado\V1\Dossies\DossiesRequestBuilder;
use Ppid\Sdk\Gerado\V1\Facematch\FacematchRequestBuilder;
use Ppid\Sdk\Gerado\V1\Kyc\KycRequestBuilder;
use Ppid\Sdk\Gerado\V1\Liveness\LivenessRequestBuilder;
use Ppid\Sdk\Gerado\V1\LivenessPassiva\LivenessPassivaRequestBuilder;
use Ppid\Sdk\Gerado\V1\Products\ProductsRequestBuilder;
use Ppid\Sdk\Gerado\V1\Whoami\WhoamiRequestBuilder;

/**
 * Builds and executes requests for operations under /v1
*/
class V1RequestBuilder extends BaseRequestBuilder 
{
    /**
     * The biometria property
    */
    public function biometria(): BiometriaRequestBuilder {
        return new BiometriaRequestBuilder($this->pathParameters, $this->requestAdapter);
    }
    
    /**
     * The documentos property
    */
    public function documentos(): DocumentosRequestBuilder {
        return new DocumentosRequestBuilder($this->pathParameters, $this->requestAdapter);
    }
    
    /**
     * The documentoscopia property
    */
    public function documentoscopia(): DocumentoscopiaRequestBuilder {
        return new DocumentoscopiaRequestBuilder($this->pathParameters, $this->requestAdapter);
    }
    
    /**
     * The dossieResultados property
    */
    public function dossieResultados(): DossieResultadosRequestBuilder {
        return new DossieResultadosRequestBuilder($this->pathParameters, $this->requestAdapter);
    }
    
    /**
     * The dossies property
    */
    public function dossies(): DossiesRequestBuilder {
        return new DossiesRequestBuilder($this->pathParameters, $this->requestAdapter);
    }
    
    /**
     * The facematch property
    */
    public function facematch(): FacematchRequestBuilder {
        return new FacematchRequestBuilder($this->pathParameters, $this->requestAdapter);
    }
    
    /**
     * The kyc property
    */
    public function kyc(): KycRequestBuilder {
        return new KycRequestBuilder($this->pathParameters, $this->requestAdapter);
    }
    
    /**
     * The liveness property
    */
    public function liveness(): LivenessRequestBuilder {
        return new LivenessRequestBuilder($this->pathParameters, $this->requestAdapter);
    }
    
    /**
     * The livenessPassiva property
    */
    public function livenessPassiva(): LivenessPassivaRequestBuilder {
        return new LivenessPassivaRequestBuilder($this->pathParameters, $this->requestAdapter);
    }
    
    /**
     * The products property
    */
    public function products(): ProductsRequestBuilder {
        return new ProductsRequestBuilder($this->pathParameters, $this->requestAdapter);
    }
    
    /**
     * The whoami property
    */
    public function whoami(): WhoamiRequestBuilder {
        return new WhoamiRequestBuilder($this->pathParameters, $this->requestAdapter);
    }
    
    /**
     * Instantiates a new V1RequestBuilder and sets the default values.
     * @param array<string, mixed>|string $pathParametersOrRawUrl Path parameters for the request or a String representing the raw URL.
     * @param RequestAdapter $requestAdapter The request adapter to use to execute the requests.
    */
    public function __construct($pathParametersOrRawUrl, RequestAdapter $requestAdapter) {
        parent::__construct($requestAdapter, [], '{+baseurl}/v1');
        if (is_array($pathParametersOrRawUrl)) {
            $this->pathParameters = $pathParametersOrRawUrl;
        } else {
            $this->pathParameters = ['request-raw-url' => $pathParametersOrRawUrl];
        }
    }

}
