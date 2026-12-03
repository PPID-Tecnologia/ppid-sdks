import type { AdmitDossierDto, DossierDto, DossierResultDto } from '../gerado/models/index.js';
import { type Contexto, cabecalhosCriacao, exigir } from './contexto.js';
import { aguardar, lerComRetryAfter } from './aguardar.js';

export interface CriarDossieParams {
  /** `prd_…` de um produto de dossiê habilitado. */
  produtoId: string;
  /** Entradas do produto, como no corpo da API (`inputs`). */
  entradas: Record<string, unknown>;
  /** Repetir com a mesma chave devolve o mesmo dossiê. Sem ela o SDK gera uma. */
  chaveIdempotencia?: string;
  /** Só sandbox (`X-Sandbox-Scenario`), ex.: `completo`. */
  cenarioSandbox?: string;
}

export interface OpcoesAguardarDossie {
  /** Padrão 150000 (150 s). */
  prazoMs?: number;
  cancelamento?: AbortSignal;
}

export interface DossieEResultado {
  dossie: DossierDto;
  resultado: DossierResultDto;
}

export const PRAZO_DOSSIE_MS = 150_000;

/** Dossiês: admissão, leitura, espera do desfecho, resultado e cancelamento. */
export class Dossies {
  readonly #c: Contexto;

  constructor(contexto: Contexto) {
    this.#c = contexto;
  }

  async criar(params: CriarDossieParams): Promise<DossierDto> {
    const entradas: AdmitDossierDto['inputs'] = { additionalData: { ...params.entradas } };
    const corpo: AdmitDossierDto = { productId: params.produtoId, inputs: entradas };
    const dossie = await this.#c.api.v1.dossies.post(corpo, { headers: cabecalhosCriacao(params.chaveIdempotencia, params.cenarioSandbox) });
    return exigir(dossie, 'a criação do dossiê');
  }

  async obter(id: string): Promise<DossierDto> {
    return exigir(await this.#c.api.v1.dossies.byDossierId(id).get(), 'a leitura do dossiê');
  }

  /** Espera `outcome` deixar de ser nulo (dossiê assentado). */
  async aguardar(id: string, opcoes: OpcoesAguardarDossie = {}): Promise<DossierDto> {
    const { relogio } = this.#c.interno;
    return aguardar<DossierDto>(
      (sinal) => lerComRetryAfter((config) => this.#c.api.v1.dossies.byDossierId(id).get(config), relogio, 'o dossiê', sinal),
      (dossie) => dossie.outcome !== null && dossie.outcome !== undefined,
      { prazoMs: opcoes.prazoMs ?? PRAZO_DOSSIE_MS, cancelamento: opcoes.cancelamento, operacaoId: id, relogio },
    );
  }

  /** Resultado do dossiê (`GET /v1/dossie-resultados/{id}`), disponível depois de assentado. */
  async resultado(id: string): Promise<DossierResultDto> {
    return exigir(await this.#c.api.v1.dossieResultados.byDos(id).get(), 'o resultado do dossiê');
  }

  async criarEAguardarResultado(params: CriarDossieParams, opcoes: OpcoesAguardarDossie = {}): Promise<DossieEResultado> {
    const criado = await this.criar(params);
    const id = exigir(criado.id, 'a criação do dossiê');
    const dossie = await this.aguardar(id, opcoes);
    const resultado = await this.resultado(id);
    return { dossie, resultado };
  }

  /** Pede o cancelamento; repetir é seguro. */
  async cancelar(id: string): Promise<DossierDto> {
    return exigir(await this.#c.api.v1.dossies.byDossierId(id).cancel.post(), 'o cancelamento do dossiê');
  }
}
