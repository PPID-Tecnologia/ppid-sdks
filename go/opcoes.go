package ppid

import (
	"fmt"
	"log/slog"
	"net/http"
	"time"
)

// URLBasePadrao é a URL da API da PPID.
const URLBasePadrao = "https://ppid.api.br"

// Opcoes configura o Cliente. Só Chave é obrigatória.
type Opcoes struct {
	// Chave de API (sbx_key_… ou live_key_…). Nunca aparece ao formatar ou serializar as opções.
	Chave string `json:"-"`
	// URLBase padrão https://ppid.api.br.
	URLBase string
	// Timeout de cada tentativa, até os cabeçalhos da resposta. Zero ⇒ 30 s; negativo é recusado.
	Timeout time.Duration
	// MaxRetentativas são as retentativas além da primeira tentativa. nil ⇒ 3 (4 tentativas); negativo é recusado.
	MaxRetentativas *int
	// HTTP é o cliente usado na troca de token e nas chamadas à API (ex.: proxy, CA própria, mTLS). O token, a
	// idempotência, as retentativas e o Timeout continuam valendo. nil ⇒ cliente padrão do SDK.
	HTTP *http.Client `json:"-"`
	// Logger opcional; nunca recebe chave, segredo, token nem uploadToken.
	Logger *slog.Logger `json:"-"`
	// Relogio injetável (testes). nil ⇒ relógio de verdade.
	Relogio Relogio `json:"-"`
}

// Format mostra as opções sem a chave, em qualquer verbo (%v, %+v, %#v, %s…).
func (o Opcoes) Format(f fmt.State, _ rune) {
	chave := "vazia"
	if o.Chave != "" {
		chave = "oculta"
	}
	_, _ = fmt.Fprintf(f, "ppid.Opcoes{Chave: %s, URLBase: %q, Timeout: %v, Logger: %t, HTTP: %t}",
		chave, o.URLBase, o.Timeout, o.Logger != nil, o.HTTP != nil)
}
