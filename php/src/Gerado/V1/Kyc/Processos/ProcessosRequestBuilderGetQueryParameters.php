<?php

namespace Ppid\Sdk\Gerado\V1\Kyc\Processos;

/**
 * Processos da empresa no ambiente da credencial, mais novos primeiro, por cursor
*/
class ProcessosRequestBuilderGetQueryParameters 
{
    /**
     * @var string|null $cursor `nextCursor` da página anterior.
    */
    public ?string $cursor = null;
    
    /**
     * @var GetEstadoQueryParameterType|null $estado Só os processos neste estado.
    */
    public ?GetEstadoQueryParameterType $estado = null;
    
    /**
     * @var string|null $limit Itens por página (padrão e máximo configurados).
    */
    public ?string $limit = null;
    
    /**
     * Instantiates a new ProcessosRequestBuilderGetQueryParameters and sets the default values.
     * @param string|null $cursor `nextCursor` da página anterior.
     * @param GetEstadoQueryParameterType|null $estado Só os processos neste estado.
     * @param string|null $limit Itens por página (padrão e máximo configurados).
    */
    public function __construct(?string $cursor = null, ?GetEstadoQueryParameterType $estado = null, ?string $limit = null) {
        $this->cursor = $cursor;
        $this->estado = $estado;
        $this->limit = $limit;
    }

}
