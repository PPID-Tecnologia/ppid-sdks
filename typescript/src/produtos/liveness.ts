import type { LivenessResultDto, OpenLivenessDto } from '../gerado/models/index.js';
import { SinalOption } from '../nucleo/middlewares.js';
import { aguardar, lerComRetryAfter } from './aguardar.js';
import { baixarPdf, cabecalhosCriacao, type Contexto, exigir, exigirId } from './contexto.js';
import type { OpcoesObter } from './aguardar.js';
import { lerDurantePropagacao, OperacoesRecentes } from './propagacao.js';

export interface AbrirSessaoParams {
  /** Para onde a página de captura volta (precisa estar na lista de URLs de retorno do Cliente). */
  returnUrl?: string;
  /** Estilo da página de captura criado no portal. */
  estiloId?: string;
  permitirPularCores?: boolean;
  chaveIdempotencia?: string;
  /** Só sandbox (`X-Sandbox-Scenario`). */
  cenarioSandbox?: string;
}

/** Sessão de Liveness ativa aberta: a pessoa abre `captureUrl` para fazer a captura. */
export interface SessaoLiveness {
  id: string;
  captureUrl: string;
  expiraEm: Date;
}

export interface OpcoesAguardarLiveness {
  /** Padrão: até `expiraEm` + 30 s (sessão aberta por este cliente) ou 10 min (sessão desconhecida). */
  prazoMs?: number;
  cancelamento?: AbortSignal;
}

/** Estados finais de `LivenessResultDto.estado` (contrato). */
const ESTADOS_FINAIS: ReadonlySet<string> = new Set(['aprovada', 'reprovada', 'inconclusiva', 'expirada', 'cancelada', 'falha_tecnica']);

export const FOLGA_LIVENESS_MS = 30_000;
export const PRAZO_LIVENESS_SEM_EXPIRACAO_MS = 600_000;

/** Liveness ativa: o SDK abre a sessão e lê o resultado; a captura em si (token de captura) fica fora. */
export class Liveness {
  readonly #c: Contexto;
  /** id da sessão aberta por este cliente → `expiraEm` em ms; entradas vencidas saem a cada abertura. */
  readonly #expiracoes = new Map<string, number>();
  readonly #recentes: OperacoesRecentes;

  constructor(contexto: Contexto) {
    this.#c = contexto;
    this.#recentes = new OperacoesRecentes(contexto.interno.relogio);
  }

  /** Abre a sessão e devolve só `id`, `captureUrl` e `expiraEm` (o token de captura nunca sai do SDK). */
  async abrirSessao(params: AbrirSessaoParams = {}): Promise<SessaoLiveness> {
    const corpo: OpenLivenessDto = {};
    if (params.returnUrl !== undefined) corpo.returnUrl = params.returnUrl;
    if (params.estiloId !== undefined) corpo.estiloId = params.estiloId;
    if (params.permitirPularCores !== undefined) corpo.permitirPularCores = params.permitirPularCores;
    const sessao = exigir(
      await this.#c.api.v1.liveness.sessoes.post(corpo, { headers: cabecalhosCriacao(params.chaveIdempotencia, params.cenarioSandbox) }),
      'a abertura da sessão de liveness',
    );
    const id = exigirId(sessao.id, 'a abertura da sessão de liveness');
    const captureUrl = exigirId(sessao.captureUrl, 'a abertura da sessão de liveness');
    const expiraEm = exigir(sessao.expiraEm, 'a abertura da sessão de liveness');
    const agora = this.#c.interno.relogio.agora();
    for (const [chave, ate] of this.#expiracoes) if (ate + FOLGA_LIVENESS_MS < agora) this.#expiracoes.delete(chave);
    this.#expiracoes.set(id, expiraEm.getTime());
    this.#recentes.registrar(id);
    return { id, captureUrl, expiraEm };
  }

  /** Lê a sessão. Logo depois da abertura por este cliente, espera até 15 s ela chegar ao KYC (404 é repetido). */
  async obter(id: string, opcoes: OpcoesObter = {}): Promise<LivenessResultDto> {
    const { cancelamento } = opcoes;
    const ler = () => this.#c.api.v1.liveness.sessoes.byId(id).get(cancelamento ? { options: [new SinalOption(cancelamento)] } : undefined);
    return exigir(await lerDurantePropagacao(ler, this.#recentes, id, this.#c.interno.relogio, cancelamento), 'a leitura da sessão de liveness');
  }

  /** Espera um estado final (inclusive `expirada`, que volta na hora em que o servidor a marca). */
  aguardar(id: string, opcoes: OpcoesAguardarLiveness = {}): Promise<LivenessResultDto> {
    const { relogio } = this.#c.interno;
    const expiraEm = this.#expiracoes.get(id);
    const prazoMs = opcoes.prazoMs ?? (expiraEm !== undefined ? Math.max(0, expiraEm - relogio.agora()) + FOLGA_LIVENESS_MS : PRAZO_LIVENESS_SEM_EXPIRACAO_MS);
    return aguardar<LivenessResultDto>(
      (sinal) => lerComRetryAfter((config) => this.#c.api.v1.liveness.sessoes.byId(id).get(config), relogio, 'a sessão de liveness', sinal),
      (resultado) => resultado.estado !== null && resultado.estado !== undefined && ESTADOS_FINAIS.has(resultado.estado),
      { prazoMs, cancelamento: opcoes.cancelamento, operacaoId: id, relogio, propagacao: () => this.#recentes.limite(id) },
    );
  }

  /** Relatório em PDF, em stream (o prazo de `timeoutMs` vale só até os cabeçalhos). */
  relatorioPdf(id: string): Promise<ReadableStream<Uint8Array>> {
    return baixarPdf(this.#c, `/v1/liveness/sessoes/${encodeURIComponent(id)}/relatorio.pdf`);
  }
}
