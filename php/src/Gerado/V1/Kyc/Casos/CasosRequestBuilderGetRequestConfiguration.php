<?php

namespace Ppid\Sdk\Gerado\V1\Kyc\Casos;

use Microsoft\Kiota\Abstractions\BaseRequestConfiguration;
use Microsoft\Kiota\Abstractions\RequestOption;

/**
 * Configuration for the request such as headers, query parameters, and middleware options.
*/
class CasosRequestBuilderGetRequestConfiguration extends BaseRequestConfiguration 
{
    /**
     * @var CasosRequestBuilderGetQueryParameters|null $queryParameters Request query parameters
    */
    public ?CasosRequestBuilderGetQueryParameters $queryParameters = null;
    
    /**
     * Instantiates a new CasosRequestBuilderGetRequestConfiguration and sets the default values.
     * @param array<string, array<string>|string>|null $headers Request headers
     * @param array<RequestOption>|null $options Request options
     * @param CasosRequestBuilderGetQueryParameters|null $queryParameters Request query parameters
    */
    public function __construct(?array $headers = null, ?array $options = null, ?CasosRequestBuilderGetQueryParameters $queryParameters = null) {
        parent::__construct($headers ?? [], $options ?? []);
        $this->queryParameters = $queryParameters;
    }

    /**
     * Instantiates a new CasosRequestBuilderGetQueryParameters.
     * @param string|null $ate Admissão até (exclusivo); RFC 3339 com zona.
     * @param GetColetaQueryParameterType|null $coleta 
     * @param string|null $cpf CPF da pessoa informada na admissão (igualdade), com ou sem pontuação (`123.456.789-09` ou `12345678909`); exige dígitos verificadores válidos. Só filtra: a resposta nunca traz o CPF.
     * @param string|null $cursor `proximoCursor` da página anterior (opaco).
     * @param GetDecisaoQueryParameterType|null $decisao 
     * @param string|null $desde Admissão a partir de (inclusive); RFC 3339 com zona.
     * @param float|null $limite 
     * @param string|null $referenciaExterna Referência do Cliente informada na admissão (igualdade).
     * @return CasosRequestBuilderGetQueryParameters
    */
    public static function createQueryParameters(?string $ate = null, ?GetColetaQueryParameterType $coleta = null, ?string $cpf = null, ?string $cursor = null, ?GetDecisaoQueryParameterType $decisao = null, ?string $desde = null, ?float $limite = null, ?string $referenciaExterna = null): CasosRequestBuilderGetQueryParameters {
        return new CasosRequestBuilderGetQueryParameters($ate, $coleta, $cpf, $cursor, $decisao, $desde, $limite, $referenciaExterna);
    }

}
