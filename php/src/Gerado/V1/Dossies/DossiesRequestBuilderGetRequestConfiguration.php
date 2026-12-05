<?php

namespace Ppid\Sdk\Gerado\V1\Dossies;

use Microsoft\Kiota\Abstractions\BaseRequestConfiguration;
use Microsoft\Kiota\Abstractions\RequestOption;

/**
 * Configuration for the request such as headers, query parameters, and middleware options.
*/
class DossiesRequestBuilderGetRequestConfiguration extends BaseRequestConfiguration 
{
    /**
     * @var DossiesRequestBuilderGetQueryParameters|null $queryParameters Request query parameters
    */
    public ?DossiesRequestBuilderGetQueryParameters $queryParameters = null;
    
    /**
     * Instantiates a new DossiesRequestBuilderGetRequestConfiguration and sets the default values.
     * @param array<string, array<string>|string>|null $headers Request headers
     * @param array<RequestOption>|null $options Request options
     * @param DossiesRequestBuilderGetQueryParameters|null $queryParameters Request query parameters
    */
    public function __construct(?array $headers = null, ?array $options = null, ?DossiesRequestBuilderGetQueryParameters $queryParameters = null) {
        parent::__construct($headers ?? [], $options ?? []);
        $this->queryParameters = $queryParameters;
    }

    /**
     * Instantiates a new DossiesRequestBuilderGetQueryParameters.
     * @param string|null $cursor `nextCursor` da página anterior.
     * @param string|null $idempotencyKey Chave de idempotência do envio, do próprio ator (não combina com `limit` nem `cursor`).
     * @param string|null $limit Itens por página (padrão e máximo configurados).
     * @return DossiesRequestBuilderGetQueryParameters
    */
    public static function createQueryParameters(?string $cursor = null, ?string $idempotencyKey = null, ?string $limit = null): DossiesRequestBuilderGetQueryParameters {
        return new DossiesRequestBuilderGetQueryParameters($cursor, $idempotencyKey, $limit);
    }

}
