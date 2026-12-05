/** Erro de validação de um campo (`errors[]` do `problem+json`). */
export interface ErroCampo {
  /** JSON Pointer do campo no corpo enviado (ex.: `/inputs/cpf`), ou `null`. */
  readonly pointer: string | null;
  /** Código estável do erro do campo, ou `null`. */
  readonly code: string | null;
  readonly detail: string | null;
}

/** Campos do `application/problem+json` (ProblemDto) da API. */
export interface ProblemaCampos {
  status: number;
  code?: string | null;
  title?: string | null;
  detail?: string | null;
  retryable?: boolean | null;
  correlationId?: string | null;
  instance?: string | null;
  type?: string | null;
  erros?: readonly ErroCampo[] | null;
}

/** Erro devolvido pela API (ou falha de rede/tempo/chave, com `status` 0). Nunca carrega chave nem token. */
export class PpidError extends Error {
  readonly status: number;
  readonly code: string | null;
  readonly title: string | null;
  readonly detail: string | null;
  readonly retryable: boolean;
  readonly correlationId: string | null;
  readonly instance: string | null;
  readonly type: string | null;
  /** Erros por campo (`errors[]` do `problem+json`, ex.: validação 400); vazio quando o servidor não mandou. */
  readonly erros: readonly ErroCampo[];

  constructor(campos: ProblemaCampos) {
    const titulo = campos.title ?? (campos.status ? `Erro HTTP ${campos.status}` : 'Falha na chamada');
    super(
      `${titulo}${campos.detail ? `: ${campos.detail}` : ''} (status ${campos.status}${campos.code ? `, ${campos.code}` : ''}${campos.correlationId ? `, correlationId ${campos.correlationId}` : ''})`,
    );
    this.name = 'PpidError';
    this.status = campos.status;
    this.code = campos.code ?? null;
    this.title = campos.title ?? null;
    this.detail = campos.detail ?? null;
    this.retryable = campos.retryable ?? false;
    this.correlationId = campos.correlationId ?? null;
    this.instance = campos.instance ?? null;
    this.type = campos.type ?? null;
    this.erros = Object.freeze([...(campos.erros ?? [])].map((e) => Object.freeze({ ...e })));
  }
}

/** O prazo de espera de uma operação acabou antes do resultado final. */
export class PpidTempoEsgotado extends Error {
  readonly operacaoId: string;

  constructor(operacaoId: string, prazoMs: number) {
    super(`O prazo de ${prazoMs} ms acabou antes do resultado final da operação ${operacaoId}.`);
    this.name = 'PpidTempoEsgotado';
    this.operacaoId = operacaoId;
  }
}

function texto(valor: unknown): string | null {
  return typeof valor === 'string' ? valor : null;
}

/** Lê `errors: [{ pointer, code, detail }]`; só esses três campos, só texto. */
function errosDeCampo(valor: unknown): ErroCampo[] {
  if (!Array.isArray(valor)) return [];
  return valor
    .filter((e): e is Record<string, unknown> => e !== null && typeof e === 'object' && !Array.isArray(e))
    .map((e) => ({ pointer: texto(e.pointer), code: texto(e.code), detail: texto(e.detail) }));
}

/** Monta um `PpidError` a partir do corpo `problem+json` (ou de um erro OAuth `{ error, error_description }`). */
export function erroDeProblema(status: number, corpo: unknown): PpidError {
  const o = corpo !== null && typeof corpo === 'object' ? (corpo as Record<string, unknown>) : {};
  return new PpidError({
    status: typeof o.status === 'number' ? o.status : status,
    code: texto(o.code) ?? texto(o.error),
    title: texto(o.title),
    detail: texto(o.detail) ?? texto(o.error_description),
    retryable: typeof o.retryable === 'boolean' ? o.retryable : null,
    correlationId: texto(o.correlationId),
    instance: texto(o.instance),
    type: texto(o.type),
    erros: errosDeCampo(o.errors),
  });
}

/** Converte o que o Kiota lançou (ProblemDto, ApiError genérico) em `PpidError`; o resto passa como está. */
export function converterErro(erro: unknown): unknown {
  if (erro instanceof PpidError || erro instanceof PpidTempoEsgotado) return erro;
  if (erro !== null && typeof erro === 'object') {
    const e = erro as Record<string, unknown>;
    const status = typeof e.responseStatusCode === 'number' ? e.responseStatusCode : undefined;
    if (status !== undefined) {
      return new PpidError({
        status,
        code: texto(e.code),
        title: texto(e.title),
        detail: texto(e.detail),
        retryable: typeof e.retryable === 'boolean' ? e.retryable : null,
        correlationId: texto(e.correlationId),
        instance: texto(e.instance),
        type: texto(e.type),
        erros: errosDeCampo(e.errors),
      });
    }
  }
  return erro;
}
