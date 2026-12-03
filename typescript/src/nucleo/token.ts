import { erroDeProblema, PpidError } from './erros.js';
import { type PpidLogger, type Relogio } from './relogio.js';
import { backoffMs, ESTADOS_RETENTAVEIS, lerRetryAfter } from './retry-after.js';

/** Renova quando faltar esta folga (ms) para o fim da validade. */
const FOLGA_RENOVACAO_MS = 10_000;

export interface OpcoesProvedorToken {
  urlBase: string;
  /** `apk_<id>` */
  clientId: string;
  /** Chave de API inteira (é o segredo da troca). */
  chave: string;
  relogio: Relogio;
  logger?: PpidLogger;
  timeoutMs: number;
  maxRetentativas: number;
  /** Implementação de `fetch` (a mesma das chamadas à API); o padrão é o `fetch` global. */
  fetch?: typeof fetch;
}

interface TokenEmCache {
  valor: string;
  expiraEm: number;
}

/** Troca a chave de API por um token de 60 s e o guarda; uma única troca em voo atende todas as chamadas. */
export class ProvedorToken {
  // Campos #privados de verdade (não aparecem em JSON.stringify nem util.inspect). A chave não é guardada:
  // só o cabeçalho Basic já montado.
  #cache?: TokenEmCache;
  #emVoo?: Promise<string>;
  readonly #basic: string;
  readonly #opcoes: Omit<OpcoesProvedorToken, 'chave'>;

  constructor({ chave, ...opcoes }: OpcoesProvedorToken) {
    this.#basic = `Basic ${btoa(`${opcoes.clientId}:${chave}`)}`;
    this.#opcoes = opcoes;
  }

  /**
   * Token válido (renovado quando faltam ≤ 10 s). Com `sinal`, quem chama é liberado assim que ele abortar
   * (rejeita com `sinal.reason`), mas a troca em voo segue para os outros chamadores e para o cache.
   */
  obter(sinal?: AbortSignal): Promise<string> {
    const { relogio } = this.#opcoes;
    if (this.#cache && relogio.agora() < this.#cache.expiraEm - FOLGA_RENOVACAO_MS) return Promise.resolve(this.#cache.valor);
    if (!this.#emVoo) {
      const troca = this.trocar().finally(() => {
        this.#emVoo = undefined;
      });
      // A troca é compartilhada: se todos os chamadores desistirem, a falha não vira rejeição sem tratamento.
      troca.catch(() => undefined);
      this.#emVoo = troca;
    }
    return sinal ? esperarOuAbortar(this.#emVoo, sinal) : this.#emVoo;
  }

  /**
   * Descarta o token em cache. Com `token`, só descarta se ainda for esse (várias chamadas com 401 ao mesmo tempo
   * provocam uma só nova troca).
   */
  invalidar(token?: string): void {
    if (token === undefined || this.#cache?.valor === token) this.#cache = undefined;
  }

  private async trocar(): Promise<string> {
    const { urlBase, relogio, logger, timeoutMs, maxRetentativas } = this.#opcoes;
    const chamar = this.#opcoes.fetch ?? fetch;
    for (let tentativa = 0; ; tentativa += 1) {
      const podeRepetir = tentativa < maxRetentativas;
      let resposta: Response;
      try {
        resposta = await chamar(`${urlBase}/v1/oauth/token`, {
          method: 'POST',
          headers: {
            Authorization: this.#basic,
            'Content-Type': 'application/x-www-form-urlencoded',
            Accept: 'application/json',
          },
          body: 'grant_type=client_credentials',
          signal: AbortSignal.timeout(timeoutMs),
        });
      } catch (erro) {
        const tempo = erro instanceof Error && (erro.name === 'TimeoutError' || erro.name === 'AbortError');
        if (!podeRepetir) throw erroDeRede(tempo, timeoutMs);
        const espera = backoffMs(tentativa);
        logger?.log('warn', 'http.retentativa', { caminho: '/v1/oauth/token', tentativa: tentativa + 1, motivo: tempo ? 'tempo' : 'rede', esperaMs: espera });
        await relogio.dormir(espera);
        continue;
      }
      if (resposta.ok) {
        const corpo = (await resposta.json().catch(() => undefined)) as { access_token?: unknown; expires_in?: unknown } | undefined;
        if (typeof corpo?.access_token !== 'string' || typeof corpo.expires_in !== 'number') {
          throw new PpidError({ status: resposta.status, code: 'RESPOSTA_INVALIDA', title: 'Resposta de token inválida', detail: 'A troca de token não devolveu access_token e expires_in.' });
        }
        this.#cache = { valor: corpo.access_token, expiraEm: relogio.agora() + corpo.expires_in * 1000 };
        logger?.log('debug', 'token.trocado', { expiraEmSegundos: corpo.expires_in });
        return corpo.access_token;
      }
      if (ESTADOS_RETENTAVEIS.has(resposta.status) && podeRepetir) {
        const espera = lerRetryAfter(resposta.headers.get('retry-after'), relogio.agora()) ?? backoffMs(tentativa);
        await resposta.body?.cancel().catch(() => undefined);
        logger?.log('warn', 'http.retentativa', { caminho: '/v1/oauth/token', tentativa: tentativa + 1, status: resposta.status, esperaMs: espera });
        await relogio.dormir(espera);
        continue;
      }
      const corpo = await resposta.json().catch(() => undefined);
      const erro = erroDeProblema(resposta.status, corpo);
      logger?.log('warn', 'http.erro', { caminho: '/v1/oauth/token', status: resposta.status, code: erro.code });
      throw erro;
    }
  }
}

/** Espera `promessa`, mas rejeita com `sinal.reason` assim que o sinal abortar (sem cancelar a `promessa`). */
function esperarOuAbortar<T>(promessa: Promise<T>, sinal: AbortSignal): Promise<T> {
  if (sinal.aborted) return Promise.reject(sinal.reason);
  return new Promise<T>((resolver, rejeitar) => {
    const aoAbortar = () => rejeitar(sinal.reason);
    sinal.addEventListener('abort', aoAbortar, { once: true });
    promessa.then(
      (valor) => {
        sinal.removeEventListener('abort', aoAbortar);
        resolver(valor);
      },
      (erro: unknown) => {
        sinal.removeEventListener('abort', aoAbortar);
        rejeitar(erro);
      },
    );
  });
}

/** Erro de transporte (rede ou tempo) sem resposta do servidor. */
export function erroDeRede(tempo: boolean, timeoutMs: number): PpidError {
  return tempo
    ? new PpidError({ status: 0, code: 'TEMPO_ESGOTADO', title: 'Tempo esgotado', detail: `O servidor não respondeu em ${timeoutMs} ms.`, retryable: true })
    : new PpidError({ status: 0, code: 'FALHA_DE_REDE', title: 'Falha de rede', detail: 'Não foi possível falar com o servidor.', retryable: true });
}
