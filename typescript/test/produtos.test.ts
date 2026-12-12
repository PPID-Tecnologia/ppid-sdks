import { afterEach, describe, expect, it } from 'vitest';
import { PpidClient, PpidError, PpidTempoEsgotado, type OpcoesPpidClient, type PpidLogger } from '../src/index.js';
import { OperacoesRecentes } from '../src/produtos/propagacao.js';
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
}

async function montar(api: Manipulador, opcoes: Partial<OpcoesPpidClient> = {}): Promise<Cenario> {
  const chave = gerarChave();
  const srv = await iniciarServidor((chamada, res, n, req) =>
    chamada.caminho === CAMINHO_TOKEN ? tokenOk(res, n + 1) : api(chamada, res, n, req),
  );
  abertos.push(srv);
  const cliente = new PpidClient({ chave: chave.chave, urlBase: srv.url, ...opcoes });
  return { srv, chave, cliente };
}

const IMAGEM = Uint8Array.from([0xff, 0xd8, 0xff, 0xe0, 1, 2, 3, 4, 5]);
const IMAGEM_B64 = Buffer.from(IMAGEM).toString('base64');
const AGORA = '2026-12-02T12:00:00.000Z';

function dossie(estado: string, outcome: string | null, id = 'dos_0aaaaaaaaaaaaaaaaaaaaaaaaa'): Record<string, unknown> {
  return {
    id,
    state: estado,
    product: { id: 'prd_x', version: 1 },
    offer: { id: 'ofe_x' },
    admittedAt: AGORA,
    deadline: AGORA,
    outcome,
    dispatchedAt: null,
    settledAt: null,
    resultAvailable: outcome !== null,
    cancelRequestedAt: null,
  };
}

async function lerTudo(fluxo: ReadableStream<Uint8Array>): Promise<Buffer> {
  const partes: Uint8Array[] = [];
  const leitor = fluxo.getReader();
  for (;;) {
    const { done, value } = await leitor.read();
    if (done) break;
    partes.push(value);
  }
  return Buffer.concat(partes);
}

describe('dossiês', () => {
  it('C13 aguardar espera o Retry-After e devolve o dossiê assentado', async () => {
    const relogio = new RelogioFalso();
    const { srv, cliente } = await montar(
      (_c, res, n) =>
        n < 2 ? responder(res, 200, dossie('admitted', null), { 'Retry-After': '1' }) : responder(res, 200, dossie('settled', 'complete')),
      { relogio },
    );
    const resultado = await cliente.dossies.aguardar('dos_0aaaaaaaaaaaaaaaaaaaaaaaaa');
    expect(resultado.state).toBe('settled');
    expect(resultado.outcome).toBe('complete');
    expect(srv.doCaminho('GET', '/v1/dossies/dos_0aaaaaaaaaaaaaaaaaaaaaaaaa')).toHaveLength(3);
    expect(relogio.esperas).toEqual([1000, 1000]);
  });

  it('C13 sem Retry-After espera 2 s entre leituras', async () => {
    const relogio = new RelogioFalso();
    const { cliente } = await montar((_c, res, n) => responder(res, 200, n < 1 ? dossie('admitted', null) : dossie('settled', 'complete')), { relogio });
    await cliente.dossies.aguardar('dos_a');
    expect(relogio.esperas).toEqual([2000]);
  });

  it('C13 prazo menor que o necessário dá PpidTempoEsgotado com o id', async () => {
    const relogio = new RelogioFalso();
    const { srv, cliente } = await montar((_c, res) => responder(res, 200, dossie('admitted', null, 'dos_lento'), { 'Retry-After': '1' }), { relogio });
    const erro = await cliente.dossies.aguardar('dos_lento', { prazoMs: 1500 }).catch((e: unknown) => e);
    expect(erro).toBeInstanceOf(PpidTempoEsgotado);
    expect((erro as PpidTempoEsgotado).operacaoId).toBe('dos_lento');
    // 1000 + 500 (o que sobra do prazo), com a última leitura no prazo.
    expect(relogio.esperas).toEqual([1000, 500]);
    expect(srv.doCaminho('GET', '/v1/dossies/dos_lento')).toHaveLength(3);
  });

  it('C13 cancelamento interrompe a espera', async () => {
    const { cliente } = await montar((_c, res) => responder(res, 200, dossie('admitted', null), { 'Retry-After': '30' }));
    const controle = new AbortController();
    setTimeout(() => controle.abort(new Error('cancelado')), 150);
    const inicio = Date.now();
    const erro = await cliente.dossies.aguardar('dos_a', { cancelamento: controle.signal }).catch((e: unknown) => e);
    expect((erro as Error).message).toBe('cancelado');
    expect(Date.now() - inicio).toBeLessThan(3000);
  });

  it('cancelamento alcança a leitura em voo (servidor segura o GET aberto)', async () => {
    const { srv, cliente } = await montar(() => undefined);
    const controle = new AbortController();
    setTimeout(() => controle.abort(new Error('cancelado')), 200);
    const inicio = Date.now();
    const erro = await cliente.dossies.aguardar('dos_a', { cancelamento: controle.signal }).catch((e: unknown) => e);
    expect((erro as Error).message).toBe('cancelado');
    expect(Date.now() - inicio).toBeLessThan(2000);
    expect(srv.doCaminho('GET', '/v1/dossies/dos_a')).toHaveLength(1);
  });

  it('prazo vencido com o GET em voo vira PpidTempoEsgotado sem esperar o timeoutMs', async () => {
    const { srv, cliente } = await montar(() => undefined);
    const inicio = Date.now();
    const erro = await cliente.facematch.aguardar('fcm_a', { prazoMs: 300 }).catch((e: unknown) => e);
    expect(erro).toBeInstanceOf(PpidTempoEsgotado);
    expect((erro as PpidTempoEsgotado).operacaoId).toBe('fcm_a');
    expect(Date.now() - inicio).toBeLessThan(2000);
    expect(srv.doCaminho('GET', '/v1/facematch/fcm_a')).toHaveLength(1);
  });

  it('criarEAguardarResultado cria com Idempotency-Key e cenário, espera e lê o resultado', async () => {
    const relogio = new RelogioFalso();
    const { srv, cliente } = await montar(
      (c, res, n) => {
        if (c.metodo === 'POST' && c.caminho === '/v1/dossies') return responder(res, 201, dossie('admitted', null, 'dos_novo'));
        if (c.caminho === '/v1/dossies/dos_novo') return responder(res, 200, n < 1 ? dossie('dispatched', null, 'dos_novo') : dossie('settled', 'complete', 'dos_novo'));
        if (c.caminho === '/v1/dossie-resultados/dos_novo') return responder(res, 200, { id: 'dos_novo', response: {} });
        return problema(res, 404);
      },
      { relogio },
    );
    const { dossie: pronto, resultado } = await cliente.dossies.criarEAguardarResultado({
      produtoId: 'prd_x',
      entradas: { cpf: '12345678909', dados: { nome: 'Fulano' } },
      cenarioSandbox: 'completo',
    });
    expect(pronto.outcome).toBe('complete');
    expect(resultado.id).toBe('dos_novo');
    const criacao = srv.doCaminho('POST', '/v1/dossies')[0]!;
    expect(criacao.cabecalhos['idempotency-key']).toMatch(/^[0-9a-f-]{36}$/);
    expect(criacao.cabecalhos['x-sandbox-scenario']).toBe('completo');
    expect(JSON.parse(criacao.corpo)).toEqual({ productId: 'prd_x', inputs: { cpf: '12345678909', dados: { nome: 'Fulano' } } });
  });

  it('criar respeita a chaveIdempotencia informada e cancelar devolve o dossiê', async () => {
    const { srv, cliente } = await montar((c, res) =>
      c.caminho.endsWith('/cancel') ? responder(res, 202, dossie('admitted', null)) : responder(res, 200, dossie('admitted', null)),
    );
    await cliente.dossies.criar({ produtoId: 'prd_x', entradas: {}, chaveIdempotencia: 'minha-chave-1' });
    expect(srv.doCaminho('POST', '/v1/dossies')[0]!.cabecalhos['idempotency-key']).toBe('minha-chave-1');
    const cancelado = await cliente.dossies.cancelar('dos_a');
    expect(cancelado.state).toBe('admitted');
    expect(srv.doCaminho('POST', '/v1/dossies/dos_a/cancel')).toHaveLength(1);
  });
});

function facematch(estado: string, extra: Record<string, unknown> = {}): Record<string, unknown> {
  return { id: 'fcm_x', estado, decisao: estado === 'concluida' ? 'match' : null, motivo: null, score: null, limiar: null, qualidade: null, tentativas: 1, concluidoEm: null, livenessSessionId: null, origem: null, ...extra };
}

const OPERACAO_FACEMATCH = { id: 'fcm_x', uploadToken: 'upl-segredo-facematch', expiraEm: AGORA };

describe('facematch', () => {
  it('C14 cria, envia com o uploadToken e aguarda concluida', async () => {
    const relogio = new RelogioFalso();
    const linhas: string[] = [];
    const logger: PpidLogger = { log: (n, e, d) => linhas.push(JSON.stringify([n, e, d])) };
    const { srv, chave, cliente } = await montar(
      (c, res, n) => {
        if (c.metodo === 'POST' && c.caminho === '/v1/facematch') return responder(res, 201, OPERACAO_FACEMATCH);
        if (c.metodo === 'POST') return responder(res, 202, { tentativas: 1 });
        return responder(res, 200, n < 2 ? facematch('processando') : facematch('concluida'), n < 2 ? { 'Retry-After': '1' } : {});
      },
      { relogio, logger },
    );
    const resultado = await cliente.facematch.verificar({ documento: IMAGEM, selfie: IMAGEM_B64, cenarioSandbox: 'match' });
    expect(resultado.estado).toBe('concluida');
    const abertura = srv.doCaminho('POST', '/v1/facematch')[0]!;
    expect(abertura.cabecalhos['idempotency-key']).toMatch(/^[0-9a-f-]{36}$/);
    expect(abertura.cabecalhos['x-sandbox-scenario']).toBe('match');
    const envio = srv.doCaminho('POST', '/v1/facematch/fcm_x/imagens');
    expect(envio).toHaveLength(1);
    expect(envio[0]!.cabecalhos.authorization).toBe('Bearer upl-segredo-facematch');
    expect(JSON.parse(envio[0]!.corpo)).toEqual({ documento: IMAGEM_B64, selfie: IMAGEM_B64 });
    expect(relogio.esperas).toEqual([1000, 1000]);
    // C18: nem chave, nem segredo, nem tokens nos logs.
    const tudo = linhas.join('\n');
    for (const segredo of [chave.chave, chave.segredo, 'tok-1', 'upl-segredo-facematch']) expect(tudo).not.toContain(segredo);
  });

  it('C14 envio sem resposta (conexão fechada) é repetido uma vez', async () => {
    const { srv, cliente } = await montar((c, res, n) => {
      if (c.metodo === 'POST' && c.caminho === '/v1/facematch') return responder(res, 201, OPERACAO_FACEMATCH);
      if (c.metodo === 'POST') return n === 0 ? derrubar(res) : responder(res, 202, {});
      return responder(res, 200, facematch('concluida'));
    }, { relogio: new RelogioFalso() });
    await cliente.facematch.verificar({ documento: IMAGEM, selfie: IMAGEM });
    expect(srv.doCaminho('POST', '/v1/facematch/fcm_x/imagens')).toHaveLength(2);
  });

  it('C14 envio derrubado duas vezes dá erro de rede, sem terceira tentativa', async () => {
    const { srv, cliente } = await montar((c, res) => {
      if (c.metodo === 'POST' && c.caminho === '/v1/facematch') return responder(res, 201, OPERACAO_FACEMATCH);
      return derrubar(res);
    });
    const erro = await cliente.facematch.verificar({ documento: IMAGEM, selfie: IMAGEM }).catch((e: unknown) => e);
    expect(erro).toBeInstanceOf(PpidError);
    expect((erro as PpidError).code).toBe('FALHA_DE_REDE');
    expect((erro as Error).message).not.toContain('upl-segredo-facematch');
    expect(srv.doCaminho('POST', '/v1/facematch/fcm_x/imagens')).toHaveLength(2);
  });

  it('C14 409 OPERATION_NOT_OPEN na repetição com estado diferente de aberta segue aguardando', async () => {
    const { srv, cliente } = await montar(
      (c, res, n) => {
        if (c.metodo === 'POST' && c.caminho === '/v1/facematch') return responder(res, 201, OPERACAO_FACEMATCH);
        if (c.metodo === 'POST') return n === 0 ? derrubar(res) : problema(res, 409, { code: 'OPERATION_NOT_OPEN' });
        return responder(res, 200, n < 1 ? facematch('processando') : facematch('concluida'));
      },
      { relogio: new RelogioFalso() },
    );
    const resultado = await cliente.facematch.verificar({ documento: IMAGEM, selfie: IMAGEM });
    expect(resultado.estado).toBe('concluida');
    expect(srv.doCaminho('POST', '/v1/facematch/fcm_x/imagens')).toHaveLength(2);
  });

  it('C14 409 OPERATION_NOT_OPEN com a operação ainda aberta é erro', async () => {
    const { cliente } = await montar((c, res, n) => {
      if (c.metodo === 'POST' && c.caminho === '/v1/facematch') return responder(res, 201, OPERACAO_FACEMATCH);
      if (c.metodo === 'POST') return n === 0 ? derrubar(res) : problema(res, 409, { code: 'OPERATION_NOT_OPEN' });
      return responder(res, 200, facematch('aberta'));
    });
    const erro = await cliente.facematch.verificar({ documento: IMAGEM, selfie: IMAGEM }).catch((e: unknown) => e);
    expect(erro).toBeInstanceOf(PpidError);
    expect((erro as PpidError).status).toBe(409);
    expect((erro as PpidError).code).toBe('OPERATION_NOT_OPEN');
  });

  it('C11b imagem grande demais dá PpidError 413 com o code do servidor, sem repetir o envio', async () => {
    const { srv, cliente } = await montar((c, res) => {
      if (c.metodo === 'POST' && c.caminho === '/v1/facematch') return responder(res, 201, OPERACAO_FACEMATCH);
      return problema(res, 413, { code: 'PAYLOAD_TOO_LARGE' });
    });
    const erro = await cliente.facematch.verificar({ documento: IMAGEM, selfie: IMAGEM }).catch((e: unknown) => e);
    expect((erro as PpidError).status).toBe(413);
    expect((erro as PpidError).code).toBe('PAYLOAD_TOO_LARGE');
    expect(srv.doCaminho('POST', '/v1/facematch/fcm_x/imagens')).toHaveLength(1);
  });

  it('com livenessSessionId abre com a sessão e não manda selfie', async () => {
    const { srv, cliente } = await montar((c, res) => {
      if (c.metodo === 'POST' && c.caminho === '/v1/facematch') return responder(res, 201, OPERACAO_FACEMATCH);
      if (c.metodo === 'POST') return responder(res, 202, {});
      return responder(res, 200, facematch('concluida'));
    });
    await cliente.facematch.verificar({ documento: IMAGEM, livenessSessionId: 'lvs_a' });
    expect(JSON.parse(srv.doCaminho('POST', '/v1/facematch')[0]!.corpo)).toEqual({ livenessSessionId: 'lvs_a' });
    expect(JSON.parse(srv.doCaminho('POST', '/v1/facematch/fcm_x/imagens')[0]!.corpo)).toEqual({ documento: IMAGEM_B64 });
  });

  it('imagem em texto que não é base64 falha antes de qualquer chamada', async () => {
    const { srv, cliente } = await montar((_c, res) => problema(res, 500));
    const erro = await cliente.facematch.verificar({ documento: 'isto não é base64!' }).catch((e: unknown) => e);
    expect((erro as PpidError).code).toBe('IMAGEM_INVALIDA');
    expect(srv.chamadas).toHaveLength(0);
  });

  it('data URL é aceita como base64', async () => {
    const { srv, cliente } = await montar((c, res) => {
      if (c.metodo === 'POST' && c.caminho === '/v1/facematch') return responder(res, 201, OPERACAO_FACEMATCH);
      if (c.metodo === 'POST') return responder(res, 202, {});
      return responder(res, 200, facematch('concluida'));
    });
    await cliente.facematch.verificar({ documento: `data:image/jpeg;base64,${IMAGEM_B64}`, selfie: IMAGEM });
    expect(JSON.parse(srv.doCaminho('POST', '/v1/facematch/fcm_x/imagens')[0]!.corpo).documento).toBe(IMAGEM_B64);
  });
});

describe('liveness passiva', () => {
  it('cria, envia a imagem com o uploadToken e aguarda concluida', async () => {
    const { srv, cliente } = await montar((c, res, n) => {
      if (c.metodo === 'POST' && c.caminho === '/v1/liveness-passiva') return responder(res, 201, { id: 'lvp_x', uploadToken: 'upl-passiva', expiraEm: AGORA });
      if (c.metodo === 'POST') return responder(res, 200, { id: 'lvp_x', estado: 'processando' });
      return responder(res, 200, { id: 'lvp_x', estado: n < 1 ? 'processando' : 'concluida', desfecho: n < 1 ? null : 'aprovada', nota: '0.9100', criadoEm: AGORA, concluidoEm: null });
    }, { relogio: new RelogioFalso() });
    const resultado = await cliente.livenessPassiva.verificar({ imagem: IMAGEM, modo: 'sincrono', cenarioSandbox: 'aprovada' });
    expect(resultado.estado).toBe('concluida');
    expect(resultado.desfecho).toBe('aprovada');
    const envio = srv.doCaminho('POST', '/v1/liveness-passiva/lvp_x/imagem')[0]!;
    expect(envio.cabecalhos.authorization).toBe('Bearer upl-passiva');
    expect(JSON.parse(envio.corpo)).toEqual({ imagem: IMAGEM_B64, modo: 'sincrono' });
    expect(srv.doCaminho('POST', '/v1/liveness-passiva')[0]!.cabecalhos['x-sandbox-scenario']).toBe('aprovada');
  });

  it('o envio da imagem é repetido pelo núcleo quando a conexão cai (rota de repetição segura)', async () => {
    const { srv, cliente } = await montar((c, res, n) => {
      if (c.metodo === 'POST' && c.caminho === '/v1/liveness-passiva') return responder(res, 201, { id: 'lvp_x', uploadToken: 'upl-passiva', expiraEm: AGORA });
      if (c.metodo === 'POST') return n === 0 ? derrubar(res) : responder(res, 202, {});
      return responder(res, 200, { id: 'lvp_x', estado: 'concluida', desfecho: 'aprovada', nota: null, criadoEm: AGORA, concluidoEm: null });
    }, { relogio: new RelogioFalso() });
    await cliente.livenessPassiva.verificar({ imagem: IMAGEM });
    expect(srv.doCaminho('POST', '/v1/liveness-passiva/lvp_x/imagem')).toHaveLength(2);
  });
});

function sessao(estado: string): Record<string, unknown> {
  return { id: 'lvs_x', estado, decisao: null, motivo: null };
}

describe('liveness ativa', () => {
  it('C15 abrirSessao devolve só id, captureUrl e expiraEm', async () => {
    const { srv, cliente } = await montar((_c, res) =>
      responder(res, 201, { id: 'lvs_x', captureUrl: 'https://captura.ppid.api.br/c#t=abc', captureToken: 'cap-segredo', expiraEm: AGORA }),
    );
    const aberta = await cliente.liveness.abrirSessao({ returnUrl: 'https://cliente.exemplo/volta', permitirPularCores: true, cenarioSandbox: 'x' });
    expect(Object.keys(aberta).sort()).toEqual(['captureUrl', 'expiraEm', 'id']);
    expect(aberta.id).toBe('lvs_x');
    expect(aberta.captureUrl).toBe('https://captura.ppid.api.br/c#t=abc');
    expect(aberta.expiraEm.toISOString()).toBe(AGORA);
    expect(JSON.stringify(aberta)).not.toContain('cap-segredo');
    expect(JSON.parse(srv.doCaminho('POST', '/v1/liveness/sessoes')[0]!.corpo)).toEqual({ returnUrl: 'https://cliente.exemplo/volta', permitirPularCores: true });
  });

  it('obter lê a sessão', async () => {
    const { cliente } = await montar((_c, res) => responder(res, 200, sessao('criada')));
    expect((await cliente.liveness.obter('lvs_x')).estado).toBe('criada');
  });

  it('C19 estado final (expirada) antes do prazo volta na hora', async () => {
    const relogio = new RelogioFalso();
    const { srv, cliente } = await montar((_c, res) => responder(res, 200, sessao('expirada')), { relogio });
    const resultado = await cliente.liveness.aguardar('lvs_x');
    expect(resultado.estado).toBe('expirada');
    expect(srv.doCaminho('GET', '/v1/liveness/sessoes/lvs_x')).toHaveLength(1);
    expect(relogio.esperas).toEqual([]);
  });

  it('espera estados não finais e o prazo padrão é expiraEm + 30 s', async () => {
    const relogio = new RelogioFalso();
    const { cliente } = await montar(
      (c, res) =>
        c.metodo === 'POST'
          ? responder(res, 201, { id: 'lvs_x', captureUrl: 'https://c/', captureToken: 't', expiraEm: new Date(relogio.agora() + 10_000).toISOString() })
          : responder(res, 200, sessao('em_captura')),
      { relogio },
    );
    await cliente.liveness.abrirSessao();
    const erro = await cliente.liveness.aguardar('lvs_x').catch((e: unknown) => e);
    expect(erro).toBeInstanceOf(PpidTempoEsgotado);
    expect(relogio.esperas.reduce((a, b) => a + b, 0)).toBe(40_000);
  });
});

describe('liveness passiva pela página hospedada (abrirCaptura)', () => {
  const resultadoPassiva = (estado: string) => ({ id: 'lvp_x', estado, desfecho: estado === 'concluida' ? 'aprovada' : null, nota: null, criadoEm: AGORA, concluidoEm: null });

  it('devolve só id, captureUrl e expiraEm e manda returnUrl e estiloId no corpo', async () => {
    const { srv, cliente } = await montar((_c, res) =>
      responder(res, 201, {
        id: 'lvp_x',
        uploadToken: 'upl-segredo',
        captureToken: 'cap-segredo',
        captureUrl: 'https://acme.ppid.app.br/onboarding/liveness-passiva#t=cap-segredo',
        expiraEm: AGORA,
      }),
    );
    const aberta = await cliente.livenessPassiva.abrirCaptura({ returnUrl: 'https://cliente.exemplo/volta', estiloId: 'est_x', cenarioSandbox: 'aprovada' });
    expect(Object.keys(aberta).sort()).toEqual(['captureUrl', 'expiraEm', 'id']);
    expect(aberta.id).toBe('lvp_x');
    expect(aberta.captureUrl).toBe('https://acme.ppid.app.br/onboarding/liveness-passiva#t=cap-segredo');
    expect(aberta.expiraEm.toISOString()).toBe(AGORA);
    expect(JSON.stringify(aberta)).not.toContain('upl-segredo');
    const [pedido] = srv.doCaminho('POST', '/v1/liveness-passiva');
    expect(JSON.parse(pedido!.corpo)).toEqual({ returnUrl: 'https://cliente.exemplo/volta', estiloId: 'est_x' });
    expect(pedido!.cabecalhos['idempotency-key']).toBeTruthy();
    expect(pedido!.cabecalhos['x-sandbox-scenario']).toBe('aprovada');
  });

  it('sem parâmetros, o corpo é vazio', async () => {
    const { srv, cliente } = await montar((_c, res) => responder(res, 201, { id: 'lvp_x', uploadToken: 'u', captureToken: 'c', captureUrl: 'https://c/#t=c', expiraEm: AGORA }));
    await cliente.livenessPassiva.abrirCaptura();
    expect(JSON.parse(srv.doCaminho('POST', '/v1/liveness-passiva')[0]!.corpo)).toEqual({});
  });

  it('o prazo padrão da espera de uma captura aberta é expiraEm + 30 s', async () => {
    const relogio = new RelogioFalso();
    const { cliente } = await montar(
      (c, res) =>
        c.metodo === 'POST'
          ? responder(res, 201, { id: 'lvp_x', uploadToken: 'u', captureToken: 'c', captureUrl: 'https://c/#t=c', expiraEm: new Date(relogio.agora() + 300_000).toISOString() })
          : responder(res, 200, resultadoPassiva('aguardando_envio')),
      { relogio },
    );
    await cliente.livenessPassiva.abrirCaptura();
    const erro = await cliente.livenessPassiva.aguardar('lvp_x').catch((e: unknown) => e);
    expect(erro).toBeInstanceOf(PpidTempoEsgotado);
    expect(relogio.esperas.reduce((a, b) => a + b, 0)).toBe(330_000);
  });

  it('operação que este cliente não abriu continua com 60 s de prazo padrão', async () => {
    const relogio = new RelogioFalso();
    const { cliente } = await montar((_c, res) => responder(res, 200, resultadoPassiva('aguardando_envio')), { relogio });
    const erro = await cliente.livenessPassiva.aguardar('lvp_outra').catch((e: unknown) => e);
    expect(erro).toBeInstanceOf(PpidTempoEsgotado);
    expect(relogio.esperas.reduce((a, b) => a + b, 0)).toBe(60_000);
  });

  it('logo depois de abrir, obter repete o 404 de propagação', async () => {
    const relogio = new RelogioFalso();
    const { cliente } = await montar((c, res, n) => {
      if (c.metodo === 'POST') return responder(res, 201, { id: 'lvp_x', uploadToken: 'u', captureToken: 'c', captureUrl: 'https://c/#t=c', expiraEm: AGORA });
      return n < 1 ? problema(res, 404, { code: 'RESOURCE_NOT_FOUND', retryable: false }) : responder(res, 200, resultadoPassiva('aguardando_envio'));
    }, { relogio });
    const aberta = await cliente.livenessPassiva.abrirCaptura();
    expect((await cliente.livenessPassiva.obter(aberta.id)).estado).toBe('aguardando_envio');
  });
});

describe('propagação ao KYC (operação admitida no Core, ainda não no KYC)', () => {
  const NAO_PRONTA = { code: 'OPERATION_NOT_READY', retryable: true };
  const NAO_ENCONTRADA = { code: 'RESOURCE_NOT_FOUND', retryable: false };

  it('envio do FaceMatch com 409 OPERATION_NOT_READY duas vezes é repetido com backoff e conclui', async () => {
    const relogio = new RelogioFalso();
    const { srv, cliente } = await montar((c, res, n) => {
      if (c.metodo === 'POST' && c.caminho === '/v1/facematch') return responder(res, 201, OPERACAO_FACEMATCH);
      if (c.metodo === 'POST') return n < 2 ? problema(res, 409, NAO_PRONTA) : responder(res, 202, {});
      return responder(res, 200, facematch('concluida'));
    }, { relogio });
    const resultado = await cliente.facematch.verificar({ documento: IMAGEM, selfie: IMAGEM });
    expect(resultado.estado).toBe('concluida');
    const envios = srv.doCaminho('POST', '/v1/facematch/fcm_x/imagens');
    expect(envios).toHaveLength(3);
    // Mesmo corpo e mesmo uploadToken em todas as tentativas.
    expect(new Set(envios.map((e) => e.corpo)).size).toBe(1);
    expect(envios.every((e) => e.cabecalhos.authorization === 'Bearer upl-segredo-facematch')).toBe(true);
    expect(relogio.esperas).toEqual([250, 500]);
  });

  it('envio da liveness passiva com 409 OPERATION_NOT_READY duas vezes é repetido e conclui', async () => {
    const relogio = new RelogioFalso();
    const { srv, cliente } = await montar((c, res, n) => {
      if (c.metodo === 'POST' && c.caminho === '/v1/liveness-passiva') return responder(res, 201, { id: 'lvp_x', uploadToken: 'upl-passiva', expiraEm: AGORA });
      if (c.metodo === 'POST') return n < 2 ? problema(res, 409, NAO_PRONTA) : responder(res, 202, {});
      return responder(res, 200, { id: 'lvp_x', estado: 'concluida', desfecho: 'aprovada', nota: null, criadoEm: AGORA, concluidoEm: null });
    }, { relogio });
    await cliente.livenessPassiva.verificar({ imagem: IMAGEM });
    expect(srv.doCaminho('POST', '/v1/liveness-passiva/lvp_x/imagem')).toHaveLength(3);
    expect(relogio.esperas).toEqual([250, 500]);
  });

  it('OPERATION_NOT_READY até o prazo: desiste no prazo com o 409', async () => {
    const relogio = new RelogioFalso();
    const { srv, cliente } = await montar((c, res) => {
      if (c.metodo === 'POST' && c.caminho === '/v1/facematch') return responder(res, 201, OPERACAO_FACEMATCH);
      return problema(res, 409, NAO_PRONTA);
    }, { relogio });
    const erro = await cliente.facematch.verificar({ documento: IMAGEM, selfie: IMAGEM, prazoMs: 3000 }).catch((e: unknown) => e);
    expect(erro).toBeInstanceOf(PpidError);
    expect((erro as PpidError).status).toBe(409);
    expect((erro as PpidError).code).toBe('OPERATION_NOT_READY');
    // 250 + 500 + 1000 + 1250 (o que sobra do prazo); a última tentativa é no prazo.
    expect(relogio.esperas).toEqual([250, 500, 1000, 1250]);
    expect(srv.doCaminho('POST', '/v1/facematch/fcm_x/imagens')).toHaveLength(5);
  });

  it('OPERATION_NOT_READY sem prazo informado: desiste em 15 s', async () => {
    const relogio = new RelogioFalso();
    const { cliente } = await montar((c, res) => {
      if (c.metodo === 'POST' && c.caminho === '/v1/liveness-passiva') return responder(res, 201, { id: 'lvp_x', uploadToken: 'upl-passiva', expiraEm: AGORA });
      return problema(res, 409, NAO_PRONTA);
    }, { relogio });
    const erro = await cliente.livenessPassiva.verificar({ imagem: IMAGEM }).catch((e: unknown) => e);
    expect((erro as PpidError).code).toBe('OPERATION_NOT_READY');
    expect(relogio.esperas.reduce((a, b) => a + b, 0)).toBe(15_000);
    expect(Math.max(...relogio.esperas)).toBe(2000);
  });

  it('cancelamento interrompe a espera pela propagação', async () => {
    const controle = new AbortController();
    const { srv, cliente } = await montar((c, res, n) => {
      if (c.metodo === 'POST' && c.caminho === '/v1/facematch') return responder(res, 201, OPERACAO_FACEMATCH);
      if (n === 1) controle.abort(new Error('cancelado'));
      return problema(res, 409, NAO_PRONTA);
    }, { relogio: new RelogioFalso() });
    const erro = await cliente.facematch.verificar({ documento: IMAGEM, selfie: IMAGEM, cancelamento: controle.signal }).catch((e: unknown) => e);
    expect((erro as Error).message).toBe('cancelado');
    expect(srv.doCaminho('POST', '/v1/facematch/fcm_x/imagens')).toHaveLength(2);
  });

  it('409 com outro code não é repetido', async () => {
    const relogio = new RelogioFalso();
    const { srv, cliente } = await montar((c, res) => {
      if (c.metodo === 'POST' && c.caminho === '/v1/facematch') return responder(res, 201, OPERACAO_FACEMATCH);
      return problema(res, 409, { code: 'OPERATION_NOT_OPEN' });
    }, { relogio });
    const erro = await cliente.facematch.verificar({ documento: IMAGEM, selfie: IMAGEM }).catch((e: unknown) => e);
    expect((erro as PpidError).code).toBe('OPERATION_NOT_OPEN');
    expect(srv.doCaminho('POST', '/v1/facematch/fcm_x/imagens')).toHaveLength(1);
    expect(relogio.esperas).toEqual([]);
  });

  it('obter logo depois de abrir a sessão repete o 404 e lê a sessão', async () => {
    const relogio = new RelogioFalso();
    const { srv, cliente } = await montar((c, res, n) => {
      if (c.metodo === 'POST') return responder(res, 201, { id: 'lvs_x', captureUrl: 'https://c/', captureToken: 't', expiraEm: AGORA });
      return n < 1 ? problema(res, 404, NAO_ENCONTRADA) : responder(res, 200, sessao('criada'));
    }, { relogio });
    const aberta = await cliente.liveness.abrirSessao();
    expect((await cliente.liveness.obter(aberta.id)).estado).toBe('criada');
    expect(srv.doCaminho('GET', '/v1/liveness/sessoes/lvs_x')).toHaveLength(2);
    expect(relogio.esperas).toEqual([250]);
  });

  it('aguardar logo depois de criar repete o 404 (FaceMatch)', async () => {
    const relogio = new RelogioFalso();
    const { srv, cliente } = await montar((c, res, n) => {
      if (c.metodo === 'POST' && c.caminho === '/v1/facematch') return responder(res, 201, OPERACAO_FACEMATCH);
      if (c.metodo === 'POST') return responder(res, 202, {});
      return n < 2 ? problema(res, 404, NAO_ENCONTRADA) : responder(res, 200, facematch('concluida'));
    }, { relogio });
    expect((await cliente.facematch.verificar({ documento: IMAGEM, selfie: IMAGEM })).estado).toBe('concluida');
    expect(srv.doCaminho('GET', '/v1/facematch/fcm_x')).toHaveLength(3);
    expect(relogio.esperas).toEqual([250, 500]);
  });

  it('prazo maior que 15 s: a espera pela chegada no envio ainda para em 15 s', async () => {
    const relogio = new RelogioFalso();
    const { cliente } = await montar((c, res) => {
      if (c.metodo === 'POST' && c.caminho === '/v1/facematch') return responder(res, 201, OPERACAO_FACEMATCH);
      return problema(res, 409, NAO_PRONTA);
    }, { relogio });
    const erro = await cliente.facematch.verificar({ documento: IMAGEM, selfie: IMAGEM, prazoMs: 120_000 }).catch((e: unknown) => e);
    expect((erro as PpidError).code).toBe('OPERATION_NOT_READY');
    expect(relogio.esperas.reduce((a, b) => a + b, 0)).toBe(15_000);
  });

  it('C14 com NOT_READY: 409, depois resposta perdida, depois o reenvio único é aceito', async () => {
    const relogio = new RelogioFalso();
    const { srv, cliente } = await montar((c, res, n) => {
      if (c.metodo === 'POST' && c.caminho === '/v1/facematch') return responder(res, 201, OPERACAO_FACEMATCH);
      if (c.metodo === 'POST') return n === 0 ? problema(res, 409, NAO_PRONTA) : n === 1 ? derrubar(res) : responder(res, 202, {});
      return responder(res, 200, facematch('concluida'));
    }, { relogio });
    expect((await cliente.facematch.verificar({ documento: IMAGEM, selfie: IMAGEM })).estado).toBe('concluida');
    expect(srv.doCaminho('POST', '/v1/facematch/fcm_x/imagens')).toHaveLength(3);
    expect(relogio.esperas).toEqual([250]);
  });

  it('404 com outro code num id recém-criado não é tolerado', async () => {
    const relogio = new RelogioFalso();
    const { srv, cliente } = await montar((c, res) => {
      if (c.metodo === 'POST') return responder(res, 201, { id: 'lvs_x', captureUrl: 'https://c/', captureToken: 't', expiraEm: AGORA });
      return problema(res, 404, { code: 'NOT_FOUND' });
    }, { relogio });
    await cliente.liveness.abrirSessao();
    const erro = await cliente.liveness.obter('lvs_x').catch((e: unknown) => e);
    expect((erro as PpidError).code).toBe('NOT_FOUND');
    expect(srv.doCaminho('GET', '/v1/liveness/sessoes/lvs_x')).toHaveLength(1);
    expect(relogio.esperas).toEqual([]);
  });

  it('cancelamento durante a espera do 404 no obter', async () => {
    const controle = new AbortController();
    const { srv, cliente } = await montar((c, res) => {
      if (c.metodo === 'POST') return responder(res, 201, { id: 'lvs_x', captureUrl: 'https://c/', captureToken: 't', expiraEm: AGORA });
      controle.abort(new Error('cancelado'));
      return problema(res, 404, NAO_ENCONTRADA);
    }, { relogio: new RelogioFalso() });
    await cliente.liveness.abrirSessao();
    const erro = await cliente.liveness.obter('lvs_x', { cancelamento: controle.signal }).catch((e: unknown) => e);
    expect((erro as Error).message).toBe('cancelado');
    expect(srv.doCaminho('GET', '/v1/liveness/sessoes/lvs_x')).toHaveLength(1);
  });

  it('cancelamento durante a espera do 404 no aguardar', async () => {
    const controle = new AbortController();
    const { srv, cliente } = await montar((c, res) => {
      if (c.metodo === 'POST') return responder(res, 201, { id: 'lvs_x', captureUrl: 'https://c/', captureToken: 't', expiraEm: AGORA });
      controle.abort(new Error('cancelado'));
      return problema(res, 404, NAO_ENCONTRADA);
    }, { relogio: new RelogioFalso() });
    await cliente.liveness.abrirSessao();
    const erro = await cliente.liveness.aguardar('lvs_x', { cancelamento: controle.signal }).catch((e: unknown) => e);
    expect((erro as Error).message).toBe('cancelado');
    expect(srv.doCaminho('GET', '/v1/liveness/sessoes/lvs_x')).toHaveLength(1);
  });

  it('aguardar com prazo menor que a janela: 404 até o prazo dá PpidTempoEsgotado', async () => {
    const relogio = new RelogioFalso();
    const { srv, cliente } = await montar((c, res) => {
      if (c.metodo === 'POST') return responder(res, 201, { id: 'lvs_x', captureUrl: 'https://c/', captureToken: 't', expiraEm: AGORA });
      return problema(res, 404, NAO_ENCONTRADA);
    }, { relogio });
    await cliente.liveness.abrirSessao();
    const erro = await cliente.liveness.aguardar('lvs_x', { prazoMs: 1000 }).catch((e: unknown) => e);
    expect(erro).toBeInstanceOf(PpidTempoEsgotado);
    expect(relogio.esperas).toEqual([250, 500, 250]);
    expect(srv.doCaminho('GET', '/v1/liveness/sessoes/lvs_x')).toHaveLength(4);
  });

  it('o registro de ids criados é podado: entradas fora da janela saem no próximo registro', () => {
    const relogio = new RelogioFalso();
    const recentes = new OperacoesRecentes(relogio);
    for (let i = 0; i < 100; i += 1) recentes.registrar(`op_${i}`);
    expect(recentes.tamanho).toBe(100);
    relogio.avancar(14_999);
    recentes.registrar('op_novo');
    expect(recentes.tamanho).toBe(101);
    relogio.avancar(1);
    recentes.registrar('op_mais_novo');
    expect(recentes.tamanho).toBe(2);
    expect(recentes.limite('op_0')).toBeUndefined();
    expect(recentes.limite('op_novo')).toBe(relogio.agora() - 1 + 15_000);
  });
  it('obter de id desconhecido dá 404 na hora, sem repetir', async () => {
    const relogio = new RelogioFalso();
    const { srv, cliente } = await montar((_c, res) => problema(res, 404, NAO_ENCONTRADA), { relogio });
    for (const ler of [() => cliente.liveness.obter('lvs_outro'), () => cliente.facematch.obter('fcm_outro'), () => cliente.livenessPassiva.obter('lvp_outro')]) {
      const erro = await ler().catch((e: unknown) => e);
      expect((erro as PpidError).status).toBe(404);
    }
    const erro = await cliente.facematch.aguardar('fcm_outro').catch((e: unknown) => e);
    expect((erro as PpidError).status).toBe(404);
    expect(srv.chamadas.filter((c) => c.metodo === 'GET')).toHaveLength(4);
    expect(relogio.esperas).toEqual([]);
  });

  it('404 que passa da janela de 15 s sobe', async () => {
    const relogio = new RelogioFalso();
    const { srv, cliente } = await montar((c, res) => {
      if (c.metodo === 'POST') return responder(res, 201, { id: 'lvs_x', captureUrl: 'https://c/', captureToken: 't', expiraEm: AGORA });
      return problema(res, 404, NAO_ENCONTRADA);
    }, { relogio });
    await cliente.liveness.abrirSessao();
    const erro = await cliente.liveness.obter('lvs_x').catch((e: unknown) => e);
    expect((erro as PpidError).status).toBe(404);
    expect(relogio.esperas.reduce((a, b) => a + b, 0)).toBe(15_000);
    // Janela vencida: a próxima leitura do mesmo id não espera mais.
    const quantas = srv.doCaminho('GET', '/v1/liveness/sessoes/lvs_x').length;
    const depois = await cliente.liveness.aguardar('lvs_x').catch((e: unknown) => e);
    expect((depois as PpidError).status).toBe(404);
    expect(srv.doCaminho('GET', '/v1/liveness/sessoes/lvs_x')).toHaveLength(quantas + 1);
    expect(relogio.esperas.reduce((a, b) => a + b, 0)).toBe(15_000);
  });
});

describe('PpidError.erros', () => {
  it('expõe os erros por campo do problem+json (400)', async () => {
    const { cliente } = await montar((_c, res) =>
      problema(res, 400, {
        code: 'VALIDATION_FAILED',
        correlationId: 'cor-1',
        errors: [
          { pointer: '/inputs/cnpj', code: 'INVALID_FORMAT', detail: 'Use só dígitos.', value: 'nao-deve-aparecer' },
          { pointer: '/productId', code: 'REQUIRED' },
        ],
      }),
    );
    const erro = await cliente.dossies.criar({ produtoId: 'prd_x', entradas: { cnpj: '12.345' } }).catch((e: unknown) => e);
    expect(erro).toBeInstanceOf(PpidError);
    const e = erro as PpidError;
    expect(e.status).toBe(400);
    expect(e.erros).toEqual([
      { pointer: '/inputs/cnpj', code: 'INVALID_FORMAT', detail: 'Use só dígitos.' },
      { pointer: '/productId', code: 'REQUIRED', detail: null },
    ]);
    expect(Object.isFrozen(e.erros)).toBe(true);
    expect(JSON.stringify(e.erros)).not.toContain('nao-deve-aparecer');
  });

  it('sem errors no corpo, erros é vazio', async () => {
    const { cliente } = await montar((_c, res) => problema(res, 404, { code: 'NOT_FOUND' }));
    const erro = (await cliente.dossies.obter('dos_a').catch((e: unknown) => e)) as PpidError;
    expect(erro.erros).toEqual([]);
  });
});

describe('relatórios em PDF', () => {
  const PDF = Buffer.concat([Buffer.from('%PDF-1.7\n'), Buffer.alloc(200_000, 7), Buffer.from('\n%%EOF')]);

  it('C17 relatorioPdf devolve um stream com os mesmos bytes servidos', async () => {
    const { srv, cliente } = await montar((_c, res) => {
      res.writeHead(200, { 'Content-Type': 'application/pdf' });
      res.end(PDF);
    });
    const bytes = await lerTudo(await cliente.facematch.relatorioPdf('fcm_x'));
    expect(bytes.equals(PDF)).toBe(true);
    expect(await lerTudo(await cliente.liveness.relatorioPdf('lvs_x'))).toEqual(PDF);
    expect(srv.doCaminho('GET', '/v1/facematch/fcm_x/relatorio.pdf')[0]!.cabecalhos.authorization).toBe('Bearer tok-1');
    expect(srv.doCaminho('GET', '/v1/liveness/sessoes/lvs_x/relatorio.pdf')).toHaveLength(1);
  });

  it('C17 o timeoutMs não aborta a leitura do corpo depois dos cabeçalhos', async () => {
    const { cliente } = await montar(
      async (_c, res) => {
        res.writeHead(200, { 'Content-Type': 'application/pdf' });
        res.write(PDF.subarray(0, 1000));
        await new Promise((r) => setTimeout(r, 700));
        res.end(PDF.subarray(1000));
      },
      { timeoutMs: 250 },
    );
    const bytes = await lerTudo(await cliente.facematch.relatorioPdf('fcm_x'));
    expect(bytes.equals(PDF)).toBe(true);
  });

  it('erro na busca do PDF vira PpidError', async () => {
    const { cliente } = await montar((_c, res) => problema(res, 404, { code: 'NOT_FOUND' }));
    const erro = await cliente.facematch.relatorioPdf('fcm_x').catch((e: unknown) => e);
    expect(erro).toBeInstanceOf(PpidError);
    expect((erro as PpidError).status).toBe(404);
  });
});

describe('segredos', () => {
  it('as fachadas não expõem chave nem token ao serializar o cliente', async () => {
    const { chave, cliente } = await montar((_c, res) => responder(res, 200, dossie('settled', 'complete')));
    await cliente.dossies.obter('dos_a');
    const texto = [JSON.stringify(cliente), String(cliente), JSON.stringify(cliente.dossies), JSON.stringify(cliente.facematch), JSON.stringify(cliente.liveness)].join('\n');
    for (const segredo of [chave.chave, chave.segredo, 'tok-1']) expect(texto).not.toContain(segredo);
  });
});
