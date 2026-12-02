import { createHmac, randomBytes } from 'node:crypto';
import { describe, expect, it } from 'vitest';
import { verificarWebhook, WebhookInvalido } from '../src/index.js';

const SEGREDO_BYTES = randomBytes(24);
const SEGREDO = `whsec_${SEGREDO_BYTES.toString('base64')}`;
const CORPO = JSON.stringify({ type: 'dossie.assentado', data: { id: 'dos_x', outcome: 'complete' } });

/** HMAC-SHA256 sobre `${id}.${timestamp}.${corpo}`, em base64, no formato `v1,<assinatura>`. */
function assinar(id: string, timestamp: number, corpo: string | Uint8Array, bytes = SEGREDO_BYTES): string {
  const mac = createHmac('sha256', bytes);
  mac.update(`${id}.${timestamp}.`);
  mac.update(corpo);
  return `v1,${mac.digest('base64')}`;
}

function cabecalhos(assinatura: string, timestamp = Math.floor(Date.now() / 1000), id = 'msg_1'): Record<string, string> {
  return { 'webhook-id': id, 'webhook-timestamp': String(timestamp), 'webhook-signature': assinatura };
}

describe('C16 webhooks', () => {
  it('assinatura válida devolve o evento JSON', () => {
    const t = Math.floor(Date.now() / 1000);
    const evento = verificarWebhook(CORPO, cabecalhos(assinar('msg_1', t, CORPO), t), SEGREDO);
    expect(evento).toEqual({ type: 'dossie.assentado', data: { id: 'dos_x', outcome: 'complete' } });
  });

  it('corpo em bytes e nomes de cabeçalho em outra caixa também valem', () => {
    const t = Math.floor(Date.now() / 1000);
    const bytes = new TextEncoder().encode(CORPO);
    const h = { 'Webhook-Id': 'msg_1', 'Webhook-Timestamp': String(t), 'Webhook-Signature': assinar('msg_1', t, bytes) };
    expect(verificarWebhook(bytes, h, SEGREDO)).toEqual(JSON.parse(CORPO));
  });

  it('assinatura errada dá WebhookInvalido', () => {
    const t = Math.floor(Date.now() / 1000);
    const errada = assinar('msg_1', t, CORPO, randomBytes(24));
    expect(() => verificarWebhook(CORPO, cabecalhos(errada, t), SEGREDO)).toThrow(WebhookInvalido);
  });

  it('corpo adulterado dá WebhookInvalido', () => {
    const t = Math.floor(Date.now() / 1000);
    expect(() => verificarWebhook(`${CORPO} `, cabecalhos(assinar('msg_1', t, CORPO), t), SEGREDO)).toThrow(WebhookInvalido);
  });

  it('timestamp com mais de 5 minutos dá WebhookInvalido, mesmo com assinatura certa', () => {
    const t = Math.floor(Date.now() / 1000) - 6 * 60;
    expect(() => verificarWebhook(CORPO, cabecalhos(assinar('msg_1', t, CORPO), t), SEGREDO)).toThrow(WebhookInvalido);
  });

  it('timestamp dentro da tolerância (4 min) é aceito', () => {
    const t = Math.floor(Date.now() / 1000) - 4 * 60;
    expect(verificarWebhook(CORPO, cabecalhos(assinar('msg_1', t, CORPO), t), SEGREDO)).toBeTruthy();
  });

  it('cabeçalho ausente dá WebhookInvalido', () => {
    const t = Math.floor(Date.now() / 1000);
    for (const ausente of ['webhook-id', 'webhook-timestamp', 'webhook-signature']) {
      const h = cabecalhos(assinar('msg_1', t, CORPO), t);
      delete h[ausente];
      expect(() => verificarWebhook(CORPO, h, SEGREDO)).toThrow(WebhookInvalido);
    }
  });

  it('várias assinaturas com uma válida são aceitas', () => {
    const t = Math.floor(Date.now() / 1000);
    const lista = `${assinar('msg_1', t, CORPO, randomBytes(24))} ${assinar('msg_1', t, CORPO)}`;
    expect(verificarWebhook(CORPO, cabecalhos(lista, t), SEGREDO)).toEqual(JSON.parse(CORPO));
  });

  it('a mensagem do erro não traz o segredo', () => {
    const t = Math.floor(Date.now() / 1000);
    try {
      verificarWebhook(CORPO, cabecalhos('v1,ruim', t), SEGREDO);
      expect.unreachable();
    } catch (erro) {
      expect((erro as Error).message).not.toContain(SEGREDO);
      expect((erro as Error).message).not.toContain(SEGREDO_BYTES.toString('base64'));
    }
  });

  it('segredo malformado dá WebhookInvalido', () => {
    const t = Math.floor(Date.now() / 1000);
    expect(() => verificarWebhook(CORPO, cabecalhos('v1,x', t), 'whsec_***')).toThrow(WebhookInvalido);
  });
});
