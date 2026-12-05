package ppid

import (
	"context"
	"fmt"
	"time"

	"github.com/PPID-Tecnologia/ppid-sdks/go/gerado"
	"github.com/PPID-Tecnologia/ppid-sdks/go/gerado/models"
	v1 "github.com/PPID-Tecnologia/ppid-sdks/go/gerado/v1"
	abs "github.com/microsoft/kiota-abstractions-go"
)

// PrazoLivenessPassiva é o prazo padrão da espera pelo resultado da liveness passiva (60 s).
const PrazoLivenessPassiva = 60 * time.Second

// ModoLivenessPassiva é o modo do envio: ModoSincrono (padrão do servidor) ou ModoAssincrono.
type ModoLivenessPassiva string

const (
	ModoSincrono   ModoLivenessPassiva = "sincrono"
	ModoAssincrono ModoLivenessPassiva = "assincrono"
)

// VerificacaoLivenessPassiva são os parâmetros de LivenessPassiva.Verificar.
type VerificacaoLivenessPassiva struct {
	// Imagem são os bytes da foto do rosto (obrigatório).
	Imagem []byte
	// Modo vazio ⇒ o padrão do servidor.
	Modo              ModoLivenessPassiva
	ChaveIdempotencia string
	// CenarioSandbox só vale na sandbox (X-Sandbox-Scenario), ex.: "aprovada".
	CenarioSandbox string
	// Prazo da espera pelo resultado. Zero ⇒ PrazoLivenessPassiva. A espera pela operação chegar ao KYC no envio da
	// imagem dura o menor entre este prazo e 15 s.
	Prazo time.Duration
}

// LivenessPassiva: uma foto, um desfecho. Obtida por Cliente.LivenessPassiva.
type LivenessPassiva struct {
	api      *gerado.PpidApi
	n        *nucleo
	recentes *idsRecentes
}

// Format não mostra nada do cliente, em qualquer verbo.
func (LivenessPassiva) Format(f fmt.State, _ rune) { _, _ = fmt.Fprint(f, "ppid.LivenessPassiva{}") }

// Verificar abre a operação, envia a foto com o uploadToken e espera estado concluida. Imagem vazia ⇒ *Error
// IMAGEM_INVALIDA e modo desconhecido ⇒ *Error MODO_INVALIDO, sem rede; prazo vencido ⇒ *TempoEsgotado; cancelamento
// ou prazo do ctx ⇒ ctx.Err().
func (l *LivenessPassiva) Verificar(ctx context.Context, v VerificacaoLivenessPassiva) (models.LivenessPassivaResultadoDtoable, error) {
	if err := exigirImagem("imagem", v.Imagem); err != nil {
		return nil, err
	}
	envio := models.NewLivenessPassivaEnvioDto()
	envio.SetImagem(v.Imagem)
	if v.Modo != "" {
		modo, _ := models.ParseLivenessPassivaEnvioDto_modo(string(v.Modo))
		valor, ok := modo.(*models.LivenessPassivaEnvioDto_modo)
		if !ok || valor == nil {
			return nil, &Error{Code: "MODO_INVALIDO", Title: "Modo inválido",
				Detail: "O modo da liveness passiva deve ser sincrono ou assincrono."}
		}
		envio.SetModo(valor)
	}
	operacao, err := l.api.V1().LivenessPassiva().Post(ctx, models.NewOpenLivenessPassivaDto(),
		&v1.LivenessPassivaRequestBuilderPostRequestConfiguration{Headers: cabecalhosCriacao(v.ChaveIdempotencia, v.CenarioSandbox)})
	if err != nil {
		return nil, falhar(ctx, err)
	}
	if operacao == nil {
		return nil, respostaVazia("a abertura da liveness passiva")
	}
	id, err := exigirTexto(operacao.GetId(), "a abertura da liveness passiva")
	if err != nil {
		return nil, err
	}
	l.recentes.registrar(id)
	// O uploadToken vive só aqui, nesta variável local.
	uploadToken, err := exigirTexto(operacao.GetUploadToken(), "a abertura da liveness passiva")
	if err != nil {
		return nil, err
	}
	imagem := l.api.V1().LivenessPassiva().ById(id).Imagem()
	// Esta rota está na lista de repetição segura: o núcleo repete sozinho se a resposta se perder. 409
	// OPERATION_NOT_READY (a operação ainda não chegou ao KYC) é repetido aqui, até o prazo (no máximo 15 s).
	err = repetirDurantePropagacao(ctx, l.n.relogio, limiteEnvio(l.n.relogio.Agora(), v.Prazo), naoPronta, func() error {
		h := abs.NewRequestHeaders()
		h.Add("Authorization", "Bearer "+uploadToken)
		_, err := imagem.Post(ctx, envio, &v1.LivenessPassivaItemImagemRequestBuilderPostRequestConfiguration{Headers: h})
		return falhar(ctx, err)
	})
	if err != nil {
		return nil, err
	}
	return l.Aguardar(ctx, id, Prazo(v.Prazo))
}

// Obter lê a operação. Logo depois da criação por este cliente, espera até 15 s ela chegar ao KYC (404 é repetido).
func (l *LivenessPassiva) Obter(ctx context.Context, id string) (models.LivenessPassivaResultadoDtoable, error) {
	var resultado models.LivenessPassivaResultadoDtoable
	err := lerDurantePropagacao(ctx, l.n.relogio, l.recentes, id, func() error {
		var err error
		resultado, err = l.api.V1().LivenessPassiva().ById(id).Get(ctx, nil)
		return falhar(ctx, err)
	})
	if err != nil {
		return nil, err
	}
	if resultado == nil {
		return nil, respostaVazia("a leitura da liveness passiva")
	}
	return resultado, nil
}

// Aguardar espera estado concluida. Prazo padrão PrazoLivenessPassiva; vencido ⇒ *TempoEsgotado. Cancelamento ou
// prazo do ctx ⇒ ctx.Err().
func (l *LivenessPassiva) Aguardar(ctx context.Context, id string, opcoes ...OpcaoAguardar) (models.LivenessPassivaResultadoDtoable, error) {
	item := l.api.V1().LivenessPassiva().ById(id)
	return aguardar(ctx, l.n, id, prazoDe(PrazoLivenessPassiva, opcoes),
		func(ctx context.Context, op []abs.RequestOption) (models.LivenessPassivaResultadoDtoable, error) {
			return item.Get(ctx, &v1.LivenessPassivaLivenessPassivaItemRequestBuilderGetRequestConfiguration{Options: op})
		},
		func(r models.LivenessPassivaResultadoDtoable) bool {
			return r.GetEstado() != nil && r.GetEstado().String() == "concluida"
		},
		func() (time.Time, bool) { return l.recentes.limite(id) }, "a leitura da liveness passiva")
}
