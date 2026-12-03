import type { LivenessPassivaEnvioDto, LivenessPassivaResultadoDto } from '../gerado/models/index.js';
import { SinalOption } from '../nucleo/middlewares.js';
import { aguardar, lerComRetryAfter, type OpcoesAguardarOperacao } from './aguardar.js';
import { cabecalhosCriacao, type Contexto, exigir, exigirId } from './contexto.js';
import { type Imagem, imagemParaBuffer } from './imagem.js';
import type { OpcoesObter } from './aguardar.js';
import { JANELA_PROPAGACAO_MS, lerDurantePropagacao, naoPronta, OperacoesRecentes, repetirDurantePropagacao } from './propagacao.js';

export interface VerificarLivenessPassivaParams {
  /** Foto do rosto: bytes ou base64. */
  imagem: Imagem;
  /** `sincrono` (padrão do servidor) ou `assincrono`. */
  modo?: 'sincrono' | 'assincrono';
  chaveIdempotencia?: string;
  /** Só sandbox (`X-Sandbox-Scenario`), ex.: `aprovada`. */
  cenarioSandbox?: string;
  /**
   * Prazo da espera pelo resultado, em ms. Padrão 60000 (60 s). Também limita a espera pela operação chegar ao KYC
   * no envio da imagem (sem ele, 15 s).
   */
  prazoMs?: number;
  cancelamento?: AbortSignal;
}

export const PRAZO_LIVENESS_PASSIVA_MS = 60_000;

/** Liveness passiva: uma foto, um desfecho. */
export class LivenessPassiva {
  readonly #c: Contexto;
  readonly #recentes: OperacoesRecentes;

  constructor(contexto: Contexto) {
    this.#c = contexto;
    this.#recentes = new OperacoesRecentes(contexto.interno.relogio);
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
    // OPERATION_NOT_READY (a operação ainda não chegou ao KYC) é repetido aqui, até o prazo.
    await repetirDurantePropagacao(
      () => api.v1.livenessPassiva.byId(id).imagem.post(envio, { headers: { Authorization: `Bearer ${uploadToken}` }, options: opcoesEnvio }),
      naoPronta,
      interno.relogio.agora() + (params.prazoMs ?? JANELA_PROPAGACAO_MS),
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

  /** Espera `estado: concluida`. */
  aguardar(id: string, opcoes: OpcoesAguardarOperacao = {}): Promise<LivenessPassivaResultadoDto> {
    const { relogio } = this.#c.interno;
    return aguardar<LivenessPassivaResultadoDto>(
      (sinal) => lerComRetryAfter((config) => this.#c.api.v1.livenessPassiva.byId(id).get(config), relogio, 'a liveness passiva', sinal),
      (resultado) => resultado.estado === 'concluida',
      {
        prazoMs: opcoes.prazoMs ?? PRAZO_LIVENESS_PASSIVA_MS,
        cancelamento: opcoes.cancelamento,
        operacaoId: id,
        relogio,
        propagacao: () => this.#recentes.limite(id),
      },
    );
  }
}
