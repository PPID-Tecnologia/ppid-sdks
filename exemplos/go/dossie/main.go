// Exemplo: criar um dossiê, aguardar o desfecho e ler o resultado.
// Uso (Go 1.26+, no servidor): PPID_CHAVE=sbx_key_... PPID_PRODUTO=prd_... go run ./dossie
package main

import (
	"context"
	"errors"
	"fmt"
	"os"

	ppid "github.com/PPID-Tecnologia/ppid-sdks/go"
)

func main() {
	if err := executar(); err != nil {
		fmt.Fprintln(os.Stderr, err)
		os.Exit(1)
	}
}

func executar() error {
	ctx := context.Background()

	cliente, err := ppid.Novo(ppid.Opcoes{Chave: os.Getenv("PPID_CHAVE")})
	if err != nil {
		return err
	}

	r, err := cliente.Dossies().CriarEAguardarResultado(ctx, ppid.NovoDossie{
		ProdutoID: os.Getenv("PPID_PRODUTO"),
		Entradas:  map[string]any{"cpf": "00000000191"}, // entradas do seu produto
		// CenarioSandbox: "completo", // só na sandbox
	})
	if err != nil {
		var tempo *ppid.TempoEsgotado
		var perr *ppid.Error
		switch {
		case errors.As(err, &tempo):
			return fmt.Errorf("o dossiê %s ainda não assentou; consulte depois com Dossies().Obter", tempo.OperacaoID)
		case errors.As(err, &perr):
			return fmt.Errorf("erro %d %s: %s (correlação %s)", perr.Status, perr.Code, perr.Detail, perr.CorrelationID)
		default:
			return err
		}
	}

	fmt.Printf("ambiente=%s dossiê=%s desfecho=%s\n", cliente.Ambiente(), *r.Dossie.GetId(), r.Dossie.GetOutcome())
	fmt.Printf("campos=%d blocos=%d\n", len(r.Resultado.GetFields()), len(r.Resultado.GetBlocks()))
	return nil
}
