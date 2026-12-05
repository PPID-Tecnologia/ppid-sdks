<?php

namespace Ppid\Sdk\Gerado\V1\Biometria\Operacoes;

use Microsoft\Kiota\Abstractions\BaseRequestConfiguration;
use Microsoft\Kiota\Abstractions\RequestOption;

/**
 * Configuration for the request such as headers, query parameters, and middleware options.
*/
class OperacoesRequestBuilderGetRequestConfiguration extends BaseRequestConfiguration 
{
    /**
     * @var OperacoesRequestBuilderGetQueryParameters|null $queryParameters Request query parameters
    */
    public ?OperacoesRequestBuilderGetQueryParameters $queryParameters = null;
    
    /**
     * Instantiates a new OperacoesRequestBuilderGetRequestConfiguration and sets the default values.
     * @param array<string, array<string>|string>|null $headers Request headers
     * @param array<RequestOption>|null $options Request options
     * @param OperacoesRequestBuilderGetQueryParameters|null $queryParameters Request query parameters
    */
    public function __construct(?array $headers = null, ?array $options = null, ?OperacoesRequestBuilderGetQueryParameters $queryParameters = null) {
        parent::__construct($headers ?? [], $options ?? []);
        $this->queryParameters = $queryParameters;
    }

    /**
     * Instantiates a new OperacoesRequestBuilderGetQueryParameters.
     * @param string|null $ate Admissão até (exclusivo); RFC 3339 com zona.
     * @param string|null $cursor `nextCursor` da página anterior (opaco).
     * @param string|null $de Admissão a partir de (inclusive); RFC 3339 com zona.
     * @param GetDecisaoQueryParameterType|null $decisao Desfecho do vocabulário do produto (com `produto`, o dele).
     * @param GetEstadoQueryParameterType|null $estado 
     * @param float|null $limit 
     * @param GetProdutoQueryParameterType|null $produto 
     * @return OperacoesRequestBuilderGetQueryParameters
    */
    public static function createQueryParameters(?string $ate = null, ?string $cursor = null, ?string $de = null, ?GetDecisaoQueryParameterType $decisao = null, ?GetEstadoQueryParameterType $estado = null, ?float $limit = null, ?GetProdutoQueryParameterType $produto = null): OperacoesRequestBuilderGetQueryParameters {
        return new OperacoesRequestBuilderGetQueryParameters($ate, $cursor, $de, $decisao, $estado, $limit, $produto);
    }

}
