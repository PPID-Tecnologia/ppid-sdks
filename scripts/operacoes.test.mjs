import { test } from 'node:test';
import assert from 'node:assert/strict';
import { readFileSync } from 'node:fs';
import { calcularOperacoes } from './operacoes.mjs';

const contrato = JSON.parse(readFileSync(new URL('../contrato/openapi.json', import.meta.url), 'utf8'));
const ops = calcularOperacoes(contrato);

test('idempotentes tem as operacoes com Idempotency-Key', () => {
  for (const o of ['POST /v1/dossies', 'POST /v1/facematch', 'POST /v1/liveness/sessoes', 'POST /v1/liveness-passiva']) {
    assert.ok(ops.idempotentes.includes(o), o);
  }
  // GET /v1/dossies so tem o parametro de consulta idempotencyKey: nao e cabecalho
  assert.ok(!ops.idempotentes.includes('GET /v1/dossies'));
});

test('envio tem as operacoes com uploadToken', () => {
  for (const o of ['POST /v1/facematch/{id}/imagens', 'POST /v1/liveness-passiva/{id}/imagem']) {
    assert.ok(ops.envio.includes(o), o);
  }
});

test('oauth/token fica fora de todas as listas', () => {
  for (const lista of Object.values(ops)) {
    assert.ok(!lista.some((o) => o.includes('/v1/oauth/token')));
  }
});

test('repeticaoSegura e a lista fixa', () => {
  assert.deepEqual(ops.repeticaoSegura, ['POST /v1/dossies/{dossierId}/cancel', 'POST /v1/liveness-passiva/{id}/imagem']);
});

test('contrato/operacoes.json esta em dia', () => {
  const gravado = JSON.parse(readFileSync(new URL('../contrato/operacoes.json', import.meta.url), 'utf8'));
  assert.deepEqual(gravado, ops);
});
