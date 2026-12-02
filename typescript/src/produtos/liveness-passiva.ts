import type { LivenessPassivaEnvioDto, LivenessPassivaResultadoDto } from '../gerado/models/index.js';
import { aguardar, lerComRetryAfter, type OpcoesAguardarOperacao } from './aguardar.js';
import { cabecalhosCriacao, type Contexto, exigir, exigirId } from './contexto.js';
import { type Imagem, imagemParaBuffer } from './imagem.js';

export interface VerificarLivenessPassivaParams {
  /** Foto do rosto: bytes ou base64. */
  imagem: Imagem;
  /** `sincrono` (padrão do servidor) ou `assincrono`. */
  modo?: 'sincrono' | 'assincrono';
  chaveIdempotencia?: string;
  /** Só sandbox (`X-Sandbox-Scenario`), ex.: `aprovada`. */
  cenarioSandbox?: string;
  /** Padrão 60000 (60 s). */
  prazoMs?: number;
  cancelamento?: AbortSignal;
}

export const PRAZO_LIVENESS_PASSIVA_MS = 60_000;

/** Liveness passiva: uma foto, um desfecho. */
export class LivenessPassiva {
  readonly #c: Contexto;

  constructor(contexto: Contexto) {
    this.#c = contexto;
  }

  /** Abre a operação, envia a foto e espera `estado: concluida`. */
  async verificar(params: VerificarLivenessPassivaParams): Promise<LivenessPassivaResultadoDto> {
    const { api } = this.#c;
    const envio: LivenessPassivaEnvioDto = { imagem: imagemParaBuffer(params.imagem, 'imagem') };
    if (params.modo) envio.modo = params.modo;

    const operacao = exigir(
      await api.v1.livenessPassiva.post({}, { headers: cabecalhosCriacao(params.chaveIdempotencia, params.cenarioSandbox) }),
      'a abertura da liveness passiva',
    );
    const id = exigirId(operacao.id, 'a abertura da liveness passiva');
    const uploadToken = exigirId(operacao.uploadToken, 'a abertura da liveness passiva');
    // Esta rota está na lista de repetição segura: o núcleo repete sozinho se a resposta se perder.
    await api.v1.livenessPassiva.byId(id).imagem.post(envio, { headers: { Authorization: `Bearer ${uploadToken}` } });
    return this.aguardar(id, { prazoMs: params.prazoMs, cancelamento: params.cancelamento });
  }

  async obter(id: string): Promise<LivenessPassivaResultadoDto> {
    return exigir(await this.#c.api.v1.livenessPassiva.byId(id).get(), 'a leitura da liveness passiva');
  }

  /** Espera `estado: concluida`. */
  aguardar(id: string, opcoes: OpcoesAguardarOperacao = {}): Promise<LivenessPassivaResultadoDto> {
    const { relogio } = this.#c.interno;
    return aguardar<LivenessPassivaResultadoDto>(
      (sinal) => lerComRetryAfter((config) => this.#c.api.v1.livenessPassiva.byId(id).get(config), relogio, 'a liveness passiva', sinal),
      (resultado) => resultado.estado === 'concluida',
      { prazoMs: opcoes.prazoMs ?? PRAZO_LIVENESS_PASSIVA_MS, cancelamento: opcoes.cancelamento, operacaoId: id, relogio },
    );
  }
}
