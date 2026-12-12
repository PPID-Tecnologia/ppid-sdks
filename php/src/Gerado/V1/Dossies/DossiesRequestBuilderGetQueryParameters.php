<?php

namespace Ppid\Sdk\Gerado\V1\Dossies;

/**
 * Operações da empresa no ambiente da credencial, mais novas primeiro (ou só a da chave de idempotência do ator)
*/
class DossiesRequestBuilderGetQueryParameters 
{
    /**
     * @var string|null $cursor `nextCursor` da página anterior.
    */
    public ?string $cursor = null;
    
    /**
     * @var string|null $documento CPF (11 dígitos) ou CNPJ (14 posições) informado como entrada do dossiê (`cpf` ou `cnpj`), com ou sem pontuação; exige dígitos verificadores válidos. Só filtra: a resposta nunca traz o documento. Dossiê com o conteúdo já descartado (retenção) não aparece por este filtro. Não combina com `idempotencyKey`.
    */
    public ?string $documento = null;
    
    /**
     * @var string|null $idempotencyKey Chave de idempotência do envio, do próprio ator (não combina com `limit` nem `cursor`).
    */
    public ?string $idempotencyKey = null;
    
    /**
     * @var string|null $limit Itens por página (padrão e máximo configurados).
    */
    public ?string $limit = null;
    
    /**
     * Instantiates a new DossiesRequestBuilderGetQueryParameters and sets the default values.
     * @param string|null $cursor `nextCursor` da página anterior.
     * @param string|null $documento CPF (11 dígitos) ou CNPJ (14 posições) informado como entrada do dossiê (`cpf` ou `cnpj`), com ou sem pontuação; exige dígitos verificadores válidos. Só filtra: a resposta nunca traz o documento. Dossiê com o conteúdo já descartado (retenção) não aparece por este filtro. Não combina com `idempotencyKey`.
     * @param string|null $idempotencyKey Chave de idempotência do envio, do próprio ator (não combina com `limit` nem `cursor`).
     * @param string|null $limit Itens por página (padrão e máximo configurados).
    */
    public function __construct(?string $cursor = null, ?string $documento = null, ?string $idempotencyKey = null, ?string $limit = null) {
        $this->cursor = $cursor;
        $this->documento = $documento;
        $this->idempotencyKey = $idempotencyKey;
        $this->limit = $limit;
    }

}
