package ppid

import (
	"bytes"
	"context"
	"encoding/json"
	"errors"
	"fmt"
	"time"

	"github.com/PPID-Tecnologia/ppid-sdks/go/gerado"
	"github.com/PPID-Tecnologia/ppid-sdks/go/gerado/models"
	v1 "github.com/PPID-Tecnologia/ppid-sdks/go/gerado/v1"
	abs "github.com/microsoft/kiota-abstractions-go"
)

// PrazoDossie é o prazo padrão de Dossies.Aguardar (150 s).
const PrazoDossie = 150 * time.Second

// NovoDossie são os parâmetros de Dossies.Criar.
type NovoDossie struct {
	// ProdutoID é o prd_… de um produto de dossiê habilitado.
	ProdutoID string
	// Entradas do produto, como no corpo da API (inputs). nil ⇒ {}.
	Entradas map[string]any
	// ChaveIdempotencia: repetir com a mesma chave devolve o mesmo dossiê. Vazia ⇒ o SDK gera uma (UUID v4).
	ChaveIdempotencia string
	// CenarioSandbox só vale na sandbox (X-Sandbox-Scenario), ex.: "completo".
	CenarioSandbox string
}

// DossieEResultado é o retorno de Dossies.CriarEAguardarResultado.
type DossieEResultado struct {
	Dossie    models.DossierDtoable
	Resultado models.DossierResultDtoable
}

// Dossies: admissão, leitura, espera do desfecho, resultado e cancelamento. Obtida por Cliente.Dossies.
type Dossies struct {
	api *gerado.PpidApi
	n   *nucleo
}

// Format não mostra nada do cliente, em qualquer verbo.
func (Dossies) Format(f fmt.State, _ rune) { _, _ = fmt.Fprint(f, "ppid.Dossies{}") }

// Criar admite um dossiê (POST /v1/dossies). As entradas vão como o encoding/json as codifica (lista vazia ⇒ [],
// mapa vazio ⇒ {}, lista ou mapa nil ⇒ null), sem escapar <, > e &. Entrada que não vira JSON (canal, função, NaN…)
// ⇒ *Error ENTRADAS_INVALIDAS, sem rede.
func (d *Dossies) Criar(ctx context.Context, novo NovoDossie) (models.DossierDtoable, error) {
	corpoJSON, err := corpoCriacao(novo)
	if err != nil {
		return nil, err
	}
	// O serializador do Kiota some com a chave de uma lista tipada nil e formata alguns tipos do seu jeito: o corpo
	// sai do encoding/json, e a requisição continua a do cliente gerado (rota, cabeçalhos e a cadeia do núcleo).
	base := models.NewAdmitDossierDto()
	produto := novo.ProdutoID
	base.SetProductId(&produto)
	config := &v1.DossiesRequestBuilderPostRequestConfiguration{Headers: cabecalhosCriacao(novo.ChaveIdempotencia, novo.CenarioSandbox)}
	requisicao, err := d.api.V1().Dossies().ToPostRequestInformation(ctx, base, config)
	if err != nil {
		return nil, err
	}
	requisicao.SetStreamContentAndContentType(corpoJSON, "application/json")
	resposta, err := d.n.adaptador.Send(ctx, requisicao, models.CreateDossierDtoFromDiscriminatorValue, nil)
	if err != nil {
		return nil, falhar(ctx, err)
	}
	dossie, ok := resposta.(models.DossierDtoable)
	if !ok || dossie == nil {
		return nil, respostaVazia("a criação do dossiê")
	}
	return dossie, nil
}

// corpoCriacao é {"productId":…,"inputs":…}; entradas nil viram {}.
func corpoCriacao(novo NovoDossie) ([]byte, error) {
	entradas := novo.Entradas
	if entradas == nil {
		entradas = map[string]any{}
	}
	var b bytes.Buffer
	codificador := json.NewEncoder(&b)
	codificador.SetEscapeHTML(false)
	corpo := struct {
		ProductID string         `json:"productId"`
		Inputs    map[string]any `json:"inputs"`
	}{novo.ProdutoID, entradas}
	if err := codificador.Encode(corpo); err != nil {
		// Só o tipo do problema; os valores (dados pessoais) ficam fora da mensagem.
		return nil, &Error{Code: "ENTRADAS_INVALIDAS", Title: "Entradas inválidas",
			Detail: "As entradas do dossiê não viram JSON (" + motivoJSON(err) + ")."}
	}
	return bytes.TrimRight(b.Bytes(), "\n"), nil
}

// motivoJSON descreve o erro do encoding/json sem os valores.
func motivoJSON(err error) string {
	var tipo *json.UnsupportedTypeError
	if errors.As(err, &tipo) {
		return "tipo não suportado: " + tipo.Type.String()
	}
	return "valor não suportado"
}

// Obter lê o dossiê (GET /v1/dossies/{id}).
func (d *Dossies) Obter(ctx context.Context, id string) (models.DossierDtoable, error) {
	dossie, err := d.api.V1().Dossies().ByDossierId(id).Get(ctx, nil)
	if err != nil {
		return nil, falhar(ctx, err)
	}
	if dossie == nil {
		return nil, respostaVazia("a leitura do dossiê")
	}
	return dossie, nil
}

// Aguardar espera outcome deixar de ser nulo (dossiê assentado), respeitando o Retry-After do servidor (senão 2 s).
// Prazo padrão PrazoDossie; vencido ⇒ *TempoEsgotado. Cancelamento ou prazo do ctx ⇒ ctx.Err().
func (d *Dossies) Aguardar(ctx context.Context, id string, opcoes ...OpcaoAguardar) (models.DossierDtoable, error) {
	item := d.api.V1().Dossies().ByDossierId(id)
	return aguardar(ctx, d.n, id, prazoDe(PrazoDossie, opcoes),
		func(ctx context.Context, op []abs.RequestOption) (models.DossierDtoable, error) {
			return item.Get(ctx, &v1.DossiesWithDossierItemRequestBuilderGetRequestConfiguration{Options: op})
		},
		func(dossie models.DossierDtoable) bool { return dossie.GetOutcome() != nil },
		nil, "a leitura do dossiê")
}

// Resultado lê o resultado do dossiê (GET /v1/dossie-resultados/{id}), disponível depois de assentado.
func (d *Dossies) Resultado(ctx context.Context, id string) (models.DossierResultDtoable, error) {
	resultado, err := d.api.V1().DossieResultados().ByDos(id).Get(ctx, nil)
	if err != nil {
		return nil, falhar(ctx, err)
	}
	if resultado == nil {
		return nil, respostaVazia("o resultado do dossiê")
	}
	return resultado, nil
}

// CriarEAguardarResultado faz Criar, Aguardar e Resultado em sequência.
func (d *Dossies) CriarEAguardarResultado(ctx context.Context, novo NovoDossie, opcoes ...OpcaoAguardar) (*DossieEResultado, error) {
	criado, err := d.Criar(ctx, novo)
	if err != nil {
		return nil, err
	}
	id, err := exigirTexto(criado.GetId(), "a criação do dossiê")
	if err != nil {
		return nil, err
	}
	dossie, err := d.Aguardar(ctx, id, opcoes...)
	if err != nil {
		return nil, err
	}
	resultado, err := d.Resultado(ctx, id)
	if err != nil {
		return nil, err
	}
	return &DossieEResultado{Dossie: dossie, Resultado: resultado}, nil
}

// Cancelar pede o cancelamento (POST /v1/dossies/{id}/cancel); repetir é seguro.
func (d *Dossies) Cancelar(ctx context.Context, id string) (models.DossierDtoable, error) {
	dossie, err := d.api.V1().Dossies().ByDossierId(id).Cancel().Post(ctx, nil)
	if err != nil {
		return nil, falhar(ctx, err)
	}
	if dossie == nil {
		return nil, respostaVazia("o cancelamento do dossiê")
	}
	return dossie, nil
}
