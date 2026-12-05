// Grava (ou confere) a mesma versão em package.json, pom.xml e Ppid.Sdk.csproj.
// Uso: node scripts/versao.mjs X.Y.Z            grava nos três
//      node scripts/versao.mjs --conferir X.Y.Z confere (usado pelo workflow de publicação, com a versão da tag)
import { readFileSync, writeFileSync } from 'node:fs';
import { join } from 'node:path';
import { fileURLToPath } from 'node:url';

export const ARQUIVOS = {
  npm: 'typescript/package.json',
  maven: 'java/pom.xml',
  nuget: 'dotnet/src/Ppid.Sdk/Ppid.Sdk.csproj',
};

// semver 2.0 sem metadados de build (sem prefixo "v"; o workflow tira o "v" da tag antes de chamar). "+build" é
// recusado: a tag go/vX.Y.Z+x não é versão válida de módulo Go.
const SEMVER = /^(0|[1-9]\d*)\.(0|[1-9]\d*)\.(0|[1-9]\d*)(-[0-9A-Za-z.-]+)?$/;

// Cada padrão casa a versão do PRÓPRIO projeto (não de dependências).
const PADROES = {
  npm: /("name":\s*"@ppid-tecnologia\/sdk",\s*"version":\s*")([^"]+)(")/,
  maven: /(<artifactId>ppid-sdk<\/artifactId>\s*<version>)([^<]+)(<\/version>)/,
  nuget: /(<Version>)([^<]+)(<\/Version>)/,
};

export function versaoDe(tipo, texto) {
  const m = PADROES[tipo].exec(texto);
  if (!m) throw new Error(`versão não encontrada em ${ARQUIVOS[tipo]}`);
  return m[2];
}

export function comVersao(tipo, texto, versao) {
  versaoDe(tipo, texto);
  return texto.replace(PADROES[tipo], (_, a, __, c) => `${a}${versao}${c}`);
}

function principal(args) {
  const raiz = process.env.PPID_RAIZ ?? fileURLToPath(new URL('../', import.meta.url));
  const conferir = args[0] === '--conferir';
  const versao = conferir ? args[1] : args[0];
  if (!versao || !SEMVER.test(versao)) {
    console.error(`versão inválida: ${JSON.stringify(versao ?? '')} (esperado X.Y.Z, sem prefixo "v" nem "+build")`);
    process.exit(1);
  }
  const textos = Object.fromEntries(
    Object.entries(ARQUIVOS).map(([tipo, rel]) => [tipo, readFileSync(join(raiz, rel), 'utf8')]),
  );
  if (conferir) {
    let ok = true;
    for (const tipo of Object.keys(ARQUIVOS)) {
      const atual = versaoDe(tipo, textos[tipo]);
      if (atual !== versao) {
        console.error(`${ARQUIVOS[tipo]}: versão ${atual}, esperada ${versao}`);
        ok = false;
      }
    }
    process.exit(ok ? 0 : 1);
  }
  // Calcula tudo antes de gravar: se algum arquivo não casar, nada é alterado.
  const novos = Object.fromEntries(Object.keys(ARQUIVOS).map((tipo) => [tipo, comVersao(tipo, textos[tipo], versao)]));
  for (const [tipo, rel] of Object.entries(ARQUIVOS)) {
    writeFileSync(join(raiz, rel), novos[tipo]);
    console.log(`${rel} -> ${versao}`);
  }
}

if (process.argv[1] && fileURLToPath(import.meta.url) === process.argv[1]) principal(process.argv.slice(2));
