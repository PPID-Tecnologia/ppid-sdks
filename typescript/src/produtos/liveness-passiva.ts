import type { LivenessPassivaEnvioDto, LivenessPassivaResultadoDto, OpenLivenessPassivaDto } from '../gerado/models/index.js';
import { SinalOption } from '../nucleo/middlewares.js';
import { aguardar, lerComRetryAfter, type OpcoesAguardarOperacao, type OpcoesObter } from './aguardar.js';
import { cabecalhosCriacao, type Contexto, exigir, exigirId } from './contexto.js';
import { type Imagem, imagemParaBuffer } from './imagem.js';
import { lerDurantePropagacao, limiteEnvio, naoPronta, OperacoesRecentes, repetirDurantePropagacao } from './propagacao.js';

export interface VerificarLivenessPassivaParams {
  /** Foto do rosto: bytes ou base64. */
  imagem: Imagem;
  /** `sincrono` (padrão do servidor) ou `assincrono`. */
  modo?: 'sincrono' | 'assincrono';
  chaveIdempotencia?: string;
  /** Só sandbox (`X-Sandbox-Scenario`), ex.: `aprovada`. */
  cenarioSandbox?: string;
  /**
   * Prazo da espera pelo resultado, em ms. Padrão 60000 (60 s). A espera pela operação chegar ao KYC no envio da
   * imagem dura o menor entre este prazo e 15 s.
   */
  prazoMs?: number;
  cancelamento?: AbortSignal;
}

export const PRAZO_LIVENESS_PASSIVA_MS = 60_000;
/** Folga depois de `expiraEm` no prazo padrão da espera de uma captura aberta por este cliente. */
export const FOLGA_LIVENESS_PASSIVA_MS = 30_000;

export interface AbrirCapturaLivenessPassivaParams {
  /** Para onde a página de captura volta (precisa estar na lista de URLs de retorno do Cliente). */
  returnUrl?: string;
  /** Estilo da página de captura criado no portal. */
  estiloId?: string;
  chaveIdempotencia?: string;
  /** Só sandbox (`X-Sandbox-Scenario`), ex.: `aprovada`. */
  cenarioSandbox?: string;
}

/** Liveness passiva aberta para a página hospedada: a pessoa abre `captureUrl` (no navegador ou no SDK de captura). */
export interface CapturaLivenessPassiva {
  id: string;
  captureUrl: string;
  expiraEm: Date;
}

/** Liveness passiva: uma foto, um desfecho. */
export class LivenessPassiva {
  readonly #c: Contexto;
  readonly #recentes: OperacoesRecentes;
  /** id da operação aberta por `abrirCaptura` → `expiraEm` em ms; entradas vencidas saem a cada abertura. */
  readonly #expiracoes = new Map<string, number>();

  constructor(contexto: Contexto) {
    this.#c = contexto;
    this.#recentes = new OperacoesRecentes(contexto.interno.relogio);
  }

  /**
   * Abre a operação para a página hospedada e devolve só `id`, `captureUrl` e `expiraEm`: a pessoa faz a captura e a
   * página envia as imagens. O `uploadToken` e o token de captura nunca saem do SDK.
   */
  async abrirCaptura(params: AbrirCapturaLivenessPassivaParams = {}): Promise<CapturaLivenessPassiva> {
    const corpo: OpenLivenessPassivaDto = {};
    if (params.returnUrl !== undefined) corpo.returnUrl = params.returnUrl;
    if (params.estiloId !== undefined) corpo.estiloId = params.estiloId;
    const operacao = exigir(
      await this.#c.api.v1.livenessPassiva.post(corpo, { headers: cabecalhosCriacao(params.chaveIdempotencia, params.cenarioSandbox) }),
      'a abertura da liveness passiva',
    );
    const id = exigirId(operacao.id, 'a abertura da liveness passiva');
    const captureUrl = exigirId(operacao.captureUrl, 'a abertura da liveness passiva');
    const expiraEm = exigir(operacao.expiraEm, 'a abertura da liveness passiva');
    const agora = this.#c.interno.relogio.agora();
    for (const [chave, ate] of this.#expiracoes) if (ate + FOLGA_LIVENESS_PASSIVA_MS < agora) this.#expiracoes.delete(chave);
    this.#expiracoes.set(id, expiraEm.getTime());
    this.#recentes.registrar(id);
    return { id, captureUrl, expiraEm };
  }

  /** Abre a operação, envia a foto e espera `estado: concluida`. */
  async verificar(params: VerificarLivenessPassivaParams): Promise<LivenessPassivaResultadoDto> {
    const { api, interno } = this.#c;
    const envio: LivenessPassivaEnvioDto = { imagem: imagemParaBuffer(params.imagem, 'imagem') };
    if (params.modo) envio.modo = params.modo;

    const operacao = exigir(
      await api.v1.livenessPassiva.post({}, { headers: cabecalhosCriacao(params.chaveIdempotencia, params.cenarioSandbox) }),
      'a abertura da liveness passiva',
    );
    const id = exigirId(operacao.id, 'a abertura da liveness passiva');
    this.#recentes.registrar(id);
    // O uploadToken vive só aqui, nesta variável local.
    const uploadToken = exigirId(operacao.uploadToken, 'a abertura da liveness passiva');
    const { cancelamento } = params;
    const opcoesEnvio = cancelamento ? [new SinalOption(cancelamento)] : undefined;
    // Esta rota está na lista de repetição segura: o núcleo repete sozinho se a resposta se perder. 409
    // OPERATION_NOT_READY (a operação ainda não chegou ao KYC) é repetido aqui, até o prazo (no máximo 15 s).
    await repetirDurantePropagacao(
      () => api.v1.livenessPassiva.byId(id).imagem.post(envio, { headers: { Authorization: `Bearer ${uploadToken}` }, options: opcoesEnvio }),
      naoPronta,
      limiteEnvio(interno.relogio.agora(), params.prazoMs),
      interno.relogio,
      cancelamento,
    );
    return this.aguardar(id, { prazoMs: params.prazoMs, cancelamento: params.cancelamento });
  }

  /** Lê a operação. Logo depois da criação por este cliente, espera até 15 s ela chegar ao KYC (404 é repetido). */
  async obter(id: string, opcoes: OpcoesObter = {}): Promise<LivenessPassivaResultadoDto> {
    const { cancelamento } = opcoes;
    const ler = () => this.#c.api.v1.livenessPassiva.byId(id).get(cancelamento ? { options: [new SinalOption(cancelamento)] } : undefined);
    return exigir(await lerDurantePropagacao(ler, this.#recentes, id, this.#c.interno.relogio, cancelamento), 'a leitura da liveness passiva');
  }

  /**
   * Espera `estado: concluida`. Prazo padrão: `expiraEm` + 30 s numa operação aberta por `abrirCaptura` deste cliente;
   * 60 s nas demais.
   */
  aguardar(id: string, opcoes: OpcoesAguardarOperacao = {}): Promise<LivenessPassivaResultadoDto> {
    const { relogio } = this.#c.interno;
    const expiraEm = this.#expiracoes.get(id);
    const prazoPadrao =
      expiraEm !== undefined ? Math.max(0, expiraEm - relogio.agora()) + FOLGA_LIVENESS_PASSIVA_MS : PRAZO_LIVENESS_PASSIVA_MS;
    return aguardar<LivenessPassivaResultadoDto>(
      (sinal) => lerComRetryAfter((config) => this.#c.api.v1.livenessPassiva.byId(id).get(config), relogio, 'a liveness passiva', sinal),
      (resultado) => resultado.estado === 'concluida',
      {
        prazoMs: opcoes.prazoMs ?? prazoPadrao,
        cancelamento: opcoes.cancelamento,
        operacaoId: id,
        relogio,
        propagacao: () => this.#recentes.limite(id),
      },
    );
  }
}
