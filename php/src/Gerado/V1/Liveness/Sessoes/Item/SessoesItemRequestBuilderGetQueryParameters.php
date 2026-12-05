<?php

namespace Ppid\Sdk\Gerado\V1\Liveness\Sessoes\Item;

/**
 * Resultado de uma Liveness; com `incluirEvidencias`, os quadros-chave por URL assinada
*/
class SessoesItemRequestBuilderGetQueryParameters 
{
    /**
     * @var GetIncluirEvidenciasQueryParameterType|null $incluirEvidencias Devolve URLs assinadas dos quadros-chave (exige também `evidencia_biometrica:ler`).
    */
    public ?GetIncluirEvidenciasQueryParameterType $incluirEvidencias = null;
    
    /**
     * Instantiates a new SessoesItemRequestBuilderGetQueryParameters and sets the default values.
     * @param GetIncluirEvidenciasQueryParameterType|null $incluirEvidencias Devolve URLs assinadas dos quadros-chave (exige também `evidencia_biometrica:ler`).
    */
    public function __construct(?GetIncluirEvidenciasQueryParameterType $incluirEvidencias = null) {
        $this->incluirEvidencias = $incluirEvidencias;
    }

}
