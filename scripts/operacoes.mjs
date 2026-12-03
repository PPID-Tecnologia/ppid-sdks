// Deriva do contrato OpenAPI as listas de operações que os middlewares dos SDKs consultam.
import { readFileSync, writeFileSync } from 'node:fs';
import { fileURLToPath } from 'node:url';

const METODOS = ['get', 'put', 'post', 'delete', 'patch', 'head', 'options'];
const OAUTH = '/v1/oauth/token';

// Fixa: operações em que repetir a chamada após falha de rede é seguro sem Idempotency-Key.
const REPETICAO_SEGURA = ['POST /v1/dossies/{dossierId}/cancel', 'POST /v1/liveness-passiva/{id}/imagem'];

export function calcularOperacoes(contrato) {
  const idempotentes = [];
  const envio = [];
  for (const [caminho, item] of Object.entries(contrato.paths)) {
    if (caminho === OAUTH) continue;
    for (const metodo of METODOS) {
      const op = item[metodo];
      if (!op) continue;
      const chave = `${metodo.toUpperCase()} ${caminho}`;
      const parametros = [...(item.parameters ?? []), ...(op.parameters ?? [])];
      if (parametros.some((p) => p.in === 'header' && p.name?.toLowerCase() === 'idempotency-key')) {
        idempotentes.push(chave);
      }
      if ((op.security ?? []).some((s) => 'uploadToken' in s)) envio.push(chave);
    }
  }
  return { idempotentes, envio, repeticaoSegura: [...REPETICAO_SEGURA] };
}

export function gravarOperacoes(raiz) {
  const contrato = JSON.parse(readFileSync(new URL('contrato/openapi.json', raiz), 'utf8'));
  const ops = calcularOperacoes(contrato);
  writeFileSync(new URL('contrato/operacoes.json', raiz), `${JSON.stringify(ops, null, 2)}\n`);
  return ops;
}

if (process.argv[1] === fileURLToPath(import.meta.url)) {
  const ops = gravarOperacoes(new URL('../', import.meta.url));
  console.log(`operacoes.json: ${ops.idempotentes.length} idempotentes, ${ops.envio.length} de envio`);
}
