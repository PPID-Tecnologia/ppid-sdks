import type { RequestConfiguration } from '@microsoft/kiota-abstractions';
import { HeadersInspectionOptions } from '@microsoft/kiota-http-fetchlibrary';
import { SinalOption } from '../nucleo/middlewares.js';
import { PpidTempoEsgotado } from '../nucleo/erros.js';
import { type Relogio, relogioPadrao } from '../nucleo/relogio.js';
import { lerRetryAfter } from '../nucleo/retry-after.js';
import { esperaPropagacao, naoEncontrado } from './propagacao.js';

/** Intervalo entre leituras quando o servidor não manda `Retry-After`. */
export const INTERVALO_PADRAO_MS = 2_000;
/** Tempo extra da última leitura, feita quando o prazo já acabou. */
export const FOLGA_LEITURA_FINAL_MS = 1_000;

/** Resultado de uma leitura: o valor e, se o servidor mandou, a espera sugerida (em segundos) até a próxima. */
export interface Leitura<T> {
  valor: T;
  retryAfterS?: number;
}

/** Opções públicas de todo `aguardar(id, opcoes?)`. */
export interface OpcoesAguardarOperacao {
  /** Tempo máximo de espera, em ms (padrão depende do produto). */
  prazoMs?: number;
  /** Interrompe a espera e a leitura em voo; rejeita com o motivo do sinal. */
  cancelamento?: AbortSignal;
}

/** Opções de `obter(id, opcoes?)` das operações biométricas. */
export interface OpcoesObter {
  /** Interrompe a leitura em voo e a espera pela propagação; rejeita com o motivo do sinal. */
  cancelamento?: AbortSignal;
}

export interface OpcoesAguardar {
  /** Tempo máximo de espera, em ms, contado do início. */
  prazoMs: number;
  /** Interrompe a espera; `aguardar` rejeita com o motivo do sinal. */
  cancelamento?: AbortSignal;
  /** Id da operação, devolvido em `PpidTempoEsgotado`. */
  operacaoId: string;
  /** @internal Relógio injetável (testes); o padrão é o relógio de verdade. */
  relogio?: Relogio;
  /**
   * @internal Fim da janela de propagação do id (criado por este cliente), ou `undefined`. Enquanto houver, um 404
   * na leitura é "a operação ainda não chegou ao KYC" e a leitura é repetida com backoff curto.
   */
  propagacao?: () => number | undefined;
}

/**
 * Lê até `pronto` ser verdadeiro. Entre leituras espera o `Retry-After` (senão 2 s), sem passar do prazo; a última
 * leitura acontece no prazo. Prazo vencido sem resultado final ⇒ `PpidTempoEsgotado` com o id da operação.
 */
export async function aguardar<T>(
  ler: (sinal: AbortSignal | undefined) => Promise<Leitura<T>>,
  pronto: (valor: T) => boolean,
  opcoes: OpcoesAguardar,
): Promise<T> {
  const { prazoMs, cancelamento, operacaoId } = opcoes;
  const relogio = opcoes.relogio ?? relogioPadrao;
  const limite = relogio.agora() + prazoMs;
  let repeticoesPropagacao = 0;
  for (;;) {
    if (cancelamento?.aborted) throw cancelamento.reason;
    // Cada leitura é limitada pelo que resta do prazo e pelo cancelamento, inclusive com a requisição em voo.
    // A leitura final, já no prazo, ganha uma folga curta para não ser abortada antes de responder.
    const restanteLeitura = limite - relogio.agora();
    const prazo = AbortSignal.timeout(restanteLeitura > 0 ? restanteLeitura : FOLGA_LEITURA_FINAL_MS);
    const sinal = cancelamento ? AbortSignal.any([prazo, cancelamento]) : prazo;
    let leitura: Leitura<T>;
    try {
      leitura = await ler(sinal);
    } catch (erro) {
      if (cancelamento?.aborted) throw cancelamento.reason;
      if (prazo.aborted) throw new PpidTempoEsgotado(operacaoId, prazoMs);
      const fimPropagacao = naoEncontrado(erro) ? opcoes.propagacao?.() : undefined;
      if (fimPropagacao === undefined) throw erro;
      const restantePrazo = limite - relogio.agora();
      if (restantePrazo <= 0) throw new PpidTempoEsgotado(operacaoId, prazoMs);
      const espera = Math.min(esperaPropagacao(repeticoesPropagacao), fimPropagacao - relogio.agora(), restantePrazo);
      repeticoesPropagacao += 1;
      await relogio.dormir(espera, cancelamento);
      continue;
    }
    const { valor, retryAfterS } = leitura;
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
  sinal?: AbortSignal,
): Promise<Leitura<T>> {
  const inspecao = new HeadersInspectionOptions({ inspectResponseHeaders: true });
  const valor = await chamar({ options: sinal ? [inspecao, new SinalOption(sinal)] : [inspecao] });
  if (valor === undefined) throw new Error(`A API não devolveu corpo na leitura de ${operacao}.`);
  const bruto = inspecao.getResponseHeaders().tryGetValue('retry-after')?.[0];
  const ms = lerRetryAfter(bruto, relogio.agora());
  return ms === undefined ? { valor } : { valor, retryAfterS: ms / 1000 };
}
