import type { RequestOption } from '@microsoft/kiota-abstractions';
import type { Middleware } from '@microsoft/kiota-http-fetchlibrary';
import operacoes from '../../../contrato/operacoes.json' with { type: 'json' };
import { converterErro, erroDeProblema, PpidError } from './erros.js';
import { type PpidLogger, type Relogio } from './relogio.js';
import { backoffMs, ESTADOS_RETENTAVEIS, lerRetryAfter } from './retry-after.js';
import { erroDeRede, type ProvedorToken } from './token.js';

type Opcoes = Record<string, RequestOption> | undefined;

export const SinalOptionKey = 'PpidSinalOptionKey';

/** Opção de requisição que leva um `AbortSignal` (cancelamento/prazo do chamador) até a cadeia de middlewares. */
export class SinalOption implements RequestOption {
  constructor(readonly signal: AbortSignal) {}
  getKey(): string {
    return SinalOptionKey;
  }
}

/** Converte `"POST /v1/x/{id}/y"` em método + expressão do caminho (`{x}` = um segmento). */
function compilar(entradas: readonly string[]): { metodo: string; caminho: RegExp }[] {
  return entradas.map((entrada) => {
    const [metodo, modelo] = entrada.split(' ') as [string, string];
    const padrao = modelo
      .split('/')
      .map((parte) => (/^\{[^}]+\}$/.test(parte) ? '[^/]+' : parte.replace(/[.*+?^${}()|[\]\\]/g, '\\$&')))
      .join('/');
    return { metodo, caminho: new RegExp(`^${padrao}$`) };
  });
}

const IDEMPOTENTES = compilar(operacoes.idempotentes);
const REPETICAO_SEGURA = compilar(operacoes.repeticaoSegura);

function casa(lista: { metodo: string; caminho: RegExp }[], metodo: string, caminho: string): boolean {
  const limpo = caminho.length > 1 ? caminho.replace(/\/+$/, '') : caminho;
  return lista.some((e) => e.metodo === metodo && e.caminho.test(limpo));
}

function metodoDe(init: RequestInit): string {
  return (init.method ?? 'GET').toUpperCase();
}

function caminhoDe(url: string): string {
  try {
    return new URL(url).pathname;
  } catch {
    return url;
  }
}

function cabecalhosDe(init: RequestInit): Headers {
  return new Headers(init.headers);
}

function ehStream(corpo: unknown): boolean {
  return typeof ReadableStream !== 'undefined' && corpo instanceof ReadableStream;
}

abstract class Base implements Middleware {
  next: Middleware | undefined;

  abstract execute(url: string, init: RequestInit, opcoes?: Opcoes): Promise<Response>;

  protected seguinte(url: string, init: RequestInit, opcoes?: Opcoes): Promise<Response> {
    if (!this.next) throw new Error('Cadeia de middlewares incompleta');
    return this.next.execute(url, init, opcoes);
  }
}

/**
 * Põe `Authorization: Bearer` quando a requisição ainda não tem `Authorization` (o `uploadToken` das rotas de envio
 * vem de fora). 401 com o nosso token ⇒ invalida, troca e repete uma vez.
 */
export class TokenHandler extends Base {
  constructor(private readonly provedor: ProvedorToken) {
    super();
  }

  async execute(url: string, init: RequestInit, opcoes?: Opcoes): Promise<Response> {
    const cabecalhos = cabecalhosDe(init);
    if (cabecalhos.has('Authorization')) return this.seguinte(url, init, opcoes);
    // O sinal da tentativa (prazo, cancelamento e prazo do aguardar) libera quem chama mesmo com a troca em voo.
    const sinal = init.signal ?? undefined;
    const token = await this.provedor.obter(sinal);
    cabecalhos.set('Authorization', `Bearer ${token}`);
    const resposta = await this.seguinte(url, { ...init, headers: cabecalhos }, opcoes);
    if (resposta.status !== 401 || ehStream(init.body)) return resposta;
    await resposta.body?.cancel().catch(() => undefined);
    this.provedor.invalidar(token);
    const novo = await this.provedor.obter(sinal);
    const segundos = new Headers(cabecalhos);
    segundos.set('Authorization', `Bearer ${novo}`);
    return this.seguinte(url, { ...init, headers: segundos }, opcoes);
  }
}

/** `Idempotency-Key` (UUID v4) nos POST idempotentes que ainda não têm; fica antes da retentativa, então vale para todas as tentativas. */
export class IdempotenciaHandler extends Base {
  async execute(url: string, init: RequestInit, opcoes?: Opcoes): Promise<Response> {
    if (metodoDe(init) === 'POST' && casa(IDEMPOTENTES, 'POST', caminhoDe(url))) {
      const cabecalhos = cabecalhosDe(init);
      if (!cabecalhos.has('Idempotency-Key')) {
        cabecalhos.set('Idempotency-Key', crypto.randomUUID());
        return this.seguinte(url, { ...init, headers: cabecalhos }, opcoes);
      }
    }
    return this.seguinte(url, init, opcoes);
  }
}

export interface OpcoesRetentativa {
  maxRetentativas: number;
  timeoutMs: number;
  relogio: Relogio;
  logger?: PpidLogger;
}

/**
 * Repete falha de rede, tempo esgotado e 429/502/503/504, respeitando `Retry-After` (segundos ou data HTTP) ou, sem
 * ele, backoff exponencial com jitter. POST só repete com `Idempotency-Key` ou na lista de repetição segura;
 * corpo em stream nunca repete.
 */
export class RetentativaHandler extends Base {
  constructor(private readonly opcoes: OpcoesRetentativa) {
    super();
  }

  async execute(url: string, init: RequestInit, opcoes?: Opcoes): Promise<Response> {
    const { maxRetentativas, timeoutMs, relogio, logger } = this.opcoes;
    const metodo = metodoDe(init);
    const caminho = caminhoDe(url);
    const naoIdempotente = metodo === 'POST' || metodo === 'PATCH';
    const repetivel =
      !ehStream(init.body) &&
      (!naoIdempotente || cabecalhosDe(init).has('Idempotency-Key') || casa(REPETICAO_SEGURA, metodo, caminho));
    const limite = repetivel ? maxRetentativas : 0;
    const doOpcao = (opcoes?.[SinalOptionKey] as SinalOption | undefined)?.signal;
    const externos = [init.signal, doOpcao].filter((x): x is AbortSignal => !!x);
    const cancelamento = externos.length > 1 ? AbortSignal.any(externos) : externos[0];

    for (let tentativa = 0; ; tentativa += 1) {
      // O prazo cobre só até os cabeçalhos: com eles em mãos o relógio para, e ler o corpo (ex.: PDF em stream)
      // não é abortado. Só o cancelamento do chamador continua valendo.
      const prazo = new AbortController();
      const temporizador = setTimeout(() => prazo.abort(new DOMException(`Tempo esgotado (${timeoutMs} ms)`, 'TimeoutError')), timeoutMs);
      const sinais = [prazo.signal];
      if (cancelamento) sinais.push(cancelamento);
      let resposta: Response;
      try {
        resposta = await this.seguinte(url, { ...init, signal: AbortSignal.any(sinais) }, opcoes);
        clearTimeout(temporizador);
      } catch (erro) {
        clearTimeout(temporizador);
        if (cancelamento?.aborted) throw erro;
        if (erro instanceof PpidError) throw erro;
        const tempo = erro instanceof Error && (erro.name === 'TimeoutError' || erro.name === 'AbortError');
        if (tentativa >= limite) throw erroDeRede(tempo, timeoutMs);
        const espera = backoffMs(tentativa);
        logger?.log('warn', 'http.retentativa', { metodo, caminho, tentativa: tentativa + 1, motivo: tempo ? 'tempo' : 'rede', esperaMs: espera });
        await relogio.dormir(espera, cancelamento);
        continue;
      }
      if (!ESTADOS_RETENTAVEIS.has(resposta.status) || tentativa >= limite) return resposta;
      const espera = lerRetryAfter(resposta.headers.get('retry-after'), relogio.agora()) ?? backoffMs(tentativa);
      await resposta.body?.cancel().catch(() => undefined);
      logger?.log('warn', 'http.retentativa', { metodo, caminho, tentativa: tentativa + 1, status: resposta.status, esperaMs: espera });
      await relogio.dormir(espera, cancelamento);
    }
  }
}

/** O mais externo: resposta de erro (≥ 400, depois das retentativas) vira `PpidError` a partir do `problem+json`. */
export class ErroHandler extends Base {
  constructor(private readonly logger?: PpidLogger) {
    super();
  }

  async execute(url: string, init: RequestInit, opcoes?: Opcoes): Promise<Response> {
    let resposta: Response;
    try {
      resposta = await this.seguinte(url, init, opcoes);
    } catch (erro) {
      throw converterErro(erro);
    }
    if (resposta.status < 400) return resposta;
    const texto = await resposta.text().catch(() => '');
    let corpo: unknown;
    try {
      corpo = texto ? JSON.parse(texto) : undefined;
    } catch {
      corpo = undefined;
    }
    const erro = erroDeProblema(resposta.status, corpo);
    this.logger?.log('warn', 'http.erro', { metodo: metodoDe(init), caminho: caminhoDe(url), status: erro.status, code: erro.code, correlationId: erro.correlationId });
    throw erro;
  }
}
