package ppid

import (
	"context"
	"encoding/base64"
	"encoding/json"
	"errors"
	"io"
	"log/slog"
	"net/http"
	"strings"
	"sync"
	"time"
)

// folgaRenovacao: o token é renovado quando faltar esta folga para o fim da validade.
const folgaRenovacao = 10 * time.Second

// limiteCorpo é o máximo lido de um corpo de erro ou de token.
const limiteCorpo = 1 << 20

// trocaEmVoo é a troca de token em andamento; done fecha quando token/err estão prontos.
type trocaEmVoo struct {
	done  chan struct{}
	token string
	err   error
}

// provedorToken troca a chave de API por um token de 60 s e o guarda; uma única troca em voo atende todas as
// chamadas. A chave não é guardada: só o cabeçalho Basic já montado.
type provedorToken struct {
	urlBase         string
	basic           string
	transporte      http.RoundTripper
	relogio         Relogio
	logger          *slog.Logger
	timeout         time.Duration
	maxRetentativas int

	mu       sync.Mutex
	valor    string
	expiraEm time.Time
	emVoo    *trocaEmVoo
}

func novoProvedorToken(urlBase, clientID, chave string, transporte http.RoundTripper, relogio Relogio, logger *slog.Logger, timeout time.Duration, maxRetentativas int) *provedorToken {
	return &provedorToken{
		urlBase:         urlBase,
		basic:           "Basic " + base64.StdEncoding.EncodeToString([]byte(clientID+":"+chave)),
		transporte:      transporte,
		relogio:         relogio,
		logger:          logger,
		timeout:         timeout,
		maxRetentativas: maxRetentativas,
	}
}

// String não expõe o cabeçalho Basic nem o token.
func (p *provedorToken) String() string { return "ppid.provedorToken{}" }

// obter devolve um token válido (renovado quando faltam ≤ 10 s). Quem chama é liberado assim que ctx acabar, mas a
// troca em voo segue para os outros chamadores e para o cache.
func (p *provedorToken) obter(ctx context.Context) (string, error) {
	if err := ctx.Err(); err != nil {
		return "", err
	}
	p.mu.Lock()
	if p.valor != "" && p.relogio.Agora().Before(p.expiraEm.Add(-folgaRenovacao)) {
		valor := p.valor
		p.mu.Unlock()
		return valor, nil
	}
	voo := p.emVoo
	if voo == nil {
		voo = &trocaEmVoo{done: make(chan struct{})}
		p.emVoo = voo
		go p.executar(voo)
	}
	p.mu.Unlock()
	select {
	case <-voo.done:
		return voo.token, voo.err
	case <-ctx.Done():
		return "", ctx.Err()
	}
}

// invalidar descarta o token em cache se ele ainda for token (vários 401 ao mesmo tempo ⇒ uma só nova troca).
func (p *provedorToken) invalidar(token string) {
	p.mu.Lock()
	defer p.mu.Unlock()
	if p.valor == token {
		p.valor = ""
	}
}

func (p *provedorToken) executar(voo *trocaEmVoo) {
	// A troca é compartilhada: não depende do contexto de nenhum chamador.
	token, expiraEm, err := p.trocar(context.Background())
	p.mu.Lock()
	if err == nil {
		p.valor = token
		p.expiraEm = expiraEm
	}
	p.emVoo = nil
	voo.token, voo.err = token, err
	p.mu.Unlock()
	close(voo.done)
}

func (p *provedorToken) trocar(ctx context.Context) (string, time.Time, error) {
	caminho := "/v1/oauth/token"
	for tentativa := 0; ; tentativa++ {
		podeRepetir := tentativa < p.maxRetentativas
		resp, err := p.enviar(ctx)
		if err != nil {
			tempo := errors.Is(err, context.DeadlineExceeded)
			if !podeRepetir {
				return "", time.Time{}, erroDeRede(tempo, p.timeout, err)
			}
			espera := backoff(tentativa)
			registrar(ctx, p.logger, slog.LevelWarn, "http.retentativa", slog.String("caminho", caminho),
				slog.Int("tentativa", tentativa+1), slog.String("motivo", motivo(tempo)), slog.Int64("esperaMs", espera.Milliseconds()))
			_ = p.relogio.Dormir(ctx, espera)
			continue
		}
		corpo, _ := io.ReadAll(io.LimitReader(resp.body, limiteCorpo))
		resp.cancelar()
		if resp.status >= 200 && resp.status < 300 {
			var t struct {
				AccessToken *string  `json:"access_token"`
				ExpiresIn   *float64 `json:"expires_in"`
			}
			if json.Unmarshal(corpo, &t) != nil || t.AccessToken == nil || t.ExpiresIn == nil || *t.ExpiresIn < 0 {
				return "", time.Time{}, &Error{Status: resp.status, Code: "RESPOSTA_INVALIDA", Title: "Resposta de token inválida",
					Detail: "A troca de token não devolveu access_token e expires_in."}
			}
			registrar(ctx, p.logger, slog.LevelDebug, "token.trocado", slog.Float64("expiraEmSegundos", *t.ExpiresIn))
			validade := time.Duration(*t.ExpiresIn * float64(time.Second))
			return *t.AccessToken, p.relogio.Agora().Add(validade), nil
		}
		if retentavel(resp.status) && podeRepetir {
			espera, ok := lerRetryAfter(resp.retryAfter, p.relogio.Agora())
			if !ok {
				espera = backoff(tentativa)
			}
			registrar(ctx, p.logger, slog.LevelWarn, "http.retentativa", slog.String("caminho", caminho),
				slog.Int("tentativa", tentativa+1), slog.Int("status", resp.status), slog.Int64("esperaMs", espera.Milliseconds()))
			_ = p.relogio.Dormir(ctx, espera)
			continue
		}
		erro := erroDeProblema(resp.status, corpo)
		registrar(ctx, p.logger, slog.LevelWarn, "http.erro", slog.String("caminho", caminho), slog.Int("status", resp.status),
			slog.String("code", erro.Code))
		return "", time.Time{}, erro
	}
}

type respostaToken struct {
	status     int
	retryAfter string
	body       io.ReadCloser
	cancelar   func()
}

// enviar faz uma tentativa da troca, com o prazo de uma tentativa.
func (p *provedorToken) enviar(ctx context.Context) (*respostaToken, error) {
	ctx, cancelar := context.WithTimeout(ctx, p.timeout)
	req, err := http.NewRequestWithContext(ctx, http.MethodPost, p.urlBase+"/v1/oauth/token",
		strings.NewReader("grant_type=client_credentials"))
	if err != nil {
		cancelar()
		return nil, err
	}
	req.Header.Set("Authorization", p.basic)
	req.Header.Set("Content-Type", "application/x-www-form-urlencoded")
	req.Header.Set("Accept", "application/json")
	resp, err := p.transporte.RoundTrip(req)
	if err != nil {
		cancelar()
		return nil, err
	}
	return &respostaToken{
		status:     resp.StatusCode,
		retryAfter: resp.Header.Get("Retry-After"),
		body:       resp.Body,
		cancelar: func() {
			_ = resp.Body.Close()
			cancelar()
		},
	}, nil
}

func motivo(tempo bool) string {
	if tempo {
		return "tempo"
	}
	return "rede"
}

// registrar escreve no logger, se houver. Nunca recebe chave, segredo, token nem uploadToken.
func registrar(ctx context.Context, logger *slog.Logger, nivel slog.Level, evento string, atributos ...slog.Attr) {
	if logger == nil {
		return
	}
	logger.LogAttrs(ctx, nivel, evento, atributos...)
}
