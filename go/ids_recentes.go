package ppid

import (
	"context"
	"sync"
	"time"
)

// Uma operação biométrica é admitida no Core e só chega ao serviço de KYC pelo outbox, alguns centésimos de segundo
// depois. Nessa janela o envio de imagem volta 409 OPERATION_NOT_READY e a leitura volta 404 RESOURCE_NOT_FOUND. As
// fachadas esperam a propagação com este backoff, separado da retentativa genérica do núcleo.

const (
	// janelaPropagacao é até quando, depois da criação por este cliente, um 404 ainda é "não chegou".
	janelaPropagacao = 15 * time.Second
	// esperaInicialPropagacao é a primeira espera entre tentativas; dobra a cada repetição até esperaMaximaPropagacao.
	esperaInicialPropagacao = 250 * time.Millisecond
	esperaMaximaPropagacao  = 2 * time.Second
)

// esperaPropagacao é a espera antes da repetição n (a partir de 0): 250 ms, 500 ms, 1 s, 2 s, 2 s… (sem jitter).
func esperaPropagacao(n int) time.Duration {
	return min(esperaMaximaPropagacao, esperaInicialPropagacao<<min(n, 10))
}

// naoPronta: 409 OPERATION_NOT_READY, o KYC ainda não conhece a operação; o envio não foi aceito e pode ser repetido.
func naoPronta(err error) bool {
	e, ok := err.(*Error)
	return ok && e.Status == 409 && e.Code == "OPERATION_NOT_READY"
}

// naoEncontrado: 404 RESOURCE_NOT_FOUND (do serviço), a operação ainda não chegou ao KYC. Outro 404 (rota, gateway)
// não conta.
func naoEncontrado(err error) bool {
	e, ok := err.(*Error)
	return ok && e.Status == 404 && e.Code == "RESOURCE_NOT_FOUND"
}

// limiteEnvio é o fim da espera pela chegada da operação no envio da imagem: o menor entre o prazo informado e a
// janela de 15 s, contado de agora. Uma operação que nunca chega aparece em até 15 s, e o Verificar não passa de ~2x
// o prazo.
func limiteEnvio(agora time.Time, prazo time.Duration) time.Time {
	if prazo <= 0 {
		prazo = janelaPropagacao
	}
	return agora.Add(min(prazo, janelaPropagacao))
}

// idsRecentes guarda os ids criados por este cliente e o instante da criação (relógio injetado). Entradas fora da
// janela saem a cada registro, então o mapa não cresce sem limite. Seguro para uso concorrente.
type idsRecentes struct {
	relogio Relogio
	mu      sync.Mutex
	criados map[string]time.Time
}

func novosIDsRecentes(relogio Relogio) *idsRecentes {
	return &idsRecentes{relogio: relogio, criados: map[string]time.Time{}}
}

func (r *idsRecentes) registrar(id string) {
	agora := r.relogio.Agora()
	r.mu.Lock()
	defer r.mu.Unlock()
	for chave, em := range r.criados {
		if agora.Sub(em) >= janelaPropagacao {
			delete(r.criados, chave)
		}
	}
	r.criados[id] = agora
}

// tamanho é quantos ids estão no registro (testes).
func (r *idsRecentes) tamanho() int {
	r.mu.Lock()
	defer r.mu.Unlock()
	return len(r.criados)
}

// limite é o fim da janela de propagação do id; ok é false se o id não foi criado aqui (ou a janela já passou).
func (r *idsRecentes) limite(id string) (time.Time, bool) {
	agora := r.relogio.Agora()
	r.mu.Lock()
	defer r.mu.Unlock()
	em, ok := r.criados[id]
	if !ok {
		return time.Time{}, false
	}
	fim := em.Add(janelaPropagacao)
	if !agora.Before(fim) {
		delete(r.criados, id)
		return time.Time{}, false
	}
	return fim, true
}

// repetirDurantePropagacao chama fn e, enquanto o erro for repetir(erro), espera o backoff e chama de novo, até
// limite (instante do relógio). A última tentativa acontece no limite; depois disso sobe o último erro. fn devolve
// o erro já sem embrulho (falhar); cancelamento ou prazo do ctx ⇒ ctx.Err().
func repetirDurantePropagacao(ctx context.Context, relogio Relogio, limite time.Time, repetir func(error) bool, fn func() error) error {
	for n := 0; ; n++ {
		if err := ctx.Err(); err != nil {
			return err
		}
		err := fn()
		if err == nil {
			return nil
		}
		if ctx.Err() != nil {
			return ctx.Err()
		}
		if !repetir(err) {
			return err
		}
		restante := limite.Sub(relogio.Agora())
		if restante <= 0 {
			return err
		}
		if err := relogio.Dormir(ctx, min(esperaPropagacao(n), restante)); err != nil {
			return err
		}
	}
}

// lerDurantePropagacao faz a leitura de uma operação: 404 de um id criado aqui, dentro da janela, é repetido; id
// desconhecido sobe na hora.
func lerDurantePropagacao(ctx context.Context, relogio Relogio, recentes *idsRecentes, id string, fn func() error) error {
	limite, ok := recentes.limite(id)
	if !ok {
		return fn()
	}
	return repetirDurantePropagacao(ctx, relogio, limite, naoEncontrado, fn)
}
