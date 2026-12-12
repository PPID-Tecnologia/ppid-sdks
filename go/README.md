# SDK Go da PPID

SDK de **servidor** da PPID para Go 1.26+. Troca a chave de API por token, renova o token, repete chamadas com segurança, mapeia erros e traz fachadas para dossiê, FaceMatch, liveness e webhooks. Por baixo há um cliente gerado pelo Kiota (`API()`), com a mesma cadeia de token, idempotência e retentativa.

> **ATENÇÃO: a chave de API nunca pode ir para um app móvel, para o navegador ou para qualquer código entregue ao usuário final.**
> Ela é um segredo do seu servidor. Quem tiver a chave consulta e cobra em nome da sua empresa. Para a liveness ativa, entregue ao app ou ao navegador da pessoa **apenas** a `CaptureURL`.

## Instalação

```bash
go get github.com/PPID-Tecnologia/ppid-sdks/go@v0.3.0
```

```go
import ppid "github.com/PPID-Tecnologia/ppid-sdks/go"
```

## Configuração

Só a chave é obrigatória. O ambiente (sandbox ou produção) vem do prefixo da chave (`sbx_key_` ou `live_key_`) e é apenas informativo.

```go
ctx := context.Background()

cliente, err := ppid.Novo(ppid.Opcoes{Chave: os.Getenv("PPID_CHAVE")})
if err != nil {
	log.Fatal(err)
}
fmt.Println(cliente.Ambiente()) // "sandbox" | "producao"
```

Opções extras em `ppid.Opcoes`: `URLBase` (padrão `https://ppid.api.br`), `Timeout` de cada tentativa (30 s), `MaxRetentativas` (`*int`; padrão 3), `Logger` (`*slog.Logger`) e `HTTP` (`*http.Client`). Chave malformada falha em `Novo`, sem rede e sem repetir a chave na mensagem. O `Cliente` é seguro para uso concorrente: crie um só e reaproveite.

### Cliente HTTP próprio (proxy, CA própria, mTLS)

A opção `HTTP` troca o `*http.Client` usado na troca de token **e** nas chamadas à API. O token, a `Idempotency-Key`, as retentativas e o `Timeout` continuam valendo.

```go
transporte := &http.Transport{
	Proxy: http.ProxyURL(proxy), // proxy corporativo
	TLSClientConfig: &tls.Config{
		RootCAs:      cas,                     // CA própria
		Certificates: []tls.Certificate{cert}, // mTLS
	},
}
cliente, err := ppid.Novo(ppid.Opcoes{
	Chave: os.Getenv("PPID_CHAVE"),
	HTTP:  &http.Client{Transport: transporte},
})
```

> **Cuidado com `http.Client.Timeout`.** Ele é um prazo total que inclui a leitura do corpo, então um `Timeout` no `*http.Client` informado também corta o download de um relatório PDF lento (o `Timeout` do SDK vale só até os cabeçalhos da resposta). Deixe o campo zerado e controle o prazo total pelo `ctx`.

## Dossiê

Todo método recebe o `ctx` como primeiro argumento.

```go
r, err := cliente.Dossies().CriarEAguardarResultado(ctx, ppid.NovoDossie{
	ProdutoID: "prd_...",
	Entradas:  map[string]any{"cpf": "00000000191"},
	// CenarioSandbox: "completo", // só na sandbox
})
if err != nil {
	return err
}
fmt.Println(r.Dossie.GetOutcome(), r.Resultado.GetFields())
```

Passos separados: `Dossies().Criar`, `Dossies().Aguardar(ctx, id, ppid.Prazo(30*time.Second))` (padrão 150 s, `ppid.PrazoDossie`), `Dossies().Resultado`, `Dossies().Obter` e `Dossies().Cancelar`.
Se o processo reiniciar entre criar e aguardar, crie de novo com a mesma `ChaveIdempotencia`: a PPID devolve o mesmo dossiê. Sem a chave, o SDK gera uma.

Use sempre a fachada para criar dossiês. Pelo cliente cru, `API().V1().Dossies().Post` usa o serializador do Kiota, que pode **descartar a chave** de uma lista tipada `nil` nas entradas livres; a fachada envia as entradas fielmente.

## FaceMatch

```go
documento, _ := os.ReadFile("documento.jpg")
selfie, _ := os.ReadFile("selfie.jpg")

r, err := cliente.Facematch().Verificar(ctx, ppid.VerificacaoFacematch{
	Documento: documento, // bytes; ppid.ImagemDeBase64 converte texto base64
	Selfie:    selfie,
})
if err != nil {
	return err
}
fmt.Println(r.GetEstado(), r.GetDecisao())

pdf, err := cliente.Facematch().RelatorioPDF(ctx, *r.GetId()) // io.ReadCloser: quem chama fecha
if err != nil {
	return err
}
defer pdf.Close()
```

Em vez de `Selfie` pode-se passar `LivenessSessionID`. Prazo padrão de espera: 60 s (campo `Prazo`). A liveness passiva segue o mesmo modelo: `cliente.LivenessPassiva().Verificar(ctx, ppid.VerificacaoLivenessPassiva{Imagem: bytes})`.

### Liveness passiva pela página hospedada

Para a pessoa tirar a foto na página de captura da PPID (no navegador ou no SDK de captura), abra a operação com `AbrirCaptura`: o SDK devolve **somente** `ID`, `CaptureURL` e `ExpiraEm`; o `uploadToken` e o token de captura nunca saem dele.

```go
captura, err := cliente.LivenessPassiva().AbrirCaptura(ctx, ppid.NovaCapturaLivenessPassiva{
	ReturnURL: "https://seusite.com.br/volta",
	EstiloID:  "est_...", // opcional: estilo criado no portal
})
if err != nil {
	return err
}
// responda ao app/navegador só com captura.CaptureURL

resultado, err := cliente.LivenessPassiva().Aguardar(ctx, captura.ID) // prazo padrão: ExpiraEm + 30 s
if err != nil {
	return err
}
fmt.Println(resultado.GetDesfecho())
```

Só os campos informados vão no corpo. Numa operação que este cliente não abriu, o prazo padrão de `Aguardar` continua 60 s.

`ppid.ImagemDeBase64` aceita base64 comum ou URL-safe, com ou sem preenchimento, com ou sem o prefixo `data:...;base64,`. Texto inválido dá `*ppid.Error` com `Code` `IMAGEM_INVALIDA`.

## Liveness ativa

A liveness ativa acontece no dispositivo da pessoa. O servidor abre a sessão e entrega **somente a `CaptureURL`**; o app ou navegador abre essa URL. O token de captura nunca passa pelo SDK.

```go
sessao, err := cliente.Liveness().AbrirSessao(ctx, ppid.NovaSessaoLiveness{
	ReturnURL: "https://seusite.com.br/volta",
})
if err != nil {
	return err
}
// responda ao app/navegador só com sessao.CaptureURL

resultado, err := cliente.Liveness().Aguardar(ctx, sessao.ID) // prazo padrão: ExpiraEm + 30 s
if err != nil {
	return err
}
fmt.Println(resultado.GetEstado())
```

`Liveness().RelatorioPDF(ctx, id)` baixa o relatório da sessão.

## Webhooks

Passe o corpo **cru** (`[]byte`, sem reserializar) e os cabeçalhos recebidos. Assinatura errada, timestamp com mais de 5 minutos ou cabeçalho ausente dão `*ppid.WebhookInvalido`.

```go
http.HandleFunc("/webhooks/ppid", func(w http.ResponseWriter, req *http.Request) {
	corpo, err := io.ReadAll(req.Body)
	if err != nil {
		http.Error(w, "", http.StatusBadRequest)
		return
	}
	evento, err := ppid.VerificarWebhook(corpo, req.Header, os.Getenv("PPID_WEBHOOK_SEGREDO"))
	var invalido *ppid.WebhookInvalido
	if errors.As(err, &invalido) {
		http.Error(w, "", http.StatusBadRequest)
		return
	}
	// trate o evento (map[string]any)
	_ = evento
	w.WriteHeader(http.StatusNoContent)
})
```

Diferença em relação ao SDK TypeScript: `VerificarWebhook` devolve `(map[string]any, error)`. Se o corpo assinado for JSON válido mas **não for um objeto** (um número, texto ou lista, por exemplo), o resultado é `*ppid.WebhookInvalido` ("o corpo não é um objeto JSON"); o TypeScript devolveria o escalar.

## Erros

As fachadas devolvem o erro sem embrulho:

| Tipo | Quando |
|---|---|
| `*ppid.Error` | falha da API, de rede ou de uso inválido |
| `*ppid.TempoEsgotado` | o prazo do `Aguardar` acabou; a operação continua no servidor (`OperacaoID`) |
| `ctx.Err()` | o chamador cancelou ou o prazo do `ctx` venceu |

Campos do `*ppid.Error`:

| Campo | Conteúdo |
|---|---|
| `Status` | status HTTP (0 para rede, tempo esgotado ou uso inválido) |
| `Code` | código do servidor (ex.: `PAYLOAD_TOO_LARGE`) ou do SDK (`FALHA_DE_REDE`, `TEMPO_ESGOTADO`, `IMAGEM_INVALIDA`) |
| `Title`, `Detail` | texto do `ProblemDto` |
| `Retryable` | se repetir mais tarde pode funcionar |
| `CorrelationID` | informe ao suporte da PPID |
| `Erros` | erros por campo (`Pointer`, `Code`, `Detail`, ex.: validação 400); vazio se o servidor não mandou |

```go
var tempo *ppid.TempoEsgotado
var perr *ppid.Error
switch {
case errors.As(err, &tempo):
	// ainda não assentou: consulte depois com tempo.OperacaoID
case errors.As(err, &perr):
	log.Printf("erro %d %s (correlação %s)", perr.Status, perr.Code, perr.CorrelationID)
case errors.Is(err, context.Canceled), errors.Is(err, context.DeadlineExceeded):
	// o ctx do chamador
}
```

Teste `errors.As` com `*ppid.Error` **antes** de `errors.Is(err, context.DeadlineExceeded)`: o `TEMPO_ESGOTADO` de uma tentativa interna também casa com `DeadlineExceeded`. Para saber se foi o seu `ctx`, confira `ctx.Err()`.

Pelo cliente cru (`API()`), os erros chegam embrulhados pelo `net/http` (`*url.Error`): use sempre `errors.As`.

Chave, segredo, token e `uploadToken` nunca aparecem em log, mensagem, erro nem ao formatar o cliente (`%v`, `%+v`, `%#v`).

Os modelos gerados representam enums como inteiros. Um desfecho ou estado que este SDK ainda não conhece (valor novo no servidor) chega como `nil`: atualize o SDK.

## Retentativas, cancelamento e prazo

- Repetem sozinhos (até 3 vezes, com `Retry-After` ou backoff): falha de rede, timeout, 429, 502, 503 e 504. Um `POST` só é repetido com `Idempotency-Key` (o SDK a gera nas criações) ou nas rotas seguras.
- FaceMatch e liveness são admitidos na hora, mas chegam ao serviço de biometria alguns centésimos de segundo depois. O `Verificar` repete o envio da imagem enquanto a API responder 409 `OPERATION_NOT_READY` (250 ms a 2 s entre tentativas, até o menor entre o `Prazo` e 15 s), e `Obter`/`Aguardar` de uma operação criada por este cliente repetem o 404 `RESOURCE_NOT_FOUND` nos 15 s seguintes à criação. Id que este cliente não criou dá 404 na hora. A tolerância vale só para ids criados pela **mesma instância** de `Cliente`: outra instância (outro processo, ou um cliente novo por requisição) recebe o 404 na hora, então reaproveite um único cliente.
- Todo `Aguardar` aceita `ppid.Prazo(d)`. **`Prazo(0)` (ou negativo) significa o prazo padrão do produto**, não uma leitura única como no TypeScript. O cancelamento vem pelo `ctx`:

```go
ctx, cancelar := context.WithTimeout(ctx, 30*time.Second)
defer cancelar()
d, err := cliente.Dossies().Aguardar(ctx, id, ppid.Prazo(20*time.Second))
```

## Testes

`go test ./...` roda os testes unitários. `go test -tags e2e ./e2e/` roda contra a sandbox real e **falha** se faltar `PPID_SDK_TEST_KEY` (chave `sbx_key_`), `PPID_SDK_TEST_PRODUTO` ou `PPID_SDK_TEST_ENTRADAS` (JSON). `PPID_SDK_TEST_ENTRADAS` é um objeto JSON com os nomes das entradas do produto e os valores no formato que o produto declara, ex.: `{"cnpj":"12345678000190"}` (CNPJ/CPF só com dígitos).

Um exemplo completo está em [`exemplos/go/dossie`](https://github.com/PPID-Tecnologia/ppid-sdks/blob/main/exemplos/go/dossie/main.go).

Licença Apache-2.0.
