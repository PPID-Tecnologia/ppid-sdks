package ppid

import (
	"context"
	"fmt"
	"io"
	"net/http"
	"net/url"
	"time"

	"github.com/PPID-Tecnologia/ppid-sdks/go/gerado"
	"github.com/PPID-Tecnologia/ppid-sdks/go/gerado/models"
	v1 "github.com/PPID-Tecnologia/ppid-sdks/go/gerado/v1"
	abs "github.com/microsoft/kiota-abstractions-go"
)

// PrazoFacematch é o prazo padrão da espera pelo resultado do FaceMatch (60 s).
const PrazoFacematch = 60 * time.Second

// VerificacaoFacematch são os parâmetros de Facematch.Verificar.
type VerificacaoFacematch struct {
	// Documento são os bytes da foto do documento (obrigatório).
	Documento []byte
	// Selfie são os bytes da selfie. Obrigatória sem LivenessSessionID; com ele, deixe nil.
	Selfie []byte
	// LivenessSessionID é a Liveness aprovada cuja selfie é comparada com o documento.
	LivenessSessionID string
	ChaveIdempotencia string
	// CenarioSandbox só vale na sandbox (X-Sandbox-Scenario), ex.: "match".
	CenarioSandbox string
	// Prazo da espera pelo resultado. Zero ⇒ PrazoFacematch. A espera pela operação chegar ao KYC no envio das
	// imagens dura o menor entre este prazo e 15 s.
	Prazo time.Duration
}

// Facematch: documento contra selfie (ou contra uma Liveness aprovada). Obtida por Cliente.Facematch.
type Facematch struct {
	api      *gerado.PpidApi
	n        *nucleo
	recentes *idsRecentes
}

// Format não mostra nada do cliente, em qualquer verbo.
func (Facematch) Format(f fmt.State, _ rune) { _, _ = fmt.Fprint(f, "ppid.Facematch{}") }

// semResposta é a falha sem resposta do servidor (conexão caída ou tempo): o envio pode ou não ter chegado.
func semResposta(err error) bool {
	e, ok := err.(*Error)
	return ok && e.Status == 0 && (e.Code == "FALHA_DE_REDE" || e.Code == "TEMPO_ESGOTADO")
}

// Verificar abre a operação, envia as imagens com o uploadToken e espera estado concluida. Imagem vazia ⇒ *Error
// IMAGEM_INVALIDA sem rede; prazo vencido ⇒ *TempoEsgotado; cancelamento ou prazo do ctx ⇒ ctx.Err().
func (f *Facematch) Verificar(ctx context.Context, v VerificacaoFacematch) (models.FacematchResultDtoable, error) {
	if err := exigirImagem("documento", v.Documento); err != nil {
		return nil, err
	}
	imagens := models.NewFacematchImagesDto()
	imagens.SetDocumento(v.Documento)
	if v.Selfie != nil {
		if err := exigirImagem("selfie", v.Selfie); err != nil {
			return nil, err
		}
		imagens.SetSelfie(v.Selfie)
	}
	abrir := models.NewOpenFacematchDto()
	if v.LivenessSessionID != "" {
		sessao := v.LivenessSessionID
		abrir.SetLivenessSessionId(&sessao)
	}
	operacao, err := f.api.V1().Facematch().Post(ctx, abrir,
		&v1.FacematchRequestBuilderPostRequestConfiguration{Headers: cabecalhosCriacao(v.ChaveIdempotencia, v.CenarioSandbox)})
	if err != nil {
		return nil, falhar(ctx, err)
	}
	if operacao == nil {
		return nil, respostaVazia("a abertura do FaceMatch")
	}
	id, err := exigirTexto(operacao.GetId(), "a abertura do FaceMatch")
	if err != nil {
		return nil, err
	}
	f.recentes.registrar(id)
	// O uploadToken vive só aqui, nesta variável local.
	uploadToken, err := exigirTexto(operacao.GetUploadToken(), "a abertura do FaceMatch")
	if err != nil {
		return nil, err
	}
	envio := f.api.V1().Facematch().ById(id).Imagens()
	enviarUmaVez := func() error {
		h := abs.NewRequestHeaders()
		h.Add("Authorization", "Bearer "+uploadToken)
		_, err := envio.Post(ctx, imagens, &v1.FacematchItemImagensRequestBuilderPostRequestConfiguration{Headers: h})
		return falhar(ctx, err)
	}
	// 409 OPERATION_NOT_READY: a operação ainda não chegou ao KYC e o envio não foi aceito; repete até o prazo (no
	// máximo 15 s).
	limite := limiteEnvio(f.n.relogio.Agora(), v.Prazo)
	enviar := func() error { return repetirDurantePropagacao(ctx, f.n.relogio, limite, naoPronta, enviarUmaVez) }
	if err := enviar(); err != nil {
		if !semResposta(err) {
			return nil, err
		}
		// Resposta perdida: o núcleo não repete POST sem chave, então repetimos uma vez aqui.
		if repeticao := enviar(); repeticao != nil {
			e, ok := repeticao.(*Error)
			if !ok || e.Status != 409 || e.Code != "OPERATION_NOT_OPEN" {
				return nil, repeticao
			}
			// 409 OPERATION_NOT_OPEN: o primeiro envio pode ter chegado. Segue se a operação já saiu de "aberta".
			atual, err := f.Obter(ctx, id)
			if err != nil {
				return nil, err
			}
			if estado := atual.GetEstado(); estado != nil && estado.String() == "aberta" {
				return nil, repeticao
			}
		}
	}
	return f.Aguardar(ctx, id, Prazo(v.Prazo))
}

// Obter lê a operação. Logo depois da criação por este cliente, espera até 15 s ela chegar ao KYC (404 é repetido).
func (f *Facematch) Obter(ctx context.Context, id string) (models.FacematchResultDtoable, error) {
	var resultado models.FacematchResultDtoable
	err := lerDurantePropagacao(ctx, f.n.relogio, f.recentes, id, func() error {
		var err error
		resultado, err = f.api.V1().Facematch().ById(id).Get(ctx, nil)
		return falhar(ctx, err)
	})
	if err != nil {
		return nil, err
	}
	if resultado == nil {
		return nil, respostaVazia("a leitura do FaceMatch")
	}
	return resultado, nil
}

// Aguardar espera estado concluida. Prazo padrão PrazoFacematch; vencido ⇒ *TempoEsgotado. Cancelamento ou prazo
// do ctx ⇒ ctx.Err().
func (f *Facematch) Aguardar(ctx context.Context, id string, opcoes ...OpcaoAguardar) (models.FacematchResultDtoable, error) {
	item := f.api.V1().Facematch().ById(id)
	return aguardar(ctx, f.n, id, prazoDe(PrazoFacematch, opcoes),
		func(ctx context.Context, op []abs.RequestOption) (models.FacematchResultDtoable, error) {
			return item.Get(ctx, &v1.FacematchFacematchItemRequestBuilderGetRequestConfiguration{Options: op})
		},
		func(r models.FacematchResultDtoable) bool {
			return r.GetEstado() != nil && r.GetEstado().String() == "concluida"
		},
		func() (time.Time, bool) { return f.recentes.limite(id) }, "a leitura do FaceMatch")
}

// RelatorioPDF devolve o relatório em PDF em stream; quem chama fecha o corpo. O Timeout das opções vale só até os
// cabeçalhos; a leitura do corpo só é interrompida pelo ctx.
func (f *Facematch) RelatorioPDF(ctx context.Context, id string) (io.ReadCloser, error) {
	return baixarPDF(ctx, f.n, "/v1/facematch/"+url.PathEscape(id)+"/relatorio.pdf")
}

// baixarPDF faz a leitura em stream de um PDF pela cadeia de middlewares (token, retentativa, erros).
func baixarPDF(ctx context.Context, n *nucleo, caminho string) (io.ReadCloser, error) {
	req, err := http.NewRequestWithContext(ctx, http.MethodGet, n.urlBase+caminho, nil)
	if err != nil {
		return nil, err
	}
	req.Header.Set("Accept", "application/pdf")
	resp, err := n.http.Do(req)
	if err != nil {
		return nil, falhar(ctx, err)
	}
	if resp.StatusCode < 200 || resp.StatusCode > 299 {
		descartar(resp.Body)
		return nil, &Error{Status: resp.StatusCode, Code: "RESPOSTA_INVALIDA", Title: "Resposta inválida",
			Detail: fmt.Sprintf("O relatório não veio (HTTP %d).", resp.StatusCode)}
	}
	return resp.Body, nil
}
