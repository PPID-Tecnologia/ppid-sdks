package ppid

import (
	"errors"
	"fmt"
	"log/slog"
	"net/http"
	"strings"
	"time"

	"github.com/PPID-Tecnologia/ppid-sdks/go/gerado"
	abs "github.com/microsoft/kiota-abstractions-go"
	"github.com/microsoft/kiota-abstractions-go/authentication"
	bundle "github.com/microsoft/kiota-bundle-go"
	nethttp "github.com/microsoft/kiota-http-go"
)

// nucleo são as partes internas que as fachadas de produto reaproveitam.
type nucleo struct {
	urlBase         string
	timeout         time.Duration
	maxRetentativas int
	relogio         Relogio
	logger          *slog.Logger
	provedor        *provedorToken
	// http é o cliente com a cadeia completa (erro, inspeção de cabeçalhos, idempotência, retentativa, token);
	// usado pelo Kiota e nas chamadas cruas (ex.: PDFs em stream).
	http *http.Client
	// adaptador é o do Kiota (mesma cadeia), para enviar um corpo montado à mão (entradas do dossiê).
	adaptador abs.RequestAdapter
}

// Cliente da API da PPID: recebe só a chave; troca por token de 60 s, repete com segurança, põe Idempotency-Key e
// devolve *Error (a partir do problem+json) também nas chamadas cruas por API(). Seguro para uso concorrente.
//
// As fachadas (Dossies, Facematch, LivenessPassiva, Liveness) devolvem os erros sem embrulho: *Error, *TempoEsgotado
// ou, no cancelamento e no prazo do ctx do chamador, o próprio ctx.Err(). Veja a documentação do pacote.
type Cliente struct {
	ambiente string
	api      *gerado.PpidApi
	interno  *nucleo

	dossies         *Dossies
	facematch       *Facematch
	livenessPassiva *LivenessPassiva
	liveness        *Liveness
}

// Novo cria o cliente. Chave malformada ⇒ *Error CHAVE_INVALIDA, sem rede e sem a chave na mensagem.
func Novo(opcoes Opcoes) (*Cliente, error) {
	lida, err := lerChave(opcoes.Chave)
	if err != nil {
		return nil, err
	}
	urlBase := strings.TrimRight(opcoes.URLBase, "/")
	if urlBase == "" {
		urlBase = URLBasePadrao
	}
	timeout := opcoes.Timeout
	switch {
	case timeout < 0:
		return nil, errors.New("ppid: Timeout não pode ser negativo")
	case timeout == 0:
		timeout = 30 * time.Second
	}
	maxRetentativas := 3
	if opcoes.MaxRetentativas != nil {
		if *opcoes.MaxRetentativas < 0 {
			return nil, errors.New("ppid: MaxRetentativas não pode ser negativo")
		}
		maxRetentativas = *opcoes.MaxRetentativas
	}
	relogio := opcoes.Relogio
	if relogio == nil {
		relogio = relogioReal{}
	}
	logger := opcoes.Logger
	base := opcoes.HTTP
	if base == nil {
		base = &http.Client{Transport: nethttp.GetDefaultTransport()}
	}
	transporte := transporteDoCliente{base}

	provedor := novoProvedorToken(urlBase, lida.clientID, opcoes.Chave, transporte, relogio, logger, timeout, maxRetentativas)
	// Ordem, de fora para dentro: erro → inspeção de cabeçalhos (só para quem pede, ex.: Retry-After do aguardar) →
	// idempotência → retentativa → token → cliente HTTP (o informado, se houver). Lista explícita: sem o retry, o
	// redirect e a compressão padrão do Kiota.
	cadeia := nethttp.NewCustomTransportWithParentTransport(transporte,
		middlewareErro{logger: logger},
		nethttp.NewHeadersInspectionHandler(),
		middlewareIdempotencia{},
		middlewareRetentativa{maxRetentativas: maxRetentativas, timeout: timeout, relogio: relogio, logger: logger},
		middlewareToken{provedor: provedor},
	)
	// Timeout 0: o Kiota não impõe prazo total (o prazo é por tentativa, e o do chamador vem pelo ctx).
	// Redirecionamentos ficam com o cliente informado.
	cliente := &http.Client{
		Transport:     cadeia,
		CheckRedirect: func(*http.Request, []*http.Request) error { return http.ErrUseLastResponse },
	}
	adaptador, err := bundle.NewDefaultRequestAdapterWithParseNodeFactoryAndSerializationWriterFactoryAndHttpClient(
		&authentication.AnonymousAuthenticationProvider{}, nil, nil, cliente)
	if err != nil {
		return nil, err
	}
	adaptador.SetBaseUrl(urlBase)
	c := &Cliente{
		ambiente: lida.ambiente,
		api:      gerado.NewPpidApi(adaptador),
		interno: &nucleo{urlBase: urlBase, timeout: timeout, maxRetentativas: maxRetentativas, relogio: relogio,
			logger: logger, provedor: provedor, http: cliente, adaptador: adaptador},
	}
	// Fachadas criadas uma vez: o registro de ids recentes e as expirações das sessões vivem nelas.
	c.dossies = &Dossies{api: c.api, n: c.interno}
	c.facematch = &Facematch{api: c.api, n: c.interno, recentes: novosIDsRecentes(relogio)}
	c.livenessPassiva = &LivenessPassiva{api: c.api, n: c.interno, recentes: novosIDsRecentes(relogio),
		expiracoes: map[string]time.Time{}}
	c.liveness = &Liveness{api: c.api, n: c.interno, recentes: novosIDsRecentes(relogio), expiracoes: map[string]time.Time{}}
	return c, nil
}

// Dossies dá acesso aos dossiês: criar, aguardar o desfecho, ler o resultado e cancelar.
func (c *Cliente) Dossies() *Dossies { return c.dossies }

// Facematch dá acesso ao FaceMatch: documento contra selfie (ou contra uma Liveness aprovada).
func (c *Cliente) Facematch() *Facematch { return c.facematch }

// LivenessPassiva dá acesso à liveness passiva: uma foto, um desfecho.
func (c *Cliente) LivenessPassiva() *LivenessPassiva { return c.livenessPassiva }

// Liveness dá acesso à liveness ativa: abrir a sessão de captura e ler o resultado.
func (c *Cliente) Liveness() *Liveness { return c.liveness }

// Ambiente é "sandbox" ou "producao", conforme a chave.
func (c *Cliente) Ambiente() string { return c.ambiente }

// API é o cliente Kiota gerado, já com token, idempotência e retentativa. Erros chegam embrulhados pelo net/http
// (*url.Error): use errors.As(err, &*ppid.Error) e errors.Is(err, context.Canceled).
func (c *Cliente) API() *gerado.PpidApi { return c.api }

// Format mostra só o ambiente, em qualquer verbo: chave e token nunca aparecem.
func (c Cliente) Format(f fmt.State, _ rune) {
	_, _ = fmt.Fprintf(f, "ppid.Cliente{Ambiente: %s}", c.ambiente)
}

// transporteDoCliente usa o *http.Client informado (Transport, Jar, redirecionamentos) como transporte da cadeia e
// da troca de token, sem alterá-lo.
type transporteDoCliente struct {
	cliente *http.Client
}

func (t transporteDoCliente) RoundTrip(req *http.Request) (*http.Response, error) {
	return t.cliente.Do(req)
}
