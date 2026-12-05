package ppid

import (
	"bytes"
	"context"
	"encoding/json"
	"errors"
	"io"
	"log/slog"
	"net/http"
	"regexp"
	"strings"
	"time"

	"github.com/google/uuid"
	nethttp "github.com/microsoft/kiota-http-go"
)

// operacao é uma entrada de operacoes.json ("POST /v1/x/{id}/y") compilada: método e expressão do caminho.
type operacao struct {
	metodo  string
	caminho *regexp.Regexp
}

var idempotentes, repeticaoSegura, envio []operacao

func init() {
	var lista struct {
		Idempotentes    []string `json:"idempotentes"`
		Envio           []string `json:"envio"`
		RepeticaoSegura []string `json:"repeticaoSegura"`
	}
	if err := json.Unmarshal(operacoesJSON, &lista); err != nil {
		panic("ppid: operacoes.json inválido: " + err.Error())
	}
	idempotentes = compilar(lista.Idempotentes)
	envio = compilar(lista.Envio)
	repeticaoSegura = compilar(lista.RepeticaoSegura)
}

// compilar converte "POST /v1/x/{id}/y" em método + expressão do caminho ({x} = um segmento).
func compilar(entradas []string) []operacao {
	saida := make([]operacao, 0, len(entradas))
	for _, entrada := range entradas {
		metodo, modelo, _ := strings.Cut(entrada, " ")
		partes := strings.Split(modelo, "/")
		for i, parte := range partes {
			if strings.HasPrefix(parte, "{") && strings.HasSuffix(parte, "}") {
				partes[i] = "[^/]+"
			} else {
				partes[i] = regexp.QuoteMeta(parte)
			}
		}
		saida = append(saida, operacao{metodo: metodo, caminho: regexp.MustCompile("^" + strings.Join(partes, "/") + "$")})
	}
	return saida
}

func casa(lista []operacao, metodo, caminho string) bool {
	if len(caminho) > 1 {
		caminho = strings.TrimRight(caminho, "/")
	}
	for _, o := range lista {
		if o.metodo == metodo && o.caminho.MatchString(caminho) {
			return true
		}
	}
	return false
}

// descartar lê o que resta do corpo (até o limite) e o fecha, para reaproveitar a conexão.
func descartar(corpo io.ReadCloser) {
	if corpo == nil {
		return
	}
	_, _ = io.Copy(io.Discard, io.LimitReader(corpo, limiteCorpo))
	_ = corpo.Close()
}

// semCorpoOuRepetivel diz se a requisição pode ser enviada de novo (sem corpo ou com GetBody).
func semCorpoOuRepetivel(req *http.Request) bool {
	return req.Body == nil || req.Body == http.NoBody || req.GetBody != nil
}

// middlewareToken põe Authorization: Bearer quando a requisição ainda não tem Authorization (o uploadToken das
// rotas de envio vem de fora). 401 com o nosso token ⇒ invalida, troca e repete uma vez.
type middlewareToken struct {
	provedor *provedorToken
}

func (m middlewareToken) Intercept(p nethttp.Pipeline, i int, req *http.Request) (*http.Response, error) {
	if req.Header.Get("Authorization") != "" {
		return p.Next(req, i)
	}
	ctx := req.Context()
	token, err := m.provedor.obter(ctx)
	if err != nil {
		return nil, err
	}
	primeira := req.Clone(ctx)
	primeira.Header.Set("Authorization", "Bearer "+token)
	resp, err := p.Next(primeira, i)
	if err != nil || resp.StatusCode != http.StatusUnauthorized || !semCorpoOuRepetivel(req) {
		return resp, err
	}
	descartar(resp.Body)
	m.provedor.invalidar(token)
	novo, err := m.provedor.obter(ctx)
	if err != nil {
		return nil, err
	}
	segunda := req.Clone(ctx)
	segunda.Header.Set("Authorization", "Bearer "+novo)
	if req.GetBody != nil {
		if segunda.Body, err = req.GetBody(); err != nil {
			return nil, err
		}
	}
	return p.Next(segunda, i)
}

// middlewareIdempotencia põe Idempotency-Key (UUID v4) nos POST idempotentes que ainda não têm; fica antes da
// retentativa, então vale para todas as tentativas.
type middlewareIdempotencia struct{}

func (middlewareIdempotencia) Intercept(p nethttp.Pipeline, i int, req *http.Request) (*http.Response, error) {
	if req.Method == http.MethodPost && req.Header.Get("Idempotency-Key") == "" && casa(idempotentes, http.MethodPost, req.URL.Path) {
		req = req.Clone(req.Context())
		req.Header.Set("Idempotency-Key", uuid.NewString())
	}
	return p.Next(req, i)
}

// errPrazoTentativa é a causa do cancelamento quando o prazo de uma tentativa acaba.
var errPrazoTentativa = errors.New("prazo da tentativa esgotado")

// temporizador é o prazo de uma tentativa (um *time.Timer de time.AfterFunc). Stop devolve false se o prazo já
// disparou.
type temporizador interface {
	Stop() bool
}

// middlewareRetentativa repete falha de rede, tempo esgotado e 429/502/503/504, respeitando Retry-After (segundos
// ou data HTTP) ou, sem ele, backoff exponencial com jitter. POST/PATCH só repetem com Idempotency-Key ou na lista
// de repetição segura; corpo em stream nunca repete. O prazo de cada tentativa vale só até os cabeçalhos da
// resposta: ler o corpo (ex.: PDF) não é cortado; só o ctx do chamador continua valendo.
type middlewareRetentativa struct {
	maxRetentativas int
	timeout         time.Duration
	relogio         Relogio
	logger          *slog.Logger
	// iniciarPrazo cria o prazo da tentativa; nil ⇒ time.AfterFunc (substituível nos testes).
	iniciarPrazo func(time.Duration, func()) temporizador
}

func (m middlewareRetentativa) prazo(d time.Duration, f func()) temporizador {
	if m.iniciarPrazo != nil {
		return m.iniciarPrazo(d, f)
	}
	return time.AfterFunc(d, f)
}

func (m middlewareRetentativa) Intercept(p nethttp.Pipeline, i int, req *http.Request) (*http.Response, error) {
	ctx := req.Context()
	if err := ctx.Err(); err != nil {
		return nil, err
	}
	getBody, tamanho, corpoRepetivel, err := prepararCorpo(req)
	if err != nil {
		return nil, err
	}
	metodo, caminho := req.Method, req.URL.Path
	naoIdempotente := metodo == http.MethodPost || metodo == http.MethodPatch
	repetivel := corpoRepetivel &&
		(!naoIdempotente || req.Header.Get("Idempotency-Key") != "" || casa(repeticaoSegura, metodo, caminho))
	limite := 0
	if repetivel {
		limite = m.maxRetentativas
	}
	for tentativa := 0; ; tentativa++ {
		if err := ctx.Err(); err != nil {
			return nil, err
		}
		ctxTentativa, cancelar := context.WithCancelCause(ctx)
		prazo := m.prazo(m.timeout, func() { cancelar(errPrazoTentativa) })
		r := req.Clone(ctxTentativa)
		if getBody != nil {
			if r.Body, err = getBody(); err != nil {
				prazo.Stop()
				cancelar(nil)
				return nil, err
			}
			r.GetBody, r.ContentLength = getBody, tamanho
		}
		resp, err := p.Next(r, i)
		// Stop false: o prazo disparou (ou está disparando) junto com a chegada dos cabeçalhos. O ctx da tentativa
		// está (ou vai ficar) cancelado e o corpo não seria lido: a tentativa conta como tempo esgotado. O valor de
		// Stop decide, não context.Cause, que pode ainda não ter sido gravado pela função do prazo.
		disparou := !prazo.Stop()
		if err == nil && disparou {
			descartar(resp.Body)
			resp, err = nil, errPrazoTentativa
		}
		if err != nil {
			tempo := disparou || errors.Is(context.Cause(ctxTentativa), errPrazoTentativa)
			cancelar(nil)
			if ctx.Err() != nil {
				return nil, ctx.Err()
			}
			var erroPpid *Error
			if !tempo && errors.As(err, &erroPpid) {
				return nil, erroPpid
			}
			if tentativa >= limite {
				return nil, erroDeRede(tempo, m.timeout, err)
			}
			espera := backoff(tentativa)
			registrar(ctx, m.logger, slog.LevelWarn, "http.retentativa", slog.String("metodo", metodo), slog.String("caminho", caminho),
				slog.Int("tentativa", tentativa+1), slog.String("motivo", motivo(tempo)), slog.Int64("esperaMs", espera.Milliseconds()))
			if err := m.relogio.Dormir(ctx, espera); err != nil {
				return nil, err
			}
			continue
		}
		if !retentavel(resp.StatusCode) || tentativa >= limite {
			resp.Body = &corpoComCancelamento{ReadCloser: resp.Body, cancelar: func() { cancelar(nil) }}
			return resp, nil
		}
		espera, ok := lerRetryAfter(resp.Header.Get("Retry-After"), m.relogio.Agora())
		if !ok {
			espera = backoff(tentativa)
		}
		descartar(resp.Body)
		cancelar(nil)
		registrar(ctx, m.logger, slog.LevelWarn, "http.retentativa", slog.String("metodo", metodo), slog.String("caminho", caminho),
			slog.Int("tentativa", tentativa+1), slog.Int("status", resp.StatusCode), slog.Int64("esperaMs", espera.Milliseconds()))
		if err := m.relogio.Dormir(ctx, espera); err != nil {
			return nil, err
		}
	}
}

// prepararCorpo devolve como recriar o corpo a cada tentativa. Corpo que se rebobina (o do Kiota) é lido uma vez para
// a memória; corpo em stream (sem GetBody nem Seek) segue como está e não é repetível.
func prepararCorpo(req *http.Request) (getBody func() (io.ReadCloser, error), tamanho int64, repetivel bool, err error) {
	switch {
	case req.Body == nil || req.Body == http.NoBody:
		return nil, 0, true, nil
	case req.GetBody != nil:
		return req.GetBody, req.ContentLength, true, nil
	}
	if _, ok := req.Body.(io.Seeker); !ok {
		return nil, req.ContentLength, false, nil
	}
	dados, err := io.ReadAll(req.Body)
	_ = req.Body.Close()
	if err != nil {
		return nil, 0, false, err
	}
	return func() (io.ReadCloser, error) { return io.NopCloser(bytes.NewReader(dados)), nil }, int64(len(dados)), true, nil
}

// corpoComCancelamento libera o contexto da tentativa quando o corpo da resposta é fechado.
type corpoComCancelamento struct {
	io.ReadCloser
	cancelar func()
}

func (c *corpoComCancelamento) Close() error {
	err := c.ReadCloser.Close()
	c.cancelar()
	return err
}

// middlewareErro é o mais externo: resposta de erro (≥ 400, depois das retentativas) vira *Error a partir do
// problem+json.
type middlewareErro struct {
	logger *slog.Logger
}

func (m middlewareErro) Intercept(p nethttp.Pipeline, i int, req *http.Request) (*http.Response, error) {
	resp, err := p.Next(req, i)
	if err != nil || resp.StatusCode < 400 {
		return resp, err
	}
	corpo, _ := io.ReadAll(io.LimitReader(resp.Body, limiteCorpo))
	_ = resp.Body.Close()
	erro := erroDeProblema(resp.StatusCode, corpo)
	registrar(req.Context(), m.logger, slog.LevelWarn, "http.erro", slog.String("metodo", req.Method), slog.String("caminho", req.URL.Path),
		slog.Int("status", erro.Status), slog.String("code", erro.Code), slog.String("correlationId", erro.CorrelationID))
	return nil, erro
}
