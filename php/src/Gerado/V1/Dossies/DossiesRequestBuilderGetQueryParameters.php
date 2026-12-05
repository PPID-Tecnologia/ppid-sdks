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
     * @param string|null $idempotencyKey Chave de idempotência do envio, do próprio ator (não combina com `limit` nem `cursor`).
     * @param string|null $limit Itens por página (padrão e máximo configurados).
    */
    public function __construct(?string $cursor = null, ?string $idempotencyKey = null, ?string $limit = null) {
        $this->cursor = $cursor;
        $this->idempotencyKey = $idempotencyKey;
        $this->limit = $limit;
    }

}
