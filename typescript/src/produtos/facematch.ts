import type { FacematchImagesDto, FacematchResultDto, OpenFacematchDto } from '../gerado/models/index.js';
import { PpidError } from '../nucleo/erros.js';
import { aguardar, lerComRetryAfter, type OpcoesAguardarOperacao } from './aguardar.js';
import { baixarPdf, cabecalhosCriacao, type Contexto, exigir, exigirId } from './contexto.js';
import { type Imagem, imagemParaBuffer } from './imagem.js';

export interface VerificarFacematchParams {
  /** Foto do documento: bytes ou base64. */
  documento: Imagem;
  /** Selfie. Obrigatória sem `livenessSessionId`; com ele, proibida. */
  selfie?: Imagem;
  /** Liveness aprovada cuja selfie é comparada com o documento. */
  livenessSessionId?: string;
  chaveIdempotencia?: string;
  /** Só sandbox (`X-Sandbox-Scenario`), ex.: `match`. */
  cenarioSandbox?: string;
  /** Padrão 60000 (60 s). */
  prazoMs?: number;
  cancelamento?: AbortSignal;
}

export const PRAZO_FACEMATCH_MS = 60_000;

/** Falha sem resposta do servidor (conexão caída ou tempo): o envio pode ou não ter chegado. */
function semResposta(erro: unknown): boolean {
  return erro instanceof PpidError && erro.status === 0 && (erro.code === 'FALHA_DE_REDE' || erro.code === 'TEMPO_ESGOTADO');
}

/** FaceMatch: documento contra selfie (ou contra uma Liveness aprovada). */
export class Facematch {
  readonly #c: Contexto;

  constructor(contexto: Contexto) {
    this.#c = contexto;
  }

  /** Abre a operação, envia as imagens e espera `estado: concluida`. */
  async verificar(params: VerificarFacematchParams): Promise<FacematchResultDto> {
    const { api } = this.#c;
    const imagens: FacematchImagesDto = { documento: imagemParaBuffer(params.documento, 'documento') };
    if (params.selfie !== undefined) imagens.selfie = imagemParaBuffer(params.selfie, 'selfie');
    const abrir: OpenFacematchDto = {};
    if (params.livenessSessionId) abrir.livenessSessionId = params.livenessSessionId;

    const operacao = exigir(
      await api.v1.facematch.post(abrir, { headers: cabecalhosCriacao(params.chaveIdempotencia, params.cenarioSandbox) }),
      'a abertura do FaceMatch',
    );
    const id = exigirId(operacao.id, 'a abertura do FaceMatch');
    // O uploadToken vive só aqui, nesta variável local.
    const uploadToken = exigirId(operacao.uploadToken, 'a abertura do FaceMatch');

    const enviar = () => api.v1.facematch.byId(id).imagens.post(imagens, { headers: { Authorization: `Bearer ${uploadToken}` } });
    try {
      await enviar();
    } catch (erro) {
      if (!semResposta(erro)) throw erro;
      // Resposta perdida: o middleware não repete POST sem chave, então repetimos uma vez aqui.
      try {
        await enviar();
      } catch (repeticao) {
        const jaRecebido = repeticao instanceof PpidError && repeticao.status === 409 && repeticao.code === 'OPERATION_NOT_OPEN';
        if (!jaRecebido) throw repeticao;
        const atual = await this.obter(id);
        if (atual.estado === 'aberta') throw repeticao;
      }
    }
    return this.aguardar(id, { prazoMs: params.prazoMs, cancelamento: params.cancelamento });
  }

  async obter(id: string): Promise<FacematchResultDto> {
    return exigir(await this.#c.api.v1.facematch.byId(id).get(), 'a leitura do FaceMatch');
  }

  /** Espera `estado: concluida`. */
  aguardar(id: string, opcoes: OpcoesAguardarOperacao = {}): Promise<FacematchResultDto> {
    const { relogio } = this.#c.interno;
    return aguardar<FacematchResultDto>(
      (sinal) => lerComRetryAfter((config) => this.#c.api.v1.facematch.byId(id).get(config), relogio, 'o FaceMatch', sinal),
      (resultado) => resultado.estado === 'concluida',
      { prazoMs: opcoes.prazoMs ?? PRAZO_FACEMATCH_MS, cancelamento: opcoes.cancelamento, operacaoId: id, relogio },
    );
  }

  /** Relatório em PDF, em stream (o prazo de `timeoutMs` vale só até os cabeçalhos). */
  relatorioPdf(id: string): Promise<ReadableStream<Uint8Array>> {
    return baixarPdf(this.#c, `/v1/facematch/${encodeURIComponent(id)}/relatorio.pdf`);
  }
}
