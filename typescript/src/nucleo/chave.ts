import { PpidError } from './erros.js';

export type Ambiente = 'sandbox' | 'producao';

// Forma: `<sbx|live>_key_<id 26 Crockford>_<segredo 52>_<crc 7>` (Crockford minúsculo, sem i, l, o, u).
const ALFABETO = '0123456789abcdefghjkmnpqrstvwxyz';
const FORMA = /^(sbx|live)_key_([0-9a-hjkmnp-tv-z]{26})_([0-9a-hjkmnp-tv-z]{52})_([0-9a-hjkmnp-tv-z]{7})$/;

const TABELA_CRC = (() => {
  const tabela = new Uint32Array(256);
  for (let n = 0; n < 256; n += 1) {
    let c = n;
    for (let k = 0; k < 8; k += 1) c = c & 1 ? 0xedb88320 ^ (c >>> 1) : c >>> 1;
    tabela[n] = c >>> 0;
  }
  return tabela;
})();

function crc32(texto: string): number {
  let c = 0xffffffff;
  for (let i = 0; i < texto.length; i += 1) c = TABELA_CRC[(c ^ texto.charCodeAt(i)) & 0xff]! ^ (c >>> 8);
  return (c ^ 0xffffffff) >>> 0;
}

function crockford(valor: number, tamanho: number): string {
  let resto = valor;
  let texto = '';
  for (let i = 0; i < tamanho; i += 1) {
    texto = ALFABETO[resto % 32]! + texto;
    resto = Math.floor(resto / 32);
  }
  return texto;
}

export interface ChaveLida {
  /** `apk_<id>`: o `client_id` da troca de token. */
  clientId: string;
  ambiente: Ambiente;
}

/**
 * Confere a forma e o CRC da chave e devolve o `client_id` e o ambiente.
 * Chave malformada ⇒ `PpidError` (código `CHAVE_INVALIDA`); a mensagem nunca traz o texto da chave.
 */
export function lerChave(texto: string): ChaveLida {
  const invalida = () =>
    new PpidError({
      status: 0,
      code: 'CHAVE_INVALIDA',
      title: 'Chave de API inválida',
      detail: 'A chave não tem a forma esperada (sbx_key_… ou live_key_…). Confira se foi copiada por inteiro.',
      retryable: false,
    });
  if (typeof texto !== 'string' || texto.length > 120) throw invalida();
  const m = FORMA.exec(texto);
  if (!m) throw invalida();
  const [, prefixo, id, , crc] = m as unknown as [string, string, string, string, string];
  const cabeca = texto.slice(0, texto.length - 8);
  if (crockford(crc32(cabeca), 7) !== crc) throw invalida();
  return { clientId: `apk_${id}`, ambiente: prefixo === 'sbx' ? 'sandbox' : 'producao' };
}
