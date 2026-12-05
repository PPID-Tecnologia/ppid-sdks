<?php

namespace Ppid\Sdk\Gerado\V1\Kyc\Processos;

use Microsoft\Kiota\Abstractions\BaseRequestConfiguration;
use Microsoft\Kiota\Abstractions\RequestOption;

/**
 * Configuration for the request such as headers, query parameters, and middleware options.
*/
class ProcessosRequestBuilderGetRequestConfiguration extends BaseRequestConfiguration 
{
    /**
     * @var ProcessosRequestBuilderGetQueryParameters|null $queryParameters Request query parameters
    */
    public ?ProcessosRequestBuilderGetQueryParameters $queryParameters = null;
    
    /**
     * Instantiates a new ProcessosRequestBuilderGetRequestConfiguration and sets the default values.
     * @param array<string, array<string>|string>|null $headers Request headers
     * @param array<RequestOption>|null $options Request options
     * @param ProcessosRequestBuilderGetQueryParameters|null $queryParameters Request query parameters
    */
    public function __construct(?array $headers = null, ?array $options = null, ?ProcessosRequestBuilderGetQueryParameters $queryParameters = null) {
        parent::__construct($headers ?? [], $options ?? []);
        $this->queryParameters = $queryParameters;
    }

    /**
     * Instantiates a new ProcessosRequestBuilderGetQueryParameters.
     * @param string|null $cursor `nextCursor` da página anterior.
     * @param GetEstadoQueryParameterType|null $estado Só os processos neste estado.
     * @param string|null $limit Itens por página (padrão e máximo configurados).
     * @return ProcessosRequestBuilderGetQueryParameters
    */
    public static function createQueryParameters(?string $cursor = null, ?GetEstadoQueryParameterType $estado = null, ?string $limit = null): ProcessosRequestBuilderGetQueryParameters {
        return new ProcessosRequestBuilderGetQueryParameters($cursor, $estado, $limit);
    }

}
