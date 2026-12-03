/** Teto da espera pedida pelo servidor, para não travar o chamador por um `Retry-After` absurdo. */
export const TETO_RETRY_AFTER_MS = 60_000;
const BASE_MS = 500;
const TETO_BACKOFF_MS = 8_000;

/** IMF-fixdate (RFC 7231), ex.: `Wed, 02 Dec 2026 12:00:05 GMT`. Outros formatos de data são ignorados. */
const IMF_FIXDATE = /^(Mon|Tue|Wed|Thu|Fri|Sat|Sun), \d{2} (Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec) \d{4} \d{2}:\d{2}:\d{2} GMT$/;

/**
 * Lê `Retry-After`: segundos inteiros ou data HTTP em IMF-fixdate. Devolve milissegundos de espera, ou `undefined` se ausente/ilegível.
 * `agoraMs` é a hora de referência para a data HTTP.
 */
export function lerRetryAfter(valor: string | null | undefined, agoraMs: number): number | undefined {
  if (valor == null) return undefined;
  const texto = valor.trim();
  if (texto === '') return undefined;
  if (/^\d+$/.test(texto)) return Math.min(Number(texto) * 1000, TETO_RETRY_AFTER_MS);
  if (!IMF_FIXDATE.test(texto)) return undefined;
  const data = Date.parse(texto);
  if (Number.isNaN(data)) return undefined;
  return Math.min(Math.max(0, data - agoraMs), TETO_RETRY_AFTER_MS);
}

/** Backoff exponencial (base 500 ms, teto 8 s) com jitter de 50% a 100% do valor. `retentativa` começa em 0. */
export function backoffMs(retentativa: number, aleatorio: () => number = Math.random): number {
  const bruto = Math.min(TETO_BACKOFF_MS, BASE_MS * 2 ** retentativa);
  return Math.round(bruto * (0.5 + aleatorio() * 0.5));
}

/** Estados HTTP que valem retentativa. */
export const ESTADOS_RETENTAVEIS: ReadonlySet<number> = new Set([429, 502, 503, 504]);
