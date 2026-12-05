// Package ppid é o SDK de servidor da PPID para Go.
package ppid

import _ "embed"

// operacoesJSON é a cópia de contrato/operacoes.json gravada por scripts/gerar.mjs: as listas de operações
// idempotentes, de envio e de repetição segura que os middlewares consultam.
//
//go:embed operacoes.json
var operacoesJSON []byte
