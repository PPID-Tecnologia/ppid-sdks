package ppid

import (
	"context"
	"fmt"
	"io"
	"net/url"
	"sync"
	"time"

	"github.com/PPID-Tecnologia/ppid-sdks/go/gerado"
	"github.com/PPID-Tecnologia/ppid-sdks/go/gerado/models"
	v1 "github.com/PPID-Tecnologia/ppid-sdks/go/gerado/v1"
	abs "github.com/microsoft/kiota-abstractions-go"
)

const (
	// FolgaLiveness é o que o prazo padrão de Liveness.Aguardar soma ao expiraEm da sessão aberta por este cliente.
	FolgaLiveness = 30 * time.Second
	// PrazoLivenessSemExpiracao é o prazo padrão de Liveness.Aguardar para uma sessão que este cliente não abriu.
	PrazoLivenessSemExpiracao = 10 * time.Minute
)

// estadosFinais são os estados finais de LivenessResultDto.estado (contrato).
var estadosFinais = map[string]bool{"aprovada": true, "reprovada": true, "inconclusiva": true, "expirada": true,
	"cancelada": true, "falha_tecnica": true}

// NovaSessaoLiveness são os parâmetros (todos opcionais) de Liveness.AbrirSessao.
type NovaSessaoLiveness struct {
	// ReturnURL é para onde a página de captura volta (precisa estar na lista de URLs de retorno do Cliente).
	ReturnURL string
	// EstiloID é o estilo da página de captura criado no portal.
	EstiloID string
	// PermitirPularCores nil ⇒ o padrão do servidor.
	PermitirPularCores *bool
	ChaveIdempotencia  string
	// CenarioSandbox só vale na sandbox (X-Sandbox-Scenario).
	CenarioSandbox string
}

// SessaoLiveness é a sessão de Liveness ativa aberta: a pessoa abre CaptureURL para fazer a captura. O token de
// captura nunca sai do SDK.
type SessaoLiveness struct {
	ID         string    `json:"id"`
	CaptureURL string    `json:"captureUrl"`
	ExpiraEm   time.Time `json:"expiraEm"`
}

// Liveness: o SDK abre a sessão e lê o resultado; a captura em si (token de captura) fica fora. Obtida por
// Cliente.Liveness.
type Liveness struct {
	api      *gerado.PpidApi
	n        *nucleo
	recentes *idsRecentes

	mu sync.Mutex
	// expiracoes: id da sessão aberta por este cliente → expiraEm; entradas vencidas saem a cada abertura.
	expiracoes map[string]time.Time
}

// Format não mostra nada do cliente, em qualquer verbo.
func (*Liveness) Format(f fmt.State, _ rune) { _, _ = fmt.Fprint(f, "ppid.Liveness{}") }

// AbrirSessao abre a sessão (POST /v1/liveness/sessoes) e devolve só id, captureUrl e expiraEm.
func (l *Liveness) AbrirSessao(ctx context.Context, p NovaSessaoLiveness) (SessaoLiveness, error) {
	corpo := models.NewOpenLivenessDto()
	if p.ReturnURL != "" {
		v := p.ReturnURL
		corpo.SetReturnUrl(&v)
	}
	if p.EstiloID != "" {
		v := p.EstiloID
		corpo.SetEstiloId(&v)
	}
	if p.PermitirPularCores != nil {
		v := *p.PermitirPularCores
		corpo.SetPermitirPularCores(&v)
	}
	sessao, err := l.api.V1().Liveness().Sessoes().Post(ctx, corpo,
		&v1.LivenessSessoesRequestBuilderPostRequestConfiguration{Headers: cabecalhosCriacao(p.ChaveIdempotencia, p.CenarioSandbox)})
	if err != nil {
		return SessaoLiveness{}, falhar(ctx, err)
	}
	if sessao == nil {
		return SessaoLiveness{}, respostaVazia("a abertura da sessão de liveness")
	}
	id, err := exigirTexto(sessao.GetId(), "a abertura da sessão de liveness")
	if err != nil {
		return SessaoLiveness{}, err
	}
	captureURL, err := exigirTexto(sessao.GetCaptureUrl(), "a abertura da sessão de liveness")
	if err != nil {
		return SessaoLiveness{}, err
	}
	if sessao.GetExpiraEm() == nil {
		return SessaoLiveness{}, respostaVazia("a abertura da sessão de liveness")
	}
	expiraEm := *sessao.GetExpiraEm()
	agora := l.n.relogio.Agora()
	l.mu.Lock()
	for chave, ate := range l.expiracoes {
		if ate.Add(FolgaLiveness).Before(agora) {
			delete(l.expiracoes, chave)
		}
	}
	l.expiracoes[id] = expiraEm
	l.mu.Unlock()
	l.recentes.registrar(id)
	return SessaoLiveness{ID: id, CaptureURL: captureURL, ExpiraEm: expiraEm}, nil
}

// Obter lê a sessão. Logo depois da abertura por este cliente, espera até 15 s ela chegar ao KYC (404 é repetido).
func (l *Liveness) Obter(ctx context.Context, id string) (models.LivenessResultDtoable, error) {
	var resultado models.LivenessResultDtoable
	err := lerDurantePropagacao(ctx, l.n.relogio, l.recentes, id, func() error {
		var err error
		resultado, err = l.api.V1().Liveness().Sessoes().ById(id).Get(ctx, nil)
		return falhar(ctx, err)
	})
	if err != nil {
		return nil, err
	}
	if resultado == nil {
		return nil, respostaVazia("a leitura da sessão de liveness")
	}
	return resultado, nil
}

// Aguardar espera um estado final (inclusive expirada, que volta na hora em que o servidor a marca). Prazo padrão:
// até expiraEm + FolgaLiveness (sessão aberta por este cliente) ou PrazoLivenessSemExpiracao (sessão desconhecida);
// vencido ⇒ *TempoEsgotado. Cancelamento ou prazo do ctx ⇒ ctx.Err().
func (l *Liveness) Aguardar(ctx context.Context, id string, opcoes ...OpcaoAguardar) (models.LivenessResultDtoable, error) {
	padrao := PrazoLivenessSemExpiracao
	l.mu.Lock()
	expiraEm, conhecida := l.expiracoes[id]
	l.mu.Unlock()
	if conhecida {
		padrao = max(0, expiraEm.Sub(l.n.relogio.Agora())) + FolgaLiveness
	}
	item := l.api.V1().Liveness().Sessoes().ById(id)
	return aguardar(ctx, l.n, id, prazoDe(padrao, opcoes),
		func(ctx context.Context, op []abs.RequestOption) (models.LivenessResultDtoable, error) {
			return item.Get(ctx, &v1.LivenessSessoesSessoesItemRequestBuilderGetRequestConfiguration{Options: op})
		},
		func(r models.LivenessResultDtoable) bool {
			return r.GetEstado() != nil && estadosFinais[r.GetEstado().String()]
		},
		func() (time.Time, bool) { return l.recentes.limite(id) }, "a leitura da sessão de liveness")
}

// RelatorioPDF devolve o relatório em PDF em stream; quem chama fecha o corpo. O Timeout das opções vale só até os
// cabeçalhos; a leitura do corpo só é interrompida pelo ctx.
func (l *Liveness) RelatorioPDF(ctx context.Context, id string) (io.ReadCloser, error) {
	return baixarPDF(ctx, l.n, "/v1/liveness/sessoes/"+url.PathEscape(id)+"/relatorio.pdf")
}
