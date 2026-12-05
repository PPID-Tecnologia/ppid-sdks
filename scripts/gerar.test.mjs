import { test } from 'node:test';
import assert from 'node:assert/strict';
import { readFileSync } from 'node:fs';
import { corrigirHerancaCiclica } from './gerar.mjs';

const MODELS = 'br.com.ppid.sdk.gerado.models';

test('qualifica a herança cíclica pelo pacote dos modelos', () => {
  const saida = corrigirHerancaCiclica('public class Foo extends Foo implements Parsable {');
  assert.equal(saida, `public class Foo extends ${MODELS}.Foo implements Parsable {`);
});

test('herança normal fica intacta', () => {
  const fonte = 'public class Foo extends Bar implements Parsable {\npublic class FooX extends Foo {';
  assert.equal(corrigirHerancaCiclica(fonte), fonte);
});

test('é idempotente', () => {
  const uma = corrigirHerancaCiclica('public class Foo extends Foo {');
  assert.equal(corrigirHerancaCiclica(uma), uma);
});

test('cópias de operacoes.json nos pacotes PHP e Go estão em dia', () => {
  const ler = (caminho) => readFileSync(new URL(`../${caminho}`, import.meta.url), 'utf8');
  const contrato = ler('contrato/operacoes.json');
  assert.equal(ler('php/src/Recursos/operacoes.json'), contrato);
  assert.equal(ler('go/operacoes.json'), contrato);
});
