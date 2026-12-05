<?php

declare(strict_types=1);

namespace Ppid\Sdk\Testes\Ensaio;

/** Chaves de API sintéticas, válidas na forma e no CRC32. */
final class Chaves
{
    private const CROCKFORD = '0123456789abcdefghjkmnpqrstvwxyz';

    /** Codifica os bytes (big-endian) em `$tamanho` caracteres Crockford (os 5 bits menos significativos por vez). */
    private static function codificar(string $bytes, int $tamanho): string
    {
        $bits = '';
        foreach (str_split($bytes) as $b) {
            $bits .= str_pad(decbin(ord($b)), 8, '0', STR_PAD_LEFT);
        }
        $bits = str_pad($bits, $tamanho * 5, '0', STR_PAD_LEFT);
        $bits = substr($bits, -$tamanho * 5);
        $texto = '';
        foreach (str_split($bits, 5) as $grupo) {
            $texto .= self::CROCKFORD[bindec($grupo)];
        }
        return $texto;
    }

    /** @return array{chave: string, clientId: string, segredo: string} */
    public static function gerar(string $ambiente = 'sandbox'): array
    {
        $id = self::codificar(random_bytes(16), 26);
        $segredo = self::codificar(hash('sha256', random_bytes(32), true), 52);
        $cabeca = ($ambiente === 'sandbox' ? 'sbx' : 'live') . "_key_{$id}_{$segredo}";
        $crc = self::codificar(pack('N', crc32($cabeca)), 7);
        return ['chave' => "{$cabeca}_{$crc}", 'clientId' => "apk_{$id}", 'segredo' => $segredo];
    }
}
