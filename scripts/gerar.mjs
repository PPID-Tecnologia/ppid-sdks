// Regenera os clientes Kiota das cinco linguagens a partir de contrato/openapi.json.
// Uso: node scripts/gerar.mjs   (exige Docker; o Kiota roda pela imagem oficial)
import { spawnSync } from 'node:child_process';
import { copyFileSync, mkdirSync, readdirSync, readFileSync, writeFileSync } from 'node:fs';
import { fileURLToPath } from 'node:url';
import { gravarOperacoes } from './operacoes.mjs';

// Versão do Kiota fixada: trocar aqui e regenerar.
export const KIOTA_IMAGEM = 'mcr.microsoft.com/openapi/kiota:1.39.0';

const raiz = new URL('../', import.meta.url);

const LINGUAGENS = [
  { linguagem: 'TypeScript', namespace: 'gerado', pasta: 'typescript/src/gerado' },
  { linguagem: 'Java', namespace: 'br.com.ppid.sdk.gerado', pasta: 'java/src/main/java/br/com/ppid/sdk/gerado' },
  { linguagem: 'CSharp', namespace: 'Ppid.Sdk.Gerado', pasta: 'dotnet/src/Ppid.Sdk/Gerado' },
  { linguagem: 'PHP', namespace: 'Ppid\\Sdk\\Gerado', pasta: 'php/src/Gerado' },
  { linguagem: 'Go', namespace: 'github.com/PPID-Tecnologia/ppid-sdks/go/gerado', pasta: 'go/gerado' },
];

// contrato/ tem export-ignore (.gitattributes): o pacote Composer e o módulo Go levam a própria cópia.
const COPIAS_OPERACOES = ['php/src/Recursos/operacoes.json', 'go/operacoes.json'];

/** Copia contrato/operacoes.json para dentro dos pacotes PHP e Go. */
export function copiarOperacoes(base = raiz) {
  const origem = new URL('contrato/operacoes.json', base);
  for (const destino of COPIAS_OPERACOES) {
    const alvo = new URL(destino, base);
    mkdirSync(new URL('./', alvo), { recursive: true });
    copyFileSync(origem, alvo);
  }
}

const PACOTE_MODELS_JAVA = 'br.com.ppid.sdk.gerado.models';

/**
 * O Kiota 1.39.0 (Java) emite, em pacotes de rota, `class X extends X` (mesmo nome do modelo, sem importá-lo):
 * herança cíclica, não compila. Qualifica o pai pelo pacote dos modelos. Pura e idempotente.
 */
export function corrigirHerancaCiclica(fonte, pacoteModels = PACOTE_MODELS_JAVA) {
  return fonte.replace(/class (\w+) extends \1\b/g, `class $1 extends ${pacoteModels}.$1`);
}

/** Aplica `corrigirHerancaCiclica` a todos os .java da pasta e registra os arquivos alterados. */
export function corrigirHerancaCiclicaJava(pasta) {
  const percorrer = (dir) =>
    readdirSync(dir, { withFileTypes: true }).flatMap((e) =>
      e.isDirectory() ? percorrer(`${dir}/${e.name}`) : e.name.endsWith('.java') ? [`${dir}/${e.name}`] : [],
    );
  for (const caminho of percorrer(pasta)) {
    const fonte = readFileSync(caminho, 'latin1');
    const novo = corrigirHerancaCiclica(fonte);
    if (novo !== fonte) {
      writeFileSync(caminho, novo, 'latin1');
      console.log(`  herança cíclica corrigida: ${caminho}`);
    }
  }
}

export function gerar() {
  const dir = fileURLToPath(raiz).replace(/[\/]$/, '');
  gravarOperacoes(raiz);
  copiarOperacoes();
  for (const { linguagem, namespace, pasta } of LINGUAGENS) {
    console.log(`Kiota ${linguagem} -> ${pasta}`);
    // No Linux (CI), o contêiner roda com o usuário do host para poder gravar na pasta montada.
    const usuario = typeof process.getuid === 'function' ? ['--user', `${process.getuid()}:${process.getgid()}`] : [];
    const args = [
      'run', '--rm', ...usuario, '-v', `${dir}:/work`, KIOTA_IMAGEM,
      'generate', '--openapi', '/work/contrato/openapi.json', '--language', linguagem,
      '--class-name', 'PpidApi', '--namespace-name', namespace, '--output', `/work/${pasta}`,
      '--exclude-path', '/v1/oauth/token', '--clean-output',
    ];
    const r = spawnSync('docker', args, {
      stdio: 'inherit',
      env: { ...process.env, MSYS_NO_PATHCONV: '1', MSYS2_ARG_CONV_EXCL: '*' },
    });
    if (r.status !== 0) throw new Error(`Kiota falhou para ${linguagem} (status ${r.status})`);
    if (linguagem === 'Java') corrigirHerancaCiclicaJava(fileURLToPath(new URL(pasta, raiz)));
  }
}

if (process.argv[1] === fileURLToPath(import.meta.url)) gerar();
