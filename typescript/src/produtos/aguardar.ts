import type { RequestConfiguration } from '@microsoft/kiota-abstractions';
import { HeadersInspectionOptions } from '@microsoft/kiota-http-fetchlibrary';
import { PpidTempoEsgotado } from '../nucleo/erros.js';
import { type Relogio, relogioPadrao } from '../nucleo/relogio.js';
import { lerRetryAfter } from '../nucleo/retry-after.js';

/** Intervalo entre leituras quando o servidor não manda `Retry-After`. */
export const INTERVALO_PADRAO_MS = 2_000;

/** Resultado de uma leitura: o valor e, se o servidor mandou, a espera sugerida (em segundos) até a próxima. */
export interface Leitura<T> {
  valor: T;
  retryAfterS?: number;
}

export interface OpcoesAguardar {
  /** Tempo máximo de espera, em ms, contado do início. */
  prazoMs: number;
  /** Interrompe a espera; `aguardar` rejeita com o motivo do sinal. */
  cancelamento?: AbortSignal;
  /** Id da operação, devolvido em `PpidTempoEsgotado`. */
  operacaoId: string;
  /** Relógio injetável (testes); o padrão é o relógio de verdade. */
  relogio?: Relogio;
}

/**
 * Lê até `pronto` ser verdadeiro. Entre leituras espera o `Retry-After` (senão 2 s), sem passar do prazo; a última
 * leitura acontece no prazo. Prazo vencido sem resultado final ⇒ `PpidTempoEsgotado` com o id da operação.
 */
export async function aguardar<T>(
  ler: () => Promise<Leitura<T>>,
  pronto: (valor: T) => boolean,
  opcoes: OpcoesAguardar,
): Promise<T> {
  const { prazoMs, cancelamento, operacaoId } = opcoes;
  const relogio = opcoes.relogio ?? relogioPadrao;
  const limite = relogio.agora() + prazoMs;
  for (;;) {
    if (cancelamento?.aborted) throw cancelamento.reason;
    const { valor, retryAfterS } = await ler();
    if (pronto(valor)) return valor;
    const restante = limite - relogio.agora();
    if (restante <= 0) throw new PpidTempoEsgotado(operacaoId, prazoMs);
    const espera = retryAfterS !== undefined ? retryAfterS * 1000 : INTERVALO_PADRAO_MS;
    await relogio.dormir(Math.min(espera, restante), cancelamento);
  }
}

/**
 * Faz uma leitura pela API Kiota (com token, retentativa e erros do núcleo) e devolve também o `Retry-After` da
 * resposta final. É o único caminho de leitura dos `aguardar`.
 */
export async function lerComRetryAfter<T>(
  chamar: (configuracao: RequestConfiguration<object>) => Promise<T | undefined>,
  relogio: Relogio,
  operacao: string,
): Promise<Leitura<T>> {
  const inspecao = new HeadersInspectionOptions({ inspectResponseHeaders: true });
  const valor = await chamar({ options: [inspecao] });
  if (valor === undefined) throw new Error(`A API não devolveu corpo na leitura de ${operacao}.`);
  const bruto = inspecao.getResponseHeaders().tryGetValue('retry-after')?.[0];
  const ms = lerRetryAfter(bruto, relogio.agora());
  return ms === undefined ? { valor } : { valor, retryAfterS: ms / 1000 };
}
