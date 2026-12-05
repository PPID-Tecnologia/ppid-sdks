package ppid

import (
	"context"
	"time"
)

// Relogio é o relógio injetável: permite testar renovação de token e esperas sem dormir de verdade.
type Relogio interface {
	// Agora devolve o instante atual.
	Agora() time.Time
	// Dormir espera d; volta antes, com ctx.Err(), se ctx acabar.
	Dormir(ctx context.Context, d time.Duration) error
}

// relogioReal usa time.Now e um temporizador de verdade.
type relogioReal struct{}

func (relogioReal) Agora() time.Time { return time.Now() }

func (relogioReal) Dormir(ctx context.Context, d time.Duration) error {
	if err := ctx.Err(); err != nil {
		return err
	}
	if d <= 0 {
		return nil
	}
	t := time.NewTimer(d)
	defer t.Stop()
	select {
	case <-t.C:
		return nil
	case <-ctx.Done():
		return ctx.Err()
	}
}
