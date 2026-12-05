<?php

declare(strict_types=1);

namespace Ppid\Sdk\Produtos;

use Ppid\Sdk\PpidError;

/**
 * Imagem de entrada (JPEG, PNG ou WebP). Em PHP bytes e texto são ambos `string`, então a origem é explícita:
 * {@see deBytes()} para o conteúdo do arquivo e {@see deBase64()} para texto já em base64 (comum ou URL-safe, com ou
 * sem preenchimento, aceita o prefixo `data:...;base64,`). Nas fachadas, uma `string` solta é lida como base64.
 *
 * O contrato descreve as imagens como base64 (`format: byte`); o SDK envia sempre base64 comum. Entrada inválida
 * falha aqui, antes de qualquer chamada de rede ({@see PpidError} `IMAGEM_INVALIDA`). `var_dump`/`print_r` mostram só o
 * tamanho.
 */
final class Imagem
{
    private function __construct(private readonly string $bytes)
    {
    }

    /** Imagem a partir dos bytes (ex.: `file_get_contents('selfie.jpg')`). `$campo` só aparece na mensagem de erro. */
    public static function deBytes(string $bytes, string $campo = 'imagem'): self
    {
        if ($bytes === '') {
            throw self::invalida($campo, 'está vazio');
        }
        return new self($bytes);
    }

    /** Imagem a partir de texto base64 (ou data URL). */
    public static function deBase64(string $texto, string $campo = 'imagem'): self
    {
        $limpo = (string) preg_replace('/\s+/', '', (string) preg_replace('/^data:[^,]*;base64,/i', '', $texto, 1));
        if ($limpo === '' || preg_match('/^[A-Za-z0-9+\/_-]+={0,2}$/D', $limpo) !== 1) {
            throw self::invalida($campo, 'não é texto base64 (para os bytes do arquivo, use Imagem::deBytes())');
        }
        $padrao = rtrim(strtr($limpo, '-_', '+/'), '=');
        if (strlen($padrao) % 4 === 1) {
            throw self::invalida($campo, 'não é texto base64 (para os bytes do arquivo, use Imagem::deBytes())');
        }
        $bytes = base64_decode(str_pad($padrao, (int) (ceil(strlen($padrao) / 4) * 4), '='), true);
        if ($bytes === false || $bytes === '') {
            throw self::invalida($campo, 'não é texto base64 (para os bytes do arquivo, use Imagem::deBytes())');
        }
        return new self($bytes);
    }

    /** `Imagem` como veio, ou `string` lida como base64. */
    public static function de(self|string $imagem, string $campo): self
    {
        return $imagem instanceof self ? $imagem : self::deBase64($imagem, $campo);
    }

    /** Os bytes da imagem. */
    public function bytes(): string
    {
        return $this->bytes;
    }

    /** A imagem em base64 comum, com preenchimento (como vai no corpo da API). */
    public function base64(): string
    {
        return base64_encode($this->bytes);
    }

    public function tamanho(): int
    {
        return strlen($this->bytes);
    }

    private static function invalida(string $campo, string $motivo): PpidError
    {
        return new PpidError(0, 'IMAGEM_INVALIDA', 'Imagem inválida', "O campo $campo $motivo.", false);
    }

    /** @return array{tamanho: int} */
    public function __debugInfo(): array
    {
        return ['tamanho' => $this->tamanho()];
    }
}
