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
     * @param string|null $cpf CPF da pessoa de alguma posição (igualdade), com ou sem pontuação (`123.456.789-09` ou `12345678909`); exige dígitos verificadores válidos. Casa pelo digest gravado na posição; só filtra, a resposta nunca traz o CPF. Processo concluído já teve o digest descartado e não aparece por este filtro.
     * @param string|null $cursor `nextCursor` da página anterior.
     * @param GetEstadoQueryParameterType|null $estado Só os processos neste estado.
     * @param string|null $limit Itens por página (padrão e máximo configurados).
     * @return ProcessosRequestBuilderGetQueryParameters
    */
    public static function createQueryParameters(?string $cpf = null, ?string $cursor = null, ?GetEstadoQueryParameterType $estado = null, ?string $limit = null): ProcessosRequestBuilderGetQueryParameters {
        return new ProcessosRequestBuilderGetQueryParameters($cpf, $cursor, $estado, $limit);
    }

}
