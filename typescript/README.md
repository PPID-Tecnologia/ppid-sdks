# @ppid-tecnologia/sdk

SDK de **servidor** da PPID para Node.js 22+ (ESM e CommonJS, com tipos). Troca a chave de API por token, renova o token, repete chamadas com segurança, mapeia erros e traz fachadas para dossiê, FaceMatch, liveness e webhooks.

> **ATENÇÃO: a chave de API nunca pode ir para um app móvel, para o navegador ou para qualquer código entregue ao usuário final.**
> Ela é um segredo do seu servidor. Quem tiver a chave consulta e cobra em nome da sua empresa. Para a liveness ativa, entregue ao app ou ao navegador da pessoa **apenas** a `captureUrl`.

## Instalação

```bash
npm i @ppid-tecnologia/sdk
```

## Configuração

Só a chave é obrigatória. O ambiente (sandbox ou produção) vem do prefixo da chave (`sbx_key_` ou `live_key_`) e é apenas informativo.

```ts
import { PpidClient } from '@ppid-tecnologia/sdk';

const ppid = new PpidClient({ chave: process.env.PPID_CHAVE! });
console.log(ppid.ambiente); // "sandbox" | "producao"
```

Opções extras: `urlBase` (padrão `https://ppid.api.br`), `timeoutMs` (30000), `maxRetentativas` (3), `logger`, `fetch`. Chave malformada falha na construção, sem rede e sem repetir a chave na mensagem.

### Cliente HTTP próprio (proxy, CA própria, mTLS)

A opção `fetch` troca a implementação usada na troca de token **e** nas chamadas à API. O token, a `Idempotency-Key`, as retentativas e o `timeoutMs` continuam valendo. Exemplo com o [`undici`](https://www.npmjs.com/package/undici) (instale no seu projeto):

```ts
import { readFileSync } from 'node:fs';
import { Agent, fetch as undiciFetch, ProxyAgent } from 'undici';

// Proxy corporativo com autenticação:
const dispatcher = new ProxyAgent({ uri: 'http://proxy.interno:3128', token: `Basic ${btoa('usuario:senha')}` });
// Ou CA própria e certificado de cliente (mTLS):
// const dispatcher = new Agent({ connect: { ca: readFileSync('ca.pem'), cert: readFileSync('cliente.pem'), key: readFileSync('cliente.key') } });

const ppid = new PpidClient({
  chave: process.env.PPID_CHAVE!,
  fetch: ((url, init) => undiciFetch(url, { ...init, dispatcher })) as typeof fetch,
});
```

## Dossiê

```ts
const { dossie, resultado } = await ppid.dossies.criarEAguardarResultado({
  produtoId: 'prd_...',
  entradas: { cpf: '00000000191' },
  // cenarioSandbox: 'completo', // só na sandbox
});
console.log(dossie.outcome, resultado);
```

Passos separados: `dossies.criar`, `dossies.aguardar(id, { prazoMs, cancelamento })` (padrão 150 s), `dossies.resultado(id)`, `dossies.obter(id)` e `dossies.cancelar(id)`.
Se o processo reiniciar entre criar e aguardar, crie de novo com a mesma `chaveIdempotencia`: a PPID devolve o mesmo dossiê. Sem a chave, o SDK gera uma.

## FaceMatch

```ts
import { readFile } from 'node:fs/promises';

const r = await ppid.facematch.verificar({
  documento: await readFile('documento.jpg'), // bytes ou base64
  selfie: await readFile('selfie.jpg'),
});
console.log(r.estado, r.decisao);
const pdf = await ppid.facematch.relatorioPdf(r.id!); // ReadableStream de bytes
```

Em vez de `selfie` pode-se passar `livenessSessionId`. Prazo padrão de espera: 60 s (`prazoMs`). A liveness passiva segue o mesmo modelo: `ppid.livenessPassiva.verificar({ imagem })`.

## Liveness passiva pela página hospedada

Em vez de enviar a foto pelo backend, abra a operação para a página de captura da PPID: a página guia o rosto da pessoa e envia as imagens sozinha. Entregue ao app (de preferência com os [SDKs de captura](https://github.com/PPID-Tecnologia/ppid-captura-sdks)) ou ao navegador **somente a `captureUrl`**. O `uploadToken` e o token de captura nunca saem do SDK.

```ts
const captura = await ppid.livenessPassiva.abrirCaptura({ returnUrl: 'https://seusite.com.br/volta' });
// responda ao app/navegador só com captura.captureUrl

const resultado = await ppid.livenessPassiva.aguardar(captura.id); // prazo padrão: expiraEm + 30 s
console.log(resultado.desfecho);
```

`abrirCaptura` aceita também `estiloId` (estilo da página criado no portal), `chaveIdempotencia` e `cenarioSandbox`. Numa operação que este cliente não abriu, o prazo padrão do `aguardar` continua 60 s.

## Liveness ativa

A liveness ativa acontece no dispositivo da pessoa. O servidor abre a sessão e entrega **somente a `captureUrl`**; o app ou navegador abre essa URL. O token de captura nunca passa pelo SDK.

```ts
const sessao = await ppid.liveness.abrirSessao({ returnUrl: 'https://seusite.com.br/volta' });
// responda ao app/navegador só com sessao.captureUrl

const resultado = await ppid.liveness.aguardar(sessao.id); // prazo padrão: expiraEm + 30 s
console.log(resultado.estado);
```

## Webhooks

Passe o corpo **cru** (texto ou bytes, sem reserializar) e os cabeçalhos recebidos. Assinatura errada, timestamp com mais de 5 minutos ou cabeçalho ausente lançam `WebhookInvalido`.

```ts
import { verificarWebhook, WebhookInvalido } from '@ppid-tecnologia/sdk';

app.post('/webhooks/ppid', express.raw({ type: '*/*' }), (req, res) => {
  try {
    const evento = verificarWebhook(req.body, req.headers as Record<string, string>, process.env.PPID_WEBHOOK_SEGREDO!);
    // trate o evento
    res.sendStatus(204);
  } catch (e) {
    if (e instanceof WebhookInvalido) return void res.sendStatus(400);
    throw e;
  }
});
```

## Erros

Toda falha da API ou de transporte vira `PpidError`:

| Campo | Conteúdo |
|---|---|
| `status` | status HTTP (0 para rede, tempo esgotado ou uso inválido) |
| `code` | código do servidor (ex.: `PAYLOAD_TOO_LARGE`) ou do SDK (`FALHA_DE_REDE`, `TEMPO_ESGOTADO`, `IMAGEM_INVALIDA`) |
| `title`, `detail` | texto do `ProblemDto` |
| `retryable` | se repetir mais tarde pode funcionar |
| `correlationId` | informe ao suporte da PPID |
| `erros` | erros por campo (`{ pointer, code, detail }`, ex.: validação 400); vazio se o servidor não mandou |

`PpidTempoEsgotado` (com `operacaoId`) indica que o prazo do `aguardar` acabou; a operação continua no servidor. Chave, segredo, token, `uploadToken` e token de captura nunca aparecem em log, mensagem ou exceção.

## Retentativas, cancelamento e prazo

- Repetem sozinhos (até 3 vezes, com `Retry-After` ou backoff): falha de rede, timeout, 429, 502, 503 e 504. Um `POST` só é repetido com `Idempotency-Key` (o SDK a gera nas criações) ou nas rotas seguras.
- FaceMatch e liveness são admitidos na hora, mas chegam ao serviço de biometria alguns centésimos de segundo depois. O `verificar` repete o envio da imagem enquanto a API responder 409 `OPERATION_NOT_READY` (250 ms a 2 s entre tentativas, até o menor entre o `prazoMs` e 15 s), e `obter`/`aguardar` de uma operação criada por este cliente repetem o 404 `RESOURCE_NOT_FOUND` nos 15 s seguintes à criação. Id que este cliente não criou dá 404 na hora. A tolerância vale só para ids criados pela **mesma instância** de `PpidClient`: outra instância (outro processo, ou um cliente novo por requisição) recebe o 404 na hora, então reaproveite um único cliente ou repita o 404 você mesmo.
- Todo `aguardar` aceita `{ prazoMs, cancelamento }`; `cancelamento` é um `AbortSignal`:

```ts
const ctrl = new AbortController();
setTimeout(() => ctrl.abort(), 5_000);
await ppid.dossies.aguardar(id, { prazoMs: 30_000, cancelamento: ctrl.signal });
```

## Testes

`pnpm test` roda os testes unitários. `pnpm test:e2e` roda contra a sandbox real e **falha** se faltar `PPID_SDK_TEST_KEY` (chave `sbx_key_`), `PPID_SDK_TEST_PRODUTO` ou `PPID_SDK_TEST_ENTRADAS` (JSON). `PPID_SDK_TEST_ENTRADAS` é um objeto JSON com os nomes das entradas do produto e os valores no formato que o produto declara, ex.: `{"cnpj":"12345678000190"}` (CNPJ/CPF só com dígitos).

Licença Apache-2.0.
