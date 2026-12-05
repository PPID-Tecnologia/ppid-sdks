package ppid

import (
	"bytes"
	"context"
	"encoding/base64"
	"encoding/json"
	"errors"
	"fmt"
	"io"
	"log/slog"
	"net/http"
	"regexp"
	"strings"
	"sync"
	"sync/atomic"
	"testing"
	"time"

	"github.com/PPID-Tecnologia/ppid-sdks/go/gerado/models"
	v1 "github.com/PPID-Tecnologia/ppid-sdks/go/gerado/v1"
	"github.com/PPID-Tecnologia/ppid-sdks/go/internal/ensaio"
	abs "github.com/microsoft/kiota-abstractions-go"
)

type cenario struct {
	srv     *ensaio.Servidor
	chave   ensaio.ChaveDeTeste
	cliente *Cliente
}

func (c cenario) trocas() int { return len(c.srv.DoCaminho("POST", ensaio.CaminhoToken)) }

func (c cenario) listar(ctx context.Context) error {
	_, err := c.cliente.API().V1().Dossies().Get(ctx, nil)
	return err
}

func tokenPadrao(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, n int) {
	ensaio.TokenOk(w, n+1, 60)
}

func lista(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
	ensaio.JSON(w, 200, map[string]any{"itens": []any{}})
}

// montar sobe o servidor de ensaio (rota de token embutida) e um cliente apontado para ele.
func montar(t *testing.T, api ensaio.Manipulador, ajustar func(*Opcoes), token ensaio.Manipulador) cenario {
	t.Helper()
	if token == nil {
		token = tokenPadrao
	}
	srv := ensaio.Iniciar(t, func(c ensaio.Chamada, w http.ResponseWriter, r *http.Request, n int) {
		if c.Caminho == ensaio.CaminhoToken {
			token(c, w, r, n)
			return
		}
		api(c, w, r, n)
	})
	chave := ensaio.GerarChave("sandbox")
	opcoes := Opcoes{Chave: chave.Chave, URLBase: srv.URL}
	if ajustar != nil {
		ajustar(&opcoes)
	}
	cliente, err := Novo(opcoes)
	if err != nil {
		t.Fatalf("Novo: %v", err)
	}
	return cenario{srv: srv, chave: chave, cliente: cliente}
}

// falha exige que err seja (ou embrulhe) um *Error e o devolve.
func falha(t *testing.T, err error) *Error {
	t.Helper()
	if err == nil {
		t.Fatal("era esperado um erro")
	}
	var e *Error
	if !errors.As(err, &e) {
		t.Fatalf("era esperado *ppid.Error, veio %T: %v", err, err)
	}
	return e
}

func igual[T comparable](t *testing.T, esperado, obtido T, o string) {
	t.Helper()
	if esperado != obtido {
		t.Fatalf("%s: esperado %v, obtido %v", o, esperado, obtido)
	}
}

func novoDossie() models.AdmitDossierDtoable {
	d := models.NewAdmitDossierDto()
	p := "prd_1"
	d.SetProductId(&p)
	d.SetInputs(models.NewAdmitDossierDto_inputs())
	return d
}

func imagens() models.FacematchImagesDtoable {
	i := models.NewFacematchImagesDto()
	i.SetDocumento([]byte{1, 2, 3})
	return i
}

func TestC01_TrocaChavePorTokenESegueComBearer(t *testing.T) {
	c := montar(t, lista, nil, nil)
	if err := c.listar(context.Background()); err != nil {
		t.Fatal(err)
	}
	trocas := c.srv.DoCaminho("POST", ensaio.CaminhoToken)
	igual(t, 1, len(trocas), "trocas")
	basic := "Basic " + base64.StdEncoding.EncodeToString([]byte(c.chave.ClientID+":"+c.chave.Chave))
	igual(t, basic, trocas[0].Cabecalhos.Get("Authorization"), "Authorization da troca")
	igual(t, "grant_type=client_credentials", trocas[0].Corpo, "corpo da troca")
	if !strings.Contains(trocas[0].Cabecalhos.Get("Content-Type"), "application/x-www-form-urlencoded") {
		t.Fatalf("Content-Type da troca: %q", trocas[0].Cabecalhos.Get("Content-Type"))
	}
	chamadas := c.srv.DoCaminho("GET", "/v1/dossies")
	igual(t, 1, len(chamadas), "chamadas")
	igual(t, "Bearer tok-1", chamadas[0].Cabecalhos.Get("Authorization"), "Authorization da chamada")
}

func TestC02_DuasChamadasDentroDaValidadeFazemUmaTroca(t *testing.T) {
	c := montar(t, lista, nil, nil)
	for range 2 {
		if err := c.listar(context.Background()); err != nil {
			t.Fatal(err)
		}
	}
	igual(t, 1, c.trocas(), "trocas")
}

func TestC03_TokenDe60sERenovadoQuandoFaltam9s(t *testing.T) {
	relogio := ensaio.NovoRelogioFalso()
	c := montar(t, lista, func(o *Opcoes) { o.Relogio = relogio }, nil)
	ctx := context.Background()
	if err := c.listar(ctx); err != nil {
		t.Fatal(err)
	}
	relogio.Avancar(49 * time.Second)
	if err := c.listar(ctx); err != nil {
		t.Fatal(err)
	}
	igual(t, 1, c.trocas(), "trocas com 49 s")
	relogio.Avancar(2 * time.Second) // 51 s no total
	if err := c.listar(ctx); err != nil {
		t.Fatal(err)
	}
	igual(t, 2, c.trocas(), "trocas com 51 s")
	igual(t, "Bearer tok-2", c.srv.DoCaminho("GET", "/v1/dossies")[2].Cabecalhos.Get("Authorization"), "token renovado")
}

func TestC04_UmaTrocaComChamadasConcorrentes(t *testing.T) {
	var c cenario
	c = montar(t, lista, nil, func(_ ensaio.Chamada, w http.ResponseWriter, r *http.Request, n int) {
		c.srv.Esperar(r, 80*time.Millisecond)
		ensaio.TokenOk(w, n+1, 60)
	})
	var wg sync.WaitGroup
	erros := make(chan error, 10)
	for range 10 {
		wg.Go(func() { erros <- c.listar(context.Background()) })
	}
	wg.Wait()
	close(erros)
	for err := range erros {
		if err != nil {
			t.Fatal(err)
		}
	}
	igual(t, 1, c.trocas(), "trocas")
	igual(t, 10, len(c.srv.DoCaminho("GET", "/v1/dossies")), "chamadas")
}

func TestC04_LiderCanceladoNaoDerrubaOsSeguidores(t *testing.T) {
	var c cenario
	c = montar(t, lista, nil, func(_ ensaio.Chamada, w http.ResponseWriter, r *http.Request, n int) {
		if n == 0 {
			c.srv.Esperar(r, 400*time.Millisecond)
		}
		ensaio.TokenOk(w, n+1, 60)
	})
	ctx, cancelar := context.WithTimeout(context.Background(), 100*time.Millisecond)
	defer cancelar()
	lider := make(chan error, 1)
	go func() { lider <- c.listar(ctx) }()
	time.Sleep(30 * time.Millisecond)
	seguidor := make(chan error, 1)
	go func() { seguidor <- c.listar(context.Background()) }()
	if err := <-lider; !errors.Is(err, context.DeadlineExceeded) {
		t.Fatalf("líder: esperado context.DeadlineExceeded, veio %v", err)
	}
	select {
	case err := <-seguidor:
		if err != nil {
			t.Fatal(err)
		}
	case <-time.After(10 * time.Second):
		t.Fatal("o seguidor não terminou")
	}
	igual(t, 1, len(c.srv.DoCaminho("GET", "/v1/dossies")), "chamadas")
}

func TestC05_401InvalidaOTokenTrocaDeNovoERepeteUmaVez(t *testing.T) {
	c := montar(t, func(ch ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		if ch.Cabecalhos.Get("Authorization") == "Bearer tok-1" {
			ensaio.Problema(w, 401, map[string]any{"code": "UNAUTHORIZED"}, nil)
			return
		}
		ensaio.JSON(w, 200, map[string]any{"itens": []any{}})
	}, nil, nil)
	if err := c.listar(context.Background()); err != nil {
		t.Fatal(err)
	}
	igual(t, 2, c.trocas(), "trocas")
	chamadas := c.srv.DoCaminho("GET", "/v1/dossies")
	igual(t, 2, len(chamadas), "chamadas")
	igual(t, "Bearer tok-1", chamadas[0].Cabecalhos.Get("Authorization"), "1ª")
	igual(t, "Bearer tok-2", chamadas[1].Cabecalhos.Get("Authorization"), "2ª")
}

func TestC05_Segundo401ViraError401(t *testing.T) {
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		ensaio.Problema(w, 401, map[string]any{"code": "UNAUTHORIZED"}, nil)
	}, nil, nil)
	erro := falha(t, c.listar(context.Background()))
	igual(t, 401, erro.Status, "status")
	igual(t, 2, c.trocas(), "trocas")
	igual(t, 2, len(c.srv.DoCaminho("GET", "/v1/dossies")), "chamadas")
}

func TestC06_TrocaCom401InvalidClientNaoRepete(t *testing.T) {
	c := montar(t, lista, nil, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		ensaio.Problema(w, 401, map[string]any{"code": "invalid_client"}, nil)
	})
	erro := falha(t, c.listar(context.Background()))
	igual(t, 401, erro.Status, "status")
	igual(t, "invalid_client", erro.Code, "code")
	igual(t, 1, c.trocas(), "trocas")
	igual(t, 0, len(c.srv.DoCaminho("GET", "/v1/dossies")), "chamadas")
}

func TestTrocaComExpiresInNegativoViraRespostaInvalida(t *testing.T) {
	c := montar(t, lista, nil, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		ensaio.JSON(w, 200, map[string]any{"access_token": "tok-1", "expires_in": -5})
	})
	erro := falha(t, c.listar(context.Background()))
	igual(t, "RESPOSTA_INVALIDA", erro.Code, "code")
	igual(t, 200, erro.Status, "status")
	igual(t, 0, len(c.srv.DoCaminho("GET", "/v1/dossies")), "chamadas")
}

func TestC06_TrocaCom403EnvironmentNotAllowedNaoRepete(t *testing.T) {
	c := montar(t, lista, nil, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		ensaio.Problema(w, 403, map[string]any{"code": "ENVIRONMENT_NOT_ALLOWED"}, nil)
	})
	erro := falha(t, c.listar(context.Background()))
	igual(t, 403, erro.Status, "status")
	igual(t, "ENVIRONMENT_NOT_ALLOWED", erro.Code, "code")
	igual(t, 1, c.trocas(), "trocas")
}

func TestC06_TrocaCom429SlowDownERetryAfter1EsperaAoMenos1sERepete(t *testing.T) {
	relogio := ensaio.NovoRelogioFalso()
	c := montar(t, lista, func(o *Opcoes) { o.Relogio = relogio }, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, n int) {
		if n == 0 {
			ensaio.Problema(w, 429, map[string]any{"code": "slow_down"}, map[string]string{"Retry-After": "1"})
			return
		}
		ensaio.TokenOk(w, n, 60)
	})
	if err := c.listar(context.Background()); err != nil {
		t.Fatal(err)
	}
	igual(t, 2, c.trocas(), "trocas")
	if esperas := relogio.Esperas(); len(esperas) == 0 || esperas[0] < time.Second {
		t.Fatalf("esperas: %v", esperas)
	}
}

func TestC07_503ComRetryAfter1EsperaAoMenos1sDeVerdadeETemSucesso(t *testing.T) {
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, n int) {
		if n == 0 {
			ensaio.Problema(w, 503, nil, map[string]string{"Retry-After": "1"})
			return
		}
		ensaio.JSON(w, 200, map[string]any{"itens": []any{}})
	}, nil, nil)
	if err := c.listar(context.Background()); err != nil {
		t.Fatal(err)
	}
	chamadas := c.srv.DoCaminho("GET", "/v1/dossies")
	igual(t, 2, len(chamadas), "chamadas")
	if d := chamadas[1].ChegouEm.Sub(chamadas[0].ChegouEm); d < 950*time.Millisecond {
		t.Fatalf("intervalo entre tentativas: %v", d)
	}
}

func TestC07_429502504SaoRepetidos(t *testing.T) {
	for _, status := range []int{429, 502, 504} {
		t.Run(fmt.Sprint(status), func(t *testing.T) {
			relogio := ensaio.NovoRelogioFalso()
			comRetryAfter := status == 429
			c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, n int) {
				if n == 0 {
					cab := map[string]string{}
					if comRetryAfter {
						cab["Retry-After"] = "1"
					}
					ensaio.Problema(w, status, nil, cab)
					return
				}
				ensaio.JSON(w, 200, map[string]any{"itens": []any{}})
			}, func(o *Opcoes) { o.Relogio = relogio }, nil)
			if err := c.listar(context.Background()); err != nil {
				t.Fatal(err)
			}
			igual(t, 2, len(c.srv.DoCaminho("GET", "/v1/dossies")), "chamadas")
			espera := relogio.Esperas()[0]
			if comRetryAfter {
				igual(t, time.Second, espera, "espera")
			} else if espera < 250*time.Millisecond || espera > 500*time.Millisecond {
				t.Fatalf("backoff fora de 250–500 ms: %v", espera)
			}
		})
	}
}

func TestC07_ConexaoFechadaSemRespostaERepetida(t *testing.T) {
	relogio := ensaio.NovoRelogioFalso()
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, n int) {
		if n == 0 {
			ensaio.Derrubar(w)
			return
		}
		ensaio.JSON(w, 200, map[string]any{"itens": []any{}})
	}, func(o *Opcoes) {
		o.Relogio = relogio
		// Sem reaproveitar conexões: com keep-alive, o próprio net/http reenvia um GET cuja conexão reaproveitada
		// caiu, e a retentativa do SDK não seria exercida.
		o.HTTP = &http.Client{Transport: &http.Transport{DisableKeepAlives: true}}
	}, nil)
	if err := c.listar(context.Background()); err != nil {
		t.Fatal(err)
	}
	igual(t, 2, len(c.srv.DoCaminho("GET", "/v1/dossies")), "chamadas")
	igual(t, 1, len(relogio.Esperas()), "esperas")
}

func TestC07b_RetryAfterEmDataHttp2sAFrenteEsperaAteAData(t *testing.T) {
	relogio := ensaio.NovoRelogioFalso()
	data := relogio.Agora().Add(2 * time.Second).Format(http.TimeFormat)
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, n int) {
		if n == 0 {
			ensaio.Problema(w, 503, nil, map[string]string{"Retry-After": data})
			return
		}
		ensaio.JSON(w, 200, map[string]any{"itens": []any{}})
	}, func(o *Opcoes) { o.Relogio = relogio }, nil)
	if err := c.listar(context.Background()); err != nil {
		t.Fatal(err)
	}
	igual(t, 2*time.Second, relogio.Esperas()[0], "espera")
}

func TestC07b_SoAceitaDataEmImfFixdate(t *testing.T) {
	agora := time.Date(2026, 12, 2, 12, 0, 0, 0, time.UTC)
	casos := []struct {
		valor    string
		espera   time.Duration
		reconhec bool
	}{
		{"Wed, 02 Dec 2026 12:00:05 GMT", 5 * time.Second, true},
		{"Wednesday, 02-Dec-26 12:00:05 GMT", 0, false},
		{"2026-12-02T12:00:05Z", 0, false},
		{"Wed Dec  2 12:00:05 2026", 0, false},
		{"3", 3 * time.Second, true},
		{"", 0, false},
		{"120", 60 * time.Second, true}, // teto de 60 s
	}
	for _, caso := range casos {
		espera, ok := lerRetryAfter(caso.valor, agora)
		if ok != caso.reconhec || espera != caso.espera {
			t.Errorf("lerRetryAfter(%q) = %v, %v; esperado %v, %v", caso.valor, espera, ok, caso.espera, caso.reconhec)
		}
	}
}

func TestC08_Quatro503ComOPadraoDe3RetentativasDaoError503Apos4Tentativas(t *testing.T) {
	relogio := ensaio.NovoRelogioFalso()
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		ensaio.Problema(w, 503, map[string]any{"code": "SERVICE_UNAVAILABLE"}, nil)
	}, func(o *Opcoes) { o.Relogio = relogio }, nil)
	erro := falha(t, c.listar(context.Background()))
	igual(t, 503, erro.Status, "status")
	igual(t, 4, len(c.srv.DoCaminho("GET", "/v1/dossies")), "tentativas")
	igual(t, 3, len(relogio.Esperas()), "esperas")
}

var uuidV4 = regexp.MustCompile(`^[0-9a-f]{8}-[0-9a-f]{4}-4[0-9a-f]{3}-[89ab][0-9a-f]{3}-[0-9a-f]{12}$`)

func TestC09_PostDossiesSemChaveInformadaLevaIdempotencyKeyUuidV4IgualNasDuasTentativas(t *testing.T) {
	relogio := ensaio.NovoRelogioFalso()
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, n int) {
		if n == 0 {
			ensaio.Problema(w, 503, nil, nil)
			return
		}
		ensaio.JSON(w, 201, map[string]any{"id": "dos_1"})
	}, func(o *Opcoes) { o.Relogio = relogio }, nil)
	dossie, err := c.cliente.API().V1().Dossies().Post(context.Background(), novoDossie(), nil)
	if err != nil {
		t.Fatal(err)
	}
	igual(t, "dos_1", *dossie.GetId(), "id")
	chamadas := c.srv.DoCaminho("POST", "/v1/dossies")
	igual(t, 2, len(chamadas), "tentativas")
	chave := chamadas[0].Cabecalhos.Get("Idempotency-Key")
	if !uuidV4.MatchString(chave) {
		t.Fatalf("Idempotency-Key não é UUID v4: %q", chave)
	}
	igual(t, chave, chamadas[1].Cabecalhos.Get("Idempotency-Key"), "mesma chave")
	igual(t, chamadas[0].Corpo, chamadas[1].Corpo, "mesmo corpo")
	if !strings.Contains(chamadas[1].Corpo, "prd_1") {
		t.Fatalf("corpo da 2ª tentativa: %q", chamadas[1].Corpo)
	}
}

func TestC09_ChaveDeIdempotenciaInformadaERespeitada(t *testing.T) {
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		ensaio.JSON(w, 201, map[string]any{"id": "dos_1"})
	}, nil, nil)
	cab := abs.NewRequestHeaders()
	cab.Add("Idempotency-Key", "minha-chave-1")
	_, err := c.cliente.API().V1().Dossies().Post(context.Background(), novoDossie(),
		&v1.DossiesRequestBuilderPostRequestConfiguration{Headers: cab})
	if err != nil {
		t.Fatal(err)
	}
	igual(t, "minha-chave-1", c.srv.DoCaminho("POST", "/v1/dossies")[0].Cabecalhos.Get("Idempotency-Key"), "chave")
}

func TestC10_PostDeEnvioDeImagensRecebe503ENaoRepete(t *testing.T) {
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		ensaio.Problema(w, 503, map[string]any{"code": "SERVICE_UNAVAILABLE"}, nil)
	}, nil, nil)
	_, err := c.cliente.API().V1().Facematch().ById("fcm_1").Imagens().Post(context.Background(), imagens(), nil)
	erro := falha(t, err)
	igual(t, 503, erro.Status, "status")
	igual(t, 1, len(c.srv.DoCaminho("POST", "/v1/facematch/fcm_1/imagens")), "tentativas")
}

func TestC10_PostDeEnvioComConexaoFechadaNaoRepete(t *testing.T) {
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		ensaio.Derrubar(w)
	}, nil, nil)
	_, err := c.cliente.API().V1().Facematch().ById("fcm_1").Imagens().Post(context.Background(), imagens(), nil)
	erro := falha(t, err)
	igual(t, "FALHA_DE_REDE", erro.Code, "code")
	igual(t, 1, len(c.srv.DoCaminho("POST", "/v1/facematch/fcm_1/imagens")), "tentativas")
}

// fluxoSoLeitura não se rebobina nem informa o tamanho (como um socket).
type fluxoSoLeitura struct{ r io.Reader }

func (f fluxoSoLeitura) Read(p []byte) (int, error) { return f.r.Read(p) }

func TestC10_CorpoEmStreamNuncaRepeteMesmoComIdempotencyKey(t *testing.T) {
	relogio := ensaio.NovoRelogioFalso()
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		ensaio.Problema(w, 503, nil, nil)
	}, func(o *Opcoes) { o.Relogio = relogio }, nil)
	req, err := http.NewRequestWithContext(context.Background(), http.MethodPost, c.srv.URL+"/v1/dossies",
		io.NopCloser(fluxoSoLeitura{strings.NewReader("{}")}))
	if err != nil {
		t.Fatal(err)
	}
	req.Header.Set("Content-Type", "application/json")
	req.Header.Set("Idempotency-Key", "k-1")
	resp, err := c.cliente.interno.http.Do(req)
	if resp != nil {
		resp.Body.Close()
	}
	erro := falha(t, err)
	igual(t, 503, erro.Status, "status")
	igual(t, 1, len(c.srv.DoCaminho("POST", "/v1/dossies")), "tentativas")
	igual(t, 0, len(relogio.Esperas()), "esperas")
}

func TestC11_ProblemJsonViraErrorComTodosOsCamposESemChaveNemTokenNoTexto(t *testing.T) {
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		ensaio.Problema(w, 404, map[string]any{"code": "NOT_FOUND", "title": "Não encontrado", "detail": "O dossiê não existe.",
			"retryable": false, "correlationId": "cor_123"}, nil)
	}, nil, nil)
	_, err := c.cliente.API().V1().Dossies().ByDossierId("dos_x").Get(context.Background(), nil)
	erro := falha(t, err)
	igual(t, 404, erro.Status, "status")
	igual(t, "NOT_FOUND", erro.Code, "code")
	igual(t, "Não encontrado", erro.Title, "title")
	igual(t, "O dossiê não existe.", erro.Detail, "detail")
	igual(t, false, erro.Retryable, "retryable")
	igual(t, "cor_123", erro.CorrelationID, "correlationId")
	igual(t, 0, len(erro.Erros), "erros")
	texto := fmt.Sprintf("%s %v %+v %#v %s", err.Error(), erro, erro, erro, erro.Error())
	for _, segredo := range []string{c.chave.Chave, c.chave.Segredo, "tok-1"} {
		if strings.Contains(texto, segredo) {
			t.Fatalf("o texto do erro contém um segredo: %s", texto)
		}
	}
}

func TestC11b_413ComPayloadTooLargeViraError413SemRetentativa(t *testing.T) {
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		ensaio.Problema(w, 413, map[string]any{"code": "PAYLOAD_TOO_LARGE", "title": "Imagem grande demais"}, nil)
	}, nil, nil)
	_, err := c.cliente.API().V1().Facematch().ById("fcm_1").Imagens().Post(context.Background(), imagens(), nil)
	erro := falha(t, err)
	igual(t, 413, erro.Status, "status")
	igual(t, "PAYLOAD_TOO_LARGE", erro.Code, "code")
	igual(t, 1, len(c.srv.DoCaminho("POST", "/v1/facematch/fcm_1/imagens")), "tentativas")
}

func TestErrosPorCampoDoProblemJson(t *testing.T) {
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		ensaio.Problema(w, 400, map[string]any{
			"code": "VALIDATION_FAILED", "correlationId": "cor-1",
			"errors": []any{
				map[string]any{"pointer": "/inputs/cnpj", "code": "INVALID_FORMAT", "detail": "Use só dígitos.", "value": "nao-deve-aparecer"},
				map[string]any{"pointer": "/productId", "code": "REQUIRED"},
				"lixo",
			},
		}, nil)
	}, nil, nil)
	_, err := c.cliente.API().V1().Dossies().Post(context.Background(), novoDossie(), nil)
	erro := falha(t, err)
	igual(t, 400, erro.Status, "status")
	esperado := []ErroCampo{
		{Pointer: "/inputs/cnpj", Code: "INVALID_FORMAT", Detail: "Use só dígitos."},
		{Pointer: "/productId", Code: "REQUIRED"},
	}
	igual(t, len(esperado), len(erro.Erros), "quantidade")
	for i := range esperado {
		igual(t, esperado[i], erro.Erros[i], fmt.Sprintf("erro %d", i))
	}
	serializado, _ := json.Marshal(erro)
	if strings.Contains(string(serializado)+fmt.Sprintf("%+v", erro), "nao-deve-aparecer") {
		t.Fatal("o valor enviado vazou no erro")
	}
}

func TestC12_ChaveMalformadaFalhaNaConstrucaoSemRedeESemAChaveNaMensagem(t *testing.T) {
	boa := ensaio.GerarChave("sandbox").Chave
	ultimo := boa[len(boa)-1:]
	troca := "0"
	if ultimo == "0" {
		troca = "1"
	}
	ruins := []string{
		"",
		"abc",
		strings.TrimPrefix(boa, "sbx_key_"),
		boa[:len(boa)-1],         // CRC curto
		boa[:len(boa)-1] + troca, // CRC errado
		strings.Replace(boa, "sbx_key_", "xyz_key_", 1),
		boa + "\n",
	}
	for _, ruim := range ruins {
		cliente, err := Novo(Opcoes{Chave: ruim, URLBase: "http://127.0.0.1:1"})
		if cliente != nil {
			t.Fatalf("cliente criado com chave ruim")
		}
		erro := falha(t, err)
		igual(t, "CHAVE_INVALIDA", erro.Code, "code")
		if ruim != "" && strings.Contains(erro.Error(), ruim) {
			t.Fatalf("a mensagem contém a chave: %s", erro.Error())
		}
	}
}

func TestC12_ChaveValidaInformaOAmbiente(t *testing.T) {
	sbx, err := Novo(Opcoes{Chave: ensaio.GerarChave("sandbox").Chave})
	if err != nil {
		t.Fatal(err)
	}
	prod, err := Novo(Opcoes{Chave: ensaio.GerarChave("producao").Chave})
	if err != nil {
		t.Fatal(err)
	}
	igual(t, "sandbox", sbx.Ambiente(), "sandbox")
	igual(t, "producao", prod.Ambiente(), "producao")
	igual(t, URLBasePadrao, sbx.interno.urlBase, "URL base padrão")
}

func TestC12_TimeoutNegativoEMaxRetentativasNegativoSaoRejeitados(t *testing.T) {
	chave := ensaio.GerarChave("sandbox").Chave
	menosUm := -1
	if _, err := Novo(Opcoes{Chave: chave, Timeout: -time.Second}); err == nil {
		t.Fatal("Timeout negativo foi aceito")
	}
	if _, err := Novo(Opcoes{Chave: chave, MaxRetentativas: &menosUm}); err == nil {
		t.Fatal("MaxRetentativas negativo foi aceito")
	}
	zero := 0
	c, err := Novo(Opcoes{Chave: chave, MaxRetentativas: &zero})
	if err != nil {
		t.Fatal(err)
	}
	igual(t, 0, c.interno.maxRetentativas, "MaxRetentativas 0")
	igual(t, 30*time.Second, c.interno.timeout, "Timeout padrão")
}

// registro é um slog.Handler de teste que guarda cada linha em texto.
type registro struct {
	mu     sync.Mutex
	linhas []string
}

func (r *registro) logger() *slog.Logger {
	return slog.New(slog.NewJSONHandler(escritor{r}, &slog.HandlerOptions{Level: slog.LevelDebug}))
}

type escritor struct{ r *registro }

func (e escritor) Write(p []byte) (int, error) {
	e.r.mu.Lock()
	defer e.r.mu.Unlock()
	e.r.linhas = append(e.r.linhas, string(p))
	return len(p), nil
}

func (r *registro) tudo() (string, int) {
	r.mu.Lock()
	defer r.mu.Unlock()
	return strings.Join(r.linhas, ""), len(r.linhas)
}

func TestC18_OLoggerNuncaRecebeChaveSegredoAccessTokenNemUploadToken(t *testing.T) {
	reg := &registro{}
	relogio := ensaio.NovoRelogioFalso()
	c := montar(t, func(ch ensaio.Chamada, w http.ResponseWriter, _ *http.Request, n int) {
		switch {
		case ch.Caminho == "/v1/dossies" && ch.Metodo == "POST":
			if n == 0 {
				ensaio.Problema(w, 503, nil, nil)
				return
			}
			ensaio.JSON(w, 201, map[string]any{"id": "dos_1"})
		case ch.Caminho == "/v1/facematch":
			ensaio.JSON(w, 201, map[string]any{"id": "fcm_1", "uploadToken": "upl-super-secreto"})
		case ch.Caminho == "/v1/dossies/dos_x":
			ensaio.Problema(w, 404, map[string]any{"code": "NOT_FOUND"}, nil)
		default:
			if n == 0 {
				ensaio.Problema(w, 401, nil, nil)
				return
			}
			ensaio.Problema(w, 503, nil, nil)
		}
	}, func(o *Opcoes) { o.Relogio = relogio; o.Logger = reg.logger() }, nil)
	ctx := context.Background()
	if _, err := c.cliente.API().V1().Dossies().Post(ctx, novoDossie(), nil); err != nil {
		t.Fatal(err)
	}
	if _, err := c.cliente.API().V1().Facematch().Post(ctx, models.NewOpenFacematchDto(), nil); err != nil {
		t.Fatal(err)
	}
	_, err := c.cliente.API().V1().Dossies().ByDossierId("dos_x").Get(ctx, nil)
	falha(t, err)
	falha(t, c.listar(ctx))
	tudo, linhas := reg.tudo()
	if linhas == 0 {
		t.Fatal("nenhuma linha registrada")
	}
	for _, evento := range []string{"http.retentativa", "http.erro", "token.trocado"} {
		if !strings.Contains(tudo, evento) {
			t.Fatalf("faltou o evento %s em:\n%s", evento, tudo)
		}
	}
	for _, segredo := range []string{c.chave.Chave, c.chave.Segredo, "tok-", "upl-super-secreto", "Bearer", "Basic"} {
		if strings.Contains(tudo, segredo) {
			t.Fatalf("o registro contém %q:\n%s", segredo, tudo)
		}
	}
}

func TestC18_ChaveETokenNaoAparecemAoFormatarOuSerializarOClienteEAsOpcoes(t *testing.T) {
	c := montar(t, lista, nil, nil)
	if err := c.listar(context.Background()); err != nil { // deixa um token em cache
		t.Fatal(err)
	}
	opcoes := Opcoes{Chave: c.chave.Chave, URLBase: c.srv.URL}
	basic := base64.StdEncoding.EncodeToString([]byte(c.chave.ClientID + ":" + c.chave.Chave))
	var saidas []string
	for _, v := range []any{c.cliente, *c.cliente, opcoes, &opcoes, c.cliente.API()} {
		for _, verbo := range []string{"%v", "%+v", "%#v", "%s", "%q", "%x", "%d"} {
			saidas = append(saidas, fmt.Sprintf(verbo, v))
		}
		j, _ := json.Marshal(v)
		saidas = append(saidas, string(j))
	}
	for _, saida := range saidas {
		for _, segredo := range []string{c.chave.Chave, c.chave.Segredo, "tok-1", basic} {
			if strings.Contains(saida, segredo) {
				t.Fatalf("a saída contém um segredo: %s", saida)
			}
		}
	}
	if !strings.Contains(fmt.Sprintf("%+v", c.cliente), "sandbox") {
		t.Fatalf("a formatação do cliente deveria mostrar o ambiente: %+v", c.cliente)
	}
}

// contador conta, no lado do cliente, os envios para um caminho antes de repassá-los à rede.
type contador struct {
	caminho string
	envios  atomic.Int32
	vistos  []string
	mu      sync.Mutex
}

func (c *contador) RoundTrip(r *http.Request) (*http.Response, error) {
	if r.URL.Path == c.caminho {
		c.envios.Add(1)
	}
	auth := r.Header.Get("Authorization")
	if strings.HasPrefix(auth, "Basic ") {
		auth = "Basic"
	} else if auth == "" {
		auth = "-"
	}
	c.mu.Lock()
	c.vistos = append(c.vistos, r.Method+" "+r.URL.Path+" "+auth)
	c.mu.Unlock()
	return http.DefaultTransport.RoundTrip(r)
}

func TestC20_ServidorQueAceitaENaoRespondeComTimeout200RepeteETerminaComErrorDeTempoEmMenosDe4s(t *testing.T) {
	relogio := ensaio.NovoRelogioFalso() // as esperas do backoff não são o que se mede aqui
	// As tentativas são contadas no lado do cliente: com timeout de 200 ms, a última requisição pode ser
	// cancelada antes de o servidor de teste registrá-la, e a contagem no servidor oscila.
	cont := &contador{caminho: "/v1/dossies"}
	var c cenario
	c = montar(t, func(_ ensaio.Chamada, _ http.ResponseWriter, r *http.Request, _ int) {
		c.srv.SemResposta(r)
	}, func(o *Opcoes) {
		o.Relogio = relogio
		o.Timeout = 200 * time.Millisecond
		o.HTTP = &http.Client{Transport: cont}
	}, nil)
	inicio := time.Now()
	err := c.listar(context.Background())
	if d := time.Since(inicio); d >= 4*time.Second {
		t.Fatalf("demorou %v", d)
	}
	erro := falha(t, err)
	igual(t, "TEMPO_ESGOTADO", erro.Code, "code")
	igual(t, 0, erro.Status, "status")
	igual(t, true, erro.Retryable, "retryable")
	if errors.Is(err, context.Canceled) {
		t.Fatal("tempo esgotado da tentativa não pode parecer cancelamento do chamador")
	}
	igual(t, int32(4), cont.envios.Load(), "tentativas")
}

func TestClienteHTTP_InformadoEUsadoNaTrocaDeTokenENaChamadaAApiComACadeiaValendo(t *testing.T) {
	cont := &contador{caminho: "/v1/dossies"}
	relogio := ensaio.NovoRelogioFalso()
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, n int) {
		if n == 0 {
			ensaio.Problema(w, 503, nil, map[string]string{"Retry-After": "1"})
			return
		}
		ensaio.JSON(w, 200, map[string]any{"itens": []any{}})
	}, func(o *Opcoes) { o.HTTP = &http.Client{Transport: cont}; o.Relogio = relogio }, nil)
	if err := c.listar(context.Background()); err != nil {
		t.Fatal(err)
	}
	cont.mu.Lock()
	vistos := strings.Join(cont.vistos, " | ")
	cont.mu.Unlock()
	igual(t, "POST /v1/oauth/token Basic | GET /v1/dossies Bearer tok-1 | GET /v1/dossies Bearer tok-1", vistos, "vistos")
	igual(t, 3, len(c.srv.Chamadas()), "chamadas no servidor")
	igual(t, 1, len(relogio.Esperas()), "esperas")
}

func TestCtxCanceladoAntesNaoChamaRede(t *testing.T) {
	c := montar(t, lista, nil, nil)
	ctx, cancelar := context.WithCancel(context.Background())
	cancelar()
	err := c.listar(ctx)
	if !errors.Is(err, context.Canceled) {
		t.Fatalf("esperado context.Canceled, veio %v", err)
	}
	igual(t, 0, len(c.srv.Chamadas()), "chamadas")
}

func TestCancelamento_ChegaARequisicaoEmVoo(t *testing.T) {
	var c cenario
	c = montar(t, func(_ ensaio.Chamada, _ http.ResponseWriter, r *http.Request, _ int) {
		c.srv.SemResposta(r)
	}, nil, nil)
	ctx, cancelar := context.WithTimeout(context.Background(), 300*time.Millisecond)
	defer cancelar()
	inicio := time.Now()
	err := c.listar(ctx)
	if !errors.Is(err, context.DeadlineExceeded) {
		t.Fatalf("esperado context.DeadlineExceeded, veio %v", err)
	}
	var e *Error
	if errors.As(err, &e) {
		t.Fatalf("o prazo do chamador não deve virar *ppid.Error: %v", e)
	}
	if d := time.Since(inicio); d > 5*time.Second {
		t.Fatalf("demorou %v", d)
	}
	igual(t, 1, len(c.srv.DoCaminho("GET", "/v1/dossies")), "tentativas")
}

func TestCancelamento_ChegaAEsperaDeBackoff(t *testing.T) {
	// 503 com Retry-After de 60 s e relógio de verdade: só o cancelamento tira o chamador da espera.
	c := montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, _ int) {
		ensaio.Problema(w, 503, nil, map[string]string{"Retry-After": "60"})
	}, nil, nil)
	ctx, cancelar := context.WithCancel(context.Background())
	time.AfterFunc(400*time.Millisecond, cancelar)
	inicio := time.Now()
	err := c.listar(ctx)
	if !errors.Is(err, context.Canceled) {
		t.Fatalf("esperado context.Canceled, veio %v", err)
	}
	if d := time.Since(inicio); d > 5*time.Second {
		t.Fatalf("demorou %v", d)
	}
	igual(t, 1, len(c.srv.DoCaminho("GET", "/v1/dossies")), "tentativas")
}

func TestCancelamento_DuranteTrocaLentaLiberaQuemChamaEOsOutrosRecebemOToken(t *testing.T) {
	var c cenario
	c = montar(t, lista, nil, func(_ ensaio.Chamada, w http.ResponseWriter, r *http.Request, n int) {
		c.srv.Esperar(r, 1500*time.Millisecond)
		ensaio.TokenOk(w, n+1, 60)
	})
	ctx, cancelar := context.WithCancel(context.Background())
	inicio := time.Now()
	cancelada := make(chan error, 1)
	go func() { cancelada <- c.listar(ctx) }()
	outra := make(chan error, 1)
	go func() { outra <- c.listar(context.Background()) }()
	time.AfterFunc(150*time.Millisecond, cancelar)
	if err := <-cancelada; !errors.Is(err, context.Canceled) {
		t.Fatalf("esperado context.Canceled, veio %v", err)
	}
	if d := time.Since(inicio); d >= time.Second {
		t.Fatalf("o cancelamento demorou %v", d)
	}
	if err := <-outra; err != nil {
		t.Fatal(err)
	}
	igual(t, 1, c.trocas(), "trocas")
	chamadas := c.srv.DoCaminho("GET", "/v1/dossies")
	igual(t, 1, len(chamadas), "chamadas")
	igual(t, "Bearer tok-1", chamadas[0].Cabecalhos.Get("Authorization"), "token")
}

func TestCancelamento_DuranteAEsperaDo429SlowDownDaTrocaLiberaQuemChama(t *testing.T) {
	c := montar(t, lista, nil, func(_ ensaio.Chamada, w http.ResponseWriter, _ *http.Request, n int) {
		if n == 0 {
			ensaio.Problema(w, 429, map[string]any{"code": "slow_down"}, map[string]string{"Retry-After": "2"})
			return
		}
		ensaio.TokenOk(w, n, 60)
	})
	ctx, cancelar := context.WithCancel(context.Background())
	time.AfterFunc(150*time.Millisecond, cancelar)
	inicio := time.Now()
	if err := c.listar(ctx); !errors.Is(err, context.Canceled) {
		t.Fatalf("esperado context.Canceled, veio %v", err)
	}
	if d := time.Since(inicio); d >= time.Second {
		t.Fatalf("o cancelamento demorou %v", d)
	}
	// A troca compartilhada segue: a próxima chamada aproveita a mesma.
	if err := c.listar(context.Background()); err != nil {
		t.Fatal(err)
	}
	igual(t, 2, c.trocas(), "trocas")
}

func TestCancelamento_ChegaATrocaDeTokenSemResposta(t *testing.T) {
	var c cenario
	c = montar(t, lista, nil, func(_ ensaio.Chamada, _ http.ResponseWriter, r *http.Request, _ int) {
		c.srv.SemResposta(r)
	})
	ctx, cancelar := context.WithTimeout(context.Background(), 300*time.Millisecond)
	defer cancelar()
	if err := c.listar(ctx); !errors.Is(err, context.DeadlineExceeded) {
		t.Fatalf("esperado context.DeadlineExceeded, veio %v", err)
	}
}

func TestPrazo_ValeSoAteOsCabecalhosECorpoLentoNaoECortado(t *testing.T) {
	var c cenario
	c = montar(t, func(_ ensaio.Chamada, w http.ResponseWriter, r *http.Request, _ int) {
		w.Header().Set("Content-Type", "application/pdf")
		w.WriteHeader(200)
		w.(http.Flusher).Flush()
		c.srv.Esperar(r, 700*time.Millisecond)
		_, _ = io.WriteString(w, "PDF-LENTO")
	}, func(o *Opcoes) { o.Timeout = 300 * time.Millisecond }, nil)
	// chamada crua pelo cliente HTTP da cadeia, como as fachadas farão com os PDFs
	req, _ := http.NewRequestWithContext(context.Background(), http.MethodGet, c.srv.URL+"/v1/facematch/fcm_1/relatorio.pdf", nil)
	resp, err := c.cliente.interno.http.Do(req)
	if err != nil {
		t.Fatal(err)
	}
	defer resp.Body.Close()
	corpo, err := io.ReadAll(resp.Body)
	if err != nil {
		t.Fatal(err)
	}
	igual(t, "PDF-LENTO", string(bytes.TrimSpace(corpo)), "corpo")
}

// pipelineFixo responde 200 a toda tentativa e conta as chamadas (substitui o resto da cadeia).
type pipelineFixo struct{ chamadas int }

func (p *pipelineFixo) Next(req *http.Request, _ int) (*http.Response, error) {
	p.chamadas++
	return &http.Response{StatusCode: 200, Header: http.Header{}, Body: io.NopCloser(strings.NewReader("ok")), Request: req}, nil
}

// prazoQueDispara simula os cabeçalhos chegando no exato instante do prazo da tentativa: Stop() dispara a função
// do prazo (cancela o ctx da tentativa) e devolve false, como um time.Timer que já disparou.
type prazoQueDispara struct{ f func() }

func (p prazoQueDispara) Stop() bool {
	p.f()
	return false
}

func TestRetentativa_CabecalhosNoInstanteDoPrazoContamComoTempoEsgotadoDaTentativa(t *testing.T) {
	relogio := ensaio.NovoRelogioFalso()
	t.Run("sempre no limite: TEMPO_ESGOTADO depois de todas as tentativas, não context.Canceled", func(t *testing.T) {
		p := &pipelineFixo{}
		m := middlewareRetentativa{maxRetentativas: 2, timeout: time.Second, relogio: relogio,
			iniciarPrazo: func(_ time.Duration, f func()) temporizador { return prazoQueDispara{f} }}
		req, _ := http.NewRequestWithContext(context.Background(), http.MethodGet, "http://exemplo/v1/dossies", nil)
		resp, err := m.Intercept(p, 0, req)
		if resp != nil {
			t.Fatalf("não devia devolver resposta com o ctx da tentativa cancelado: %v", resp.StatusCode)
		}
		erro := falha(t, err)
		igual(t, "TEMPO_ESGOTADO", erro.Code, "code")
		if errors.Is(err, context.Canceled) {
			t.Fatal("tempo esgotado da tentativa não pode parecer cancelamento do chamador")
		}
		igual(t, 3, p.chamadas, "tentativas")
	})
	t.Run("só na 1ª tentativa: repete e devolve a 2ª resposta", func(t *testing.T) {
		p := &pipelineFixo{}
		n := 0
		m := middlewareRetentativa{maxRetentativas: 2, timeout: time.Second, relogio: relogio,
			iniciarPrazo: func(d time.Duration, f func()) temporizador {
				n++
				if n == 1 {
					return prazoQueDispara{f}
				}
				return time.AfterFunc(d, f)
			}}
		req, _ := http.NewRequestWithContext(context.Background(), http.MethodGet, "http://exemplo/v1/dossies", nil)
		resp, err := m.Intercept(p, 0, req)
		if err != nil {
			t.Fatal(err)
		}
		defer resp.Body.Close()
		corpo, _ := io.ReadAll(resp.Body)
		igual(t, "ok", string(corpo), "corpo")
		igual(t, 2, p.chamadas, "tentativas")
	})
}
