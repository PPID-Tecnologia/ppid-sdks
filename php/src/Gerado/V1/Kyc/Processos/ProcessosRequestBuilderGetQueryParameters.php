<?php

namespace Ppid\Sdk\Gerado\V1\Kyc\Processos;

/**
 * Processos da empresa no ambiente da credencial, mais novos primeiro, por cursor
*/
class ProcessosRequestBuilderGetQueryParameters 
{
    /**
     * @var string|null $cpf CPF da pessoa de alguma posição (igualdade), com ou sem pontuação (`123.456.789-09` ou `12345678909`); exige dígitos verificadores válidos. Casa pelo digest gravado na posição; só filtra, a resposta nunca traz o CPF. Processo concluído já teve o digest descartado e não aparece por este filtro.
    */
    public ?string $cpf = null;
    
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
     * @param string|null $cpf CPF da pessoa de alguma posição (igualdade), com ou sem pontuação (`123.456.789-09` ou `12345678909`); exige dígitos verificadores válidos. Casa pelo digest gravado na posição; só filtra, a resposta nunca traz o CPF. Processo concluído já teve o digest descartado e não aparece por este filtro.
     * @param string|null $cursor `nextCursor` da página anterior.
     * @param GetEstadoQueryParameterType|null $estado Só os processos neste estado.
     * @param string|null $limit Itens por página (padrão e máximo configurados).
    */
    public function __construct(?string $cpf = null, ?string $cursor = null, ?GetEstadoQueryParameterType $estado = null, ?string $limit = null) {
        $this->cpf = $cpf;
        $this->cursor = $cursor;
        $this->estado = $estado;
        $this->limit = $limit;
    }

}
