package ppid

import (
	"context"
	"errors"
	"net/url"
	"time"

	abs "github.com/microsoft/kiota-abstractions-go"
	nethttp "github.com/microsoft/kiota-http-go"
)

const (
	// intervaloPadrao é a espera entre leituras quando o servidor não manda Retry-After.
	intervaloPadrao = 2 * time.Second
	// folgaLeituraFinal é o tempo da última leitura, feita quando o prazo já acabou.
	folgaLeituraFinal = time.Second
)

// OpcaoAguardar ajusta um Aguardar (e a espera final dos Verificar).
type OpcaoAguardar func(*opcoesAguardar)

type opcoesAguardar struct {
	prazo time.Duration
}

// Prazo é o tempo máximo de espera, contado do início do Aguardar. Zero ou negativo ⇒ o padrão do produto (dossiê
// 150 s, FaceMatch e liveness passiva 60 s, liveness ativa expiraEm + 30 s ou 10 min). Vencido o prazo, o Aguardar
// devolve *TempoEsgotado; o ctx continua valendo para cancelar antes.
func Prazo(d time.Duration) OpcaoAguardar {
	return func(o *opcoesAguardar) { o.prazo = d }
}

// prazoDe aplica as opções sobre o padrão do produto.
func prazoDe(padrao time.Duration, opcoes []OpcaoAguardar) time.Duration {
	o := opcoesAguardar{}
	for _, f := range opcoes {
		if f != nil {
			f(&o)
		}
	}
	if o.prazo <= 0 {
		return padrao
	}
	return o.prazo
}

// leitor faz uma leitura pela API Kiota com as opções de requisição dadas (a inspeção de cabeçalhos do Retry-After).
type leitor[T any] func(ctx context.Context, opcoes []abs.RequestOption) (T, error)

// aguardar lê até pronto ser verdadeiro. Entre leituras espera o Retry-After (senão 2 s), sem passar do prazo; a
// última leitura acontece no prazo. Prazo vencido sem resultado final ⇒ *TempoEsgotado com o id da operação.
// Cancelamento ou prazo do ctx ⇒ ctx.Err(). propagacao, se não for nil, dá o fim da janela em que um 404
// RESOURCE_NOT_FOUND ainda é "a operação não chegou ao KYC" (id criado por este cliente).
func aguardar[T comparable](ctx context.Context, n *nucleo, id string, prazo time.Duration, ler leitor[T], pronto func(T) bool,
	propagacao func() (time.Time, bool), operacao string) (T, error) {
	var zero T
	relogio := n.relogio
	limite := relogio.Agora().Add(prazo)
	repeticoesPropagacao := 0
	for {
		if err := ctx.Err(); err != nil {
			return zero, err
		}
		// Cada leitura é limitada pelo que resta do prazo e pelo ctx, inclusive com a requisição em voo. A leitura
		// final, já no prazo, ganha uma folga curta para não ser abortada antes de responder.
		duracao := limite.Sub(relogio.Agora())
		if duracao <= 0 {
			duracao = folgaLeituraFinal
		}
		ctxLeitura, cancelar := context.WithTimeout(ctx, duracao)
		inspecao := nethttp.NewHeadersInspectionOptions()
		inspecao.InspectResponseHeaders = true
		valor, err := ler(ctxLeitura, []abs.RequestOption{inspecao})
		// A classificação é pelos contextos, não pelo tipo do erro: um TEMPO_ESGOTADO interno também casa com
		// context.DeadlineExceeded.
		estourou := ctxLeitura.Err() != nil
		cancelar()
		if err != nil {
			if ctx.Err() != nil {
				return zero, ctx.Err()
			}
			if estourou {
				return zero, &TempoEsgotado{OperacaoID: id, Prazo: prazo}
			}
			err = desembrulhar(err)
			var fim time.Time
			ok := false
			if propagacao != nil && naoEncontrado(err) {
				fim, ok = propagacao()
			}
			if !ok {
				return zero, err
			}
			agora := relogio.Agora()
			restante := limite.Sub(agora)
			if restante <= 0 {
				return zero, &TempoEsgotado{OperacaoID: id, Prazo: prazo}
			}
			espera := min(esperaPropagacao(repeticoesPropagacao), fim.Sub(agora), restante)
			repeticoesPropagacao++
			if err := relogio.Dormir(ctx, espera); err != nil {
				return zero, err
			}
			continue
		}
		if valor == zero {
			return zero, respostaVazia(operacao)
		}
		if pronto(valor) {
			return valor, nil
		}
		restante := limite.Sub(relogio.Agora())
		if restante <= 0 {
			return zero, &TempoEsgotado{OperacaoID: id, Prazo: prazo}
		}
		espera, temRetryAfter := retryAfterDa(inspecao, relogio.Agora())
		if !temRetryAfter {
			espera = intervaloPadrao
		}
		if err := relogio.Dormir(ctx, min(espera, restante)); err != nil {
			return zero, err
		}
	}
}

// retryAfterDa lê o Retry-After da resposta final (depois das retentativas do núcleo).
func retryAfterDa(inspecao *nethttp.HeadersInspectionOptions, agora time.Time) (time.Duration, bool) {
	valores := inspecao.GetResponseHeaders().Get("Retry-After")
	if len(valores) == 0 {
		return 0, false
	}
	return lerRetryAfter(valores[0], agora)
}

// ---------------------------------------------------------------- utilidades das fachadas

// desembrulhar tira o *url.Error que o net/http põe em volta dos erros da cadeia: *Error volta direto.
func desembrulhar(err error) error {
	if err == nil {
		return nil
	}
	var e *Error
	if errors.As(err, &e) {
		return e
	}
	var u *url.Error
	if errors.As(err, &u) {
		return u.Err
	}
	return err
}

// falhar é o erro que a fachada devolve: o do ctx do chamador, se ele acabou, ou o da chamada sem embrulho.
func falhar(ctx context.Context, err error) error {
	if err == nil {
		return nil
	}
	if ctx.Err() != nil {
		return ctx.Err()
	}
	return desembrulhar(err)
}

// cabecalhosCriacao são os cabeçalhos opcionais das criações: Idempotency-Key e X-Sandbox-Scenario.
func cabecalhosCriacao(chaveIdempotencia, cenarioSandbox string) *abs.RequestHeaders {
	h := abs.NewRequestHeaders()
	if chaveIdempotencia != "" {
		h.Add("Idempotency-Key", chaveIdempotencia)
	}
	if cenarioSandbox != "" {
		h.Add("X-Sandbox-Scenario", cenarioSandbox)
	}
	return h
}

// respostaVazia é o erro de corpo vazio onde a API devia devolver conteúdo.
func respostaVazia(operacao string) *Error {
	return &Error{Code: "RESPOSTA_VAZIA", Title: "Resposta vazia", Detail: "A API não devolveu corpo em " + operacao + "."}
}

// exigirTexto devolve o texto não vazio, ou o erro de resposta inválida.
func exigirTexto(valor *string, operacao string) (string, error) {
	if valor == nil || *valor == "" {
		return "", &Error{Code: "RESPOSTA_INVALIDA", Title: "Resposta inválida", Detail: "A API não devolveu o id em " + operacao + "."}
	}
	return *valor, nil
}
