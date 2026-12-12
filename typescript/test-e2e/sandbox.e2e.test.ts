import { readFileSync } from 'node:fs';
import { beforeAll, describe, expect, it } from 'vitest';
import { PpidClient } from '../src/index.js';

// e2e na sandbox da PPID (tenant dedicado). Roda com `pnpm test:e2e`.
// Variáveis obrigatórias: PPID_SDK_TEST_KEY (chave sbx_key_), PPID_SDK_TEST_PRODUTO (prd_…
// de dossiê habilitado) e PPID_SDK_TEST_ENTRADAS (JSON das entradas). Faltou uma ⇒ falha.

const OBRIGATORIAS = ['PPID_SDK_TEST_KEY', 'PPID_SDK_TEST_PRODUTO', 'PPID_SDK_TEST_ENTRADAS'] as const;

function lerAmbiente(): { chave: string; produtoId: string; entradas: Record<string, unknown> } {
  const faltando = OBRIGATORIAS.filter((nome) => !process.env[nome]?.trim());
  if (faltando.length > 0) {
    throw new Error(
      `e2e na sandbox: faltam variáveis de ambiente: ${faltando.join(', ')}. ` +
        'Defina PPID_SDK_TEST_KEY (chave sbx_key_ do tenant dedicado), PPID_SDK_TEST_PRODUTO (prd_…) e ' +
        'PPID_SDK_TEST_ENTRADAS (JSON das entradas do produto). O e2e não é ignorado sem elas: falha.',
    );
  }
  const chave = process.env.PPID_SDK_TEST_KEY!.trim();
  if (!chave.startsWith('sbx_key_')) {
    // Nunca imprime a chave. Só a sandbox é aceita.
    throw new Error('e2e na sandbox: PPID_SDK_TEST_KEY precisa ser uma chave sbx_key_ (chaves de produção são recusadas).');
  }
  let entradas: unknown;
  try {
    entradas = JSON.parse(process.env.PPID_SDK_TEST_ENTRADAS!);
  } catch {
    throw new Error('e2e na sandbox: PPID_SDK_TEST_ENTRADAS não é um JSON válido.');
  }
  if (entradas === null || typeof entradas !== 'object' || Array.isArray(entradas)) {
    throw new Error('e2e na sandbox: PPID_SDK_TEST_ENTRADAS deve ser um objeto JSON.');
  }
  return { chave, produtoId: process.env.PPID_SDK_TEST_PRODUTO!.trim(), entradas: entradas as Record<string, unknown> };
}

const fixture = (nome: string): Uint8Array => new Uint8Array(readFileSync(new URL(`../../contrato/fixtures/${nome}`, import.meta.url)));

describe('e2e sandbox', () => {
  let cliente: PpidClient;
  let produtoId: string;
  let entradas: Record<string, unknown>;

  beforeAll(() => {
    const amb = lerAmbiente();
    produtoId = amb.produtoId;
    entradas = amb.entradas;
    cliente = new PpidClient({ chave: amb.chave });
  });

  it('E1_whoami', async () => {
    expect(cliente.ambiente).toBe('sandbox');
    const quem = await cliente.api.v1.whoami.get();
    expect(quem).toBeTruthy();
    expect(quem?.environment).toBe('sandbox');
    expect(quem?.tenantId).toBeTruthy();
  });

  it('E2_dossie_completo', async () => {
    const { dossie, resultado } = await cliente.dossies.criarEAguardarResultado({
      produtoId,
      entradas,
      cenarioSandbox: 'completo',
    });
    expect(dossie.outcome).toBe('complete');
    expect(resultado).toBeTruthy();
  });

  it('E3_facematch_match', async () => {
    const r = await cliente.facematch.verificar({
      documento: fixture('documento-sintetico.jpg'),
      selfie: fixture('rosto-sintetico.jpg'),
      cenarioSandbox: 'match',
    });
    expect(r.estado).toBe('concluida');
    expect(r.cenario).toBe('match');
  });

  it('E4_liveness_passiva_aprovada', async () => {
    const r = await cliente.livenessPassiva.verificar({
      imagem: fixture('rosto-sintetico.jpg'),
      cenarioSandbox: 'aprovada',
    });
    expect(r.estado).toBe('concluida');
  });

  it('E5_liveness_ativa_abre_sessao', async () => {
    const sessao = await cliente.liveness.abrirSessao({ cenarioSandbox: 'aprovada' });
    expect(sessao.captureUrl.startsWith('https://')).toBe(true);
    expect(Object.keys(sessao).sort()).toEqual(['captureUrl', 'expiraEm', 'id']);
    const lida = await cliente.liveness.obter(sessao.id);
    // Ainda não foi capturada: sem estado final.
    expect(['aprovada', 'reprovada', 'inconclusiva', 'expirada', 'cancelada', 'falha_tecnica']).not.toContain(lida.estado);
  });

  it('E7_liveness_passiva_abre_captura', async () => {
    const aberta = await cliente.livenessPassiva.abrirCaptura({ cenarioSandbox: 'aprovada' });
    expect(Object.keys(aberta).sort()).toEqual(['captureUrl', 'expiraEm', 'id']);
    // Sem imprimir a URL: o token de captura está no fragmento.
    expect(aberta.captureUrl.startsWith('https://')).toBe(true);
    expect(aberta.captureUrl.includes('#t=')).toBe(true);
    const lida = await cliente.livenessPassiva.obter(aberta.id);
    // Ninguém capturou ainda: a operação espera o envio da página.
    expect(lida.estado).toBe('aguardando_envio');
  });

  it('E6_idempotencia', async () => {
    const chaveIdempotencia = crypto.randomUUID();
    const a = await cliente.dossies.criar({ produtoId, entradas, chaveIdempotencia, cenarioSandbox: 'completo' });
    const b = await cliente.dossies.criar({ produtoId, entradas, chaveIdempotencia, cenarioSandbox: 'completo' });
    expect(a.id).toBeTruthy();
    expect(b.id).toBe(a.id);
  });
});
