<?php

declare(strict_types=1);

namespace Ppid\Sdk;

/** Erro de validação de um campo (`errors[]` do `problem+json`). Só esses três campos, só texto. */
final readonly class ErroCampo implements \JsonSerializable
{
    public function __construct(
        /** JSON Pointer do campo no corpo enviado (ex.: `/inputs/cpf`), ou `null`. */
        public ?string $pointer,
        /** Código estável do erro do campo, ou `null`. */
        public ?string $code,
        public ?string $detail,
    ) {
    }

    /** @return array{pointer: ?string, code: ?string, detail: ?string} */
    public function jsonSerialize(): array
    {
        return ['pointer' => $this->pointer, 'code' => $this->code, 'detail' => $this->detail];
    }
}
