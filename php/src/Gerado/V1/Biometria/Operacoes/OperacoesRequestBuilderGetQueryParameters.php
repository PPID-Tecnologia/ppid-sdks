<?php

namespace Ppid\Sdk\Gerado\V1\Biometria\Operacoes;

/**
 * Lista as operações biométricas (Liveness e FaceMatch) do ambiente da credencial
*/
class OperacoesRequestBuilderGetQueryParameters 
{
    /**
     * @var string|null $ate Admissão até (exclusivo); RFC 3339 com zona.
    */
    public ?string $ate = null;
    
    /**
     * @var string|null $cursor `nextCursor` da página anterior (opaco).
    */
    public ?string $cursor = null;
    
    /**
     * @var string|null $de Admissão a partir de (inclusive); RFC 3339 com zona.
    */
    public ?string $de = null;
    
    /**
     * @var GetDecisaoQueryParameterType|null $decisao Desfecho do vocabulário do produto (com `produto`, o dele).
    */
    public ?GetDecisaoQueryParameterType $decisao = null;
    
    /**
     * @var GetEstadoQueryParameterType|null $estado 
    */
    public ?GetEstadoQueryParameterType $estado = null;
    
    /**
     * @var float|null $limit 
    */
    public ?float $limit = null;
    
    /**
     * @var GetProdutoQueryParameterType|null $produto 
    */
    public ?GetProdutoQueryParameterType $produto = null;
    
    /**
     * Instantiates a new OperacoesRequestBuilderGetQueryParameters and sets the default values.
     * @param string|null $ate Admissão até (exclusivo); RFC 3339 com zona.
     * @param string|null $cursor `nextCursor` da página anterior (opaco).
     * @param string|null $de Admissão a partir de (inclusive); RFC 3339 com zona.
     * @param GetDecisaoQueryParameterType|null $decisao Desfecho do vocabulário do produto (com `produto`, o dele).
     * @param GetEstadoQueryParameterType|null $estado 
     * @param float|null $limit 
     * @param GetProdutoQueryParameterType|null $produto 
    */
    public function __construct(?string $ate = null, ?string $cursor = null, ?string $de = null, ?GetDecisaoQueryParameterType $decisao = null, ?GetEstadoQueryParameterType $estado = null, ?float $limit = null, ?GetProdutoQueryParameterType $produto = null) {
        $this->ate = $ate;
        $this->cursor = $cursor;
        $this->de = $de;
        $this->decisao = $decisao;
        $this->estado = $estado;
        $this->limit = $limit;
        $this->produto = $produto;
    }

}
