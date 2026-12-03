import type { FacematchImagesDto, FacematchResultDto, OpenFacematchDto } from '../gerado/models/index.js';
import { PpidError } from '../nucleo/erros.js';
import { SinalOption } from '../nucleo/middlewares.js';
import { aguardar, lerComRetryAfter, type OpcoesAguardarOperacao, type OpcoesObter } from './aguardar.js';
import { baixarPdf, cabecalhosCriacao, type Contexto, exigir, exigirId } from './contexto.js';
import { type Imagem, imagemParaBuffer } from './imagem.js';
import { JANELA_PROPAGACAO_MS, lerDurantePropagacao, naoPronta, OperacoesRecentes, repetirDurantePropagacao } from './propagacao.js';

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
  /**
   * Prazo da espera pelo resultado, em ms. Padrão 60000 (60 s). Também limita a espera pela operação chegar ao KYC
   * no envio das imagens (sem ele, 15 s).
   */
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
  readonly #recentes: OperacoesRecentes;

  constructor(contexto: Contexto) {
    this.#c = contexto;
    this.#recentes = new OperacoesRecentes(contexto.interno.relogio);
  }

  /** Abre a operação, envia as imagens e espera `estado: concluida`. */
  async verificar(params: VerificarFacematchParams): Promise<FacematchResultDto> {
    const { api, interno } = this.#c;
    const imagens: FacematchImagesDto = { documento: imagemParaBuffer(params.documento, 'documento') };
    if (params.selfie !== undefined) imagens.selfie = imagemParaBuffer(params.selfie, 'selfie');
    const abrir: OpenFacematchDto = {};
    if (params.livenessSessionId) abrir.livenessSessionId = params.livenessSessionId;

    const operacao = exigir(
      await api.v1.facematch.post(abrir, { headers: cabecalhosCriacao(params.chaveIdempotencia, params.cenarioSandbox) }),
      'a abertura do FaceMatch',
    );
    const id = exigirId(operacao.id, 'a abertura do FaceMatch');
    this.#recentes.registrar(id);
    // O uploadToken vive só aqui, nesta variável local.
    const uploadToken = exigirId(operacao.uploadToken, 'a abertura do FaceMatch');

    const { cancelamento } = params;
    const opcoesEnvio = cancelamento ? [new SinalOption(cancelamento)] : undefined;
    const enviarUmaVez = () =>
      api.v1.facematch.byId(id).imagens.post(imagens, { headers: { Authorization: `Bearer ${uploadToken}` }, options: opcoesEnvio });
    // 409 OPERATION_NOT_READY: a operação ainda não chegou ao KYC e o envio não foi aceito; repete até o prazo.
    const limiteEnvio = interno.relogio.agora() + (params.prazoMs ?? JANELA_PROPAGACAO_MS);
    const enviar = () => repetirDurantePropagacao(enviarUmaVez, naoPronta, limiteEnvio, interno.relogio, cancelamento);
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
        const atual = await this.obter(id, { cancelamento });
        if (atual.estado === 'aberta') throw repeticao;
      }
    }
    return this.aguardar(id, { prazoMs: params.prazoMs, cancelamento: params.cancelamento });
  }

  /** Lê a operação. Logo depois da criação por este cliente, espera até 15 s ela chegar ao KYC (404 é repetido). */
  async obter(id: string, opcoes: OpcoesObter = {}): Promise<FacematchResultDto> {
    const { cancelamento } = opcoes;
    const ler = () => this.#c.api.v1.facematch.byId(id).get(cancelamento ? { options: [new SinalOption(cancelamento)] } : undefined);
    return exigir(await lerDurantePropagacao(ler, this.#recentes, id, this.#c.interno.relogio, cancelamento), 'a leitura do FaceMatch');
  }

  /** Espera `estado: concluida`. */
  aguardar(id: string, opcoes: OpcoesAguardarOperacao = {}): Promise<FacematchResultDto> {
    const { relogio } = this.#c.interno;
    return aguardar<FacematchResultDto>(
      (sinal) => lerComRetryAfter((config) => this.#c.api.v1.facematch.byId(id).get(config), relogio, 'o FaceMatch', sinal),
      (resultado) => resultado.estado === 'concluida',
      {
        prazoMs: opcoes.prazoMs ?? PRAZO_FACEMATCH_MS,
        cancelamento: opcoes.cancelamento,
        operacaoId: id,
        relogio,
        propagacao: () => this.#recentes.limite(id),
      },
    );
  }

  /** Relatório em PDF, em stream (o prazo de `timeoutMs` vale só até os cabeçalhos). */
  relatorioPdf(id: string): Promise<ReadableStream<Uint8Array>> {
    return baixarPdf(this.#c, `/v1/facematch/${encodeURIComponent(id)}/relatorio.pdf`);
  }
}
