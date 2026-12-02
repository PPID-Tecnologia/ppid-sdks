// Regenera os clientes Kiota das três linguagens a partir de contrato/openapi.json.
// Uso: node scripts/gerar.mjs   (exige Docker; o Kiota roda pela imagem oficial)
import { spawnSync } from 'node:child_process';
import { fileURLToPath } from 'node:url';
import { gravarOperacoes } from './operacoes.mjs';

// Versão do Kiota fixada: trocar aqui e regenerar.
export const KIOTA_IMAGEM = 'mcr.microsoft.com/openapi/kiota:1.39.0';

const raiz = new URL('../', import.meta.url);

const LINGUAGENS = [
  { linguagem: 'TypeScript', namespace: 'gerado', pasta: 'typescript/src/gerado' },
  { linguagem: 'Java', namespace: 'br.com.ppid.sdk.gerado', pasta: 'java/src/main/java/br/com/ppid/sdk/gerado' },
  { linguagem: 'CSharp', namespace: 'Ppid.Sdk.Gerado', pasta: 'dotnet/src/Ppid.Sdk/Gerado' },
];

export function gerar() {
  const dir = fileURLToPath(raiz).replace(/[\/]$/, '');
  gravarOperacoes(raiz);
  for (const { linguagem, namespace, pasta } of LINGUAGENS) {
    console.log(`Kiota ${linguagem} -> ${pasta}`);
    const args = [
      'run', '--rm', '-v', `${dir}:/work`, KIOTA_IMAGEM,
      'generate', '--openapi', '/work/contrato/openapi.json', '--language', linguagem,
      '--class-name', 'PpidApi', '--namespace-name', namespace, '--output', `/work/${pasta}`,
      '--exclude-path', '/v1/oauth/token', '--clean-output',
    ];
    const r = spawnSync('docker', args, {
      stdio: 'inherit',
      env: { ...process.env, MSYS_NO_PATHCONV: '1', MSYS2_ARG_CONV_EXCL: '*' },
    });
    if (r.status !== 0) throw new Error(`Kiota falhou para ${linguagem} (status ${r.status})`);
  }
}

if (process.argv[1] === fileURLToPath(import.meta.url)) gerar();
