import { createServer, type IncomingHttpHeaders, type IncomingMessage, type ServerResponse } from 'node:http';
import { createHash, randomBytes } from 'node:crypto';
import type { AddressInfo } from 'node:net';
import { crc32 } from 'node:zlib';
import type { Relogio } from '../../src/nucleo/relogio.js';

/** Servidor de ensaio local (`node:http`): registra cada chamada e deixa o teste decidir a resposta. */
export interface Chamada {
  metodo: string;
  caminho: string;
  cabecalhos: IncomingHttpHeaders;
  corpo: string;
  /** Instante (ms, relógio real) em que a chamada chegou. */
  chegouEm: number;
}

/** `n` é a posição (a partir de 0) desta chamada entre as que têm o mesmo método e caminho. */
export type Manipulador = (chamada: Chamada, res: ServerResponse, n: number, req: IncomingMessage) => void | Promise<void>;

export interface Servidor {
  url: string;
  chamadas: Chamada[];
  doCaminho(metodo: string, caminho: string): Chamada[];
  fechar(): Promise<void>;
}

export async function iniciarServidor(manipulador: Manipulador): Promise<Servidor> {
  const chamadas: Chamada[] = [];
  const contagem = new Map<string, number>();
  const servidor = createServer((req, res) => {
    const partes: Buffer[] = [];
    req.on('data', (parte: Buffer) => partes.push(parte));
    req.on('end', () => {
      const caminho = (req.url ?? '/').split('?')[0]!;
      const chamada: Chamada = {
        metodo: req.method ?? 'GET',
        caminho,
        cabecalhos: req.headers,
        corpo: Buffer.concat(partes).toString('utf8'),
        chegouEm: Date.now(),
      };
      chamadas.push(chamada);
      const chave = `${chamada.metodo} ${caminho}`;
      const n = contagem.get(chave) ?? 0;
      contagem.set(chave, n + 1);
      void Promise.resolve(manipulador(chamada, res, n, req)).catch(() => res.destroy());
    });
  });
  await new Promise<void>((resolver) => servidor.listen(0, '127.0.0.1', resolver));
  const { port } = servidor.address() as AddressInfo;
  return {
    url: `http://127.0.0.1:${port}`,
    chamadas,
    doCaminho: (metodo, caminho) => chamadas.filter((c) => c.metodo === metodo && c.caminho === caminho),
    fechar: () =>
      new Promise<void>((resolver) => {
        servidor.close(() => resolver());
        servidor.closeAllConnections();
      }),
  };
}

export function responder(res: ServerResponse, status: number, corpo: unknown, cabecalhos: Record<string, string> = {}, tipo = 'application/json'): void {
  res.writeHead(status, { 'Content-Type': tipo, ...cabecalhos });
  res.end(typeof corpo === 'string' ? corpo : JSON.stringify(corpo));
}

export function problema(res: ServerResponse, status: number, campos: Record<string, unknown> = {}, cabecalhos: Record<string, string> = {}): void {
  responder(res, status, { type: 'about:blank', title: `Erro ${status}`, status, ...campos }, cabecalhos, 'application/problem+json');
}

/** Fecha a conexão sem responder. */
export function derrubar(res: ServerResponse): void {
  res.socket?.destroy();
}

/** Resposta de token com `access_token` `tok-<n>`. */
export function tokenOk(res: ServerResponse, n: number, expiresIn = 60): void {
  responder(res, 200, { access_token: `tok-${n}`, token_type: 'Bearer', expires_in: expiresIn });
}

export const CAMINHO_TOKEN = '/v1/oauth/token';

/** Relógio de mentira: `dormir` só avança o tempo e anota a espera. */
export class RelogioFalso implements Relogio {
  esperas: number[] = [];
  constructor(public instante = Date.parse('2026-12-02T12:00:00Z')) {}
  agora(): number {
    return this.instante;
  }
  async dormir(ms: number): Promise<void> {
    this.esperas.push(ms);
    this.instante += ms;
  }
  avancar(ms: number): void {
    this.instante += ms;
  }
}

const CROCKFORD = '0123456789abcdefghjkmnpqrstvwxyz';

function codificar(bytes: Uint8Array, tamanho: number): string {
  let valor = 0n;
  for (const b of bytes) valor = (valor << 8n) | BigInt(b);
  let texto = '';
  for (let i = 0; i < tamanho; i += 1) {
    texto = CROCKFORD[Number(valor & 31n)]! + texto;
    valor >>= 5n;
  }
  return texto;
}

export interface ChaveDeTeste {
  chave: string;
  clientId: string;
  segredo: string;
}

/** Chave válida (forma e CRC32 conferidos) para os testes. */
export function gerarChave(ambiente: 'sandbox' | 'producao' = 'sandbox'): ChaveDeTeste {
  const id = codificar(randomBytes(16), 26);
  const segredo = codificar(createHash('sha256').update(randomBytes(32)).digest(), 52);
  const cabeca = `${ambiente === 'sandbox' ? 'sbx' : 'live'}_key_${id}_${segredo}`;
  const soma = crc32(Buffer.from(cabeca, 'ascii'));
  const crc = codificar(Uint8Array.from([(soma >>> 24) & 255, (soma >>> 16) & 255, (soma >>> 8) & 255, soma & 255]), 7);
  return { chave: `${cabeca}_${crc}`, clientId: `apk_${id}`, segredo };
}
