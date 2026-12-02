// Atualiza contrato/openapi.json e regenera os SDKs.
// Uso: node scripts/atualizar-contrato.mjs <caminho-ou-url>
import { copyFileSync, writeFileSync } from 'node:fs';
import { fileURLToPath } from 'node:url';
import { gerar } from './gerar.mjs';

const origem = process.argv[2];
if (!origem) {
  console.error('Uso: node scripts/atualizar-contrato.mjs <caminho|url>');
  process.exit(1);
}
const destino = fileURLToPath(new URL('../contrato/openapi.json', import.meta.url));

if (/^https?:\/\//.test(origem)) {
  const resposta = await fetch(origem);
  if (!resposta.ok) throw new Error(`Falha ao baixar o contrato: HTTP ${resposta.status}`);
  const texto = await resposta.text();
  JSON.parse(texto); // valida antes de sobrescrever
  writeFileSync(destino, texto);
} else {
  copyFileSync(origem, destino);
}
gerar();
