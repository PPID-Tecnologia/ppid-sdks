<?php

namespace Ppid\Sdk\Gerado\V1\Documentos\Item;

/**
 * Resultado de um documento; com `incluirImagens`, as imagens por URL assinada
*/
class DocumentosItemRequestBuilderGetQueryParameters 
{
    /**
     * @var GetIncluirDiagnosticoQueryParameterType|null $incluirDiagnostico Devolve o diagnóstico gravado; só em sandbox (em produção ⇒ 400).
    */
    public ?GetIncluirDiagnosticoQueryParameterType $incluirDiagnostico = null;
    
    /**
     * @var GetIncluirImagensQueryParameterType|null $incluirImagens Devolve as imagens do documento por URL assinada (exige também `evidencia_documento:ler`).
    */
    public ?GetIncluirImagensQueryParameterType $incluirImagens = null;
    
    /**
     * Instantiates a new DocumentosItemRequestBuilderGetQueryParameters and sets the default values.
     * @param GetIncluirDiagnosticoQueryParameterType|null $incluirDiagnostico Devolve o diagnóstico gravado; só em sandbox (em produção ⇒ 400).
     * @param GetIncluirImagensQueryParameterType|null $incluirImagens Devolve as imagens do documento por URL assinada (exige também `evidencia_documento:ler`).
    */
    public function __construct(?GetIncluirDiagnosticoQueryParameterType $incluirDiagnostico = null, ?GetIncluirImagensQueryParameterType $incluirImagens = null) {
        $this->incluirDiagnostico = $incluirDiagnostico;
        $this->incluirImagens = $incluirImagens;
    }

}
