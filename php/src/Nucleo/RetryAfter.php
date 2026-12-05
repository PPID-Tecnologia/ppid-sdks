<?php

declare(strict_types=1);

namespace Ppid\Sdk\Nucleo;

/** Leitura do `Retry-After` e backoff exponencial com jitter. */
final class RetryAfter
{
    /** Teto da espera pedida pelo servidor, para não travar o chamador por um `Retry-After` absurdo. */
    public const TETO_RETRY_AFTER_MS = 60_000;

    private const BASE_MS = 500;
    private const TETO_BACKOFF_MS = 8_000;

    /** IMF-fixdate (RFC 7231), ex.: `Wed, 02 Dec 2026 12:00:05 GMT`. Outros formatos de data são ignorados. */
    private const IMF_FIXDATE = '/^(Mon|Tue|Wed|Thu|Fri|Sat|Sun), \d{2} (Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec) \d{4} \d{2}:\d{2}:\d{2} GMT$/';

    /** Estados HTTP que valem retentativa. */
    public const ESTADOS_RETENTAVEIS = [429, 502, 503, 504];

    /**
     * Lê `Retry-After`: segundos inteiros ou data HTTP em IMF-fixdate. Devolve os milissegundos de espera, ou `null`
     * se ausente ou ilegível. `$agoraMs` é a hora de referência para a data HTTP.
     */
    public static function ler(?string $valor, int $agoraMs): ?int
    {
        if ($valor === null) {
            return null;
        }
        $texto = trim($valor);
        if ($texto === '') {
            return null;
        }
        if (preg_match('/^\d+$/', $texto) === 1) {
            return strlen($texto) > 6 ? self::TETO_RETRY_AFTER_MS : min((int) $texto * 1000, self::TETO_RETRY_AFTER_MS);
        }
        if (preg_match(self::IMF_FIXDATE, $texto) !== 1) {
            return null;
        }
        // O dia da semana já foi conferido pela forma; a data em si vem do resto (`02 Dec 2026 12:00:05 GMT`).
        $data = \DateTimeImmutable::createFromFormat('!d M Y H:i:s \G\M\T', substr($texto, 5), new \DateTimeZone('UTC'));
        if ($data === false) {
            return null;
        }
        $dataMs = $data->getTimestamp() * 1000;
        return min(max(0, $dataMs - $agoraMs), self::TETO_RETRY_AFTER_MS);
    }

    /**
     * Backoff exponencial (base 500 ms, teto 8 s) com jitter de 50% a 100% do valor. `$retentativa` começa em 0.
     *
     * @param (callable(): float)|null $aleatorio número em [0, 1); padrão `mt_rand`
     */
    public static function backoffMs(int $retentativa, ?callable $aleatorio = null): int
    {
        $bruto = min(self::TETO_BACKOFF_MS, self::BASE_MS * (2 ** min($retentativa, 30)));
        $sorte = $aleatorio !== null ? $aleatorio() : mt_rand() / (mt_getrandmax() + 1);
        return (int) round($bruto * (0.5 + $sorte * 0.5));
    }

    public static function retentavel(int $status): bool
    {
        return in_array($status, self::ESTADOS_RETENTAVEIS, true);
    }
}
