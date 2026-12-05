package ppid

import (
	"encoding/json"
	"errors"
	"net/http"
	"strings"

	standardwebhooks "github.com/standard-webhooks/standard-webhooks/libraries/go"
)

// WebhookInvalido indica assinatura ausente, malformada, vencida (mais de 5 min) ou que não confere, segredo
// malformado, ou corpo que não é um objeto JSON. Nunca carrega o segredo.
type WebhookInvalido struct {
	// Motivo em português, sem dados do webhook.
	Motivo string
}

func (e *WebhookInvalido) Error() string { return "Webhook inválido: " + e.Motivo + "." }

// VerificarWebhook confere a assinatura de um webhook pela biblioteca oficial do Standard Webhooks (webhook-id,
// webhook-timestamp, webhook-signature, HMAC-SHA256 com segredo whsec_… em base64, tolerância de 5 min) e devolve o
// evento JSON decodificado (números como float64).
//
// corpo deve ser o corpo cru recebido, byte a byte, antes de qualquer json.Unmarshal (ex.: io.ReadAll(r.Body)).
// cabecalhos é r.Header; nomes em qualquer caixa valem, e várias linhas de webhook-signature são juntadas como várias
// assinaturas. Qualquer falha ⇒ *WebhookInvalido.
//
// Diferente do SDK TypeScript, que devolve o JSON como vier, aqui o evento é sempre um objeto: corpo assinado que é
// JSON escalar, lista ou null também dá *WebhookInvalido.
func VerificarWebhook(corpo []byte, cabecalhos http.Header, segredo string) (map[string]any, error) {
	webhook, err := standardwebhooks.NewWebhook(segredo)
	if err != nil {
		return nil, &WebhookInvalido{Motivo: "segredo malformado"}
	}
	if err := webhook.Verify(corpo, normalizarCabecalhos(cabecalhos)); err != nil {
		return nil, &WebhookInvalido{Motivo: motivoWebhook(err)}
	}
	var evento any
	if err := json.Unmarshal(corpo, &evento); err != nil {
		return nil, &WebhookInvalido{Motivo: "o corpo não é JSON"}
	}
	objeto, ok := evento.(map[string]any)
	if !ok {
		return nil, &WebhookInvalido{Motivo: "o corpo não é um objeto JSON"}
	}
	return objeto, nil
}

// normalizarCabecalhos põe os nomes na forma canônica (o http.Header.Get da biblioteca não acha "webhook-id" num
// mapa literal) e junta as linhas de webhook-signature com espaço (a biblioteca lê só a primeira).
func normalizarCabecalhos(cabecalhos http.Header) http.Header {
	saida := http.Header{}
	for nome, valores := range cabecalhos {
		canonico := http.CanonicalHeaderKey(strings.TrimSpace(nome))
		for _, v := range valores {
			saida[canonico] = append(saida[canonico], strings.TrimSpace(v))
		}
	}
	const assinatura = "Webhook-Signature"
	if linhas := saida[assinatura]; len(linhas) > 1 {
		saida[assinatura] = []string{strings.Join(linhas, " ")}
	}
	return saida
}

// motivoWebhook traduz o erro da biblioteca sem repetir a mensagem dela.
func motivoWebhook(err error) string {
	switch {
	case errors.Is(err, standardwebhooks.ErrRequiredHeaders), errors.Is(err, standardwebhooks.ErrInvalidHeaders):
		return "cabeçalhos de assinatura ausentes ou inválidos"
	case errors.Is(err, standardwebhooks.ErrMessageTooOld), errors.Is(err, standardwebhooks.ErrMessageTooNew):
		return "carimbo de tempo fora da tolerância de 5 minutos"
	default:
		return "a assinatura não confere"
	}
}
