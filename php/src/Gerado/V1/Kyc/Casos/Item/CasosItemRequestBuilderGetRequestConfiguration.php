<?php

namespace Ppid\Sdk\Gerado\V1\Kyc\Casos\Item;

use Microsoft\Kiota\Abstractions\BaseRequestConfiguration;
use Microsoft\Kiota\Abstractions\RequestOption;

/**
 * Configuration for the request such as headers, query parameters, and middleware options.
*/
class CasosItemRequestBuilderGetRequestConfiguration extends BaseRequestConfiguration 
{
    /**
     * @var CasosItemRequestBuilderGetQueryParameters|null $queryParameters Request query parameters
    */
    public ?CasosItemRequestBuilderGetQueryParameters $queryParameters = null;
    
    /**
     * Instantiates a new CasosItemRequestBuilderGetRequestConfiguration and sets the default values.
     * @param array<string, array<string>|string>|null $headers Request headers
     * @param array<RequestOption>|null $options Request options
     * @param CasosItemRequestBuilderGetQueryParameters|null $queryParameters Request query parameters
    */
    public function __construct(?array $headers = null, ?array $options = null, ?CasosItemRequestBuilderGetQueryParameters $queryParameters = null) {
        parent::__construct($headers ?? [], $options ?? []);
        $this->queryParameters = $queryParameters;
    }

    /**
     * Instantiates a new CasosItemRequestBuilderGetQueryParameters.
     * @param GetEvidenciasQueryParameterType|null $evidencias Sob demanda: `documento` (exige `evidencia_documento:ler`) devolve as imagens por URL assinada e os dados extraídos do documento; `biometria` (exige `evidencia_biometrica:ler`) a auditoria da Liveness com os quadros-chave.
     * @return CasosItemRequestBuilderGetQueryParameters
    */
    public static function createQueryParameters(?GetEvidenciasQueryParameterType $evidencias = null): CasosItemRequestBuilderGetQueryParameters {
        return new CasosItemRequestBuilderGetQueryParameters($evidencias);
    }

}
