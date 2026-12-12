# ppid-tecnologia/sdk (PHP)

SDK de **servidor** da PPID para PHP 8.2+. Troca a chave de API por token, renova o token, repete chamadas com segurança, mapeia erros e traz fachadas para dossiê, FaceMatch, liveness e webhooks.

> **ATENÇÃO: a chave de API nunca pode ir para um app móvel, para o navegador ou para qualquer código entregue ao usuário final.**
> Ela é um segredo do seu servidor. Quem tiver a chave consulta e cobra em nome da sua empresa. Para a liveness ativa, entregue ao app ou ao navegador da pessoa **apenas** a `captureUrl`.

## Requisitos

PHP 8.2 ou superior (testado em 8.2, 8.3 e 8.4), com a extensão `json`. O SDK é síncrono.

## Instalação

```bash
composer require ppid-tecnologia/sdk
```

## Configuração

Só a chave é obrigatória. O ambiente (sandbox ou produção) vem do prefixo da chave (`sbx_key_` ou `live_key_`) e é apenas informativo.

```php
use Ppid\Sdk\PpidClient;
use Ppid\Sdk\PpidClientOptions;

// getenv devolve false sem a variável: o (string) faz a chave vazia falhar como CHAVE_INVALIDA, não como TypeError.
$ppid = new PpidClient(new PpidClientOptions(chave: (string) getenv('PPID_CHAVE')));
echo $ppid->ambiente(); // "sandbox" | "producao"
```

Opções extras: `urlBase` (padrão `https://ppid.api.br`), `timeoutMs` (30000), `maxRetentativas` (3), `cache` (PSR-16), `logger` (PSR-3) e `http` (um `GuzzleHttp\ClientInterface` seu, para proxy, CA própria ou mTLS). Chave malformada falha na construção, sem rede e sem repetir a chave na mensagem.

O token da API dura pouco. Sem `cache`, ele fica na memória do processo; com um cache PSR-16 ele é compartilhado entre processos (veja "Uso no Laravel").

## Dossiê

```php
$r = $ppid->dossies()->criarEAguardarResultado(
    'prd_...',
    ['cpf' => '00000000191'],
    // cenarioSandbox: 'completo', // só na sandbox
);
echo $r->dossie->getOutcome()?->value(); // ex.: "complete"
// $r->resultado é o DossierResultDto
```

Passos separados: `dossies()->criar(...)`, `aguardar($id, prazoMs: ...)` (padrão 150 s), `resultado($id)`, `obter($id)` e `cancelar($id)`.
Se o processo reiniciar entre criar e aguardar, crie de novo com a mesma `chaveIdempotencia`: a PPID devolve o mesmo dossiê. Sem a chave, o SDK gera uma.

> O cliente cru `$ppid->api()` usa o serializador do Kiota, que descarta listas vazias em objetos de forma livre (como as `entradas`). Prefira `dossies()->criar(...)`.

## FaceMatch

```php
use Ppid\Sdk\Produtos\Imagem;

$r = $ppid->facematch()->verificar(
    documento: Imagem::deBytes(file_get_contents('documento.jpg')),
    selfie: Imagem::deBytes(file_get_contents('selfie.jpg')),
);
echo $r->getEstado()?->value(), ' ', $r->getDecisao()?->value();
$pdf = $ppid->facematch()->relatorioPdf($r->getId()); // StreamInterface (PSR-7)
file_put_contents('relatorio.pdf', $pdf->getContents());
```

**Imagens:** uma `string` solta é tratada como **base64** (aceita também URL-safe, sem `=` e data URL). Para bytes crus use sempre `Imagem::deBytes(file_get_contents(...))`. Entrada inválida lança `PpidError` com `code` `IMAGEM_INVALIDA`, antes de qualquer chamada de rede.

Em vez de `selfie` pode-se passar `livenessSessionId`. Prazo padrão de espera: 60 s (`prazoMs`). A liveness passiva segue o mesmo modelo: `$ppid->livenessPassiva()->verificar(imagem: ...)`.

`relatorioPdf` devolve um stream PSR-7. Depois dos cabeçalhos, o `timeoutMs` não corta o download: ele só falha se ficar 300 s sem receber bytes.

## Liveness ativa

A liveness ativa acontece no dispositivo da pessoa. O servidor abre a sessão e entrega **somente a `captureUrl`**; o app ou navegador abre essa URL. O token de captura nunca passa pelo SDK.

```php
$sessao = $ppid->liveness()->abrirSessao(returnUrl: 'https://seusite.com.br/volta');
// responda ao app/navegador só com $sessao->captureUrl

$resultado = $ppid->liveness()->aguardar($sessao->id); // prazo padrão: expiraEm + 30 s
echo $resultado->getEstado()?->value();
```

A liveness passiva também pode ser feita pela página hospedada: `abrirCaptura` abre a operação e devolve só `id`, `captureUrl` e `expiraEm` (o `uploadToken` e o token de captura nunca saem do SDK). A página envia a foto; o servidor só espera o resultado.

```php
$captura = $ppid->livenessPassiva()->abrirCaptura(returnUrl: 'https://seusite.com.br/volta');
// responda ao app/navegador só com $captura->captureUrl

$resultado = $ppid->livenessPassiva()->aguardar($captura->id); // prazo padrão: expiraEm + 30 s
echo $resultado->getDesfecho()?->value();
```

## Webhooks

Passe o corpo **cru** (o texto exato recebido, sem decodificar e recodificar) e os cabeçalhos. Assinatura errada, timestamp com mais de 5 minutos, cabeçalho ausente ou corpo que não seja um objeto JSON (um valor escalar, por exemplo) lançam `WebhookInvalido`.

```php
use Ppid\Sdk\WebhookInvalido;
use Ppid\Sdk\Webhooks;

try {
    $evento = Webhooks::verificar(file_get_contents('php://input'), getallheaders(), (string) getenv('PPID_WEBHOOK_SEGREDO'));
    // trate o evento (array)
    http_response_code(204);
} catch (WebhookInvalido) {
    http_response_code(400);
}
```

## Uso no Laravel

Registre um único `PpidClient` no `AppServiceProvider`, com o cache e o log do Laravel:

```php
// app/Providers/AppServiceProvider.php
use Illuminate\Support\Facades\Cache;
use Illuminate\Support\Facades\Log;
use Ppid\Sdk\PpidClient;
use Ppid\Sdk\PpidClientOptions;

public function register(): void
{
    $this->app->singleton(PpidClient::class, fn () => new PpidClient(new PpidClientOptions(
        // Sem PPID_CHAVE o config() devolve null: o (string) faz a falha ser CHAVE_INVALIDA, não TypeError.
        chave: (string) config('services.ppid.chave'),
        cache: Cache::store(),
        logger: Log::channel(),
    )));
}
```

A chave fica no `.env` e é lida por `config/services.php`:

```dotenv
# .env
PPID_CHAVE=sbx_key_...
```

```php
// config/services.php
'ppid' => [
    'chave' => env('PPID_CHAVE'),
],
```

Em PHP-FPM cada requisição roda num processo que não guarda memória da anterior. Com `Cache::store()` o token é compartilhado entre processos e requisições: a segunda requisição reaproveita o token da primeira, em vez de trocar a chave por um token a cada chamada. A chave do item no cache é `ppid_sdk.token.` seguida de um hash SHA-256 da URL base, do `client_id` e da chave de API, então chaves diferentes (ou a mesma chave contra outra `urlBase`) nunca compartilham token. Se o cache falhar (Redis fora, por exemplo), o SDK segue com a memória e a chamada não falha.

Injete `PpidClient` onde precisar (`public function __construct(private PpidClient $ppid)`).

## Erros

Erro devolvido pela API, falha de rede ou de tempo, resposta inválida e entrada recusada antes da rede (`CHAVE_INVALIDA`, `IMAGEM_INVALIDA`, `ENTRADAS_INVALIDAS`, `MODO_INVALIDO`) lançam `PpidError`. Fora dele ficam:

- `PpidTempoEsgotado`: o prazo do `aguardar`/`verificar` acabou (abaixo);
- `WebhookInvalido`: o webhook não passou na verificação;
- `InvalidArgumentException`: uso inválido das opções, como `timeoutMs <= 0`, `maxRetentativas < 0` ou `prazoMs` negativo;
- no cliente cru `$ppid->api()`, a `InvalidArgumentException` do Kiota para valor desconhecido (veja abaixo).

Campos do `PpidError`:

| Campo | Conteúdo |
|---|---|
| `status` | status HTTP (0 para rede, tempo esgotado ou uso inválido) |
| `code` | código do servidor (ex.: `PAYLOAD_TOO_LARGE`) ou do SDK (`FALHA_DE_REDE`, `TEMPO_ESGOTADO`, `IMAGEM_INVALIDA`) |
| `title`, `detail` | texto do `ProblemDto` |
| `retryable` | se repetir mais tarde pode funcionar |
| `correlationId` | informe ao suporte da PPID |
| `erros` | erros por campo (lista de `ErroCampo` com `pointer`, `code`, `detail`, ex.: validação 400); vazia se o servidor não mandou |

```php
try {
    $ppid->dossies()->criar('prd_...', ['cpf' => '123']);
} catch (\Ppid\Sdk\PpidError $e) {
    foreach ($e->erros as $erro) {
        echo "{$erro->pointer}: {$erro->detail}\n";
    }
}
```

**Valor novo na resposta.** Se a API passar a devolver um valor que esta versão do SDK não conhece num campo de lista fechada (`estado`, `desfecho`, `outcome`, `decisao`…), as fachadas lançam `PpidError` com `code` `RESPOSTA_INVALIDA` (`status` 0): atualize o SDK. Os SDKs TypeScript, Java e Go leem esse campo como nulo e seguem; o PHP não consegue, porque o leitor do Kiota PHP recusa o valor. O cliente cru `$ppid->api()` lança a `InvalidArgumentException` do Kiota nesse caso.

`PpidTempoEsgotado` (com `operacaoId`) indica que o prazo do `aguardar` acabou; a operação continua no servidor. Chave, segredo, token e `uploadToken` nunca aparecem em log, mensagem, exceção, `var_dump` ou `json_encode`.

## Retentativas e prazo

- Repetem sozinhos (até 3 vezes, com `Retry-After` ou backoff): falha de rede, timeout, 429, 502, 503 e 504. Um `POST` só é repetido com `Idempotency-Key` (o SDK a gera nas criações) ou nas rotas seguras.
- FaceMatch e liveness são admitidos na hora, mas chegam ao serviço de biometria alguns centésimos de segundo depois. O `verificar` repete o envio da imagem enquanto a API responder 409 `OPERATION_NOT_READY` (250 ms a 2 s entre tentativas, até o menor entre o `prazoMs` e 15 s), e `obter`/`aguardar` de uma operação criada por este cliente repetem o 404 `RESOURCE_NOT_FOUND` nos 15 s seguintes à criação. A tolerância vale só para ids criados pela **mesma instância** de `PpidClient`; num cliente novo por requisição, o 404 vem na hora. Reaproveite um único cliente (o singleton do Laravel já faz isso) ou repita o 404 você mesmo.
- **PHP não tem cancelamento externo.** O controle de tempo é o `prazoMs` de cada `aguardar`/`verificar`; ao vencer, lança `PpidTempoEsgotado`.

## Testes

`composer test` roda os testes unitários. `composer test:e2e` roda contra a sandbox real e **falha** se faltar `PPID_SDK_TEST_KEY` (chave `sbx_key_`), `PPID_SDK_TEST_PRODUTO` ou `PPID_SDK_TEST_ENTRADAS` (JSON). `PPID_SDK_TEST_ENTRADAS` é um objeto JSON com os nomes das entradas do produto e os valores no formato que o produto declara, ex.: `{"cnpj":"12345678000190"}` (CNPJ/CPF só com dígitos).

Licença Apache-2.0.
