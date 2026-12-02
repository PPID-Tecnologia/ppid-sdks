import { AnonymousAuthenticationProvider } from '@microsoft/kiota-abstractions';
import { FetchRequestAdapter, KiotaClientFactory } from '@microsoft/kiota-http-fetchlibrary';
import { createPpidApi, type PpidApi } from './gerado/ppidApi.js';
import { type Ambiente, lerChave } from './nucleo/chave.js';
import { ErroHandler, IdempotenciaHandler, RetentativaHandler, TokenHandler } from './nucleo/middlewares.js';
import { type PpidLogger, type Relogio, relogioPadrao } from './nucleo/relogio.js';
import { ProvedorToken } from './nucleo/token.js';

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
}

/** Partes internas que as fachadas de produto reaproveitam (não fazem parte da API estável). */
export interface NucleoInterno {
  urlBase: string;
  timeoutMs: number;
  maxRetentativas: number;
  relogio: Relogio;
  logger?: PpidLogger;
  provedorToken: ProvedorToken;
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

  constructor(opcoes: OpcoesPpidClient) {
    const { clientId, ambiente } = lerChave(opcoes.chave);
    const urlBase = (opcoes.urlBase ?? URL_BASE_PADRAO).replace(/\/+$/, '');
    const timeoutMs = opcoes.timeoutMs ?? 30_000;
    const maxRetentativas = opcoes.maxRetentativas ?? 3;
    const relogio = opcoes.relogio ?? relogioPadrao;
    const { logger } = opcoes;

    const provedorToken = new ProvedorToken({ urlBase, clientId, chave: opcoes.chave, relogio, logger, timeoutMs, maxRetentativas });
    // Ordem, de fora para dentro: erro → idempotência → retentativa → token → fetch.
    const http = KiotaClientFactory.create(undefined, [
      new ErroHandler(logger),
      new IdempotenciaHandler(),
      new RetentativaHandler({ maxRetentativas, timeoutMs, relogio, logger }),
      new TokenHandler(provedorToken),
    ]);
    const adaptador = new FetchRequestAdapter(new AnonymousAuthenticationProvider(), undefined, undefined, http);
    adaptador.baseUrl = urlBase;

    this.ambiente = ambiente;
    // Não enumerável: o proxy do Kiota não é serializável e não deve vazar em log do cliente.
    Object.defineProperty(this, 'api', { value: createPpidApi(adaptador), enumerable: false });
    Object.defineProperty(this, 'interno', {
      value: { urlBase, timeoutMs, maxRetentativas, relogio, logger, provedorToken } satisfies NucleoInterno,
      enumerable: false,
    });
  }
}
