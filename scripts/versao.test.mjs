import { test } from 'node:test';
import assert from 'node:assert/strict';
import { cpSync, mkdtempSync, readFileSync, rmSync } from 'node:fs';
import { tmpdir } from 'node:os';
import { join } from 'node:path';
import { spawnSync } from 'node:child_process';
import { fileURLToPath } from 'node:url';
import { ARQUIVOS, versaoDe } from './versao.mjs';

const script = fileURLToPath(new URL('./versao.mjs', import.meta.url));
const raiz = fileURLToPath(new URL('../', import.meta.url));

/** Cópia mínima do repositório (só os três arquivos de versão) num diretório temporário. */
function copia() {
  const dir = mkdtempSync(join(tmpdir(), 'versao-'));
  for (const rel of Object.values(ARQUIVOS)) {
    cpSync(join(raiz, rel), join(dir, rel), { recursive: true });
  }
  return dir;
}
const rodar = (dir, ...args) => spawnSync(process.execPath, [script, ...args], { env: { ...process.env, PPID_RAIZ: dir }, encoding: 'utf8' });

test('grava a versão nos três arquivos', () => {
  const dir = copia();
  try {
    const r = rodar(dir, '1.0.0');
    assert.equal(r.status, 0, r.stderr);
    for (const [tipo, rel] of Object.entries(ARQUIVOS)) {
      assert.equal(versaoDe(tipo, readFileSync(join(dir, rel), 'utf8')), '1.0.0', rel);
    }
  } finally {
    rmSync(dir, { recursive: true, force: true });
  }
});

test('aceita pré-lançamento semver', () => {
  const dir = copia();
  try {
    assert.equal(rodar(dir, '1.2.3-rc.1').status, 0);
    assert.equal(versaoDe('npm', readFileSync(join(dir, ARQUIVOS.npm), 'utf8')), '1.2.3-rc.1');
  } finally {
    rmSync(dir, { recursive: true, force: true });
  }
});

test('versão inválida falha sem alterar nada', () => {
  const dir = copia();
  try {
    const antes = Object.values(ARQUIVOS).map((rel) => readFileSync(join(dir, rel), 'utf8'));
    for (const ruim of ['1.0', 'v1.0.0', '01.0.0', 'abc', '', '1.0.0+build.1', '1.2.3-rc.1+abc']) {
      const r = rodar(dir, ruim);
      assert.notEqual(r.status, 0, `aceitou ${JSON.stringify(ruim)}`);
    }
    const depois = Object.values(ARQUIVOS).map((rel) => readFileSync(join(dir, rel), 'utf8'));
    assert.deepEqual(depois, antes);
  } finally {
    rmSync(dir, { recursive: true, force: true });
  }
});

test('--conferir recusa metadados de build (go/vX.Y.Z+x não é versão de módulo Go)', () => {
  const dir = copia();
  try {
    assert.equal(rodar(dir, '2.0.0').status, 0);
    assert.notEqual(rodar(dir, '--conferir', '2.0.0+build.1').status, 0);
  } finally {
    rmSync(dir, { recursive: true, force: true });
  }
});

test('--conferir passa quando as três batem e falha quando divergem', () => {
  const dir = copia();
  try {
    assert.equal(rodar(dir, '2.0.0').status, 0);
    assert.equal(rodar(dir, '--conferir', '2.0.0').status, 0);
    assert.notEqual(rodar(dir, '--conferir', '2.0.1').status, 0);
  } finally {
    rmSync(dir, { recursive: true, force: true });
  }
});
