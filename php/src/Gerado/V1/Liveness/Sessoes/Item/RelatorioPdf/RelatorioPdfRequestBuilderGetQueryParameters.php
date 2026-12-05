<?php

namespace Ppid\Sdk\Gerado\V1\Liveness\Sessoes\Item\RelatorioPdf;

/**
 * Relatório PDF de uma Liveness; com `incluirEvidencias`, as imagens das evidências disponíveis
*/
class RelatorioPdfRequestBuilderGetQueryParameters 
{
    /**
     * @var GetIncluirEvidenciasQueryParameterType|null $incluirEvidencias Embute as imagens das evidências disponíveis (exige também `evidencia_biometrica:ler`).
    */
    public ?GetIncluirEvidenciasQueryParameterType $incluirEvidencias = null;
    
    /**
     * Instantiates a new RelatorioPdfRequestBuilderGetQueryParameters and sets the default values.
     * @param GetIncluirEvidenciasQueryParameterType|null $incluirEvidencias Embute as imagens das evidências disponíveis (exige também `evidencia_biometrica:ler`).
    */
    public function __construct(?GetIncluirEvidenciasQueryParameterType $incluirEvidencias = null) {
        $this->incluirEvidencias = $incluirEvidencias;
    }

}
