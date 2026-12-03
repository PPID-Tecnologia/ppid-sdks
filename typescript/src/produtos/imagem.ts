import { PpidError } from '../nucleo/erros.js';

/** Imagem de entrada: bytes (JPEG, PNG ou WebP) ou texto já em base64 (aceita o prefixo `data:...;base64,`). */
export type Imagem = Uint8Array | string;

/**
 * O contrato descreve as imagens como base64 (`format: byte`). O Kiota serializa `ArrayBuffer` em base64, então
 * aqui só normalizamos a entrada para bytes.
 */
export function imagemParaBuffer(imagem: Imagem, campo: string): ArrayBuffer {
  if (typeof imagem !== 'string') {
    const copia = new Uint8Array(imagem.byteLength);
    copia.set(imagem);
    return copia.buffer;
  }
  const limpo = imagem.replace(/^data:[^,]*;base64,/i, '').replace(/\s+/g, '');
  if (limpo === '' || !/^[A-Za-z0-9+/_-]+={0,2}$/.test(limpo)) {
    throw new PpidError({ status: 0, code: 'IMAGEM_INVALIDA', title: 'Imagem inválida', detail: `O campo ${campo} não é uma imagem em bytes nem texto base64.` });
  }
  const bytes = Buffer.from(limpo, 'base64');
  const copia = new Uint8Array(bytes.byteLength);
  copia.set(bytes);
  return copia.buffer;
}
