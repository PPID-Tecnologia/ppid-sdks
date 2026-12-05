<?php

namespace Ppid\Sdk\Gerado\V1\Documentos;

/**
 * Lista os documentos do ambiente da credencial, do mais recente ao mais antigo
*/
class DocumentosRequestBuilderGetQueryParameters 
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
     * @var GetDesfechoQueryParameterType|null $desfecho Desfecho do documento (só existe na concluída).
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
     * @var GetTipoQueryParameterType|null $tipo 
    */
    public ?GetTipoQueryParameterType $tipo = null;
    
    /**
     * Instantiates a new DocumentosRequestBuilderGetQueryParameters and sets the default values.
     * @param string|null $ate Admissão até (exclusivo); RFC 3339 com zona.
     * @param string|null $cursor `nextCursor` da página anterior (opaco).
     * @param string|null $de Admissão a partir de (inclusive); RFC 3339 com zona.
     * @param GetDesfechoQueryParameterType|null $desfecho Desfecho do documento (só existe na concluída).
     * @param GetEstadoQueryParameterType|null $estado 
     * @param float|null $limit 
     * @param GetTipoQueryParameterType|null $tipo 
    */
    public function __construct(?string $ate = null, ?string $cursor = null, ?string $de = null, ?GetDesfechoQueryParameterType $desfecho = null, ?GetEstadoQueryParameterType $estado = null, ?float $limit = null, ?GetTipoQueryParameterType $tipo = null) {
        $this->ate = $ate;
        $this->cursor = $cursor;
        $this->de = $de;
        $this->desfecho = $desfecho;
        $this->estado = $estado;
        $this->limit = $limit;
        $this->tipo = $tipo;
    }

}
