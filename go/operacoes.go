// Package ppid é o SDK de servidor da PPID para Go.
//
// O Cliente recebe só a chave de API e cuida do token, da idempotência e das retentativas. As fachadas
// (Cliente.Dossies, Cliente.Facematch, Cliente.LivenessPassiva, Cliente.Liveness) cobrem dossiê e biometria;
// Cliente.API dá o cliente Kiota gerado, com a mesma cadeia, para o resto do contrato. VerificarWebhook confere a
// assinatura dos webhooks.
//
// Todo método recebe um context.Context primeiro: cancelamento e prazo do chamador vêm por ele e alcançam a requisição
// em voo, a troca de token e as esperas (Retry-After, backoff, propagação).
//
// # Erros
//
// As fachadas devolvem os erros sem embrulho (o *url.Error que o net/http põe em volta é retirado):
//
//   - *Error: resposta de erro da API (problem+json), falha de rede (FALHA_DE_REDE), tempo de uma tentativa esgotado
//     depois das retentativas (TEMPO_ESGOTADO), resposta vazia ou inválida, ou parâmetro inválido detectado antes
//     de qualquer chamada (IMAGEM_INVALIDA, ENTRADAS_INVALIDAS, MODO_INVALIDO). Use errors.As(err, &e) com
//     var e *ppid.Error, ou a asserção err.(*ppid.Error).
//   - *TempoEsgotado: o prazo de um Aguardar (ou do Verificar) acabou antes do resultado final; traz o id da operação.
//   - ctx.Err() (context.Canceled ou context.DeadlineExceeded), sem embrulho: o ctx do chamador foi cancelado ou
//     venceu. Nunca vira *Error.
//
// Atenção: um *Error TEMPO_ESGOTADO também satisfaz errors.Is(err, context.DeadlineExceeded) (a causa dele é o prazo
// da tentativa). Para saber se foi o prazo do próprio ctx, teste errors.As com *ppid.Error primeiro, ou confira
// ctx.Err(). Nas chamadas cruas por Cliente.API os erros chegam embrulhados em *url.Error: use errors.As.
package ppid

import _ "embed"

// operacoesJSON é a cópia de contrato/operacoes.json gravada por scripts/gerar.mjs: as listas de operações
// idempotentes, de envio e de repetição segura que os middlewares consultam.
//
//go:embed operacoes.json
var operacoesJSON []byte
