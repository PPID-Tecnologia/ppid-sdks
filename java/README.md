# br.com.ppid:ppid-sdk

SDK de **servidor** da PPID para Java 17+. Troca a chave de API por token, renova o token, repete chamadas com segurança, mapeia erros e traz fachadas para dossiê, FaceMatch, liveness e webhooks. As chamadas são **síncronas**.

> **ATENÇÃO: a chave de API nunca pode ir para um app móvel, para o navegador ou para qualquer código entregue ao usuário final.**
> Ela é um segredo do seu servidor. Quem tiver a chave consulta e cobra em nome da sua empresa. Para a liveness ativa e para a captura da liveness passiva pela página hospedada, entregue ao app ou ao navegador da pessoa **apenas** a `captureUrl`.

## Instalação

```xml
<dependency>
  <groupId>br.com.ppid</groupId>
  <artifactId>ppid-sdk</artifactId>
  <version>0.3.0</version>
</dependency>
```

## Configuração

Só a chave é obrigatória. O ambiente (sandbox ou produção) vem do prefixo da chave (`sbx_key_` ou `live_key_`) e é apenas informativo.

```java
import br.com.ppid.sdk.PpidClient;

PpidClient ppid = PpidClient.builder()
        .chave(System.getenv("PPID_CHAVE"))
        .build();
System.out.println(ppid.ambiente()); // "sandbox" | "producao"
```

Opções extras do builder: `urlBase` (padrão `https://ppid.api.br`), `timeout` (`Duration`, 30 s), `maxRetentativas` (3), `logger`, `clienteHttp`. Chave malformada falha no `build()`, sem rede e sem repetir a chave na mensagem.

### Cliente HTTP próprio (proxy, CA própria, mTLS)

`clienteHttp(OkHttpClient)` recebe um cliente OkHttp já configurado. O SDK deriva dele (por `newBuilder()`, sem alterar o seu) o cliente da troca de token **e** o das chamadas à API, acrescentando a própria cadeia (token, `Idempotency-Key`, retentativas, erros) e aplicando o `timeout`.

```java
import java.net.InetSocketAddress;
import java.net.Proxy;
import okhttp3.Credentials;
import okhttp3.OkHttpClient;

OkHttpClient base = new OkHttpClient.Builder()
        // Proxy corporativo com autenticação:
        .proxy(new Proxy(Proxy.Type.HTTP, new InetSocketAddress("proxy.interno", 3128)))
        .proxyAuthenticator((rota, resposta) -> resposta.request().newBuilder()
                .header("Proxy-Authorization", Credentials.basic("usuario", "senha"))
                .build())
        // CA própria e certificado de cliente (mTLS): monte o SSLContext com o seu KeyStore/TrustStore.
        // .sslSocketFactory(sslContext.getSocketFactory(), trustManager)
        .build();

PpidClient ppid = PpidClient.builder()
        .chave(System.getenv("PPID_CHAVE"))
        .clienteHttp(base)
        .build();
```

## Dossiê

```java
import br.com.ppid.sdk.produtos.Dossies;

Dossies.DossieEResultado r = ppid.dossies().criarEAguardarResultado(
        Dossies.CriarParams.builder()
                .produtoId("prd_...")
                .entrada("cpf", "00000000191")
                // .cenarioSandbox("completo") // só na sandbox
                .build());
System.out.println(r.dossie().getOutcome() + " " + r.resultado());
```

Passos separados: `dossies().criar`, `dossies().aguardar(id, OpcoesAguardar.comPrazo(Duration))` (padrão 150 s), `dossies().resultado(id)`, `dossies().obter(id)` e `dossies().cancelar(id)`.
Se o processo reiniciar entre criar e aguardar, crie de novo com a mesma `chaveIdempotencia`: a PPID devolve o mesmo dossiê. Sem a chave, o SDK gera uma.

## FaceMatch

```java
import br.com.ppid.sdk.produtos.Facematch;
import java.nio.file.Files;
import java.nio.file.Path;

var r = ppid.facematch().verificar(Facematch.VerificarParams.builder()
        .documento(Files.readAllBytes(Path.of("documento.jpg"))) // bytes ou base64
        .selfie(Files.readAllBytes(Path.of("selfie.jpg")))
        .build());
System.out.println(r.getEstado() + " " + r.getDecisao());
try (var pdf = ppid.facematch().relatorioPdf(r.getId())) { // InputStream
    Files.copy(pdf, Path.of("relatorio.pdf"));
}
```

Em vez de `selfie` pode-se passar `livenessSessionId`. Prazo padrão de espera: 60 s (`prazo(Duration)`). A liveness passiva segue o mesmo modelo: `ppid.livenessPassiva().verificar(LivenessPassiva.VerificarParams.builder().imagem(bytes).build())`.

Se a foto da liveness passiva for capturada pela página hospedada da PPID (e não enviada pelo seu servidor), use `abrirCaptura`: o servidor abre a operação e entrega **somente a `captureUrl`**; o app ou navegador da pessoa abre essa URL, e a página envia a imagem. O `uploadToken` e o token de captura nunca saem do SDK.

```java
LivenessPassiva.CapturaLivenessPassiva captura = ppid.livenessPassiva().abrirCaptura(
        LivenessPassiva.AbrirCapturaParams.builder().returnUrl("https://seusite.com.br/volta").build());
// responda ao app/navegador só com captura.captureUrl()

var resultado = ppid.livenessPassiva().aguardar(captura.id()); // prazo padrão: expiraEm + 30 s
System.out.println(resultado.getEstado() + " " + resultado.getDesfecho());
```

Até a pessoa enviar a foto, o estado é `aguardando_envio`. `estiloId(...)` aplica um estilo da página de captura criado no portal.

## Liveness ativa

A liveness ativa acontece no dispositivo da pessoa. O servidor abre a sessão e entrega **somente a `captureUrl`**; o app ou navegador abre essa URL. O token de captura nunca passa pelo SDK.

```java
import br.com.ppid.sdk.produtos.Liveness;

Liveness.SessaoLiveness sessao = ppid.liveness().abrirSessao(
        Liveness.AbrirSessaoParams.builder().returnUrl("https://seusite.com.br/volta").build());
// responda ao app/navegador só com sessao.captureUrl()

var resultado = ppid.liveness().aguardar(sessao.id()); // prazo padrão: expiraEm + 30 s
System.out.println(resultado.getEstado());
```

## Webhooks

Passe o corpo **cru** (bytes, sem reserializar) e os cabeçalhos recebidos. Assinatura errada, timestamp com mais de 5 minutos ou cabeçalho ausente lançam `WebhookInvalido`. O retorno é o evento como `com.google.gson.JsonObject`.

```java
import br.com.ppid.sdk.WebhookInvalido;
import br.com.ppid.sdk.Webhooks;

// cabecalhos: Map<String, String> com os cabeçalhos da requisição (a comparação ignora maiúsculas)
try {
    var evento = Webhooks.verificar(corpoCru, cabecalhos, System.getenv("PPID_WEBHOOK_SEGREDO"));
    // trate o evento
} catch (WebhookInvalido e) {
    // responda 400
}
```

## Erros

Toda falha da API ou de transporte vira `PpidError` (exceção não verificada):

| Método | Conteúdo |
|---|---|
| `status()` | status HTTP (0 para rede, tempo esgotado ou uso inválido) |
| `code()` | código do servidor (ex.: `PAYLOAD_TOO_LARGE`) ou do SDK (`FALHA_DE_REDE`, `TEMPO_ESGOTADO`, `IMAGEM_INVALIDA`) |
| `title()`, `detail()` | texto do `ProblemDto` |
| `retryable()` | se repetir mais tarde pode funcionar |
| `correlationId()` | informe ao suporte da PPID |
| `erros()` | lista imutável de `ErroCampo(pointer, code, detail)` (ex.: validação 400); vazia se o servidor não mandou |

`PpidTempoEsgotado` (com `operacaoId()`) indica que o prazo do `aguardar` acabou; a operação continua no servidor. Chave, segredo, token e `uploadToken` nunca aparecem em log, mensagem ou exceção.

## Retentativas, cancelamento e prazo

- Repetem sozinhos (até 3 vezes, com `Retry-After` ou backoff): falha de rede, timeout, 429, 502, 503 e 504. Um `POST` só é repetido com `Idempotency-Key` (o SDK a gera nas criações) ou nas rotas seguras.
- FaceMatch e liveness são admitidos na hora, mas chegam ao serviço de biometria alguns centésimos de segundo depois. O `verificar` repete o envio da imagem enquanto a API responder 409 `OPERATION_NOT_READY` (250 ms a 2 s entre tentativas, até o menor entre o `prazo` e 15 s), e `obter`/`aguardar` de uma operação criada por este cliente repetem o 404 `RESOURCE_NOT_FOUND` nos 15 s seguintes à criação. Id que este cliente não criou dá 404 na hora. A tolerância vale só para ids criados pela **mesma instância** de `PpidClient`: outra instância (outro processo, ou um cliente novo por requisição) recebe o 404 na hora, então reaproveite um único cliente ou repita o 404 você mesmo.
- Todo `aguardar` aceita `OpcoesAguardar.comPrazo(Duration)`.
- **Cancelar é interromper a thread**: `Thread.interrupt()` durante um `aguardar` (ou durante uma chamada em voo) aborta a espera e lança `java.util.concurrent.CancellationException`, com a flag de interrupção restaurada.

```java
Thread t = Thread.currentThread();
scheduler.schedule(t::interrupt, 5, TimeUnit.SECONDS);
try {
    ppid.dossies().aguardar(id, OpcoesAguardar.comPrazo(Duration.ofSeconds(30)));
} catch (CancellationException e) {
    // cancelado; a operação continua no servidor
}
```

## Testes

`mvn test` roda os testes unitários. `mvn -Pe2e verify` roda contra a sandbox real e **falha** se faltar `PPID_SDK_TEST_KEY` (chave `sbx_key_`), `PPID_SDK_TEST_PRODUTO` ou `PPID_SDK_TEST_ENTRADAS` (JSON). `PPID_SDK_TEST_ENTRADAS` é um objeto JSON com os nomes das entradas do produto e os valores no formato que o produto declara, ex.: `{"cnpj":"12345678000190"}` (CNPJ/CPF só com dígitos). Chaves `live_key_` são recusadas.

Licença Apache-2.0.
