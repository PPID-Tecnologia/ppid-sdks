<?php

namespace Ppid\Sdk\Gerado\V1\Facematch\Item;

/**
 * Resultado de um FaceMatch; com `incluirEvidencias`, as imagens por URL assinada
*/
class FacematchItemRequestBuilderGetQueryParameters 
{
    /**
     * @var GetIncluirEvidenciasQueryParameterType|null $incluirEvidencias Devolve URLs assinadas das imagens (exige também `evidencia_biometrica:ler`).
    */
    public ?GetIncluirEvidenciasQueryParameterType $incluirEvidencias = null;
    
    /**
     * Instantiates a new FacematchItemRequestBuilderGetQueryParameters and sets the default values.
     * @param GetIncluirEvidenciasQueryParameterType|null $incluirEvidencias Devolve URLs assinadas das imagens (exige também `evidencia_biometrica:ler`).
    */
    public function __construct(?GetIncluirEvidenciasQueryParameterType $incluirEvidencias = null) {
        $this->incluirEvidencias = $incluirEvidencias;
    }

}
