<?php

namespace Ppid\Sdk\Gerado\V1\Documentos;

use Microsoft\Kiota\Abstractions\BaseRequestConfiguration;
use Microsoft\Kiota\Abstractions\RequestOption;

/**
 * Configuration for the request such as headers, query parameters, and middleware options.
*/
class DocumentosRequestBuilderGetRequestConfiguration extends BaseRequestConfiguration 
{
    /**
     * @var DocumentosRequestBuilderGetQueryParameters|null $queryParameters Request query parameters
    */
    public ?DocumentosRequestBuilderGetQueryParameters $queryParameters = null;
    
    /**
     * Instantiates a new DocumentosRequestBuilderGetRequestConfiguration and sets the default values.
     * @param array<string, array<string>|string>|null $headers Request headers
     * @param array<RequestOption>|null $options Request options
     * @param DocumentosRequestBuilderGetQueryParameters|null $queryParameters Request query parameters
    */
    public function __construct(?array $headers = null, ?array $options = null, ?DocumentosRequestBuilderGetQueryParameters $queryParameters = null) {
        parent::__construct($headers ?? [], $options ?? []);
        $this->queryParameters = $queryParameters;
    }

    /**
     * Instantiates a new DocumentosRequestBuilderGetQueryParameters.
     * @param string|null $ate Admissão até (exclusivo); RFC 3339 com zona.
     * @param string|null $cursor `nextCursor` da página anterior (opaco).
     * @param string|null $de Admissão a partir de (inclusive); RFC 3339 com zona.
     * @param GetDesfechoQueryParameterType|null $desfecho Desfecho do documento (só existe na concluída).
     * @param GetEstadoQueryParameterType|null $estado 
     * @param float|null $limit 
     * @param GetTipoQueryParameterType|null $tipo 
     * @return DocumentosRequestBuilderGetQueryParameters
    */
    public static function createQueryParameters(?string $ate = null, ?string $cursor = null, ?string $de = null, ?GetDesfechoQueryParameterType $desfecho = null, ?GetEstadoQueryParameterType $estado = null, ?float $limit = null, ?GetTipoQueryParameterType $tipo = null): DocumentosRequestBuilderGetQueryParameters {
        return new DocumentosRequestBuilderGetQueryParameters($ate, $cursor, $de, $desfecho, $estado, $limit, $tipo);
    }

}
