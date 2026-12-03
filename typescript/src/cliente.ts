import { AnonymousAuthenticationProvider } from '@microsoft/kiota-abstractions';
import { FetchRequestAdapter, type HttpClient, HeadersInspectionHandler, KiotaClientFactory } from '@microsoft/kiota-http-fetchlibrary';
import { createPpidApi, type PpidApi } from './gerado/ppidApi.js';
import { type Ambiente, lerChave } from './nucleo/chave.js';
import { ErroHandler, IdempotenciaHandler, RetentativaHandler, TokenHandler } from './nucleo/middlewares.js';
import { type PpidLogger, type Relogio, relogioPadrao } from './nucleo/relogio.js';
import { ProvedorToken } from './nucleo/token.js';
import { Dossies } from './produtos/dossies.js';
import { Facematch } from './produtos/facematch.js';
import { Liveness } from './produtos/liveness.js';
import { LivenessPassiva } from './produtos/liveness-passiva.js';

export const URL_BASE_PADRAO = 'https://ppid.api.br';

export interface OpcoesPpidClient {
  /** Chave de API (`sbx_key_…` ou `live_key_…`). */
  chave: string;
  /** Padrão `https://ppid.api.br`. */
  urlBase?: string;
  /** Tempo máximo de cada tentativa, em ms. Padrão 30000. */
  timeoutMs?: number;
  /** Retentativas além da primeira tentativa. Padrão 3 (4 tentativas). */
  maxRetentativas?: number;
  logger?: PpidLogger;
  /** Relógio injetável (testes). */
  relogio?: Relogio;
  /**
   * Implementação de `fetch` usada na troca de token e nas chamadas à API (ex.: `fetch` do `undici` com um
   * `ProxyAgent` ou um `Agent` com CA própria/mTLS). O token, a idempotência, as retentativas e o `timeoutMs`
   * continuam valendo. Padrão: o `fetch` global.
   */
  fetch?: typeof fetch;
}

/** Partes internas que as fachadas de produto reaproveitam (não fazem parte da API estável). */
export interface NucleoInterno {
  urlBase: string;
  timeoutMs: number;
  maxRetentativas: number;
  relogio: Relogio;
  logger?: PpidLogger;
  provedorToken: ProvedorToken;
  /** Cliente HTTP com a cadeia completa (erro, idempotência, retentativa, token); usado nos PDFs em stream. */
  http: HttpClient;
}

/**
 * Cliente da API da PPID: recebe só a chave; troca por token de 60 s, repete com segurança, põe `Idempotency-Key`
 * e devolve `PpidError` (a partir do `problem+json`) também nas chamadas cruas por `api`.
 */
export class PpidClient {
  readonly ambiente: Ambiente;
  /** Cliente Kiota gerado, já com token, idempotência e retentativa. */
  declare readonly api: PpidApi;
  /** @internal Não enumerável: não aparece em JSON.stringify nem em util.inspect do cliente. */
  declare readonly interno: NucleoInterno;
  /** Dossiês: criar, aguardar o desfecho, ler o resultado e cancelar. */
  declare readonly dossies: Dossies;
  declare readonly facematch: Facematch;
  declare readonly livenessPassiva: LivenessPassiva;
  declare readonly liveness: Liveness;

  constructor(opcoes: OpcoesPpidClient) {
    const { clientId, ambiente } = lerChave(opcoes.chave);
    const urlBase = (opcoes.urlBase ?? URL_BASE_PADRAO).replace(/\/+$/, '');
    const timeoutMs = opcoes.timeoutMs ?? 30_000;
    const maxRetentativas = opcoes.maxRetentativas ?? 3;
    const relogio = opcoes.relogio ?? relogioPadrao;
    const { logger } = opcoes;
    const personalizado = opcoes.fetch;
    const transporte: typeof fetch | undefined = personalizado ? (entrada, init) => personalizado(entrada, init) : undefined;

    const provedorToken = new ProvedorToken({ urlBase, clientId, chave: opcoes.chave, relogio, logger, timeoutMs, maxRetentativas, fetch: transporte });
    // Ordem, de fora para dentro: erro → inspeção de cabeçalhos (só para quem pede, ex.: `Retry-After` do aguardar)
    // → idempotência → retentativa → token → fetch (o do cliente, se informado).
    const http = KiotaClientFactory.create(transporte, [
      new ErroHandler(logger),
      new HeadersInspectionHandler(),
      new IdempotenciaHandler(),
      new RetentativaHandler({ maxRetentativas, timeoutMs, relogio, logger }),
      new TokenHandler(provedorToken),
    ]);
    const adaptador = new FetchRequestAdapter(new AnonymousAuthenticationProvider(), undefined, undefined, http);
    adaptador.baseUrl = urlBase;

    this.ambiente = ambiente;
    // Não enumerável: o proxy do Kiota não é serializável e não deve vazar em log do cliente.
    Object.defineProperty(this, 'api', { value: createPpidApi(adaptador), enumerable: false });
    const interno: NucleoInterno = { urlBase, timeoutMs, maxRetentativas, relogio, logger, provedorToken, http };
    Object.defineProperty(this, 'interno', { value: interno, enumerable: false });
    // Fachadas também não enumeráveis: o cliente continua sem expor nada além de `ambiente` em JSON/inspect.
    const contexto = { api: this.api, interno };
    Object.defineProperty(this, 'dossies', { value: new Dossies(contexto), enumerable: false });
    Object.defineProperty(this, 'facematch', { value: new Facematch(contexto), enumerable: false });
    Object.defineProperty(this, 'livenessPassiva', { value: new LivenessPassiva(contexto), enumerable: false });
    Object.defineProperty(this, 'liveness', { value: new Liveness(contexto), enumerable: false });
  }
}
