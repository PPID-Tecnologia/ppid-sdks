<?php

declare(strict_types=1);

namespace Ppid\Sdk\Nucleo;

use Ppid\Sdk\PpidError;

/** Leitura da chave de API: `<sbx|live>_key_<id 26 Crockford>_<segredo 52>_<crc 7>` (Crockford minúsculo, sem i, l, o, u). */
final class Chave
{
    private const ALFABETO = '0123456789abcdefghjkmnpqrstvwxyz';
    private const FORMA = '/^(sbx|live)_key_([0-9a-hjkmnp-tv-z]{26})_([0-9a-hjkmnp-tv-z]{52})_([0-9a-hjkmnp-tv-z]{7})$/D';

    /**
     * Confere a forma e o CRC da chave e devolve o `client_id` (`apk_<id>`) e o ambiente (`sandbox` ou `producao`).
     * Chave malformada ⇒ `PpidError` com código `CHAVE_INVALIDA`; a mensagem nunca traz o texto da chave.
     *
     * @return array{clientId: string, ambiente: string}
     */
    public static function ler(#[\SensitiveParameter] string $texto): array
    {
        if (strlen($texto) > 120 || preg_match(self::FORMA, $texto, $m) !== 1) {
            throw self::invalida();
        }
        $cabeca = substr($texto, 0, -8);
        if (self::crockford(crc32($cabeca), 7) !== $m[4]) {
            throw self::invalida();
        }
        return ['clientId' => "apk_{$m[2]}", 'ambiente' => $m[1] === 'sbx' ? 'sandbox' : 'producao'];
    }

    private static function crockford(int $valor, int $tamanho): string
    {
        $texto = '';
        for ($i = 0; $i < $tamanho; $i += 1) {
            $texto = self::ALFABETO[$valor % 32] . $texto;
            $valor = intdiv($valor, 32);
        }
        return $texto;
    }

    private static function invalida(): PpidError
    {
        return new PpidError(
            status: 0,
            code: 'CHAVE_INVALIDA',
            title: 'Chave de API inválida',
            detail: 'A chave não tem a forma esperada (sbx_key_… ou live_key_…). Confira se foi copiada por inteiro.',
            retryable: false,
        );
    }
}
