package ppid

import (
	"bytes"
	"context"
	"encoding/base64"
	"encoding/json"
	"errors"
	"fmt"
	"io"
	"net/http"
	"reflect"
	"strings"
	"testing"
	"time"

	"github.com/PPID-Tecnologia/ppid-sdks/go/internal/ensaio"
)

// Equivalentes Go de typescript/test/produtos.test.ts (fachadas de dossiê, biometria e PDF), mais os dois C13 do
// nucleo.test.ts que dependem do aguardar. O cancelamento do TS (AbortSignal) é o ctx.

const agoraISO = "2026-12-02T12:00:00.000Z"

var (
	imagemTeste    = []byte{0xff, 0xd8, 0xff, 0xe0, 1, 2, 3, 4, 5}
	imagemTesteB64 = base64.StdEncoding.EncodeToString(imagemTeste)
)

func comRelogio(r *ensaio.RelogioFalso) func(*Opcoes) {
	return func(o *Opcoes) { o.Relogio = r }
}

func dossieJSON(estado string, outcome any, id string) map[string]any {
	if id == "" {
		id = "dos_0aaaaaaaaaaaaaaaaaaaaaaaaa"
	}
	return map[string]any{
		"id": id, "state": estado, "product": map[string]any{"id": "prd_x", "version": 1}, "offer": map[string]any{"id": "ofe_x"},
		"admittedAt": agoraISO, "deadline": agoraISO, "outcome": outcome, "dispatchedAt": nil, "settledAt": nil,
		"resultAvailable": outcome != nil, "cancelRequestedAt": nil,
	}
}

func facematchJSON(estado string) map[string]any {
	var decisao any
	if estado == "concluida" {
		decisao = "match"
	}
	return map[string]any{"id": "fcm_x", "estado": estado, "decisao": decisao, "motivo": nil, "score": nil, "limiar": nil,
		"qualidade": nil, "tentativas": 1, "concluidoEm": nil, "livenessSessionId": nil, "origem": nil}
}

var operacaoFacematch = map[string]any{"id": "fcm_x", "uploadToken": "upl-segredo-facematch", "expiraEm": agoraISO}

func sessaoJSON(estado string) map[string]any {
	return map[string]any{"id": "lvs_x", "estado": estado, "decisao": nil, "motivo": nil}
}

var sessaoAberta = map[string]any{"id": "lvs_x", "captureUrl": "https://c/", "captureToken": "t", "expiraEm": agoraISO}

func passivaJSON(estado string, desfecho any) map[string]any {
	return map[string]any{"id": "lvp_x", "estado": estado, "desfecho": desfecho, "nota": nil, "criadoEm": agoraISO, "concluidoEm": nil}
}

var operacaoPassiva = map[string]any{"id": "lvp_x", "uploadToken": "upl-passiva", "expiraEm": agoraISO}

// erroPpid exige que err seja *ppid.Error direto (as fachadas desembrulham o *url.Error do net/http).
func erroPpid(t *testing.T, err error) *Error {
	t.Helper()
	e, ok := err.(*Error)
	if !ok {
		t.Fatalf("era esperado *ppid.Error direto, veio %T: %v", err, err)
	}
	if strings.HasPrefix(e.Error(), "Get \"") || strings.HasPrefix(e.Error(), "Post \"") {
		t.Fatalf("mensagem com o prefixo do net/http: %s", e.Error())
	}
	return e
}

func tempoEsgotado(t *testing.T, err error, id string) {
	t.Helper()
	var te *TempoEsgotado
	if !errors.As(err, &te) {
		t.Fatalf("era esperado *ppid.TempoEsgotado, veio %T: %v", err, err)
	}
	igual(t, id, te.OperacaoID, "operacaoId")
}

func esperas(t *testing.T, r *ensaio.RelogioFalso, ms ...int) {
	t.Helper()
	obtidas := r.Esperas()
	esperadas := make([]time.Duration, len(ms))
	for i, m := range ms {
		esperadas[i] = time.Duration(m) * time.Millisecond
	}
	if len(obtidas) == 0 && len(esperadas) == 0 {
		return
	}
	if !reflect.DeepEqual(esperadas, obtidas) {
		t.Fatalf("esperas: esperado %v, obtido %v", esperadas, obtidas)
	}
}

func somaEsperas(r *ensaio.RelogioFalso) (soma, maior time.Duration) {
	for _, e := range r.Esperas() {
		soma += e
		maior = max(maior, e)
	}
	return soma, maior
}

func corpoJSON(t *testing.T, corpo string) any {
	t.Helper()
	var v any
	if err := json.Unmarshal([]byte(corpo), &v); err != nil {
		t.Fatalf("corpo não é JSON válido (%v): %s", err, corpo)
	}
	return v
}

func jsonIgual(t *testing.T, esperado string, corpo string, o string) {
	t.Helper()
	e, c := corpoJSON(t, esperado), corpoJSON(t, corpo)
	if !reflect.DeepEqual(e, c) {
		t.Fatalf("%s: esperado %s, obtido %s", o, esperado, corpo)
	}
}

// ---------------------------------------------------------------- dossiês

func TestC13_AguardarEsperaORetryAfterEDevolveODossieAssentado(t *testing.T) {
	relogio := ensaio.NovoRelogioFalso()
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, n int) {
		if n < 2 {
			ensaio.Responder(w, 200, dossieJSON("admitted", nil, ""), map[string]string{"Retry-After": "1"}, "")
			return
		}
		ensaio.JSON(w, 200, dossieJSON("settled", "complete", ""))
	}, comRelogio(relogio), nil)
	d, err := c.cliente.Dossies().Aguardar(context.Background(), "dos_0aaaaaaaaaaaaaaaaaaaaaaaaa")
	if err != nil {
		t.Fatal(err)
	}
	igual(t, "settled", d.GetState().String(), "state")
	igual(t, "complete", d.GetOutcome().String(), "outcome")
	igual(t, 3, len(c.srv.DoCaminho("GET", "/v1/dossies/dos_0aaaaaaaaaaaaaaaaaaaaaaaaa")), "leituras")
	esperas(t, relogio, 1000, 1000)
}

func TestC13_SemRetryAfterEspera2sEntreLeituras(t *testing.T) {
	relogio := ensaio.NovoRelogioFalso()
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, n int) {
		if n < 1 {
			ensaio.JSON(w, 200, dossieJSON("admitted", nil, ""))
			return
		}
		ensaio.JSON(w, 200, dossieJSON("settled", "complete", ""))
	}, comRelogio(relogio), nil)
	if _, err := c.cliente.Dossies().Aguardar(context.Background(), "dos_a"); err != nil {
		t.Fatal(err)
	}
	esperas(t, relogio, 2000)
}

func TestC13_PrazoMenorQueONecessarioDaTempoEsgotadoComOID(t *testing.T) {
	relogio := ensaio.NovoRelogioFalso()
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		ensaio.Responder(w, 200, dossieJSON("admitted", nil, "dos_lento"), map[string]string{"Retry-After": "1"}, "")
	}, comRelogio(relogio), nil)
	_, err := c.cliente.Dossies().Aguardar(context.Background(), "dos_lento", Prazo(1500*time.Millisecond))
	tempoEsgotado(t, err, "dos_lento")
	// 1000 + 500 (o que sobra do prazo), com a última leitura no prazo.
	esperas(t, relogio, 1000, 500)
	igual(t, 3, len(c.srv.DoCaminho("GET", "/v1/dossies/dos_lento")), "leituras")
}

func TestC13_CancelamentoInterrompeAEspera(t *testing.T) {
	// Relógio de verdade e Retry-After de 30 s: o ctx é cancelado logo depois da 1ª resposta, e só o cancelamento
	// tira o chamador da espera.
	ctx, cancelar := context.WithCancel(context.Background())
	defer cancelar()
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		ensaio.Responder(w, 200, dossieJSON("admitted", nil, ""), map[string]string{"Retry-After": "30"}, "")
		w.(http.Flusher).Flush()
		cancelar()
	}, nil, nil)
	inicio := time.Now()
	_, err := c.cliente.Dossies().Aguardar(ctx, "dos_a")
	if !errors.Is(err, context.Canceled) {
		t.Fatalf("esperado context.Canceled, veio %T: %v", err, err)
	}
	if d := time.Since(inicio); d >= 3*time.Second {
		t.Fatalf("demorou %v", d)
	}
	igual(t, 1, len(c.srv.DoCaminho("GET", "/v1/dossies/dos_a")), "leituras")
}

func TestC13_CancelamentoNaEsperaPeloRelogioDevolveOErroDoCtx(t *testing.T) {
	// Relógio que cancela o ctx quando o aguardar começa a esperar: a espera é interrompida e nada mais é lido.
	ctx, cancelar := context.WithCancel(context.Background())
	defer cancelar()
	relogio := &relogioQueCancela{RelogioFalso: ensaio.NovoRelogioFalso(), cancelar: cancelar}
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		ensaio.Responder(w, 200, dossieJSON("admitted", nil, ""), map[string]string{"Retry-After": "1"}, "")
	}, func(o *Opcoes) { o.Relogio = relogio }, nil)
	_, err := c.cliente.Dossies().Aguardar(ctx, "dos_a")
	if !errors.Is(err, context.Canceled) {
		t.Fatalf("esperado context.Canceled, veio %T: %v", err, err)
	}
	igual(t, 1, len(c.srv.DoCaminho("GET", "/v1/dossies/dos_a")), "leituras")
}

// relogioQueCancela cancela o ctx do chamador na primeira espera e devolve o erro do ctx.
type relogioQueCancela struct {
	*ensaio.RelogioFalso
	cancelar context.CancelFunc
}

func (r *relogioQueCancela) Dormir(ctx context.Context, _ time.Duration) error {
	r.cancelar()
	<-ctx.Done()
	return ctx.Err()
}

func TestCancelamentoAlcancaALeituraEmVoo(t *testing.T) {
	ctx, cancelar := context.WithCancel(context.Background())
	defer cancelar()
	var c cenario
	c = montar(t, func(_ ensaio.Chamada, _ http.ResponseWriter, r *http.Request, _ int) {
		cancelar()
		c.srv.SemResposta(r)
	}, nil, nil)
	inicio := time.Now()
	_, err := c.cliente.Dossies().Aguardar(ctx, "dos_a")
	if !errors.Is(err, context.Canceled) {
		t.Fatalf("esperado context.Canceled, veio %T: %v", err, err)
	}
	if d := time.Since(inicio); d >= 2*time.Second {
		t.Fatalf("demorou %v", d)
	}
	igual(t, 1, len(c.srv.DoCaminho("GET", "/v1/dossies/dos_a")), "leituras")
}

func TestPrazoDoCtxDoChamadorERespeitadoEVoltaComoDeadlineExceeded(t *testing.T) {
	var c cenario
	c = montar(t, func(_ ensaio.Chamada, _ http.ResponseWriter, r *http.Request, _ int) {
		c.srv.SemResposta(r)
	}, nil, nil)
	ctx, cancelar := context.WithTimeout(context.Background(), 300*time.Millisecond)
	defer cancelar()
	inicio := time.Now()
	_, err := c.cliente.Dossies().Aguardar(ctx, "dos_a")
	if !errors.Is(err, context.DeadlineExceeded) {
		t.Fatalf("esperado context.DeadlineExceeded, veio %T: %v", err, err)
	}
	var te *TempoEsgotado
	var e *Error
	if errors.As(err, &te) || errors.As(err, &e) {
		t.Fatalf("o prazo do chamador não vira TempoEsgotado nem *ppid.Error: %v", err)
	}
	if d := time.Since(inicio); d >= 2*time.Second {
		t.Fatalf("demorou %v", d)
	}
}

func TestPrazoVencidoComOGetEmVooViraTempoEsgotadoSemEsperarOTimeout(t *testing.T) {
	var c cenario
	c = montar(t, func(_ ensaio.Chamada, _ http.ResponseWriter, r *http.Request, _ int) {
		c.srv.SemResposta(r)
	}, nil, nil)
	inicio := time.Now()
	_, err := c.cliente.Facematch().Aguardar(context.Background(), "fcm_a", Prazo(300*time.Millisecond))
	tempoEsgotado(t, err, "fcm_a")
	if d := time.Since(inicio); d >= 2*time.Second {
		t.Fatalf("demorou %v", d)
	}
	igual(t, 1, len(c.srv.DoCaminho("GET", "/v1/facematch/fcm_a")), "leituras")
}

// trocaLenta segura a troca de token por d (ou até o cliente desistir) e então responde.
func trocaLenta(c *cenario, d time.Duration, aoChegar func()) ensaio.Manipulador {
	return func(_ ensaio.Chamada, w http.ResponseWriter, r *http.Request, n int) {
		if aoChegar != nil {
			aoChegar()
		}
		c.srv.Esperar(r, d)
		ensaio.TokenOk(w, n+1, 60)
	}
}

func TestC13_CancelamentoDoAguardarAlcancaATrocaDeTokenTravada(t *testing.T) {
	ctx, cancelar := context.WithCancel(context.Background())
	defer cancelar()
	var c cenario
	c = montar(t, lista, nil, trocaLenta(&c, 1500*time.Millisecond, cancelar))
	inicio := time.Now()
	_, err := c.cliente.Dossies().Aguardar(ctx, "dos_a")
	if !errors.Is(err, context.Canceled) {
		t.Fatalf("esperado context.Canceled, veio %T: %v", err, err)
	}
	if d := time.Since(inicio); d >= time.Second {
		t.Fatalf("demorou %v", d)
	}
	// A troca compartilhada segue e serve a próxima chamada.
	if err := c.listar(context.Background()); err != nil {
		t.Fatal(err)
	}
}

func TestC13_PrazoDoAguardarVenceComATrocaDeTokenTravadaDaTempoEsgotadoNaHora(t *testing.T) {
	var c cenario
	c = montar(t, lista, nil, trocaLenta(&c, 1500*time.Millisecond, nil))
	inicio := time.Now()
	_, err := c.cliente.Dossies().Aguardar(context.Background(), "dos_a", Prazo(300*time.Millisecond))
	tempoEsgotado(t, err, "dos_a")
	if d := time.Since(inicio); d >= time.Second {
		t.Fatalf("demorou %v", d)
	}
	if err := c.listar(context.Background()); err != nil {
		t.Fatal(err)
	}
}

func TestCriarEAguardarResultadoCriaComIdempotencyKeyECenarioEsperaELeOResultado(t *testing.T) {
	relogio := ensaio.NovoRelogioFalso()
	c := montar(t, func(ch ensaio.Chamada, w http.ResponseWriter, _ *http.Request, n int) {
		switch {
		case ch.Metodo == "POST" && ch.Caminho == "/v1/dossies":
			ensaio.JSON(w, 201, dossieJSON("admitted", nil, "dos_novo"))
		case ch.Caminho == "/v1/dossies/dos_novo":
			if n < 1 {
				ensaio.JSON(w, 200, dossieJSON("dispatched", nil, "dos_novo"))
				return
			}
			ensaio.JSON(w, 200, dossieJSON("settled", "complete", "dos_novo"))
		case ch.Caminho == "/v1/dossie-resultados/dos_novo":
			ensaio.JSON(w, 200, map[string]any{"id": "dos_novo", "response": map[string]any{}})
		default:
			ensaio.Problema(w, 404, nil, nil)
		}
	}, comRelogio(relogio), nil)
	r, err := c.cliente.Dossies().CriarEAguardarResultado(context.Background(), NovoDossie{
		ProdutoID:      "prd_x",
		Entradas:       map[string]any{"cpf": "12345678909", "dados": map[string]any{"nome": "Fulano"}},
		CenarioSandbox: "completo",
	})
	if err != nil {
		t.Fatal(err)
	}
	igual(t, "complete", r.Dossie.GetOutcome().String(), "outcome")
	igual(t, "dos_novo", *r.Resultado.GetId(), "resultado.id")
	criacao := c.srv.DoCaminho("POST", "/v1/dossies")[0]
	if !uuidV4.MatchString(criacao.Cabecalhos.Get("Idempotency-Key")) {
		t.Fatalf("Idempotency-Key: %q", criacao.Cabecalhos.Get("Idempotency-Key"))
	}
	igual(t, "completo", criacao.Cabecalhos.Get("X-Sandbox-Scenario"), "X-Sandbox-Scenario")
	jsonIgual(t, `{"productId":"prd_x","inputs":{"cpf":"12345678909","dados":{"nome":"Fulano"}}}`, criacao.Corpo, "corpo")
}

func TestCriarRespeitaAChaveDeIdempotenciaInformadaECancelarDevolveODossie(t *testing.T) {
	c := montar(t, func(ch ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		if strings.HasSuffix(ch.Caminho, "/cancel") {
			ensaio.JSON(w, 202, dossieJSON("admitted", nil, ""))
			return
		}
		ensaio.JSON(w, 200, dossieJSON("admitted", nil, ""))
	}, nil, nil)
	ctx := context.Background()
	if _, err := c.cliente.Dossies().Criar(ctx, NovoDossie{ProdutoID: "prd_x", Entradas: map[string]any{}, ChaveIdempotencia: "minha-chave-1"}); err != nil {
		t.Fatal(err)
	}
	igual(t, "minha-chave-1", c.srv.DoCaminho("POST", "/v1/dossies")[0].Cabecalhos.Get("Idempotency-Key"), "Idempotency-Key")
	cancelado, err := c.cliente.Dossies().Cancelar(ctx, "dos_a")
	if err != nil {
		t.Fatal(err)
	}
	igual(t, "admitted", cancelado.GetState().String(), "state")
	igual(t, 1, len(c.srv.DoCaminho("POST", "/v1/dossies/dos_a/cancel")), "cancelamentos")
}

func TestCriarEnviaAsEntradasFielmenteComListasEObjetosVazios(t *testing.T) {
	// Lição do PHP: o serializador do Kiota pode perder listas vazias ou gerar JSON inválido dentro de entradas
	// livres. O corpo enviado tem de ser o mesmo JSON das entradas, com listas e objetos vazios, aninhados ou não.
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		ensaio.JSON(w, 201, dossieJSON("admitted", nil, ""))
	}, nil, nil)
	entradas := map[string]any{
		"documentos": []any{},
		"tags":       []string{},
		"vazio":      map[string]any{},
		"aninhado":   map[string]any{"a": map[string]any{"b": []any{}}, "c": map[string]any{}, "d": []any{map[string]any{}, []any{}}},
		"nulo":       nil,
		"numero":     12345678909,
		"fracao":     0.1,
		"texto":      "<&> ü / \"aspas\"",
		"booleano":   false,
		"lista":      []any{"x", 1, true, nil},
		// Lista nil do Go: como no encoding/json, vira null (a chave não some).
		"listaNil": []string(nil),
	}
	if _, err := c.cliente.Dossies().Criar(context.Background(), NovoDossie{ProdutoID: "prd_x", Entradas: entradas}); err != nil {
		t.Fatal(err)
	}
	corpo := c.srv.DoCaminho("POST", "/v1/dossies")[0].Corpo
	jsonIgual(t, `{"productId":"prd_x","inputs":{
		"documentos":[],"tags":[],"vazio":{},
		"aninhado":{"a":{"b":[]},"c":{},"d":[{},[]]},
		"nulo":null,"numero":12345678909,"fracao":0.1,"texto":"<&> ü / \"aspas\"","booleano":false,
		"lista":["x",1,true,null],"listaNil":null}}`, corpo, "corpo")
	if !strings.Contains(corpo, `"documentos":[]`) || !strings.Contains(corpo, `"vazio":{}`) {
		t.Fatalf("listas/objetos vazios não saíram como [] e {}: %s", corpo)
	}
}

func TestCriarSemEntradasEnviaInputsComoObjetoVazio(t *testing.T) {
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		ensaio.JSON(w, 201, dossieJSON("admitted", nil, ""))
	}, nil, nil)
	if _, err := c.cliente.Dossies().Criar(context.Background(), NovoDossie{ProdutoID: "prd_x"}); err != nil {
		t.Fatal(err)
	}
	jsonIgual(t, `{"productId":"prd_x","inputs":{}}`, c.srv.DoCaminho("POST", "/v1/dossies")[0].Corpo, "corpo")
}

func TestCriarComEntradaQueNaoViraJSONFalhaSemRede(t *testing.T) {
	c := montar(t, lista, nil, nil)
	_, err := c.cliente.Dossies().Criar(context.Background(), NovoDossie{ProdutoID: "prd_x", Entradas: map[string]any{"canal": make(chan int)}})
	igual(t, "ENTRADAS_INVALIDAS", erroPpid(t, err).Code, "code")
	igual(t, 0, len(c.srv.Chamadas()), "chamadas")
}

func TestCriarCom503RepeteComAMesmaChaveEOMesmoCorpo(t *testing.T) {
	relogio := ensaio.NovoRelogioFalso()
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, n int) {
		if n == 0 {
			ensaio.Problema(w, 503, nil, map[string]string{"Retry-After": "1"})
			return
		}
		ensaio.JSON(w, 201, dossieJSON("admitted", nil, "dos_novo"))
	}, comRelogio(relogio), nil)
	d, err := c.cliente.Dossies().Criar(context.Background(), NovoDossie{ProdutoID: "prd_x", Entradas: map[string]any{"documentos": []any{}}})
	if err != nil {
		t.Fatal(err)
	}
	igual(t, "dos_novo", *d.GetId(), "id")
	envios := c.srv.DoCaminho("POST", "/v1/dossies")
	igual(t, 2, len(envios), "envios")
	igual(t, envios[0].Cabecalhos.Get("Idempotency-Key"), envios[1].Cabecalhos.Get("Idempotency-Key"), "Idempotency-Key")
	igual(t, envios[0].Corpo, envios[1].Corpo, "corpo")
	if !uuidV4.MatchString(envios[0].Cabecalhos.Get("Idempotency-Key")) {
		t.Fatalf("Idempotency-Key: %q", envios[0].Cabecalhos.Get("Idempotency-Key"))
	}
	igual(t, "application/json", envios[0].Cabecalhos.Get("Content-Type"), "Content-Type")
}

// ---------------------------------------------------------------- facematch

func TestC14_CriaEnviaComOUploadTokenEAguardaConcluida(t *testing.T) {
	relogio := ensaio.NovoRelogioFalso()
	reg := &registro{}
	c := montar(t, func(ch ensaio.Chamada, w http.ResponseWriter, _ *http.Request, n int) {
		switch {
		case ch.Metodo == "POST" && ch.Caminho == "/v1/facematch":
			ensaio.JSON(w, 201, operacaoFacematch)
		case ch.Metodo == "POST":
			ensaio.JSON(w, 202, map[string]any{"tentativas": 1})
		case n < 2:
			ensaio.Responder(w, 200, facematchJSON("processando"), map[string]string{"Retry-After": "1"}, "")
		default:
			ensaio.JSON(w, 200, facematchJSON("concluida"))
		}
	}, func(o *Opcoes) { o.Relogio = relogio; o.Logger = reg.logger() }, nil)
	selfie, err := ImagemDeBase64(imagemTesteB64)
	if err != nil {
		t.Fatal(err)
	}
	r, err := c.cliente.Facematch().Verificar(context.Background(), VerificacaoFacematch{Documento: imagemTeste, Selfie: selfie, CenarioSandbox: "match"})
	if err != nil {
		t.Fatal(err)
	}
	igual(t, "concluida", r.GetEstado().String(), "estado")
	abertura := c.srv.DoCaminho("POST", "/v1/facematch")[0]
	if !uuidV4.MatchString(abertura.Cabecalhos.Get("Idempotency-Key")) {
		t.Fatalf("Idempotency-Key: %q", abertura.Cabecalhos.Get("Idempotency-Key"))
	}
	igual(t, "match", abertura.Cabecalhos.Get("X-Sandbox-Scenario"), "X-Sandbox-Scenario")
	envio := c.srv.DoCaminho("POST", "/v1/facematch/fcm_x/imagens")
	igual(t, 1, len(envio), "envios")
	igual(t, "Bearer upl-segredo-facematch", envio[0].Cabecalhos.Get("Authorization"), "Authorization")
	jsonIgual(t, fmt.Sprintf(`{"documento":%q,"selfie":%q}`, imagemTesteB64, imagemTesteB64), envio[0].Corpo, "corpo do envio")
	esperas(t, relogio, 1000, 1000)
	// C18: nem chave, nem segredo, nem tokens nos logs.
	tudo, _ := reg.tudo()
	for _, segredo := range []string{c.chave.Chave, c.chave.Segredo, "tok-1", "upl-segredo-facematch"} {
		if strings.Contains(tudo, segredo) {
			t.Fatalf("o registro contém %q", segredo)
		}
	}
}

func TestC14_EnvioSemRespostaConexaoFechadaERepetidoUmaVez(t *testing.T) {
	c := montar(t, func(ch ensaio.Chamada, w http.ResponseWriter, _ *http.Request, n int) {
		switch {
		case ch.Metodo == "POST" && ch.Caminho == "/v1/facematch":
			ensaio.JSON(w, 201, operacaoFacematch)
		case ch.Metodo == "POST" && n == 0:
			ensaio.Derrubar(w)
		case ch.Metodo == "POST":
			ensaio.JSON(w, 202, map[string]any{})
		default:
			ensaio.JSON(w, 200, facematchJSON("concluida"))
		}
	}, comRelogio(ensaio.NovoRelogioFalso()), nil)
	if _, err := c.cliente.Facematch().Verificar(context.Background(), VerificacaoFacematch{Documento: imagemTeste, Selfie: imagemTeste}); err != nil {
		t.Fatal(err)
	}
	igual(t, 2, len(c.srv.DoCaminho("POST", "/v1/facematch/fcm_x/imagens")), "envios")
}

func TestC14_EnvioDerrubadoDuasVezesDaErroDeRedeSemTerceiraTentativa(t *testing.T) {
	c := montar(t, func(ch ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		if ch.Metodo == "POST" && ch.Caminho == "/v1/facematch" {
			ensaio.JSON(w, 201, operacaoFacematch)
			return
		}
		ensaio.Derrubar(w)
	}, nil, nil)
	_, err := c.cliente.Facematch().Verificar(context.Background(), VerificacaoFacematch{Documento: imagemTeste, Selfie: imagemTeste})
	e := erroPpid(t, err)
	igual(t, "FALHA_DE_REDE", e.Code, "code")
	if strings.Contains(e.Error(), "upl-segredo-facematch") {
		t.Fatal("a mensagem contém o uploadToken")
	}
	igual(t, 2, len(c.srv.DoCaminho("POST", "/v1/facematch/fcm_x/imagens")), "envios")
}

func TestC14_409OperationNotOpenNaRepeticaoComEstadoDiferenteDeAbertaSegueAguardando(t *testing.T) {
	c := montar(t, func(ch ensaio.Chamada, w http.ResponseWriter, _ *http.Request, n int) {
		switch {
		case ch.Metodo == "POST" && ch.Caminho == "/v1/facematch":
			ensaio.JSON(w, 201, operacaoFacematch)
		case ch.Metodo == "POST" && n == 0:
			ensaio.Derrubar(w)
		case ch.Metodo == "POST":
			ensaio.Problema(w, 409, map[string]any{"code": "OPERATION_NOT_OPEN"}, nil)
		case n < 1:
			ensaio.JSON(w, 200, facematchJSON("processando"))
		default:
			ensaio.JSON(w, 200, facematchJSON("concluida"))
		}
	}, comRelogio(ensaio.NovoRelogioFalso()), nil)
	r, err := c.cliente.Facematch().Verificar(context.Background(), VerificacaoFacematch{Documento: imagemTeste, Selfie: imagemTeste})
	if err != nil {
		t.Fatal(err)
	}
	igual(t, "concluida", r.GetEstado().String(), "estado")
	igual(t, 2, len(c.srv.DoCaminho("POST", "/v1/facematch/fcm_x/imagens")), "envios")
}

func TestC14_409OperationNotOpenComAOperacaoAindaAbertaEErro(t *testing.T) {
	c := montar(t, func(ch ensaio.Chamada, w http.ResponseWriter, _ *http.Request, n int) {
		switch {
		case ch.Metodo == "POST" && ch.Caminho == "/v1/facematch":
			ensaio.JSON(w, 201, operacaoFacematch)
		case ch.Metodo == "POST" && n == 0:
			ensaio.Derrubar(w)
		case ch.Metodo == "POST":
			ensaio.Problema(w, 409, map[string]any{"code": "OPERATION_NOT_OPEN"}, nil)
		default:
			ensaio.JSON(w, 200, facematchJSON("aberta"))
		}
	}, nil, nil)
	_, err := c.cliente.Facematch().Verificar(context.Background(), VerificacaoFacematch{Documento: imagemTeste, Selfie: imagemTeste})
	e := erroPpid(t, err)
	igual(t, 409, e.Status, "status")
	igual(t, "OPERATION_NOT_OPEN", e.Code, "code")
}

func TestC11b_ImagemGrandeDemaisDaError413ComOCodeDoServidorSemRepetirOEnvio(t *testing.T) {
	c := montar(t, func(ch ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		if ch.Metodo == "POST" && ch.Caminho == "/v1/facematch" {
			ensaio.JSON(w, 201, operacaoFacematch)
			return
		}
		ensaio.Problema(w, 413, map[string]any{"code": "PAYLOAD_TOO_LARGE"}, nil)
	}, nil, nil)
	_, err := c.cliente.Facematch().Verificar(context.Background(), VerificacaoFacematch{Documento: imagemTeste, Selfie: imagemTeste})
	e := erroPpid(t, err)
	igual(t, 413, e.Status, "status")
	igual(t, "PAYLOAD_TOO_LARGE", e.Code, "code")
	igual(t, 1, len(c.srv.DoCaminho("POST", "/v1/facematch/fcm_x/imagens")), "envios")
}

func TestComLivenessSessionIDAbreComASessaoENaoMandaSelfie(t *testing.T) {
	c := montar(t, func(ch ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		switch {
		case ch.Metodo == "POST" && ch.Caminho == "/v1/facematch":
			ensaio.JSON(w, 201, operacaoFacematch)
		case ch.Metodo == "POST":
			ensaio.JSON(w, 202, map[string]any{})
		default:
			ensaio.JSON(w, 200, facematchJSON("concluida"))
		}
	}, nil, nil)
	if _, err := c.cliente.Facematch().Verificar(context.Background(), VerificacaoFacematch{Documento: imagemTeste, LivenessSessionID: "lvs_a"}); err != nil {
		t.Fatal(err)
	}
	jsonIgual(t, `{"livenessSessionId":"lvs_a"}`, c.srv.DoCaminho("POST", "/v1/facematch")[0].Corpo, "abertura")
	jsonIgual(t, fmt.Sprintf(`{"documento":%q}`, imagemTesteB64), c.srv.DoCaminho("POST", "/v1/facematch/fcm_x/imagens")[0].Corpo, "envio")
}

func TestImagemEmTextoQueNaoEBase64FalhaAntesDeQualquerChamada(t *testing.T) {
	for _, texto := range []string{"isto não é base64!", "", "data:image/jpeg;base64,", "a"} {
		_, err := ImagemDeBase64(texto)
		igual(t, "IMAGEM_INVALIDA", erroPpid(t, err).Code, "code de "+texto)
	}
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		ensaio.Problema(w, 500, nil, nil)
	}, nil, nil)
	ctx := context.Background()
	_, err := c.cliente.Facematch().Verificar(ctx, VerificacaoFacematch{})
	igual(t, "IMAGEM_INVALIDA", erroPpid(t, err).Code, "documento ausente")
	_, err = c.cliente.Facematch().Verificar(ctx, VerificacaoFacematch{Documento: imagemTeste, Selfie: []byte{}})
	igual(t, "IMAGEM_INVALIDA", erroPpid(t, err).Code, "selfie vazia")
	_, err = c.cliente.LivenessPassiva().Verificar(ctx, VerificacaoLivenessPassiva{})
	igual(t, "IMAGEM_INVALIDA", erroPpid(t, err).Code, "imagem ausente")
	igual(t, 0, len(c.srv.Chamadas()), "chamadas")
}

func TestDataURLEBase64URLSafeSemPreenchimentoSaoAceitos(t *testing.T) {
	for _, texto := range []string{
		"data:image/jpeg;base64," + imagemTesteB64,
		strings.TrimRight(base64.URLEncoding.EncodeToString(imagemTeste), "="),
		" " + imagemTesteB64[:4] + "\n" + imagemTesteB64[4:] + " ",
	} {
		bytesLidos, err := ImagemDeBase64(texto)
		if err != nil {
			t.Fatalf("%q: %v", texto, err)
		}
		if !bytes.Equal(imagemTeste, bytesLidos) {
			t.Fatalf("%q: bytes diferentes: %v", texto, bytesLidos)
		}
	}
	c := montar(t, func(ch ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		switch {
		case ch.Metodo == "POST" && ch.Caminho == "/v1/facematch":
			ensaio.JSON(w, 201, operacaoFacematch)
		case ch.Metodo == "POST":
			ensaio.JSON(w, 202, map[string]any{})
		default:
			ensaio.JSON(w, 200, facematchJSON("concluida"))
		}
	}, nil, nil)
	documento, err := ImagemDeBase64("data:image/jpeg;base64," + imagemTesteB64)
	if err != nil {
		t.Fatal(err)
	}
	if _, err := c.cliente.Facematch().Verificar(context.Background(), VerificacaoFacematch{Documento: documento, Selfie: imagemTeste}); err != nil {
		t.Fatal(err)
	}
	envio := corpoJSON(t, c.srv.DoCaminho("POST", "/v1/facematch/fcm_x/imagens")[0].Corpo).(map[string]any)
	igual(t, imagemTesteB64, envio["documento"].(string), "documento")
}

// ---------------------------------------------------------------- liveness passiva

func TestLivenessPassivaCriaEnviaAImagemComOUploadTokenEAguardaConcluida(t *testing.T) {
	c := montar(t, func(ch ensaio.Chamada, w http.ResponseWriter, _ *http.Request, n int) {
		switch {
		case ch.Metodo == "POST" && ch.Caminho == "/v1/liveness-passiva":
			ensaio.JSON(w, 201, operacaoPassiva)
		case ch.Metodo == "POST":
			ensaio.JSON(w, 200, map[string]any{"id": "lvp_x", "estado": "processando"})
		case n < 1:
			ensaio.JSON(w, 200, passivaJSON("processando", nil))
		default:
			r := passivaJSON("concluida", "aprovada")
			r["nota"] = "0.9100"
			ensaio.JSON(w, 200, r)
		}
	}, comRelogio(ensaio.NovoRelogioFalso()), nil)
	r, err := c.cliente.LivenessPassiva().Verificar(context.Background(), VerificacaoLivenessPassiva{Imagem: imagemTeste, Modo: ModoSincrono, CenarioSandbox: "aprovada"})
	if err != nil {
		t.Fatal(err)
	}
	igual(t, "concluida", r.GetEstado().String(), "estado")
	igual(t, "aprovada", r.GetDesfecho().String(), "desfecho")
	envio := c.srv.DoCaminho("POST", "/v1/liveness-passiva/lvp_x/imagem")[0]
	igual(t, "Bearer upl-passiva", envio.Cabecalhos.Get("Authorization"), "Authorization")
	jsonIgual(t, fmt.Sprintf(`{"imagem":%q,"modo":"sincrono"}`, imagemTesteB64), envio.Corpo, "corpo")
	igual(t, "aprovada", c.srv.DoCaminho("POST", "/v1/liveness-passiva")[0].Cabecalhos.Get("X-Sandbox-Scenario"), "cenário")
}

func TestLivenessPassivaModoInvalidoFalhaSemRede(t *testing.T) {
	c := montar(t, lista, nil, nil)
	_, err := c.cliente.LivenessPassiva().Verificar(context.Background(), VerificacaoLivenessPassiva{Imagem: imagemTeste, Modo: "lento"})
	igual(t, "MODO_INVALIDO", erroPpid(t, err).Code, "code")
	igual(t, 0, len(c.srv.Chamadas()), "chamadas")
}

func TestLivenessPassivaOEnvioDaImagemERepetidoPeloNucleoQuandoAConexaoCai(t *testing.T) {
	// Sem keep-alive: com conexão reaproveitada o net/http poderia reenviar sozinho e a contagem não provaria a
	// retentativa do SDK (lição da Task 5).
	c := montar(t, func(ch ensaio.Chamada, w http.ResponseWriter, _ *http.Request, n int) {
		switch {
		case ch.Metodo == "POST" && ch.Caminho == "/v1/liveness-passiva":
			ensaio.JSON(w, 201, operacaoPassiva)
		case ch.Metodo == "POST" && n == 0:
			ensaio.Derrubar(w)
		case ch.Metodo == "POST":
			ensaio.JSON(w, 202, map[string]any{})
		default:
			ensaio.JSON(w, 200, passivaJSON("concluida", "aprovada"))
		}
	}, func(o *Opcoes) {
		o.Relogio = ensaio.NovoRelogioFalso()
		o.HTTP = &http.Client{Transport: &http.Transport{DisableKeepAlives: true}}
	}, nil)
	if _, err := c.cliente.LivenessPassiva().Verificar(context.Background(), VerificacaoLivenessPassiva{Imagem: imagemTeste}); err != nil {
		t.Fatal(err)
	}
	igual(t, 2, len(c.srv.DoCaminho("POST", "/v1/liveness-passiva/lvp_x/imagem")), "envios")
}

// ---------------------------------------------------------------- liveness ativa

func TestC15_AbrirSessaoDevolveSoIDCaptureURLEExpiraEm(t *testing.T) {
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		ensaio.JSON(w, 201, map[string]any{"id": "lvs_x", "captureUrl": "https://captura.ppid.api.br/c#t=abc", "captureToken": "cap-segredo", "expiraEm": agoraISO})
	}, nil, nil)
	pular := true
	s, err := c.cliente.Liveness().AbrirSessao(context.Background(), NovaSessaoLiveness{ReturnURL: "https://cliente.exemplo/volta", PermitirPularCores: &pular, CenarioSandbox: "x"})
	if err != nil {
		t.Fatal(err)
	}
	igual(t, "lvs_x", s.ID, "id")
	igual(t, "https://captura.ppid.api.br/c#t=abc", s.CaptureURL, "captureUrl")
	igual(t, agoraISO, s.ExpiraEm.UTC().Format("2006-01-02T15:04:05.000Z"), "expiraEm")
	igual(t, 3, reflect.TypeOf(s).NumField(), "campos de SessaoLiveness")
	j, _ := json.Marshal(s)
	for _, texto := range []string{string(j), fmt.Sprintf("%+v", s), fmt.Sprintf("%#v", s)} {
		if strings.Contains(texto, "cap-segredo") {
			t.Fatalf("a sessão expõe o captureToken: %s", texto)
		}
	}
	jsonIgual(t, `{"id":"lvs_x","captureUrl":"https://captura.ppid.api.br/c#t=abc","expiraEm":"2026-12-02T12:00:00Z"}`, string(j), "JSON da sessão")
	jsonIgual(t, `{"returnUrl":"https://cliente.exemplo/volta","permitirPularCores":true}`, c.srv.DoCaminho("POST", "/v1/liveness/sessoes")[0].Corpo, "corpo")
	igual(t, "x", c.srv.DoCaminho("POST", "/v1/liveness/sessoes")[0].Cabecalhos.Get("X-Sandbox-Scenario"), "cenário")
}

func TestLivenessObterLeASessao(t *testing.T) {
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		ensaio.JSON(w, 200, sessaoJSON("criada"))
	}, nil, nil)
	s, err := c.cliente.Liveness().Obter(context.Background(), "lvs_x")
	if err != nil {
		t.Fatal(err)
	}
	igual(t, "criada", s.GetEstado().String(), "estado")
}

func TestC19_EstadoFinalExpiradaAntesDoPrazoVoltaNaHora(t *testing.T) {
	relogio := ensaio.NovoRelogioFalso()
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		ensaio.JSON(w, 200, sessaoJSON("expirada"))
	}, comRelogio(relogio), nil)
	s, err := c.cliente.Liveness().Aguardar(context.Background(), "lvs_x")
	if err != nil {
		t.Fatal(err)
	}
	igual(t, "expirada", s.GetEstado().String(), "estado")
	igual(t, 1, len(c.srv.DoCaminho("GET", "/v1/liveness/sessoes/lvs_x")), "leituras")
	esperas(t, relogio)
}

func TestLivenessEsperaEstadosNaoFinaisEOPrazoPadraoEExpiraEmMais30s(t *testing.T) {
	relogio := ensaio.NovoRelogioFalso()
	c := montar(t, func(ch ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		if ch.Metodo == "POST" {
			ensaio.JSON(w, 201, map[string]any{"id": "lvs_x", "captureUrl": "https://c/", "captureToken": "t",
				"expiraEm": relogio.Agora().Add(10 * time.Second).Format(time.RFC3339Nano)})
			return
		}
		ensaio.JSON(w, 200, sessaoJSON("em_captura"))
	}, comRelogio(relogio), nil)
	ctx := context.Background()
	if _, err := c.cliente.Liveness().AbrirSessao(ctx, NovaSessaoLiveness{}); err != nil {
		t.Fatal(err)
	}
	_, err := c.cliente.Liveness().Aguardar(ctx, "lvs_x")
	tempoEsgotado(t, err, "lvs_x")
	soma, _ := somaEsperas(relogio)
	igual(t, 40*time.Second, soma, "soma das esperas")
}

func TestLivenessSessaoDesconhecidaTemPrazoPadraoDe10Min(t *testing.T) {
	relogio := ensaio.NovoRelogioFalso()
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		ensaio.Responder(w, 200, sessaoJSON("em_captura"), map[string]string{"Retry-After": "60"}, "")
	}, comRelogio(relogio), nil)
	_, err := c.cliente.Liveness().Aguardar(context.Background(), "lvs_outra")
	tempoEsgotado(t, err, "lvs_outra")
	soma, _ := somaEsperas(relogio)
	igual(t, 10*time.Minute, soma, "soma das esperas")
}

// ---------------------------------------------------------------- liveness passiva pela página hospedada

var capturaPassivaAberta = map[string]any{"id": "lvp_x", "uploadToken": "u", "captureToken": "c",
	"captureUrl": "https://c/#t=c", "expiraEm": agoraISO}

func TestAbrirCapturaDevolveSoIDCaptureURLEExpiraEmEMandaReturnURLEEstiloID(t *testing.T) {
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		ensaio.JSON(w, 201, map[string]any{"id": "lvp_x", "uploadToken": "upl-segredo", "captureToken": "cap-segredo",
			"captureUrl": "https://acme.ppid.app.br/onboarding/liveness-passiva#t=cap-segredo", "expiraEm": agoraISO})
	}, nil, nil)
	a, err := c.cliente.LivenessPassiva().AbrirCaptura(context.Background(), NovaCapturaLivenessPassiva{
		ReturnURL: "https://cliente.exemplo/volta", EstiloID: "est_x", CenarioSandbox: "aprovada"})
	if err != nil {
		t.Fatal(err)
	}
	igual(t, "lvp_x", a.ID, "id")
	igual(t, "https://acme.ppid.app.br/onboarding/liveness-passiva#t=cap-segredo", a.CaptureURL, "captureUrl")
	igual(t, agoraISO, a.ExpiraEm.UTC().Format("2006-01-02T15:04:05.000Z"), "expiraEm")
	igual(t, 3, reflect.TypeOf(a).NumField(), "campos de CapturaLivenessPassiva")
	j, _ := json.Marshal(a)
	for _, texto := range []string{string(j), fmt.Sprintf("%+v", a), fmt.Sprintf("%#v", a)} {
		if strings.Contains(texto, "upl-segredo") {
			t.Fatalf("a captura expõe o uploadToken: %s", texto)
		}
	}
	jsonIgual(t, `{"id":"lvp_x","captureUrl":"https://acme.ppid.app.br/onboarding/liveness-passiva#t=cap-segredo","expiraEm":"2026-12-02T12:00:00Z"}`,
		string(j), "JSON da captura")
	pedido := c.srv.DoCaminho("POST", "/v1/liveness-passiva")[0]
	jsonIgual(t, `{"returnUrl":"https://cliente.exemplo/volta","estiloId":"est_x"}`, pedido.Corpo, "corpo")
	if !uuidV4.MatchString(pedido.Cabecalhos.Get("Idempotency-Key")) {
		t.Fatalf("Idempotency-Key: %q", pedido.Cabecalhos.Get("Idempotency-Key"))
	}
	igual(t, "aprovada", pedido.Cabecalhos.Get("X-Sandbox-Scenario"), "cenário")
}

func TestAbrirCapturaSemParametrosMandaCorpoVazio(t *testing.T) {
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		ensaio.JSON(w, 201, capturaPassivaAberta)
	}, nil, nil)
	if _, err := c.cliente.LivenessPassiva().AbrirCaptura(context.Background(), NovaCapturaLivenessPassiva{}); err != nil {
		t.Fatal(err)
	}
	jsonIgual(t, `{}`, c.srv.DoCaminho("POST", "/v1/liveness-passiva")[0].Corpo, "corpo")
}

func TestLivenessPassivaPrazoPadraoDeCapturaAbertaEExpiraEmMais30s(t *testing.T) {
	relogio := ensaio.NovoRelogioFalso()
	c := montar(t, func(ch ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		if ch.Metodo == "POST" {
			ensaio.JSON(w, 201, map[string]any{"id": "lvp_x", "uploadToken": "u", "captureToken": "c", "captureUrl": "https://c/#t=c",
				"expiraEm": relogio.Agora().Add(300 * time.Second).Format(time.RFC3339Nano)})
			return
		}
		ensaio.JSON(w, 200, passivaJSON("aguardando_envio", nil))
	}, comRelogio(relogio), nil)
	ctx := context.Background()
	if _, err := c.cliente.LivenessPassiva().AbrirCaptura(ctx, NovaCapturaLivenessPassiva{}); err != nil {
		t.Fatal(err)
	}
	_, err := c.cliente.LivenessPassiva().Aguardar(ctx, "lvp_x")
	tempoEsgotado(t, err, "lvp_x")
	soma, _ := somaEsperas(relogio)
	igual(t, 330*time.Second, soma, "soma das esperas")
}

func TestLivenessPassivaNaoAbertaPorEsteClienteTemPrazoPadraoDe60s(t *testing.T) {
	relogio := ensaio.NovoRelogioFalso()
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		ensaio.JSON(w, 200, passivaJSON("aguardando_envio", nil))
	}, comRelogio(relogio), nil)
	_, err := c.cliente.LivenessPassiva().Aguardar(context.Background(), "lvp_outra")
	tempoEsgotado(t, err, "lvp_outra")
	soma, _ := somaEsperas(relogio)
	igual(t, 60*time.Second, soma, "soma das esperas")
}

// ---------------------------------------------------------------- propagação ao KYC

var (
	problemaNaoPronta     = map[string]any{"code": "OPERATION_NOT_READY", "retryable": true}
	problemaNaoEncontrada = map[string]any{"code": "RESOURCE_NOT_FOUND", "retryable": false}
)

func TestEnvioDoFacematchCom409OperationNotReadyDuasVezesERepetidoComBackoffEConclui(t *testing.T) {
	relogio := ensaio.NovoRelogioFalso()
	c := montar(t, func(ch ensaio.Chamada, w http.ResponseWriter, _ *http.Request, n int) {
		switch {
		case ch.Metodo == "POST" && ch.Caminho == "/v1/facematch":
			ensaio.JSON(w, 201, operacaoFacematch)
		case ch.Metodo == "POST" && n < 2:
			ensaio.Problema(w, 409, problemaNaoPronta, nil)
		case ch.Metodo == "POST":
			ensaio.JSON(w, 202, map[string]any{})
		default:
			ensaio.JSON(w, 200, facematchJSON("concluida"))
		}
	}, comRelogio(relogio), nil)
	r, err := c.cliente.Facematch().Verificar(context.Background(), VerificacaoFacematch{Documento: imagemTeste, Selfie: imagemTeste})
	if err != nil {
		t.Fatal(err)
	}
	igual(t, "concluida", r.GetEstado().String(), "estado")
	envios := c.srv.DoCaminho("POST", "/v1/facematch/fcm_x/imagens")
	igual(t, 3, len(envios), "envios")
	for _, e := range envios {
		igual(t, envios[0].Corpo, e.Corpo, "corpo")
		igual(t, "Bearer upl-segredo-facematch", e.Cabecalhos.Get("Authorization"), "Authorization")
	}
	esperas(t, relogio, 250, 500)
}

func TestEnvioDaLivenessPassivaCom409OperationNotReadyDuasVezesERepetidoEConclui(t *testing.T) {
	relogio := ensaio.NovoRelogioFalso()
	c := montar(t, func(ch ensaio.Chamada, w http.ResponseWriter, _ *http.Request, n int) {
		switch {
		case ch.Metodo == "POST" && ch.Caminho == "/v1/liveness-passiva":
			ensaio.JSON(w, 201, operacaoPassiva)
		case ch.Metodo == "POST" && n < 2:
			ensaio.Problema(w, 409, problemaNaoPronta, nil)
		case ch.Metodo == "POST":
			ensaio.JSON(w, 202, map[string]any{})
		default:
			ensaio.JSON(w, 200, passivaJSON("concluida", "aprovada"))
		}
	}, comRelogio(relogio), nil)
	if _, err := c.cliente.LivenessPassiva().Verificar(context.Background(), VerificacaoLivenessPassiva{Imagem: imagemTeste}); err != nil {
		t.Fatal(err)
	}
	igual(t, 3, len(c.srv.DoCaminho("POST", "/v1/liveness-passiva/lvp_x/imagem")), "envios")
	esperas(t, relogio, 250, 500)
}

func TestOperationNotReadyAteOPrazoDesisteNoPrazoComO409(t *testing.T) {
	relogio := ensaio.NovoRelogioFalso()
	c := montar(t, func(ch ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		if ch.Metodo == "POST" && ch.Caminho == "/v1/facematch" {
			ensaio.JSON(w, 201, operacaoFacematch)
			return
		}
		ensaio.Problema(w, 409, problemaNaoPronta, nil)
	}, comRelogio(relogio), nil)
	_, err := c.cliente.Facematch().Verificar(context.Background(), VerificacaoFacematch{Documento: imagemTeste, Selfie: imagemTeste, Prazo: 3 * time.Second})
	e := erroPpid(t, err)
	igual(t, 409, e.Status, "status")
	igual(t, "OPERATION_NOT_READY", e.Code, "code")
	// 250 + 500 + 1000 + 1250 (o que sobra do prazo); a última tentativa é no prazo.
	esperas(t, relogio, 250, 500, 1000, 1250)
	igual(t, 5, len(c.srv.DoCaminho("POST", "/v1/facematch/fcm_x/imagens")), "envios")
}

func TestOperationNotReadySemPrazoInformadoDesisteEm15s(t *testing.T) {
	relogio := ensaio.NovoRelogioFalso()
	c := montar(t, func(ch ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		if ch.Metodo == "POST" && ch.Caminho == "/v1/liveness-passiva" {
			ensaio.JSON(w, 201, operacaoPassiva)
			return
		}
		ensaio.Problema(w, 409, problemaNaoPronta, nil)
	}, comRelogio(relogio), nil)
	_, err := c.cliente.LivenessPassiva().Verificar(context.Background(), VerificacaoLivenessPassiva{Imagem: imagemTeste})
	igual(t, "OPERATION_NOT_READY", erroPpid(t, err).Code, "code")
	soma, maior := somaEsperas(relogio)
	igual(t, 15*time.Second, soma, "soma das esperas")
	igual(t, 2*time.Second, maior, "maior espera")
}

func TestCancelamentoInterrompeAEsperaPelaPropagacao(t *testing.T) {
	ctx, cancelar := context.WithCancel(context.Background())
	defer cancelar()
	c := montar(t, func(ch ensaio.Chamada, w http.ResponseWriter, _ *http.Request, n int) {
		if ch.Metodo == "POST" && ch.Caminho == "/v1/facematch" {
			ensaio.JSON(w, 201, operacaoFacematch)
			return
		}
		if n == 1 {
			cancelar()
		}
		ensaio.Problema(w, 409, problemaNaoPronta, nil)
	}, comRelogio(ensaio.NovoRelogioFalso()), nil)
	_, err := c.cliente.Facematch().Verificar(ctx, VerificacaoFacematch{Documento: imagemTeste, Selfie: imagemTeste})
	if !errors.Is(err, context.Canceled) {
		t.Fatalf("esperado context.Canceled, veio %T: %v", err, err)
	}
	igual(t, 2, len(c.srv.DoCaminho("POST", "/v1/facematch/fcm_x/imagens")), "envios")
}

func TestConflito409ComOutroCodeNaoERepetido(t *testing.T) {
	relogio := ensaio.NovoRelogioFalso()
	c := montar(t, func(ch ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		if ch.Metodo == "POST" && ch.Caminho == "/v1/facematch" {
			ensaio.JSON(w, 201, operacaoFacematch)
			return
		}
		ensaio.Problema(w, 409, map[string]any{"code": "OPERATION_NOT_OPEN"}, nil)
	}, comRelogio(relogio), nil)
	_, err := c.cliente.Facematch().Verificar(context.Background(), VerificacaoFacematch{Documento: imagemTeste, Selfie: imagemTeste})
	igual(t, "OPERATION_NOT_OPEN", erroPpid(t, err).Code, "code")
	igual(t, 1, len(c.srv.DoCaminho("POST", "/v1/facematch/fcm_x/imagens")), "envios")
	esperas(t, relogio)
}

func TestObterLogoDepoisDeAbrirASessaoRepeteO404ELeASessao(t *testing.T) {
	relogio := ensaio.NovoRelogioFalso()
	c := montar(t, func(ch ensaio.Chamada, w http.ResponseWriter, _ *http.Request, n int) {
		switch {
		case ch.Metodo == "POST":
			ensaio.JSON(w, 201, sessaoAberta)
		case n < 1:
			ensaio.Problema(w, 404, problemaNaoEncontrada, nil)
		default:
			ensaio.JSON(w, 200, sessaoJSON("criada"))
		}
	}, comRelogio(relogio), nil)
	ctx := context.Background()
	aberta, err := c.cliente.Liveness().AbrirSessao(ctx, NovaSessaoLiveness{})
	if err != nil {
		t.Fatal(err)
	}
	s, err := c.cliente.Liveness().Obter(ctx, aberta.ID)
	if err != nil {
		t.Fatal(err)
	}
	igual(t, "criada", s.GetEstado().String(), "estado")
	igual(t, 2, len(c.srv.DoCaminho("GET", "/v1/liveness/sessoes/lvs_x")), "leituras")
	esperas(t, relogio, 250)
}

func TestObterLogoDepoisDeAbrirACapturaPassivaRepeteO404(t *testing.T) {
	relogio := ensaio.NovoRelogioFalso()
	c := montar(t, func(ch ensaio.Chamada, w http.ResponseWriter, _ *http.Request, n int) {
		switch {
		case ch.Metodo == "POST":
			ensaio.JSON(w, 201, capturaPassivaAberta)
		case n < 1:
			ensaio.Problema(w, 404, problemaNaoEncontrada, nil)
		default:
			ensaio.JSON(w, 200, passivaJSON("aguardando_envio", nil))
		}
	}, comRelogio(relogio), nil)
	ctx := context.Background()
	aberta, err := c.cliente.LivenessPassiva().AbrirCaptura(ctx, NovaCapturaLivenessPassiva{})
	if err != nil {
		t.Fatal(err)
	}
	r, err := c.cliente.LivenessPassiva().Obter(ctx, aberta.ID)
	if err != nil {
		t.Fatal(err)
	}
	igual(t, "aguardando_envio", r.GetEstado().String(), "estado")
	igual(t, 2, len(c.srv.DoCaminho("GET", "/v1/liveness-passiva/lvp_x")), "leituras")
	esperas(t, relogio, 250)
}

func TestAguardarLogoDepoisDeCriarRepeteO404Facematch(t *testing.T) {
	relogio := ensaio.NovoRelogioFalso()
	c := montar(t, func(ch ensaio.Chamada, w http.ResponseWriter, _ *http.Request, n int) {
		switch {
		case ch.Metodo == "POST" && ch.Caminho == "/v1/facematch":
			ensaio.JSON(w, 201, operacaoFacematch)
		case ch.Metodo == "POST":
			ensaio.JSON(w, 202, map[string]any{})
		case n < 2:
			ensaio.Problema(w, 404, problemaNaoEncontrada, nil)
		default:
			ensaio.JSON(w, 200, facematchJSON("concluida"))
		}
	}, comRelogio(relogio), nil)
	r, err := c.cliente.Facematch().Verificar(context.Background(), VerificacaoFacematch{Documento: imagemTeste, Selfie: imagemTeste})
	if err != nil {
		t.Fatal(err)
	}
	igual(t, "concluida", r.GetEstado().String(), "estado")
	igual(t, 3, len(c.srv.DoCaminho("GET", "/v1/facematch/fcm_x")), "leituras")
	esperas(t, relogio, 250, 500)
}

func TestPrazoMaiorQue15sAEsperaPelaChegadaNoEnvioAindaParaEm15s(t *testing.T) {
	relogio := ensaio.NovoRelogioFalso()
	c := montar(t, func(ch ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		if ch.Metodo == "POST" && ch.Caminho == "/v1/facematch" {
			ensaio.JSON(w, 201, operacaoFacematch)
			return
		}
		ensaio.Problema(w, 409, problemaNaoPronta, nil)
	}, comRelogio(relogio), nil)
	_, err := c.cliente.Facematch().Verificar(context.Background(), VerificacaoFacematch{Documento: imagemTeste, Selfie: imagemTeste, Prazo: 120 * time.Second})
	igual(t, "OPERATION_NOT_READY", erroPpid(t, err).Code, "code")
	soma, _ := somaEsperas(relogio)
	igual(t, 15*time.Second, soma, "soma das esperas")
}

func TestC14_ComNotReady409DepoisRespostaPerdidaDepoisOReenvioUnicoEAceito(t *testing.T) {
	relogio := ensaio.NovoRelogioFalso()
	c := montar(t, func(ch ensaio.Chamada, w http.ResponseWriter, _ *http.Request, n int) {
		switch {
		case ch.Metodo == "POST" && ch.Caminho == "/v1/facematch":
			ensaio.JSON(w, 201, operacaoFacematch)
		case ch.Metodo == "POST" && n == 0:
			ensaio.Problema(w, 409, problemaNaoPronta, nil)
		case ch.Metodo == "POST" && n == 1:
			ensaio.Derrubar(w)
		case ch.Metodo == "POST":
			ensaio.JSON(w, 202, map[string]any{})
		default:
			ensaio.JSON(w, 200, facematchJSON("concluida"))
		}
	}, comRelogio(relogio), nil)
	r, err := c.cliente.Facematch().Verificar(context.Background(), VerificacaoFacematch{Documento: imagemTeste, Selfie: imagemTeste})
	if err != nil {
		t.Fatal(err)
	}
	igual(t, "concluida", r.GetEstado().String(), "estado")
	igual(t, 3, len(c.srv.DoCaminho("POST", "/v1/facematch/fcm_x/imagens")), "envios")
	esperas(t, relogio, 250)
}

func TestConflito404ComOutroCodeNumIDRecemCriadoNaoETolerado(t *testing.T) {
	relogio := ensaio.NovoRelogioFalso()
	c := montar(t, func(ch ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		if ch.Metodo == "POST" {
			ensaio.JSON(w, 201, sessaoAberta)
			return
		}
		ensaio.Problema(w, 404, map[string]any{"code": "NOT_FOUND"}, nil)
	}, comRelogio(relogio), nil)
	ctx := context.Background()
	if _, err := c.cliente.Liveness().AbrirSessao(ctx, NovaSessaoLiveness{}); err != nil {
		t.Fatal(err)
	}
	_, err := c.cliente.Liveness().Obter(ctx, "lvs_x")
	igual(t, "NOT_FOUND", erroPpid(t, err).Code, "code")
	igual(t, 1, len(c.srv.DoCaminho("GET", "/v1/liveness/sessoes/lvs_x")), "leituras")
	esperas(t, relogio)
}

func TestCancelamentoDuranteAEsperaDo404NoObter(t *testing.T) {
	ctx, cancelar := context.WithCancel(context.Background())
	defer cancelar()
	c := montar(t, func(ch ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		if ch.Metodo == "POST" {
			ensaio.JSON(w, 201, sessaoAberta)
			return
		}
		cancelar()
		ensaio.Problema(w, 404, problemaNaoEncontrada, nil)
	}, comRelogio(ensaio.NovoRelogioFalso()), nil)
	if _, err := c.cliente.Liveness().AbrirSessao(context.Background(), NovaSessaoLiveness{}); err != nil {
		t.Fatal(err)
	}
	_, err := c.cliente.Liveness().Obter(ctx, "lvs_x")
	if !errors.Is(err, context.Canceled) {
		t.Fatalf("esperado context.Canceled, veio %T: %v", err, err)
	}
	igual(t, 1, len(c.srv.DoCaminho("GET", "/v1/liveness/sessoes/lvs_x")), "leituras")
}

func TestCancelamentoDuranteAEsperaDo404NoAguardar(t *testing.T) {
	ctx, cancelar := context.WithCancel(context.Background())
	defer cancelar()
	c := montar(t, func(ch ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		if ch.Metodo == "POST" {
			ensaio.JSON(w, 201, sessaoAberta)
			return
		}
		cancelar()
		ensaio.Problema(w, 404, problemaNaoEncontrada, nil)
	}, comRelogio(ensaio.NovoRelogioFalso()), nil)
	if _, err := c.cliente.Liveness().AbrirSessao(context.Background(), NovaSessaoLiveness{}); err != nil {
		t.Fatal(err)
	}
	_, err := c.cliente.Liveness().Aguardar(ctx, "lvs_x")
	if !errors.Is(err, context.Canceled) {
		t.Fatalf("esperado context.Canceled, veio %T: %v", err, err)
	}
	igual(t, 1, len(c.srv.DoCaminho("GET", "/v1/liveness/sessoes/lvs_x")), "leituras")
}

func TestAguardarComPrazoMenorQueAJanela404AteOPrazoDaTempoEsgotado(t *testing.T) {
	relogio := ensaio.NovoRelogioFalso()
	c := montar(t, func(ch ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		if ch.Metodo == "POST" {
			ensaio.JSON(w, 201, sessaoAberta)
			return
		}
		ensaio.Problema(w, 404, problemaNaoEncontrada, nil)
	}, comRelogio(relogio), nil)
	ctx := context.Background()
	if _, err := c.cliente.Liveness().AbrirSessao(ctx, NovaSessaoLiveness{}); err != nil {
		t.Fatal(err)
	}
	_, err := c.cliente.Liveness().Aguardar(ctx, "lvs_x", Prazo(time.Second))
	tempoEsgotado(t, err, "lvs_x")
	esperas(t, relogio, 250, 500, 250)
	igual(t, 4, len(c.srv.DoCaminho("GET", "/v1/liveness/sessoes/lvs_x")), "leituras")
}

func TestORegistroDeIDsCriadosEPodado(t *testing.T) {
	relogio := ensaio.NovoRelogioFalso()
	recentes := novosIDsRecentes(relogio)
	for i := range 100 {
		recentes.registrar(fmt.Sprintf("op_%d", i))
	}
	igual(t, 100, recentes.tamanho(), "tamanho")
	relogio.Avancar(14999 * time.Millisecond)
	recentes.registrar("op_novo")
	igual(t, 101, recentes.tamanho(), "tamanho")
	relogio.Avancar(time.Millisecond)
	recentes.registrar("op_mais_novo")
	igual(t, 2, recentes.tamanho(), "tamanho")
	if _, ok := recentes.limite("op_0"); ok {
		t.Fatal("op_0 deveria ter saído do registro")
	}
	limite, ok := recentes.limite("op_novo")
	if !ok || !limite.Equal(relogio.Agora().Add(-time.Millisecond).Add(15*time.Second)) {
		t.Fatalf("limite de op_novo: %v %v", limite, ok)
	}
}

func TestObterDeIDDesconhecidoDa404NaHoraSemRepetir(t *testing.T) {
	relogio := ensaio.NovoRelogioFalso()
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		ensaio.Problema(w, 404, problemaNaoEncontrada, nil)
	}, comRelogio(relogio), nil)
	ctx := context.Background()
	_, err := c.cliente.Liveness().Obter(ctx, "lvs_outro")
	igual(t, 404, erroPpid(t, err).Status, "liveness")
	_, err = c.cliente.Facematch().Obter(ctx, "fcm_outro")
	igual(t, 404, erroPpid(t, err).Status, "facematch")
	_, err = c.cliente.LivenessPassiva().Obter(ctx, "lvp_outro")
	igual(t, 404, erroPpid(t, err).Status, "liveness passiva")
	_, err = c.cliente.Facematch().Aguardar(ctx, "fcm_outro")
	igual(t, 404, erroPpid(t, err).Status, "aguardar")
	gets := 0
	for _, ch := range c.srv.Chamadas() {
		if ch.Metodo == "GET" {
			gets++
		}
	}
	igual(t, 4, gets, "leituras")
	esperas(t, relogio)
}

func TestConflito404QuePassaDaJanelaDe15sSobe(t *testing.T) {
	relogio := ensaio.NovoRelogioFalso()
	c := montar(t, func(ch ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		if ch.Metodo == "POST" {
			ensaio.JSON(w, 201, sessaoAberta)
			return
		}
		ensaio.Problema(w, 404, problemaNaoEncontrada, nil)
	}, comRelogio(relogio), nil)
	ctx := context.Background()
	if _, err := c.cliente.Liveness().AbrirSessao(ctx, NovaSessaoLiveness{}); err != nil {
		t.Fatal(err)
	}
	_, err := c.cliente.Liveness().Obter(ctx, "lvs_x")
	igual(t, 404, erroPpid(t, err).Status, "status")
	soma, _ := somaEsperas(relogio)
	igual(t, 15*time.Second, soma, "soma das esperas")
	// Janela vencida: a próxima leitura do mesmo id não espera mais.
	quantas := len(c.srv.DoCaminho("GET", "/v1/liveness/sessoes/lvs_x"))
	_, err = c.cliente.Liveness().Aguardar(ctx, "lvs_x")
	igual(t, 404, erroPpid(t, err).Status, "status depois")
	igual(t, quantas+1, len(c.srv.DoCaminho("GET", "/v1/liveness/sessoes/lvs_x")), "leituras")
	soma, _ = somaEsperas(relogio)
	igual(t, 15*time.Second, soma, "soma das esperas depois")
}

// ---------------------------------------------------------------- Error.Erros pela fachada

func TestErrosPorCampoPelaFachada(t *testing.T) {
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		ensaio.Problema(w, 400, map[string]any{"code": "VALIDATION_FAILED", "correlationId": "cor-1", "errors": []any{
			map[string]any{"pointer": "/inputs/cnpj", "code": "INVALID_FORMAT", "detail": "Use só dígitos.", "value": "nao-deve-aparecer"},
			map[string]any{"pointer": "/productId", "code": "REQUIRED"},
		}}, nil)
	}, nil, nil)
	_, err := c.cliente.Dossies().Criar(context.Background(), NovoDossie{ProdutoID: "prd_x", Entradas: map[string]any{"cnpj": "12.345"}})
	e := erroPpid(t, err)
	igual(t, 400, e.Status, "status")
	esperado := []ErroCampo{{Pointer: "/inputs/cnpj", Code: "INVALID_FORMAT", Detail: "Use só dígitos."}, {Pointer: "/productId", Code: "REQUIRED"}}
	if !reflect.DeepEqual(esperado, e.Erros) {
		t.Fatalf("erros: %+v", e.Erros)
	}
	if j, _ := json.Marshal(e); strings.Contains(string(j), "nao-deve-aparecer") {
		t.Fatalf("o erro expõe o valor: %s", j)
	}
}

func TestSemErrorsNoCorpoErrosEVazio(t *testing.T) {
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		ensaio.Problema(w, 404, map[string]any{"code": "NOT_FOUND"}, nil)
	}, nil, nil)
	_, err := c.cliente.Dossies().Obter(context.Background(), "dos_a")
	igual(t, 0, len(erroPpid(t, err).Erros), "erros")
}

// ---------------------------------------------------------------- PDF

var pdfTeste = append(append([]byte("%PDF-1.7\n"), bytes.Repeat([]byte{7}, 200_000)...), []byte("\n%%EOF")...)

func lerPDF(t *testing.T, corpo io.ReadCloser, err error) []byte {
	t.Helper()
	if err != nil {
		t.Fatal(err)
	}
	defer corpo.Close()
	b, err := io.ReadAll(corpo)
	if err != nil {
		t.Fatal(err)
	}
	return b
}

func TestC17_RelatorioPDFDevolveUmStreamComOsMesmosBytesServidos(t *testing.T) {
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		ensaio.Responder(w, 200, pdfTeste, nil, "application/pdf")
	}, nil, nil)
	ctx := context.Background()
	corpo, err := c.cliente.Facematch().RelatorioPDF(ctx, "fcm_x")
	if !bytes.Equal(pdfTeste, lerPDF(t, corpo, err)) {
		t.Fatal("bytes do PDF do FaceMatch diferentes")
	}
	corpo, err = c.cliente.Liveness().RelatorioPDF(ctx, "lvs_x")
	if !bytes.Equal(pdfTeste, lerPDF(t, corpo, err)) {
		t.Fatal("bytes do PDF da liveness diferentes")
	}
	pedido := c.srv.DoCaminho("GET", "/v1/facematch/fcm_x/relatorio.pdf")
	igual(t, 1, len(pedido), "pedidos")
	igual(t, "Bearer tok-1", pedido[0].Cabecalhos.Get("Authorization"), "Authorization")
	igual(t, "application/pdf", pedido[0].Cabecalhos.Get("Accept"), "Accept")
	igual(t, 1, len(c.srv.DoCaminho("GET", "/v1/liveness/sessoes/lvs_x/relatorio.pdf")), "pedidos da liveness")
}

func TestC17_OTimeoutNaoAbortaALeituraDoCorpoDepoisDosCabecalhos(t *testing.T) {
	var c cenario
	c = montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, r *http.Request, _ int) {
		w.Header().Set("Content-Type", "application/pdf")
		w.WriteHeader(200)
		_, _ = w.Write(pdfTeste[:1000])
		w.(http.Flusher).Flush()
		c.srv.Esperar(r, 700*time.Millisecond)
		_, _ = w.Write(pdfTeste[1000:])
	}, func(o *Opcoes) { o.Timeout = 250 * time.Millisecond }, nil)
	corpo, err := c.cliente.Facematch().RelatorioPDF(context.Background(), "fcm_x")
	if !bytes.Equal(pdfTeste, lerPDF(t, corpo, err)) {
		t.Fatal("bytes do PDF diferentes")
	}
}

func TestErroNaBuscaDoPDFViraError(t *testing.T) {
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		ensaio.Problema(w, 404, map[string]any{"code": "NOT_FOUND"}, nil)
	}, nil, nil)
	_, err := c.cliente.Facematch().RelatorioPDF(context.Background(), "fcm_x")
	e := erroPpid(t, err)
	igual(t, 404, e.Status, "status")
	igual(t, "NOT_FOUND", e.Code, "code")
}

func TestPDFComRespostaForaDe2xxEErro(t *testing.T) {
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		// 304 não é seguido pelo net/http e não é erro HTTP (< 400): sem PDF, a fachada devolve *Error.
		w.WriteHeader(304)
	}, nil, nil)
	_, err := c.cliente.Liveness().RelatorioPDF(context.Background(), "lvs_x")
	e := erroPpid(t, err)
	igual(t, 304, e.Status, "status")
	igual(t, "RESPOSTA_INVALIDA", e.Code, "code")
}

// ---------------------------------------------------------------- segredos

func TestAsFachadasNaoExpoemChaveNemTokenAoFormatarOuSerializar(t *testing.T) {
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		ensaio.JSON(w, 200, dossieJSON("settled", "complete", ""))
	}, nil, nil)
	if _, err := c.cliente.Dossies().Obter(context.Background(), "dos_a"); err != nil {
		t.Fatal(err)
	}
	var saidas []string
	for _, v := range []any{c.cliente, c.cliente.Dossies(), c.cliente.Facematch(), c.cliente.LivenessPassiva(), c.cliente.Liveness()} {
		for _, verbo := range []string{"%v", "%+v", "%#v", "%s"} {
			saidas = append(saidas, fmt.Sprintf(verbo, v))
		}
		j, _ := json.Marshal(v)
		saidas = append(saidas, string(j))
	}
	for _, saida := range saidas {
		for _, segredo := range []string{c.chave.Chave, c.chave.Segredo, "tok-1"} {
			if strings.Contains(saida, segredo) {
				t.Fatalf("a saída contém um segredo: %s", saida)
			}
		}
	}
}

func TestAsFachadasSaoAsMesmasEmCadaChamada(t *testing.T) {
	c := montar(t, lista, nil, nil)
	if c.cliente.Dossies() != c.cliente.Dossies() || c.cliente.Facematch() != c.cliente.Facematch() ||
		c.cliente.LivenessPassiva() != c.cliente.LivenessPassiva() || c.cliente.Liveness() != c.cliente.Liveness() {
		t.Fatal("as fachadas devem ser criadas uma vez (o registro de ids recentes vive nelas)")
	}
}
