# Ppid.Sdk

SDK de **servidor** da PPID para .NET 8 e .NET 10. Troca a chave de API por token, renova o token, repete chamadas com segurança, mapeia erros e traz fachadas para dossiê, FaceMatch, liveness e webhooks. Todas as chamadas são assíncronas (`…Async`) e aceitam `CancellationToken`.

> **ATENÇÃO: a chave de API nunca pode ir para um app móvel, para o navegador ou para qualquer código entregue ao usuário final.**
> Ela é um segredo do seu servidor. Quem tiver a chave consulta e cobra em nome da sua empresa. Para a liveness ativa e a passiva pela página hospedada, entregue ao app ou ao navegador da pessoa **apenas** a `CaptureUrl`.

## Instalação

```
dotnet add package Ppid.Sdk
```

## Configuração

Só a chave é obrigatória. O ambiente (sandbox ou produção) vem do prefixo da chave (`sbx_key_` ou `live_key_`) e é apenas informativo.

```csharp
using Ppid.Sdk;

using var ppid = new PpidClient(new PpidClientOptions
{
    Chave = Environment.GetEnvironmentVariable("PPID_CHAVE"),
});
Console.WriteLine(ppid.Ambiente); // "sandbox" | "producao"
```

Opções extras de `PpidClientOptions`: `UrlBase` (padrão `https://ppid.api.br`), `Timeout` (`TimeSpan`, 30 s), `MaxRetentativas` (3), `Logger` (`IPpidLogger`), `HandlerHttp` (`HttpMessageHandler`). Chave malformada lança `PpidError` (`CHAVE_INVALIDA`) no construtor, sem rede e sem repetir a chave na mensagem. Crie **um** `PpidClient` por processo e reaproveite-o (ele guarda o token e é seguro entre threads).

### Cliente HTTP próprio (proxy, CA própria, mTLS)

`HandlerHttp` recebe o `HttpMessageHandler` de transporte, usado na troca de token **e** nas chamadas à API. A cadeia do SDK (token, `Idempotency-Key`, retentativas, erros) e o `Timeout` ficam por cima dele. O `PpidClient` não descarta o handler: quem o criou continua dono.

```csharp
using System.Net;
using System.Security.Cryptography.X509Certificates;

var handler = new SocketsHttpHandler
{
    // Proxy corporativo com autenticação:
    Proxy = new WebProxy("http://proxy.interno:3128") { Credentials = new NetworkCredential("usuario", "senha") },
    UseProxy = true,
    AllowAutoRedirect = false,
    // Certificado de cliente (mTLS) e validação com CA própria:
    SslOptions =
    {
        ClientCertificates = new X509CertificateCollection { new X509Certificate2("cliente.pfx", "senha") },
        // RemoteCertificateValidationCallback = ... (confira a cadeia contra a sua CA)
    },
};

using var ppid = new PpidClient(new PpidClientOptions
{
    Chave = Environment.GetEnvironmentVariable("PPID_CHAVE"),
    HandlerHttp = handler,
});
```

## Dossiê

```csharp
using Ppid.Sdk.Produtos;

var r = await ppid.Dossies.CriarEAguardarResultadoAsync(new CriarDossieParametros
{
    ProdutoId = "prd_...",
    Entradas = new Dictionary<string, object?> { ["cpf"] = "00000000191" },
    // CenarioSandbox = "completo", // só na sandbox
});
Console.WriteLine($"{r.Dossie.Outcome} {r.Resultado}");
```

Passos separados: `Dossies.CriarAsync`, `AguardarAsync(id, new OpcoesAguardar { Prazo = … })` (padrão 150 s), `ResultadoAsync(id)`, `ObterAsync(id)` e `CancelarAsync(id)`.
Se o processo reiniciar entre criar e aguardar, crie de novo com a mesma `ChaveIdempotencia`: a PPID devolve o mesmo dossiê. Sem a chave, o SDK gera uma.

## FaceMatch

```csharp
var r = await ppid.Facematch.VerificarAsync(new VerificarFacematchParametros
{
    Documento = await File.ReadAllBytesAsync("documento.jpg"), // bytes ou base64
    Selfie = await File.ReadAllBytesAsync("selfie.jpg"),
});
Console.WriteLine($"{r.Estado} {r.Decisao}");

await using var pdf = await ppid.Facematch.RelatorioPdfAsync(r.Id!); // Stream
await using var arquivo = File.Create("relatorio.pdf");
await pdf.CopyToAsync(arquivo);
```

Em vez de `Selfie` pode-se passar `LivenessSessionId`. Prazo padrão de espera: 60 s (`Prazo`). A liveness passiva segue o mesmo modelo: `ppid.LivenessPassiva.VerificarAsync(new VerificarLivenessPassivaParametros { Imagem = bytes })`. Imagem inválida lança `PpidError` `IMAGEM_INVALIDA` antes de qualquer chamada de rede.

## Liveness ativa

A liveness ativa acontece no dispositivo da pessoa. O servidor abre a sessão e entrega **somente a `CaptureUrl`**; o app ou navegador abre essa URL. O token de captura nunca passa pelo SDK.

```csharp
var sessao = await ppid.Liveness.AbrirSessaoAsync(new AbrirSessaoLivenessParametros
{
    ReturnUrl = "https://seusite.com.br/volta",
});
// responda ao app/navegador só com sessao.CaptureUrl

var resultado = await ppid.Liveness.AguardarAsync(sessao.Id); // prazo padrão: ExpiraEm + 30 s
Console.WriteLine(resultado.Estado);
```

## Liveness passiva pela página hospedada

Para a pessoa tirar a foto na página de captura da PPID (no navegador ou no SDK de captura), abra a operação com `AbrirCapturaAsync` e entregue ao app ou navegador **somente a `CaptureUrl`**. O SDK devolve só `Id`, `CaptureUrl` e `ExpiraEm`; o token de envio e o token de captura nunca saem dele.

```csharp
var captura = await ppid.LivenessPassiva.AbrirCapturaAsync(new AbrirCapturaLivenessPassivaParametros
{
    ReturnUrl = "https://seusite.com.br/volta", // opcional; precisa estar nas URLs de retorno do Cliente
    EstiloId = "est_...",                       // opcional; estilo criado no portal
});
// responda ao app/navegador só com captura.CaptureUrl

var resultado = await ppid.LivenessPassiva.AguardarAsync(captura.Id); // prazo padrão: ExpiraEm + 30 s
Console.WriteLine(resultado.Desfecho);
```

Enquanto ninguém captura, `ObterAsync` devolve `estado: aguardando_envio`.

## Webhooks

Passe o corpo **cru** (bytes, sem reserializar) e os cabeçalhos recebidos. Assinatura errada, timestamp com mais de 5 minutos ou cabeçalho ausente lançam `WebhookInvalido`. O retorno é o evento como `System.Text.Json.JsonElement`.

```csharp
using Ppid.Sdk;

// cabecalhos: IDictionary<string, string> com os cabeçalhos da requisição (a comparação ignora maiúsculas)
try
{
    var evento = Webhooks.Verificar(corpoCru, cabecalhos, Environment.GetEnvironmentVariable("PPID_WEBHOOK_SEGREDO")!);
    // trate o evento
}
catch (WebhookInvalido)
{
    // responda 400
}
```

## Erros

Toda falha da API ou de transporte vira `PpidError`:

| Propriedade | Conteúdo |
|---|---|
| `Status` | status HTTP (0 para rede, tempo esgotado ou uso inválido) |
| `Code` | código do servidor (ex.: `PAYLOAD_TOO_LARGE`) ou do SDK (`FALHA_DE_REDE`, `TEMPO_ESGOTADO`, `IMAGEM_INVALIDA`, `CHAVE_INVALIDA`) |
| `Title`, `Detail` | texto do `ProblemDto` |
| `Retryable` | se repetir mais tarde pode funcionar |
| `CorrelationId` | informe ao suporte da PPID |
| `Erros` | `IReadOnlyList<ErroCampo>` com `Pointer`, `Code`, `Detail` (ex.: validação 400); vazia se o servidor não mandou |

`PpidTempoEsgotado` (com `OperacaoId`) indica que o prazo do `AguardarAsync` acabou; a operação continua no servidor. Chave, segredo, token e `uploadToken` nunca aparecem em log, mensagem ou exceção.

## Retentativas, cancelamento e prazo

- Repetem sozinhos (até 3 vezes, com `Retry-After` ou backoff): falha de rede, timeout, 429, 502, 503 e 504. Um `POST` só é repetido com `Idempotency-Key` (o SDK a gera nas criações) ou nas rotas seguras.
- FaceMatch e liveness são admitidos na hora, mas chegam ao serviço de biometria alguns centésimos de segundo depois. O `VerificarAsync` repete o envio da imagem enquanto a API responder 409 `OPERATION_NOT_READY` (250 ms a 2 s entre tentativas, até o menor entre o `Prazo` e 15 s), e `ObterAsync`/`AguardarAsync` de uma operação criada por este cliente repetem o 404 `RESOURCE_NOT_FOUND` nos 15 s seguintes à criação. Id que este cliente não criou dá 404 na hora. A tolerância vale só para ids criados pela **mesma instância** de `PpidClient`: outra instância (outro processo, ou um cliente novo por requisição) recebe o 404 na hora, então reaproveite um único cliente ou repita o 404 você mesmo.
- Todo `AguardarAsync` aceita `OpcoesAguardar { Prazo = … }`.
- **Cancelar é o `CancellationToken`** do `…Async`: cancelar durante uma espera ou uma chamada em voo lança `OperationCanceledException`; a operação continua no servidor.

```csharp
using var cts = new CancellationTokenSource(TimeSpan.FromSeconds(5));
try
{
    await ppid.Dossies.AguardarAsync(id, new OpcoesAguardar { Prazo = TimeSpan.FromSeconds(30) }, cts.Token);
}
catch (OperationCanceledException)
{
    // cancelado; a operação continua no servidor
}
```

## Testes

Os testes rodam em `net8.0` e `net10.0`. Sem o SDK 8 e o 10 instalados, use a imagem de testes (SDK 10 com o runtime do .NET 8), a partir da raiz do repositório:

```
docker build -t ppid-sdks-dotnet-teste -f dotnet/Dockerfile.teste dotnet
docker run --rm -v "$PWD:/w" -v ppid-sdks-nuget:/root/.nuget/packages -w /w/dotnet ppid-sdks-dotnet-teste dotnet test
```

(No Git Bash do Windows, prefixe com `MSYS_NO_PATHCONV=1`.) Sem Docker, `dotnet test` dentro de `dotnet/` faz o mesmo com os SDKs locais.

`dotnet test` na pasta `dotnet/` roda **só os testes unitários** (`Ppid.Sdk.sln`). O e2e (`tests/Ppid.Sdk.E2E`) é um projeto separado, fora da solução, e roda contra a sandbox real:

```
export PPID_SDK_TEST_KEY=sbx_key_...          # chave do tenant dedicado de testes
export PPID_SDK_TEST_PRODUTO=prd_...          # produto de dossiê habilitado
export PPID_SDK_TEST_ENTRADAS='{"cnpj":"12345678000190"}' # JSON das entradas do produto
dotnet test tests/Ppid.Sdk.E2E
```

Com a imagem Docker, repasse as variáveis com `-e PPID_SDK_TEST_KEY -e PPID_SDK_TEST_PRODUTO -e PPID_SDK_TEST_ENTRADAS` e troque o comando final por `dotnet test tests/Ppid.Sdk.E2E`. O e2e **falha** (não é ignorado) se faltar qualquer uma das três variáveis, e recusa chaves `live_key_` sem ecoá-las. `PPID_SDK_TEST_ENTRADAS` é um objeto JSON com os nomes das entradas do produto e os valores no formato que o produto declara, ex.: `{"cnpj":"12345678000190"}` (CNPJ/CPF só com dígitos).

Licença Apache-2.0.
