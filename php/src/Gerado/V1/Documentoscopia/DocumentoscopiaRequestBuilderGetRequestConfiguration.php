<?php

namespace Ppid\Sdk\Gerado\V1\Documentoscopia;

use Microsoft\Kiota\Abstractions\BaseRequestConfiguration;
use Microsoft\Kiota\Abstractions\RequestOption;

/**
 * Configuration for the request such as headers, query parameters, and middleware options.
*/
class DocumentoscopiaRequestBuilderGetRequestConfiguration extends BaseRequestConfiguration 
{
    /**
     * @var DocumentoscopiaRequestBuilderGetQueryParameters|null $queryParameters Request query parameters
    */
    public ?DocumentoscopiaRequestBuilderGetQueryParameters $queryParameters = null;
    
    /**
     * Instantiates a new DocumentoscopiaRequestBuilderGetRequestConfiguration and sets the default values.
     * @param array<string, array<string>|string>|null $headers Request headers
     * @param array<RequestOption>|null $options Request options
     * @param DocumentoscopiaRequestBuilderGetQueryParameters|null $queryParameters Request query parameters
    */
    public function __construct(?array $headers = null, ?array $options = null, ?DocumentoscopiaRequestBuilderGetQueryParameters $queryParameters = null) {
        parent::__construct($headers ?? [], $options ?? []);
        $this->queryParameters = $queryParameters;
    }

    /**
     * Instantiates a new DocumentoscopiaRequestBuilderGetQueryParameters.
     * @param string|null $cursor `nextCursor` da página anterior (opaco).
     * @param GetDesfechoQueryParameterType|null $desfecho Desfecho (só existe na concluída).
     * @param GetEstadoQueryParameterType|null $estado 
     * @param float|null $limit 
     * @return DocumentoscopiaRequestBuilderGetQueryParameters
    */
    public static function createQueryParameters(?string $cursor = null, ?GetDesfechoQueryParameterType $desfecho = null, ?GetEstadoQueryParameterType $estado = null, ?float $limit = null): DocumentoscopiaRequestBuilderGetQueryParameters {
        return new DocumentoscopiaRequestBuilderGetQueryParameters($cursor, $desfecho, $estado, $limit);
    }

}
