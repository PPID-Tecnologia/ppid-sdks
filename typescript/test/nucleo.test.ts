import { inspect } from 'node:util';
import { afterEach, describe, expect, it } from 'vitest';
import { PpidClient, PpidError, PpidTempoEsgotado, type OpcoesPpidClient } from '../src/index.js';
import { SinalOption } from '../src/nucleo/middlewares.js';
import { lerRetryAfter } from '../src/nucleo/retry-after.js';
import {
  CAMINHO_TOKEN,
  derrubar,
  gerarChave,
  iniciarServidor,
  problema,
  RelogioFalso,
  responder,
  tokenOk,
  type ChaveDeTeste,
  type Manipulador,
  type Servidor,
} from './ensaio/servidor.js';

const abertos: Servidor[] = [];

afterEach(async () => {
  await Promise.all(abertos.splice(0).map((s) => s.fechar()));
});

interface Cenario {
  srv: Servidor;
  chave: ChaveDeTeste;
  cliente: PpidClient;
  trocas(): number;
}

/** Sobe o servidor de ensaio (rota de token embutida) e um cliente apontado para ele. */
async function montar(api: Manipulador, opcoes: Partial<OpcoesPpidClient> = {}, token?: Manipulador): Promise<Cenario> {
  const chave = gerarChave();
  const srv = await iniciarServidor((chamada, res, n, req) =>
    chamada.caminho === CAMINHO_TOKEN ? (token ?? ((_c, r, i) => tokenOk(r, i + 1)))(chamada, res, n, req) : api(chamada, res, n, req),
  );
  abertos.push(srv);
  const cliente = new PpidClient({ chave: chave.chave, urlBase: srv.url, ...opcoes });
  return { srv, chave, cliente, trocas: () => srv.doCaminho('POST', CAMINHO_TOKEN).length };
}

const lista: Manipulador = (_c, res) => responder(res, 200, { itens: [] });

async function falha(promessa: Promise<unknown>): Promise<PpidError> {
  try {
    await promessa;
  } catch (erro) {
    expect(erro).toBeInstanceOf(PpidError);
    return erro as PpidError;
  }
  throw new Error('Era esperado um erro');
}

describe('núcleo', () => {
  it('C01 primeira chamada troca a chave por token e segue com Bearer', async () => {
    const { srv, chave, cliente } = await montar(lista);
    await cliente.api.v1.dossies.get();
    const trocas = srv.doCaminho('POST', CAMINHO_TOKEN);
    expect(trocas).toHaveLength(1);
    expect(trocas[0]!.cabecalhos.authorization).toBe(`Basic ${Buffer.from(`${chave.clientId}:${chave.chave}`).toString('base64')}`);
    expect(trocas[0]!.corpo).toBe('grant_type=client_credentials');
    expect(trocas[0]!.cabecalhos['content-type']).toContain('application/x-www-form-urlencoded');
    const chamadas = srv.doCaminho('GET', '/v1/dossies');
    expect(chamadas).toHaveLength(1);
    expect(chamadas[0]!.cabecalhos.authorization).toBe('Bearer tok-1');
  });

  it('C02 duas chamadas dentro da validade fazem uma troca', async () => {
    const { cliente, trocas } = await montar(lista);
    await cliente.api.v1.dossies.get();
    await cliente.api.v1.dossies.get();
    expect(trocas()).toBe(1);
  });

  it('C03 token com 60 s é renovado quando faltam 9 s (relógio avança 51 s)', async () => {
    const relogio = new RelogioFalso();
    const { srv, cliente, trocas } = await montar(lista, { relogio });
    await cliente.api.v1.dossies.get();
    relogio.avancar(49_000);
    await cliente.api.v1.dossies.get();
    expect(trocas()).toBe(1);
    relogio.avancar(2_000); // 51 s no total
    await cliente.api.v1.dossies.get();
    expect(trocas()).toBe(2);
    expect(srv.doCaminho('GET', '/v1/dossies')[2]!.cabecalhos.authorization).toBe('Bearer tok-2');
  });

  it('C04 uma troca com chamadas concorrentes a frio', async () => {
    const { cliente, trocas } = await montar(lista, {}, async (_c, res, n) => {
      await new Promise((r) => setTimeout(r, 80));
      tokenOk(res, n + 1);
    });
    await Promise.all(Array.from({ length: 10 }, () => cliente.api.v1.dossies.get()));
    expect(trocas()).toBe(1);
  });

  it('C05 401 invalida o token, troca de novo e repete uma vez', async () => {
    const { srv, cliente, trocas } = await montar((c, res) =>
      c.cabecalhos.authorization === 'Bearer tok-1' ? problema(res, 401, { code: 'UNAUTHORIZED' }) : responder(res, 200, { itens: [] }),
    );
    await cliente.api.v1.dossies.get();
    expect(trocas()).toBe(2);
    expect(srv.doCaminho('GET', '/v1/dossies').map((c) => c.cabecalhos.authorization)).toEqual(['Bearer tok-1', 'Bearer tok-2']);
  });

  it('C05 segundo 401 vira PpidError 401', async () => {
    const { srv, cliente, trocas } = await montar((_c, res) => problema(res, 401, { code: 'UNAUTHORIZED' }));
    const erro = await falha(cliente.api.v1.dossies.get());
    expect(erro.status).toBe(401);
    expect(trocas()).toBe(2);
    expect(srv.doCaminho('GET', '/v1/dossies')).toHaveLength(2);
  });

  it('C06 troca com 401 invalid_client não repete', async () => {
    const { srv, cliente } = await montar(lista, {}, (_c, res) => problema(res, 401, { code: 'invalid_client' }));
    const erro = await falha(cliente.api.v1.dossies.get());
    expect(erro.status).toBe(401);
    expect(erro.code).toBe('invalid_client');
    expect(srv.doCaminho('POST', CAMINHO_TOKEN)).toHaveLength(1);
    expect(srv.doCaminho('GET', '/v1/dossies')).toHaveLength(0);
  });

  it('C06 troca com 403 ENVIRONMENT_NOT_ALLOWED não repete', async () => {
    const { srv, cliente } = await montar(lista, {}, (_c, res) => problema(res, 403, { code: 'ENVIRONMENT_NOT_ALLOWED' }));
    const erro = await falha(cliente.api.v1.dossies.get());
    expect(erro.status).toBe(403);
    expect(erro.code).toBe('ENVIRONMENT_NOT_ALLOWED');
    expect(srv.doCaminho('POST', CAMINHO_TOKEN)).toHaveLength(1);
  });

  it('C06 troca com 429 slow_down e Retry-After 1 espera ao menos 1 s e repete', async () => {
    const relogio = new RelogioFalso();
    const { cliente, trocas } = await montar(
      lista,
      { relogio },
      (_c, res, n) => (n === 0 ? problema(res, 429, { code: 'slow_down' }, { 'Retry-After': '1' }) : tokenOk(res, n)),
    );
    await cliente.api.v1.dossies.get();
    expect(trocas()).toBe(2);
    expect(relogio.esperas[0]).toBeGreaterThanOrEqual(1000);
  });

  it('C07 503 com Retry-After 1 espera ao menos 1 s de verdade e tem sucesso', async () => {
    const { srv, cliente } = await montar((_c, res, n) => (n === 0 ? problema(res, 503, {}, { 'Retry-After': '1' }) : responder(res, 200, { itens: [] })));
    await cliente.api.v1.dossies.get();
    const [a, b] = srv.doCaminho('GET', '/v1/dossies');
    expect(b!.chegouEm - a!.chegouEm).toBeGreaterThanOrEqual(950);
  });

  it.each([429, 502, 504])('C07 %i é repetido (Retry-After ou backoff)', async (status) => {
    const relogio = new RelogioFalso();
    const comRetryAfter = status === 429;
    const { srv, cliente } = await montar(
      (_c, res, n) => (n === 0 ? problema(res, status, {}, comRetryAfter ? { 'Retry-After': '1' } : {}) : responder(res, 200, { itens: [] })),
      { relogio },
    );
    await cliente.api.v1.dossies.get();
    expect(srv.doCaminho('GET', '/v1/dossies')).toHaveLength(2);
    if (comRetryAfter) expect(relogio.esperas[0]).toBe(1000);
    else {
      expect(relogio.esperas[0]).toBeGreaterThanOrEqual(250);
      expect(relogio.esperas[0]).toBeLessThanOrEqual(500);
    }
  });

  it('C07 conexão fechada sem resposta é repetida', async () => {
    const relogio = new RelogioFalso();
    const { srv, cliente } = await montar((_c, res, n) => (n === 0 ? derrubar(res) : responder(res, 200, { itens: [] })), { relogio });
    await cliente.api.v1.dossies.get();
    expect(srv.doCaminho('GET', '/v1/dossies')).toHaveLength(2);
    expect(relogio.esperas).toHaveLength(1);
  });

  it('C07b Retry-After em data HTTP 2 s à frente espera até a data', async () => {
    const relogio = new RelogioFalso();
    const data = new Date(relogio.agora() + 2000).toUTCString();
    const { cliente } = await montar((_c, res, n) => (n === 0 ? problema(res, 503, {}, { 'Retry-After': data }) : responder(res, 200, { itens: [] })), { relogio });
    await cliente.api.v1.dossies.get();
    expect(relogio.esperas[0]).toBe(2000);
  });

  it('C07b só aceita data em IMF-fixdate (outros formatos de data são ignorados)', () => {
    const agora = Date.parse('2026-12-02T12:00:00Z');
    expect(lerRetryAfter('Wed, 02 Dec 2026 12:00:05 GMT', agora)).toBe(5000);
    expect(lerRetryAfter('Wednesday, 02-Dec-26 12:00:05 GMT', agora)).toBeUndefined();
    expect(lerRetryAfter('2026-12-02T12:00:05Z', agora)).toBeUndefined();
    expect(lerRetryAfter('Wed Dec  2 12:00:05 2026', agora)).toBeUndefined();
    expect(lerRetryAfter('3', agora)).toBe(3000);
  });

  it('C08 quatro 503 com o padrão de 3 retentativas dão PpidError 503 após 4 tentativas', async () => {
    const relogio = new RelogioFalso();
    const { srv, cliente } = await montar((_c, res) => problema(res, 503, { code: 'SERVICE_UNAVAILABLE' }), { relogio });
    const erro = await falha(cliente.api.v1.dossies.get());
    expect(erro.status).toBe(503);
    expect(srv.doCaminho('GET', '/v1/dossies')).toHaveLength(4);
    expect(relogio.esperas).toHaveLength(3);
  });

  it('C09 POST /v1/dossies sem chave informada leva Idempotency-Key UUID v4 igual nas duas tentativas', async () => {
    const relogio = new RelogioFalso();
    const { srv, cliente } = await montar((_c, res, n) => (n === 0 ? problema(res, 503) : responder(res, 201, { id: 'dos_1' })), { relogio });
    const dossie = await cliente.api.v1.dossies.post({ productId: 'prd_1', inputs: {} });
    expect(dossie?.id).toBe('dos_1');
    const chamadas = srv.doCaminho('POST', '/v1/dossies');
    expect(chamadas).toHaveLength(2);
    const chave = chamadas[0]!.cabecalhos['idempotency-key'] as string;
    expect(chave).toMatch(/^[0-9a-f]{8}-[0-9a-f]{4}-4[0-9a-f]{3}-[89ab][0-9a-f]{3}-[0-9a-f]{12}$/);
    expect(chamadas[1]!.cabecalhos['idempotency-key']).toBe(chave);
  });

  it('C09 chave de idempotência informada é respeitada', async () => {
    const { srv, cliente } = await montar((_c, res) => responder(res, 201, { id: 'dos_1' }));
    await cliente.api.v1.dossies.post(
      { productId: 'prd_1', inputs: {} },
      { headers: { 'Idempotency-Key': 'minha-chave-1' } },
    );
    expect(srv.doCaminho('POST', '/v1/dossies')[0]!.cabecalhos['idempotency-key']).toBe('minha-chave-1');
  });

  it('C10 POST de envio de imagens recebe 503 e não repete', async () => {
    const { srv, cliente } = await montar((_c, res) => problema(res, 503, { code: 'SERVICE_UNAVAILABLE' }));
    const erro = await falha(cliente.api.v1.facematch.byId('fcm_1').imagens.post({ documento: new Uint8Array([1, 2, 3]).buffer }));
    expect(erro.status).toBe(503);
    expect(srv.doCaminho('POST', '/v1/facematch/fcm_1/imagens')).toHaveLength(1);
  });

  it('C11 problem+json vira PpidError com todos os campos e sem chave nem token no texto', async () => {
    const { chave, cliente } = await montar((_c, res) =>
      problema(res, 404, { code: 'NOT_FOUND', title: 'Não encontrado', detail: 'O dossiê não existe.', retryable: false, correlationId: 'cor_123' }),
    );
    const erro = await falha(cliente.api.v1.dossies.byDossierId('dos_x').get());
    expect(erro).toMatchObject({ status: 404, code: 'NOT_FOUND', title: 'Não encontrado', detail: 'O dossiê não existe.', retryable: false, correlationId: 'cor_123' });
    const texto = `${erro.message} ${String(erro)} ${JSON.stringify(erro)} ${erro.stack}`;
    expect(texto).not.toContain(chave.chave);
    expect(texto).not.toContain(chave.segredo);
    expect(texto).not.toContain('tok-1');
  });

  it('C11b 413 com PAYLOAD_TOO_LARGE vira PpidError 413 sem retentativa', async () => {
    const { srv, cliente } = await montar((_c, res) => problema(res, 413, { code: 'PAYLOAD_TOO_LARGE', title: 'Imagem grande demais' }));
    const erro = await falha(cliente.api.v1.facematch.byId('fcm_1').imagens.post({ selfie: new Uint8Array([1]).buffer }));
    expect(erro.status).toBe(413);
    expect(erro.code).toBe('PAYLOAD_TOO_LARGE');
    expect(srv.doCaminho('POST', '/v1/facematch/fcm_1/imagens')).toHaveLength(1);
  });

  it('C12 chave malformada falha na construção, sem rede e sem a chave na mensagem', () => {
    const boa = gerarChave().chave;
    const ruins = [
      'abc',
      boa.replace(/^sbx_key_/, ''),
      boa.slice(0, -1), // CRC curto
      `${boa.slice(0, -1)}${boa.endsWith('0') ? '1' : '0'}`, // CRC errado
      boa.replace('sbx_key_', 'xyz_key_'),
    ];
    for (const ruim of ruins) {
      let erro: unknown;
      try {
        new PpidClient({ chave: ruim, urlBase: 'http://127.0.0.1:1' });
      } catch (e) {
        erro = e;
      }
      expect(erro).toBeInstanceOf(PpidError);
      expect((erro as PpidError).code).toBe('CHAVE_INVALIDA');
      expect((erro as PpidError).message).not.toContain(ruim);
    }
  });

  it('C12 chave válida informa o ambiente', () => {
    expect(new PpidClient({ chave: gerarChave('sandbox').chave }).ambiente).toBe('sandbox');
    expect(new PpidClient({ chave: gerarChave('producao').chave }).ambiente).toBe('producao');
  });

  it('C18 o logger nunca recebe chave, segredo, access_token nem uploadToken', async () => {
    const linhas: string[] = [];
    const logger = { log: (nivel: string, evento: string, dados?: Record<string, unknown>) => void linhas.push(JSON.stringify({ nivel, evento, dados })) };
    const relogio = new RelogioFalso();
    const { chave, cliente } = await montar(
      (c, res, n) => {
        if (c.caminho === '/v1/dossies' && c.metodo === 'POST') return n === 0 ? problema(res, 503) : responder(res, 201, { id: 'dos_1' });
        if (c.caminho === '/v1/facematch') return responder(res, 201, { id: 'fcm_1', uploadToken: 'upl-super-secreto' });
        if (c.caminho === '/v1/dossies/dos_x') return problema(res, 404, { code: 'NOT_FOUND' });
        return n === 0 ? problema(res, 401) : problema(res, 503);
      },
      { relogio, logger },
    );
    await cliente.api.v1.dossies.post({ productId: 'prd_1', inputs: {} });
    await cliente.api.v1.facematch.post({});
    await falha(cliente.api.v1.dossies.byDossierId('dos_x').get());
    await falha(cliente.api.v1.dossies.get());
    const tudo = linhas.join('\n');
    expect(linhas.length).toBeGreaterThan(0);
    expect(tudo).toContain('http.retentativa');
    expect(tudo).toContain('http.erro');
    expect(tudo).toContain('token.trocado');
    for (const segredo of [chave.chave, chave.segredo, 'tok-', 'upl-super-secreto', 'Bearer', 'Basic']) expect(tudo).not.toContain(segredo);
  });

  it('C18 chave e token não aparecem ao serializar ou inspecionar o cliente', async () => {
    const { chave, cliente } = await montar(lista);
    await cliente.api.v1.dossies.get(); // deixa um token em cache
    const saidas = [
      JSON.stringify(cliente),
      JSON.stringify(cliente.interno),
      JSON.stringify(cliente.interno.provedorToken),
      inspect(cliente, { depth: null }),
      inspect(cliente.interno, { depth: null, showHidden: true }),
      String(cliente),
    ];
    for (const saida of saidas) {
      expect(saida).not.toContain(chave.chave);
      expect(saida).not.toContain(chave.segredo);
      expect(saida).not.toContain('tok-1');
    }
  });

  it('C20 servidor que aceita e não responde, com timeoutMs 200, repete e termina com PpidError de tempo em menos de 4 s', async () => {
    const relogio = new RelogioFalso(); // as esperas do backoff não são o que se mede aqui
    const { srv, cliente } = await montar(() => undefined, { relogio, timeoutMs: 200 });
    const inicio = Date.now();
    const erro = await falha(cliente.api.v1.dossies.get());
    expect(Date.now() - inicio).toBeLessThan(4000);
    expect(erro.code).toBe('TEMPO_ESGOTADO');
    expect(srv.doCaminho('GET', '/v1/dossies')).toHaveLength(4);
  });
});

describe('troca de token com cancelamento e prazo', () => {
  /** Troca que só responde depois de `ms` (relógio de verdade). */
  const trocaLenta =
    (ms: number): Manipulador =>
    async (_c, res, n) => {
      await new Promise((r) => setTimeout(r, ms));
      tokenOk(res, n + 1);
    };

  it('cancelar durante uma troca lenta libera quem chama na hora; os outros recebem o token', async () => {
    const { srv, cliente, trocas } = await montar(lista, {}, trocaLenta(1500));
    const controle = new AbortController();
    const inicio = Date.now();
    const cancelada = cliente.api.v1.dossies.get({ options: [new SinalOption(controle.signal)] }).catch((e: unknown) => e);
    const outra = cliente.api.v1.dossies.get();
    setTimeout(() => controle.abort(new Error('cancelado')), 150);
    const erro = await cancelada;
    expect((erro as Error).message).toBe('cancelado');
    expect(Date.now() - inicio).toBeLessThan(1000);
    await outra;
    expect(trocas()).toBe(1);
    const chamadas = srv.doCaminho('GET', '/v1/dossies');
    expect(chamadas).toHaveLength(1);
    expect(chamadas[0]!.cabecalhos.authorization).toBe('Bearer tok-1');
  });

  it('cancelar durante a espera do 429 slow_down da troca libera quem chama na hora', async () => {
    const { cliente, trocas } = await montar(
      lista,
      {},
      (_c, res, n) => (n === 0 ? problema(res, 429, { code: 'slow_down' }, { 'Retry-After': '2' }) : tokenOk(res, n)),
    );
    const controle = new AbortController();
    setTimeout(() => controle.abort(new Error('cancelado')), 150);
    const inicio = Date.now();
    const erro = await cliente.api.v1.dossies.get({ options: [new SinalOption(controle.signal)] }).catch((e: unknown) => e);
    expect((erro as Error).message).toBe('cancelado');
    expect(Date.now() - inicio).toBeLessThan(1000);
    // A troca compartilhada segue: a próxima chamada aproveita a mesma.
    await cliente.api.v1.dossies.get();
    expect(trocas()).toBe(2);
  });

  it('C13 cancelamento do aguardar alcança a troca de token travada', async () => {
    const { cliente } = await montar(lista, {}, trocaLenta(1500));
    const controle = new AbortController();
    setTimeout(() => controle.abort(new Error('cancelado')), 150);
    const inicio = Date.now();
    const erro = await cliente.dossies.aguardar('dos_a', { cancelamento: controle.signal }).catch((e: unknown) => e);
    expect((erro as Error).message).toBe('cancelado');
    expect(Date.now() - inicio).toBeLessThan(1000);
    await cliente.api.v1.dossies.get();
  });

  it('C13 prazo do aguardar vence com a troca de token travada ⇒ PpidTempoEsgotado na hora', async () => {
    const { cliente } = await montar(lista, {}, trocaLenta(1500));
    const inicio = Date.now();
    const erro = await cliente.dossies.aguardar('dos_a', { prazoMs: 300 }).catch((e: unknown) => e);
    expect(erro).toBeInstanceOf(PpidTempoEsgotado);
    expect((erro as PpidTempoEsgotado).operacaoId).toBe('dos_a');
    expect(Date.now() - inicio).toBeLessThan(1000);
    await cliente.api.v1.dossies.get();
  });
});

describe('cliente HTTP substituível', () => {
  it('fetch informado é usado na troca de token e na chamada à API, com a cadeia valendo', async () => {
    const vistos: { metodo: string; caminho: string; authorization: string | null }[] = [];
    const meuFetch: typeof fetch = async (entrada, init) => {
      const url = new URL(entrada instanceof Request ? entrada.url : String(entrada));
      vistos.push({ metodo: (init?.method ?? 'GET').toUpperCase(), caminho: url.pathname, authorization: new Headers(init?.headers).get('authorization') });
      return fetch(entrada, init);
    };
    const { srv, cliente } = await montar((_c, res, n) => (n === 0 ? problema(res, 503, {}, { 'Retry-After': '0' }) : responder(res, 200, { itens: [] })), {
      fetch: meuFetch,
      relogio: new RelogioFalso(),
    });
    await cliente.api.v1.dossies.get();
    expect(vistos.map((v) => `${v.metodo} ${v.caminho}`)).toEqual(['POST /v1/oauth/token', 'GET /v1/dossies', 'GET /v1/dossies']);
    expect(vistos[0]!.authorization).toMatch(/^Basic /);
    expect(vistos[1]!.authorization).toBe('Bearer tok-1');
    expect(srv.chamadas).toHaveLength(3);
  });
});
