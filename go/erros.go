package ppid

import (
	"context"
	"encoding/json"
	"fmt"
	"strings"
	"time"
)

// ErroCampo é o erro de validação de um campo (errors[] do problem+json). Campo ausente fica vazio.
type ErroCampo struct {
	// Pointer é o JSON Pointer do campo no corpo enviado (ex.: /inputs/cpf).
	Pointer string `json:"pointer,omitempty"`
	// Code é o código estável do erro do campo.
	Code   string `json:"code,omitempty"`
	Detail string `json:"detail,omitempty"`
}

// Error é o erro devolvido pela API (application/problem+json) ou uma falha de rede, de tempo ou de chave (Status 0).
// Nunca carrega chave nem token. Chamadas pela API() chegam embrulhadas pelo net/http (*url.Error): use errors.As.
type Error struct {
	Status        int    `json:"status"`
	Code          string `json:"code,omitempty"`
	Title         string `json:"title,omitempty"`
	Detail        string `json:"detail,omitempty"`
	Retryable     bool   `json:"retryable"`
	CorrelationID string `json:"correlationId,omitempty"`
	Instance      string `json:"instance,omitempty"`
	Type          string `json:"type,omitempty"`
	// Erros são os erros por campo (errors[] do problem+json, ex.: validação 400); vazio quando o servidor não mandou.
	Erros []ErroCampo `json:"erros,omitempty"`

	causa error
}

// Error monta a mensagem: título, detalhe, status, código e correlationId.
func (e *Error) Error() string {
	titulo := e.Title
	if titulo == "" {
		if e.Status != 0 {
			titulo = fmt.Sprintf("Erro HTTP %d", e.Status)
		} else {
			titulo = "Falha na chamada"
		}
	}
	var b strings.Builder
	b.WriteString(titulo)
	if e.Detail != "" {
		b.WriteString(": ")
		b.WriteString(e.Detail)
	}
	fmt.Fprintf(&b, " (status %d", e.Status)
	if e.Code != "" {
		b.WriteString(", ")
		b.WriteString(e.Code)
	}
	if e.CorrelationID != "" {
		b.WriteString(", correlationId ")
		b.WriteString(e.CorrelationID)
	}
	b.WriteString(")")
	return b.String()
}

// Unwrap devolve a causa de uma falha de rede (TEMPO_ESGOTADO devolve context.DeadlineExceeded).
func (e *Error) Unwrap() error { return e.causa }

// TempoEsgotado indica que o prazo de espera de uma operação acabou antes do resultado final.
type TempoEsgotado struct {
	OperacaoID string
	Prazo      time.Duration
}

func (e *TempoEsgotado) Error() string {
	return fmt.Sprintf("O prazo de %v acabou antes do resultado final da operação %s.", e.Prazo, e.OperacaoID)
}

func erroChaveInvalida() *Error {
	return &Error{Code: "CHAVE_INVALIDA", Title: "Chave de API inválida",
		Detail: "A chave não tem a forma esperada (sbx_key_… ou live_key_…). Confira se foi copiada por inteiro."}
}

// erroDeRede é o erro de transporte (rede ou tempo) sem resposta do servidor.
func erroDeRede(tempo bool, timeout time.Duration, causa error) *Error {
	if tempo {
		return &Error{Code: "TEMPO_ESGOTADO", Title: "Tempo esgotado",
			Detail: fmt.Sprintf("O servidor não respondeu em %d ms.", timeout.Milliseconds()), Retryable: true,
			causa: context.DeadlineExceeded}
	}
	return &Error{Code: "FALHA_DE_REDE", Title: "Falha de rede", Detail: "Não foi possível falar com o servidor.",
		Retryable: true, causa: causa}
}

// erroDeProblema monta o *Error a partir do corpo problem+json (ou de um erro OAuth { error, error_description }).
func erroDeProblema(status int, corpo []byte) *Error {
	var o map[string]any
	if json.Unmarshal(corpo, &o) != nil {
		o = nil
	}
	e := &Error{Status: status}
	if s, ok := o["status"].(float64); ok {
		e.Status = int(s)
	}
	e.Code = primeiro(texto(o["code"]), texto(o["error"]))
	e.Title = texto(o["title"])
	e.Detail = primeiro(texto(o["detail"]), texto(o["error_description"]))
	if r, ok := o["retryable"].(bool); ok {
		e.Retryable = r
	}
	e.CorrelationID = texto(o["correlationId"])
	e.Instance = texto(o["instance"])
	e.Type = texto(o["type"])
	if lista, ok := o["errors"].([]any); ok {
		for _, item := range lista {
			if campo, ok := item.(map[string]any); ok {
				e.Erros = append(e.Erros, ErroCampo{Pointer: texto(campo["pointer"]), Code: texto(campo["code"]), Detail: texto(campo["detail"])})
			}
		}
	}
	return e
}

func texto(v any) string {
	s, _ := v.(string)
	return s
}

func primeiro(a, b string) string {
	if a != "" {
		return a
	}
	return b
}
