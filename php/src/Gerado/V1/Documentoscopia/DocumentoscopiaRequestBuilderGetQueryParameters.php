<?php

namespace Ppid\Sdk\Gerado\V1\Documentoscopia;

/**
 * Lista as documentoscopias do ambiente da credencial, da mais recente à mais antiga
*/
class DocumentoscopiaRequestBuilderGetQueryParameters 
{
    /**
     * @var string|null $cursor `nextCursor` da página anterior (opaco).
    */
    public ?string $cursor = null;
    
    /**
     * @var GetDesfechoQueryParameterType|null $desfecho Desfecho (só existe na concluída).
    */
    public ?GetDesfechoQueryParameterType $desfecho = null;
    
    /**
     * @var GetEstadoQueryParameterType|null $estado 
    */
    public ?GetEstadoQueryParameterType $estado = null;
    
    /**
     * @var float|null $limit 
    */
    public ?float $limit = null;
    
    /**
     * Instantiates a new DocumentoscopiaRequestBuilderGetQueryParameters and sets the default values.
     * @param string|null $cursor `nextCursor` da página anterior (opaco).
     * @param GetDesfechoQueryParameterType|null $desfecho Desfecho (só existe na concluída).
     * @param GetEstadoQueryParameterType|null $estado 
     * @param float|null $limit 
    */
    public function __construct(?string $cursor = null, ?GetDesfechoQueryParameterType $desfecho = null, ?GetEstadoQueryParameterType $estado = null, ?float $limit = null) {
        $this->cursor = $cursor;
        $this->desfecho = $desfecho;
        $this->estado = $estado;
        $this->limit = $limit;
    }

}
