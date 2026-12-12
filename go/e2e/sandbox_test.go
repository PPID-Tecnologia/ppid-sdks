//go:build e2e

// Package e2e roda o SDK contra a sandbox real da PPID (tenant dedicado). Roda com `go test -tags e2e ./e2e/`.
//
// Variáveis obrigatórias: PPID_SDK_TEST_KEY (chave sbx_key_), PPID_SDK_TEST_PRODUTO (prd_… de dossiê habilitado) e
// PPID_SDK_TEST_ENTRADAS (JSON das entradas). Faltou uma ⇒ falha (nunca é ignorado).
package e2e

import (
	"context"
	"crypto/rand"
	"encoding/hex"
	"encoding/json"
	"os"
	"path/filepath"
	"slices"
	"strings"
	"testing"
	"time"

	ppid "github.com/PPID-Tecnologia/ppid-sdks/go"
	"github.com/PPID-Tecnologia/ppid-sdks/go/gerado/models"
)

var obrigatorias = []string{"PPID_SDK_TEST_KEY", "PPID_SDK_TEST_PRODUTO", "PPID_SDK_TEST_ENTRADAS"}

type ambiente struct {
	cliente   *ppid.Cliente
	produtoID string
	entradas  map[string]any
}

// novoAmbiente lê as variáveis e cria o cliente. Nunca imprime a chave.
func novoAmbiente(t *testing.T) ambiente {
	t.Helper()
	var faltando []string
	for _, nome := range obrigatorias {
		if strings.TrimSpace(os.Getenv(nome)) == "" {
			faltando = append(faltando, nome)
		}
	}
	if len(faltando) > 0 {
		t.Fatalf("e2e na sandbox: faltam variáveis de ambiente: %s. "+
			"Defina PPID_SDK_TEST_KEY (chave sbx_key_ do tenant dedicado), PPID_SDK_TEST_PRODUTO (prd_…) e "+
			"PPID_SDK_TEST_ENTRADAS (JSON das entradas do produto). O e2e não é ignorado sem elas: falha.",
			strings.Join(faltando, ", "))
	}
	chave := strings.TrimSpace(os.Getenv("PPID_SDK_TEST_KEY"))
	if !strings.HasPrefix(chave, "sbx_key_") {
		t.Fatal("e2e na sandbox: PPID_SDK_TEST_KEY precisa ser uma chave sbx_key_ (chaves de produção são recusadas).")
	}
	var entradas map[string]any
	if err := json.Unmarshal([]byte(os.Getenv("PPID_SDK_TEST_ENTRADAS")), &entradas); err != nil || entradas == nil {
		t.Fatal("e2e na sandbox: PPID_SDK_TEST_ENTRADAS deve ser um objeto JSON válido.")
	}
	cliente, err := ppid.Novo(ppid.Opcoes{Chave: chave})
	if err != nil {
		t.Fatalf("criar o cliente: %v", err)
	}
	return ambiente{cliente: cliente, produtoID: strings.TrimSpace(os.Getenv("PPID_SDK_TEST_PRODUTO")), entradas: entradas}
}

func contexto(t *testing.T) context.Context {
	t.Helper()
	ctx, cancel := context.WithTimeout(context.Background(), 4*time.Minute)
	t.Cleanup(cancel)
	return ctx
}

func fixture(t *testing.T, nome string) []byte {
	t.Helper()
	bytes, err := os.ReadFile(filepath.Join("..", "..", "contrato", "fixtures", nome))
	if err != nil {
		t.Fatalf("ler a fixture %s: %v", nome, err)
	}
	return bytes
}

func TestE1_Whoami(t *testing.T) {
	amb := novoAmbiente(t)
	ctx := contexto(t)
	if amb.cliente.Ambiente() != "sandbox" {
		t.Fatalf("ambiente: esperado sandbox, obtido %q", amb.cliente.Ambiente())
	}
	quem, err := amb.cliente.API().V1().Whoami().Get(ctx, nil)
	if err != nil {
		t.Fatalf("whoami: %v", err)
	}
	if quem == nil {
		t.Fatal("whoami veio vazio")
	}
	if quem.GetEnvironment() == nil || *quem.GetEnvironment() != models.SANDBOX_WHOAMIDTO_ENVIRONMENT {
		t.Fatalf("environment: esperado sandbox, obtido %v", quem.GetEnvironment())
	}
	if quem.GetTenantId() == nil || *quem.GetTenantId() == "" {
		t.Fatal("tenantId vazio")
	}
}

func TestE2_DossieCompleto(t *testing.T) {
	amb := novoAmbiente(t)
	ctx := contexto(t)
	r, err := amb.cliente.Dossies().CriarEAguardarResultado(ctx, ppid.NovoDossie{
		ProdutoID:      amb.produtoID,
		Entradas:       amb.entradas,
		CenarioSandbox: "completo",
	})
	if err != nil {
		t.Fatalf("criar e aguardar: %v", err)
	}
	if r.Dossie.GetOutcome() == nil || *r.Dossie.GetOutcome() != models.COMPLETE_DOSSIERDTO_OUTCOME {
		t.Fatalf("outcome: esperado complete, obtido %v", r.Dossie.GetOutcome())
	}
	if r.Resultado == nil {
		t.Fatal("resultado vazio")
	}
}

func TestE3_FacematchMatch(t *testing.T) {
	amb := novoAmbiente(t)
	ctx := contexto(t)
	r, err := amb.cliente.Facematch().Verificar(ctx, ppid.VerificacaoFacematch{
		Documento:      fixture(t, "documento-sintetico.jpg"),
		Selfie:         fixture(t, "rosto-sintetico.jpg"),
		CenarioSandbox: "match",
	})
	if err != nil {
		t.Fatalf("verificar: %v", err)
	}
	if r.GetEstado() == nil || *r.GetEstado() != models.CONCLUIDA_FACEMATCHRESULTDTO_ESTADO {
		t.Fatalf("estado: esperado concluida, obtido %v", r.GetEstado())
	}
	if r.GetCenario() == nil || *r.GetCenario() != "match" {
		t.Fatalf("cenário: esperado match, obtido %v", r.GetCenario())
	}
}

func TestE4_LivenessPassivaAprovada(t *testing.T) {
	amb := novoAmbiente(t)
	ctx := contexto(t)
	r, err := amb.cliente.LivenessPassiva().Verificar(ctx, ppid.VerificacaoLivenessPassiva{
		Imagem:         fixture(t, "rosto-sintetico.jpg"),
		CenarioSandbox: "aprovada",
	})
	if err != nil {
		t.Fatalf("verificar: %v", err)
	}
	if r.GetEstado() == nil || *r.GetEstado() != models.CONCLUIDA_LIVENESSPASSIVARESULTADODTO_ESTADO {
		t.Fatalf("estado: esperado concluida, obtido %v", r.GetEstado())
	}
}

func TestE5_LivenessAtivaAbreSessao(t *testing.T) {
	amb := novoAmbiente(t)
	ctx := contexto(t)
	sessao, err := amb.cliente.Liveness().AbrirSessao(ctx, ppid.NovaSessaoLiveness{CenarioSandbox: "aprovada"})
	if err != nil {
		t.Fatalf("abrir sessão: %v", err)
	}
	if !strings.HasPrefix(sessao.CaptureURL, "https://") {
		t.Fatalf("captureUrl precisa ser https, obtido %q", sessao.CaptureURL)
	}
	// Só id, captureUrl e expiraEm: o token de captura não sai do SDK.
	bruto, err := json.Marshal(sessao)
	if err != nil {
		t.Fatalf("serializar a sessão: %v", err)
	}
	var campos map[string]any
	if err := json.Unmarshal(bruto, &campos); err != nil {
		t.Fatalf("ler a sessão serializada: %v", err)
	}
	chaves := make([]string, 0, len(campos))
	for k := range campos {
		chaves = append(chaves, k)
	}
	slices.Sort(chaves)
	if !slices.Equal(chaves, []string{"captureUrl", "expiraEm", "id"}) {
		t.Fatalf("campos da sessão: %v", chaves)
	}
	if sessao.ID == "" {
		t.Fatal("id da sessão vazio")
	}

	lida, err := amb.cliente.Liveness().Obter(ctx, sessao.ID)
	if err != nil {
		t.Fatalf("obter: %v", err)
	}
	// Ainda não foi capturada: sem estado final.
	if lida.GetEstado() == nil {
		t.Fatal("estado vazio")
	}
	finais := []models.LivenessResultDto_estado{
		models.APROVADA_LIVENESSRESULTDTO_ESTADO, models.REPROVADA_LIVENESSRESULTDTO_ESTADO,
		models.INCONCLUSIVA_LIVENESSRESULTDTO_ESTADO, models.EXPIRADA_LIVENESSRESULTDTO_ESTADO,
		models.CANCELADA_LIVENESSRESULTDTO_ESTADO, models.FALHA_TECNICA_LIVENESSRESULTDTO_ESTADO,
	}
	if slices.Contains(finais, *lida.GetEstado()) {
		t.Fatalf("a sessão não capturada não pode estar em estado final: %v", *lida.GetEstado())
	}
}

func TestE6_Idempotencia(t *testing.T) {
	amb := novoAmbiente(t)
	ctx := contexto(t)
	buf := make([]byte, 16)
	if _, err := rand.Read(buf); err != nil {
		t.Fatal(err)
	}
	novo := ppid.NovoDossie{
		ProdutoID:         amb.produtoID,
		Entradas:          amb.entradas,
		ChaveIdempotencia: hex.EncodeToString(buf),
		CenarioSandbox:    "completo",
	}
	a, err := amb.cliente.Dossies().Criar(ctx, novo)
	if err != nil {
		t.Fatalf("primeira criação: %v", err)
	}
	b, err := amb.cliente.Dossies().Criar(ctx, novo)
	if err != nil {
		t.Fatalf("segunda criação: %v", err)
	}
	if a.GetId() == nil || *a.GetId() == "" {
		t.Fatal("id do dossiê vazio")
	}
	if b.GetId() == nil || *b.GetId() != *a.GetId() {
		t.Fatalf("a mesma chave deve devolver o mesmo dossiê: %v e %v", a.GetId(), b.GetId())
	}
}

func TestE7_LivenessPassivaAbreCaptura(t *testing.T) {
	amb := novoAmbiente(t)
	ctx := contexto(t)
	aberta, err := amb.cliente.LivenessPassiva().AbrirCaptura(ctx, ppid.NovaCapturaLivenessPassiva{CenarioSandbox: "aprovada"})
	if err != nil {
		t.Fatalf("abrir captura: %v", err)
	}
	// Só id, captureUrl e expiraEm: o uploadToken e o token de captura não saem do SDK.
	bruto, err := json.Marshal(aberta)
	if err != nil {
		t.Fatalf("serializar a captura: %v", err)
	}
	var campos map[string]any
	if err := json.Unmarshal(bruto, &campos); err != nil {
		t.Fatalf("ler a captura serializada: %v", err)
	}
	chaves := make([]string, 0, len(campos))
	for k := range campos {
		chaves = append(chaves, k)
	}
	slices.Sort(chaves)
	if !slices.Equal(chaves, []string{"captureUrl", "expiraEm", "id"}) {
		t.Fatalf("campos da captura: %v", chaves)
	}
	if aberta.ID == "" {
		t.Fatal("id da captura vazio")
	}
	// Sem imprimir a URL: o token de captura está no fragmento.
	if !strings.HasPrefix(aberta.CaptureURL, "https://") {
		t.Fatal("captureUrl precisa ser https")
	}
	if !strings.Contains(aberta.CaptureURL, "#t=") {
		t.Fatal("captureUrl precisa levar o token de captura no fragmento (#t=)")
	}

	lida, err := amb.cliente.LivenessPassiva().Obter(ctx, aberta.ID)
	if err != nil {
		t.Fatalf("obter: %v", err)
	}
	// Ninguém capturou ainda: a operação espera o envio da página.
	if lida.GetEstado() == nil || *lida.GetEstado() != models.AGUARDANDO_ENVIO_LIVENESSPASSIVARESULTADODTO_ESTADO {
		t.Fatalf("estado: esperado aguardando_envio, obtido %v", lida.GetEstado())
	}
}
