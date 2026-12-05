// Package ensaio tem o servidor HTTP local e os utilitários dos testes do SDK (não faz parte da API pública).
package ensaio

import (
	"context"
	"crypto/rand"
	"crypto/sha256"
	"encoding/binary"
	"encoding/json"
	"fmt"
	"hash/crc32"
	"io"
	"math/big"
	"net/http"
	"net/http/httptest"
	"sync"
	"testing"
	"time"
)

// CaminhoToken é a rota da troca de token.
const CaminhoToken = "/v1/oauth/token"

// Chamada é uma requisição recebida pelo servidor de ensaio.
type Chamada struct {
	Metodo     string
	Caminho    string
	Cabecalhos http.Header
	Corpo      string
	// ChegouEm é o instante (relógio real) em que a chamada chegou.
	ChegouEm time.Time
}

// Manipulador decide a resposta; n é a posição (a partir de 0) desta chamada entre as do mesmo método e caminho.
type Manipulador func(c Chamada, w http.ResponseWriter, r *http.Request, n int)

// Servidor é o servidor de ensaio: registra cada chamada e deixa o teste decidir a resposta.
type Servidor struct {
	URL string

	srv      *httptest.Server
	mu       sync.Mutex
	chamadas []Chamada
	contagem map[string]int
	parar    chan struct{}
}

// Iniciar sobe o servidor e registra o fechamento no fim do teste. Manipuladores que esperam (sem resposta,
// troca lenta) devem usar Esperar, que é liberado antes do fechamento.
func Iniciar(t testing.TB, m Manipulador) *Servidor {
	t.Helper()
	s := &Servidor{contagem: map[string]int{}, parar: make(chan struct{})}
	s.srv = httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		corpo, _ := io.ReadAll(r.Body)
		c := Chamada{Metodo: r.Method, Caminho: r.URL.Path, Cabecalhos: r.Header.Clone(), Corpo: string(corpo), ChegouEm: time.Now()}
		s.mu.Lock()
		s.chamadas = append(s.chamadas, c)
		chave := c.Metodo + " " + c.Caminho
		n := s.contagem[chave]
		s.contagem[chave] = n + 1
		s.mu.Unlock()
		m(c, w, r, n)
	}))
	s.URL = s.srv.URL
	t.Cleanup(func() {
		close(s.parar)
		s.srv.CloseClientConnections()
		s.srv.Close()
	})
	return s
}

// Chamadas devolve uma cópia de todas as chamadas recebidas.
func (s *Servidor) Chamadas() []Chamada {
	s.mu.Lock()
	defer s.mu.Unlock()
	return append([]Chamada(nil), s.chamadas...)
}

// DoCaminho devolve as chamadas com o método e o caminho dados.
func (s *Servidor) DoCaminho(metodo, caminho string) []Chamada {
	var saida []Chamada
	for _, c := range s.Chamadas() {
		if c.Metodo == metodo && c.Caminho == caminho {
			saida = append(saida, c)
		}
	}
	return saida
}

// Esperar dorme d, mas volta antes se o cliente desistir da requisição ou o servidor for fechado.
// Devolve false se não dormiu até o fim.
func (s *Servidor) Esperar(r *http.Request, d time.Duration) bool {
	t := time.NewTimer(d)
	defer t.Stop()
	select {
	case <-t.C:
		return true
	case <-r.Context().Done():
		return false
	case <-s.parar:
		return false
	}
}

// SemResposta segura a requisição sem responder até o cliente desistir ou o servidor fechar.
func (s *Servidor) SemResposta(r *http.Request) {
	select {
	case <-r.Context().Done():
	case <-s.parar:
	}
}

// Responder escreve status, cabeçalhos e corpo (JSON, se não for texto).
func Responder(w http.ResponseWriter, status int, corpo any, cabecalhos map[string]string, tipo string) {
	if tipo == "" {
		tipo = "application/json"
	}
	w.Header().Set("Content-Type", tipo)
	for k, v := range cabecalhos {
		w.Header().Set(k, v)
	}
	w.WriteHeader(status)
	switch c := corpo.(type) {
	case string:
		_, _ = io.WriteString(w, c)
	case []byte:
		_, _ = w.Write(c)
	default:
		_ = json.NewEncoder(w).Encode(c)
	}
}

// JSON responde com o corpo em JSON.
func JSON(w http.ResponseWriter, status int, corpo any) {
	Responder(w, status, corpo, nil, "")
}

// Problema responde com application/problem+json (type, title e status preenchidos; campos por cima).
func Problema(w http.ResponseWriter, status int, campos map[string]any, cabecalhos map[string]string) {
	corpo := map[string]any{"type": "about:blank", "title": fmt.Sprintf("Erro %d", status), "status": status}
	for k, v := range campos {
		corpo[k] = v
	}
	Responder(w, status, corpo, cabecalhos, "application/problem+json")
}

// Derrubar fecha a conexão sem responder.
func Derrubar(w http.ResponseWriter) {
	hj, ok := w.(http.Hijacker)
	if !ok {
		panic("o ResponseWriter não permite sequestrar a conexão")
	}
	conn, _, err := hj.Hijack()
	if err == nil {
		_ = conn.Close()
	}
}

// TokenOk responde a troca de token com access_token "tok-<n>" e expires_in em segundos.
func TokenOk(w http.ResponseWriter, n int, expiresIn int) {
	JSON(w, http.StatusOK, map[string]any{"access_token": fmt.Sprintf("tok-%d", n), "token_type": "Bearer", "expires_in": expiresIn})
}

// RelogioFalso só avança o tempo e anota as esperas (satisfaz ppid.Relogio pela forma).
type RelogioFalso struct {
	mu       sync.Mutex
	instante time.Time
	esperas  []time.Duration
}

// NovoRelogioFalso começa em 2026-12-02T12:00:00Z.
func NovoRelogioFalso() *RelogioFalso {
	return &RelogioFalso{instante: time.Date(2026, 12, 2, 12, 0, 0, 0, time.UTC)}
}

// Agora devolve o instante falso.
func (r *RelogioFalso) Agora() time.Time {
	r.mu.Lock()
	defer r.mu.Unlock()
	return r.instante
}

// Dormir anota a espera e avança o relógio, sem dormir; respeita ctx já cancelado.
func (r *RelogioFalso) Dormir(ctx context.Context, d time.Duration) error {
	if err := ctx.Err(); err != nil {
		return err
	}
	r.mu.Lock()
	defer r.mu.Unlock()
	r.esperas = append(r.esperas, d)
	r.instante = r.instante.Add(d)
	return nil
}

// Avancar avança o relógio.
func (r *RelogioFalso) Avancar(d time.Duration) {
	r.mu.Lock()
	defer r.mu.Unlock()
	r.instante = r.instante.Add(d)
}

// Esperas devolve uma cópia das esperas anotadas.
func (r *RelogioFalso) Esperas() []time.Duration {
	r.mu.Lock()
	defer r.mu.Unlock()
	return append([]time.Duration(nil), r.esperas...)
}

// ChaveDeTeste é uma chave de API válida (forma e CRC) gerada para os testes.
type ChaveDeTeste struct {
	Chave    string
	ClientID string
	Segredo  string
}

const crockford = "0123456789abcdefghjkmnpqrstvwxyz"

func codificar(bytes []byte, tamanho int) string {
	valor := new(big.Int).SetBytes(bytes)
	trinta := big.NewInt(31)
	saida := make([]byte, tamanho)
	for i := tamanho - 1; i >= 0; i-- {
		saida[i] = crockford[new(big.Int).And(valor, trinta).Int64()]
		valor.Rsh(valor, 5)
	}
	return string(saida)
}

// GerarChave gera uma chave válida do ambiente ("sandbox" ou "producao").
func GerarChave(ambiente string) ChaveDeTeste {
	id := make([]byte, 16)
	semente := make([]byte, 32)
	_, _ = rand.Read(id)
	_, _ = rand.Read(semente)
	soma := sha256.Sum256(semente)
	idTexto := codificar(id, 26)
	segredo := codificar(soma[:], 52)
	prefixo := "sbx"
	if ambiente == "producao" {
		prefixo = "live"
	}
	cabeca := prefixo + "_key_" + idTexto + "_" + segredo
	crc := make([]byte, 4)
	binary.BigEndian.PutUint32(crc, crc32.ChecksumIEEE([]byte(cabeca)))
	return ChaveDeTeste{Chave: cabeca + "_" + codificar(crc, 7), ClientID: "apk_" + idTexto, Segredo: segredo}
}
