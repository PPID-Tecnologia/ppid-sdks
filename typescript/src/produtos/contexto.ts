import type { PpidApi } from '../gerado/ppidApi.js';
import { PpidError } from '../nucleo/erros.js';
import type { NucleoInterno } from '../cliente.js';

/** O que as fachadas de produto precisam do cliente. */
export interface Contexto {
  api: PpidApi;
  interno: NucleoInterno;
}

/** Cabeçalhos opcionais comuns às criações: `Idempotency-Key` e `X-Sandbox-Scenario`. */
export function cabecalhosCriacao(chaveIdempotencia?: string, cenarioSandbox?: string): Record<string, string> {
  const cabecalhos: Record<string, string> = {};
  if (chaveIdempotencia) cabecalhos['Idempotency-Key'] = chaveIdempotencia;
  if (cenarioSandbox) cabecalhos['X-Sandbox-Scenario'] = cenarioSandbox;
  return cabecalhos;
}

/** Corpo vazio onde a API devia devolver conteúdo. */
export function exigir<T>(valor: T | undefined | null, operacao: string): T {
  if (valor === undefined || valor === null) {
    throw new PpidError({ status: 0, code: 'RESPOSTA_VAZIA', title: 'Resposta vazia', detail: `A API não devolveu corpo em ${operacao}.` });
  }
  return valor;
}

/** Texto não vazio, ou erro de uso. */
export function exigirId(valor: string | null | undefined, operacao: string): string {
  if (!valor) throw new PpidError({ status: 0, code: 'RESPOSTA_INVALIDA', title: 'Resposta inválida', detail: `A API não devolveu o id em ${operacao}.` });
  return valor;
}

/** Leitura em stream de um PDF pela cadeia de middlewares (token, retentativa, erros); o corpo não tem prazo. */
export async function baixarPdf(contexto: Contexto, caminho: string): Promise<ReadableStream<Uint8Array>> {
  const { interno } = contexto;
  const resposta = await interno.http.executeFetch(`${interno.urlBase}${caminho}`, { method: 'GET', headers: { Accept: 'application/pdf' } });
  if (!resposta.body) throw new PpidError({ status: resposta.status, code: 'RESPOSTA_VAZIA', title: 'Resposta vazia', detail: 'O relatório veio sem conteúdo.' });
  return resposta.body;
}
