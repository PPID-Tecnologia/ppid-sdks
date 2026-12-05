<?php

namespace Ppid\Sdk\Gerado\V1\Documentos\Item;

use Microsoft\Kiota\Abstractions\BaseRequestConfiguration;
use Microsoft\Kiota\Abstractions\RequestOption;

/**
 * Configuration for the request such as headers, query parameters, and middleware options.
*/
class DocumentosItemRequestBuilderGetRequestConfiguration extends BaseRequestConfiguration 
{
    /**
     * @var DocumentosItemRequestBuilderGetQueryParameters|null $queryParameters Request query parameters
    */
    public ?DocumentosItemRequestBuilderGetQueryParameters $queryParameters = null;
    
    /**
     * Instantiates a new DocumentosItemRequestBuilderGetRequestConfiguration and sets the default values.
     * @param array<string, array<string>|string>|null $headers Request headers
     * @param array<RequestOption>|null $options Request options
     * @param DocumentosItemRequestBuilderGetQueryParameters|null $queryParameters Request query parameters
    */
    public function __construct(?array $headers = null, ?array $options = null, ?DocumentosItemRequestBuilderGetQueryParameters $queryParameters = null) {
        parent::__construct($headers ?? [], $options ?? []);
        $this->queryParameters = $queryParameters;
    }

    /**
     * Instantiates a new DocumentosItemRequestBuilderGetQueryParameters.
     * @param GetIncluirDiagnosticoQueryParameterType|null $incluirDiagnostico Devolve o diagnóstico gravado; só em sandbox (em produção ⇒ 400).
     * @param GetIncluirImagensQueryParameterType|null $incluirImagens Devolve as imagens do documento por URL assinada (exige também `evidencia_documento:ler`).
     * @return DocumentosItemRequestBuilderGetQueryParameters
    */
    public static function createQueryParameters(?GetIncluirDiagnosticoQueryParameterType $incluirDiagnostico = null, ?GetIncluirImagensQueryParameterType $incluirImagens = null): DocumentosItemRequestBuilderGetQueryParameters {
        return new DocumentosItemRequestBuilderGetQueryParameters($incluirDiagnostico, $incluirImagens);
    }

}
