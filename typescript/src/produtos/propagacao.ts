import { PpidError } from '../nucleo/erros.js';
import type { Relogio } from '../nucleo/relogio.js';

/**
 * Uma operação biométrica é admitida no Core e só chega ao serviço de KYC pelo outbox, alguns centésimos de segundo
 * depois. Nessa janela o envio de imagem volta 409 `OPERATION_NOT_READY` e a leitura volta 404. As fachadas esperam
 * a propagação com este backoff, separado da retentativa genérica do núcleo.
 */

/** Janela de propagação: até quando, depois da criação por este cliente, um 404 ainda é "não chegou". */
export const JANELA_PROPAGACAO_MS = 15_000;
/** Primeira espera entre tentativas; dobra a cada repetição até `ESPERA_MAXIMA_PROPAGACAO_MS`. */
export const ESPERA_INICIAL_PROPAGACAO_MS = 250;
export const ESPERA_MAXIMA_PROPAGACAO_MS = 2_000;

/** Espera antes da repetição `n` (a partir de 0): 250, 500, 1000, 2000, 2000… (sem jitter). */
export function esperaPropagacao(n: number): number {
  return Math.min(ESPERA_MAXIMA_PROPAGACAO_MS, ESPERA_INICIAL_PROPAGACAO_MS * 2 ** Math.min(n, 10));
}

/** 409 `OPERATION_NOT_READY`: o KYC ainda não conhece a operação; o envio não foi aceito e pode ser repetido. */
export function naoPronta(erro: unknown): boolean {
  return erro instanceof PpidError && erro.status === 409 && erro.code === 'OPERATION_NOT_READY';
}

/** 404 `RESOURCE_NOT_FOUND` (do serviço): a operação ainda não chegou ao KYC. Outro 404 (rota, gateway) não conta. */
export function naoEncontrado(erro: unknown): boolean {
  return erro instanceof PpidError && erro.status === 404 && erro.code === 'RESOURCE_NOT_FOUND';
}

/**
 * Fim da espera pela chegada da operação no envio da imagem: o menor entre o prazo informado e a janela de 15 s,
 * contado de `agora`. Uma operação que nunca chega aparece em até 15 s, e o `verificar` não passa de ~2x o prazo.
 */
export function limiteEnvio(agora: number, prazoMs: number | undefined): number {
  return agora + Math.min(prazoMs ?? JANELA_PROPAGACAO_MS, JANELA_PROPAGACAO_MS);
}

/**
 * Ids criados por este cliente e o instante da criação (relógio injetado). Entradas fora da janela saem a cada
 * registro, então o mapa não cresce sem limite.
 */
export class OperacoesRecentes {
  readonly #criadas = new Map<string, number>();

  constructor(private readonly relogio: Relogio) {}

  registrar(id: string): void {
    const agora = this.relogio.agora();
    for (const [chave, em] of this.#criadas) if (agora - em >= JANELA_PROPAGACAO_MS) this.#criadas.delete(chave);
    this.#criadas.set(id, agora);
  }

  /** Quantos ids estão no registro (testes). */
  get tamanho(): number {
    return this.#criadas.size;
  }

  /** Fim da janela de propagação do id, ou `undefined` se o id não foi criado aqui (ou a janela já passou). */
  limite(id: string): number | undefined {
    const em = this.#criadas.get(id);
    if (em === undefined) return undefined;
    const limite = em + JANELA_PROPAGACAO_MS;
    if (this.relogio.agora() >= limite) {
      this.#criadas.delete(id);
      return undefined;
    }
    return limite;
  }
}

/**
 * Chama `fn` e, enquanto o erro for `repetir(erro)`, espera o backoff e chama de novo, até `limite` (instante do
 * relógio). A última tentativa acontece no limite; depois disso sobe o último erro. Cancelamento rejeita com o
 * motivo do sinal.
 */
export async function repetirDurantePropagacao<T>(
  fn: () => Promise<T>,
  repetir: (erro: unknown) => boolean,
  limite: number,
  relogio: Relogio,
  cancelamento?: AbortSignal,
): Promise<T> {
  for (let n = 0; ; n += 1) {
    if (cancelamento?.aborted) throw cancelamento.reason;
    try {
      return await fn();
    } catch (erro) {
      if (cancelamento?.aborted) throw cancelamento.reason;
      if (!repetir(erro)) throw erro;
      const restante = limite - relogio.agora();
      if (restante <= 0) throw erro;
      await relogio.dormir(Math.min(esperaPropagacao(n), restante), cancelamento);
      if (cancelamento?.aborted) throw cancelamento.reason;
    }
  }
}

/** Leitura de uma operação: 404 de um id criado aqui, dentro da janela, é repetido; id desconhecido sobe na hora. */
export function lerDurantePropagacao<T>(
  fn: () => Promise<T>,
  recentes: OperacoesRecentes,
  id: string,
  relogio: Relogio,
  cancelamento?: AbortSignal,
): Promise<T> {
  const limite = recentes.limite(id);
  if (limite === undefined) return fn();
  return repetirDurantePropagacao(fn, naoEncontrado, limite, relogio, cancelamento);
}
