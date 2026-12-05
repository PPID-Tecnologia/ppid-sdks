package ppid

import (
	"crypto/hmac"
	"crypto/rand"
	"crypto/sha256"
	"encoding/base64"
	"errors"
	"fmt"
	"net/http"
	"reflect"
	"strconv"
	"strings"
	"testing"
	"time"
)

// Equivalentes Go de typescript/test/webhooks.test.ts (C16).

var (
	segredoBytes = aleatorio(24)
	segredoTeste = "whsec_" + base64.StdEncoding.EncodeToString(segredoBytes)
	corpoEvento  = []byte(`{"type":"dossie.assentado","data":{"id":"dos_x","outcome":"complete"}}`)
	eventoEsper  = map[string]any{"type": "dossie.assentado", "data": map[string]any{"id": "dos_x", "outcome": "complete"}}
)

func aleatorio(n int) []byte {
	b := make([]byte, n)
	_, _ = rand.Read(b)
	return b
}

// assinar é o HMAC-SHA256 sobre "id.timestamp.corpo", em base64, no formato "v1,<assinatura>".
func assinar(id string, timestamp int64, corpo []byte, chave []byte) string {
	mac := hmac.New(sha256.New, chave)
	_, _ = fmt.Fprintf(mac, "%s.%d.", id, timestamp)
	_, _ = mac.Write(corpo)
	return "v1," + base64.StdEncoding.EncodeToString(mac.Sum(nil))
}

func agoraUnix() int64 { return time.Now().Unix() }

func cabecalhosWebhook(assinatura string, timestamp int64) http.Header {
	h := http.Header{}
	h.Set("webhook-id", "msg_1")
	h.Set("webhook-timestamp", strconv.FormatInt(timestamp, 10))
	h.Set("webhook-signature", assinatura)
	return h
}

func webhookInvalido(t *testing.T, err error) *WebhookInvalido {
	t.Helper()
	var w *WebhookInvalido
	if !errors.As(err, &w) {
		t.Fatalf("era esperado *ppid.WebhookInvalido, veio %T: %v", err, err)
	}
	return w
}

func TestC16_AssinaturaValidaDevolveOEventoJSON(t *testing.T) {
	ts := agoraUnix()
	evento, err := VerificarWebhook(corpoEvento, cabecalhosWebhook(assinar("msg_1", ts, corpoEvento, segredoBytes), ts), segredoTeste)
	if err != nil {
		t.Fatal(err)
	}
	if !reflect.DeepEqual(eventoEsper, evento) {
		t.Fatalf("evento: %v", evento)
	}
}

func TestC16_NomesDeCabecalhoEmOutraCaixaTambemValem(t *testing.T) {
	ts := agoraUnix()
	// Mapa literal, sem passar por http.Header.Set: nomes fora da forma canônica do net/http.
	for _, h := range []http.Header{
		{"webhook-id": {"msg_1"}, "webhook-timestamp": {strconv.FormatInt(ts, 10)}, "webhook-signature": {assinar("msg_1", ts, corpoEvento, segredoBytes)}},
		{"WEBHOOK-ID": {"msg_1"}, "Webhook-Timestamp": {strconv.FormatInt(ts, 10)}, "webhook-Signature": {assinar("msg_1", ts, corpoEvento, segredoBytes)}},
	} {
		evento, err := VerificarWebhook(corpoEvento, h, segredoTeste)
		if err != nil {
			t.Fatalf("%v: %v", h, err)
		}
		if !reflect.DeepEqual(eventoEsper, evento) {
			t.Fatalf("evento: %v", evento)
		}
	}
}

func TestC16_AssinaturaErradaDaWebhookInvalido(t *testing.T) {
	ts := agoraUnix()
	_, err := VerificarWebhook(corpoEvento, cabecalhosWebhook(assinar("msg_1", ts, corpoEvento, aleatorio(24)), ts), segredoTeste)
	igual(t, "a assinatura não confere", webhookInvalido(t, err).Motivo, "motivo")
}

func TestC16_CorpoAdulteradoDaWebhookInvalido(t *testing.T) {
	ts := agoraUnix()
	adulterado := append(append([]byte{}, corpoEvento...), ' ')
	_, err := VerificarWebhook(adulterado, cabecalhosWebhook(assinar("msg_1", ts, corpoEvento, segredoBytes), ts), segredoTeste)
	webhookInvalido(t, err)
}

func TestC16_TimestampComMaisDe5MinutosDaWebhookInvalidoMesmoComAssinaturaCerta(t *testing.T) {
	for _, ts := range []int64{agoraUnix() - 6*60, agoraUnix() + 6*60} {
		_, err := VerificarWebhook(corpoEvento, cabecalhosWebhook(assinar("msg_1", ts, corpoEvento, segredoBytes), ts), segredoTeste)
		igual(t, "carimbo de tempo fora da tolerância de 5 minutos", webhookInvalido(t, err).Motivo, "motivo")
	}
}

func TestC16_TimestampDentroDaTolerancia4MinEAceito(t *testing.T) {
	ts := agoraUnix() - 4*60
	if _, err := VerificarWebhook(corpoEvento, cabecalhosWebhook(assinar("msg_1", ts, corpoEvento, segredoBytes), ts), segredoTeste); err != nil {
		t.Fatal(err)
	}
}

func TestC16_CabecalhoAusenteDaWebhookInvalido(t *testing.T) {
	ts := agoraUnix()
	for _, ausente := range []string{"webhook-id", "webhook-timestamp", "webhook-signature"} {
		h := cabecalhosWebhook(assinar("msg_1", ts, corpoEvento, segredoBytes), ts)
		h.Del(ausente)
		_, err := VerificarWebhook(corpoEvento, h, segredoTeste)
		igual(t, "cabeçalhos de assinatura ausentes ou inválidos", webhookInvalido(t, err).Motivo, "motivo sem "+ausente)
	}
	_, err := VerificarWebhook(corpoEvento, nil, segredoTeste)
	webhookInvalido(t, err)
	h := cabecalhosWebhook(assinar("msg_1", ts, corpoEvento, segredoBytes), ts)
	h.Set("webhook-timestamp", "ontem")
	_, err = VerificarWebhook(corpoEvento, h, segredoTeste)
	igual(t, "cabeçalhos de assinatura ausentes ou inválidos", webhookInvalido(t, err).Motivo, "timestamp ilegível")
}

func TestC16_VariasAssinaturasComUmaValidaSaoAceitas(t *testing.T) {
	ts := agoraUnix()
	errada := assinar("msg_1", ts, corpoEvento, aleatorio(24))
	certa := assinar("msg_1", ts, corpoEvento, segredoBytes)
	// Numa linha só, separadas por espaço (como o TS) e em linhas repetidas do cabeçalho.
	juntas := cabecalhosWebhook(errada+" "+certa, ts)
	repetidas := cabecalhosWebhook(errada, ts)
	repetidas.Add("webhook-signature", certa)
	for _, h := range []http.Header{juntas, repetidas} {
		evento, err := VerificarWebhook(corpoEvento, h, segredoTeste)
		if err != nil {
			t.Fatalf("%v: %v", h, err)
		}
		if !reflect.DeepEqual(eventoEsper, evento) {
			t.Fatalf("evento: %v", evento)
		}
	}
}

func TestC16_AMensagemDoErroNaoTrazOSegredo(t *testing.T) {
	ts := agoraUnix()
	_, err := VerificarWebhook(corpoEvento, cabecalhosWebhook("v1,ruim", ts), segredoTeste)
	w := webhookInvalido(t, err)
	for _, texto := range []string{w.Error(), fmt.Sprintf("%+v", w), fmt.Sprintf("%#v", w)} {
		if strings.Contains(texto, segredoTeste) || strings.Contains(texto, base64.StdEncoding.EncodeToString(segredoBytes)) {
			t.Fatalf("a mensagem contém o segredo: %s", texto)
		}
	}
	igual(t, "Webhook inválido: a assinatura não confere.", w.Error(), "mensagem")
}

func TestC16_SegredoMalformadoDaWebhookInvalido(t *testing.T) {
	ts := agoraUnix()
	for _, segredo := range []string{"whsec_***", "whsec_", ""} {
		_, err := VerificarWebhook(corpoEvento, cabecalhosWebhook("v1,x", ts), segredo)
		igual(t, "segredo malformado", webhookInvalido(t, err).Motivo, "motivo de "+segredo)
	}
}

func TestC16_CorpoAssinadoQueNaoEJSONDaWebhookInvalido(t *testing.T) {
	ts := agoraUnix()
	corpo := []byte(`{"type":`)
	_, err := VerificarWebhook(corpo, cabecalhosWebhook(assinar("msg_1", ts, corpo, segredoBytes), ts), segredoTeste)
	igual(t, "o corpo não é JSON", webhookInvalido(t, err).Motivo, "motivo")
}

func TestC16_CorpoAssinadoQueEJSONMasNaoEObjetoDaWebhookInvalido(t *testing.T) {
	// Divergência inevitável do TS (que devolve o escalar): a assinatura em Go devolve map[string]any.
	ts := agoraUnix()
	for _, corpo := range []string{`42`, `"texto"`, `null`, `[1,2]`, `true`} {
		b := []byte(corpo)
		_, err := VerificarWebhook(b, cabecalhosWebhook(assinar("msg_1", ts, b, segredoBytes), ts), segredoTeste)
		igual(t, "o corpo não é um objeto JSON", webhookInvalido(t, err).Motivo, "motivo de "+corpo)
	}
}

func TestC16_AssinaturaErradaComCorpoQueNaoEJSONReportaAAssinatura(t *testing.T) {
	ts := agoraUnix()
	corpo := []byte(`nao-e-json`)
	_, err := VerificarWebhook(corpo, cabecalhosWebhook(assinar("msg_1", ts, corpo, aleatorio(24)), ts), segredoTeste)
	igual(t, "a assinatura não confere", webhookInvalido(t, err).Motivo, "motivo")
}
