import { Webhook } from 'standardwebhooks';

/** Assinatura ausente, malformada, vencida (mais de 5 min) ou que não confere. */
export class WebhookInvalido extends Error {
  constructor(motivo: string) {
    super(`Webhook inválido: ${motivo}.`);
    this.name = 'WebhookInvalido';
  }
}

function motivoDe(erro: unknown): string {
  if (erro instanceof SyntaxError) return 'o corpo não é JSON';
  const mensagem = erro instanceof Error ? erro.message : '';
  if (/missing required headers|invalid signature headers/i.test(mensagem)) return 'cabeçalhos de assinatura ausentes ou inválidos';
  if (/timestamp/i.test(mensagem)) return 'carimbo de tempo fora da tolerância de 5 minutos';
  return 'a assinatura não confere';
}

/**
 * Confere a assinatura de um webhook (Standard Webhooks: `webhook-id`, `webhook-timestamp`, `webhook-signature`,
 * HMAC-SHA256 com segredo `whsec_…` em base64, tolerância de 5 min) e devolve o evento JSON.
 *
 * `corpo` deve ser o corpo cru recebido, byte a byte, antes de qualquer `JSON.parse`.
 */
export function verificarWebhook(corpo: string | Uint8Array, cabecalhos: Record<string, string>, segredo: string): unknown {
  let webhook: Webhook;
  try {
    webhook = new Webhook(segredo);
  } catch {
    throw new WebhookInvalido('segredo malformado');
  }
  try {
    return webhook.verify(corpo, cabecalhos);
  } catch (erro) {
    throw new WebhookInvalido(motivoDe(erro));
  }
}
