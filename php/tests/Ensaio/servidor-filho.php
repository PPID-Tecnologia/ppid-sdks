<?php

declare(strict_types=1);

/*
 * Servidor de ensaio (processo filho do teste): HTTP/1.1 mínimo sobre `stream_socket_server`, um laço com
 * `stream_select`, sem extensões. Lê o roteiro do arquivo `$argv[1]` a cada requisição e registra cada chamada
 * (uma linha JSON) em `$argv[2]`. Imprime a porta na saída padrão e termina quando a entrada padrão fecha.
 *
 * Roteiro: { "METODO /caminho": [ação, ação, …] } — a n-ésima chamada daquela rota usa a n-ésima ação (a última se
 * repete). Ações: {"tipo":"responder","status":…,"cabecalhos":{…},"corpo":"…"}, {"tipo":"token","expiresIn":60}
 * (corpo com access_token `tok-<n+1>`), {"tipo":"derrubar"} (fecha sem responder), {"tipo":"pendurar"} (não responde),
 * {"tipo":"lento","status":…,"corpoBase64":"…","primeiros":n,"pausaMs":ms} (cabeçalhos e n bytes, pausa, o resto).
 * `corpoBase64` também vale em "responder", para corpo binário.
 */

[$arquivoRoteiro, $arquivoRegistro] = [$argv[1], $argv[2]];

$servidor = stream_socket_server('tcp://127.0.0.1:0', $errno, $errstr);
if ($servidor === false) {
    fwrite(STDERR, "não abriu o socket: $errstr\n");
    exit(1);
}
$nome = stream_socket_get_name($servidor, false);
fwrite(STDOUT, substr($nome, strrpos($nome, ':') + 1) . "\n");
fflush(STDOUT);

/** @var array<int, array{sock: resource, buf: string, pendurado: bool}> $conexoes */
$conexoes = [];
/** @var array<string, int> $contagem */
$contagem = [];

/** Requisição completa em `$buf`? Devolve [metodo, caminho, cabecalhos, corpo] ou null. */
function analisar(string $buf): ?array
{
    $fim = strpos($buf, "\r\n\r\n");
    if ($fim === false) {
        return null;
    }
    $linhas = explode("\r\n", substr($buf, 0, $fim));
    [$metodo, $alvo] = explode(' ', array_shift($linhas), 3);
    $cabecalhos = [];
    foreach ($linhas as $linha) {
        $p = strpos($linha, ':');
        if ($p !== false) {
            $cabecalhos[strtolower(trim(substr($linha, 0, $p)))] = trim(substr($linha, $p + 1));
        }
    }
    $resto = substr($buf, $fim + 4);
    if (isset($cabecalhos['transfer-encoding']) && stripos($cabecalhos['transfer-encoding'], 'chunked') !== false) {
        $corpo = '';
        while (true) {
            $p = strpos($resto, "\r\n");
            if ($p === false) {
                return null;
            }
            $tamanho = hexdec(trim(explode(';', substr($resto, 0, $p))[0]));
            if (strlen($resto) < $p + 2 + $tamanho + 2) {
                return null;
            }
            if ($tamanho === 0) {
                break;
            }
            $corpo .= substr($resto, $p + 2, (int) $tamanho);
            $resto = substr($resto, $p + 2 + (int) $tamanho + 2);
        }
    } else {
        $tamanho = (int) ($cabecalhos['content-length'] ?? 0);
        if (strlen($resto) < $tamanho) {
            return null;
        }
        $corpo = substr($resto, 0, $tamanho);
    }
    $caminho = explode('?', $alvo, 2)[0];
    return [$metodo, $caminho, $cabecalhos, $corpo];
}

function escrever($sock, int $status, array $cabecalhos, string $corpo): void
{
    $texto = "HTTP/1.1 $status X\r\n";
    $cabecalhos += ['Content-Type' => 'application/json'];
    $cabecalhos['Content-Length'] = (string) strlen($corpo);
    $cabecalhos['Connection'] = 'close';
    foreach ($cabecalhos as $nome => $valor) {
        $texto .= "$nome: $valor\r\n";
    }
    $texto .= "\r\n" . $corpo;
    stream_set_blocking($sock, true);
    for ($enviado = 0; $enviado < strlen($texto);) {
        $n = @fwrite($sock, substr($texto, $enviado));
        if ($n === false || $n === 0) {
            break;
        }
        $enviado += $n;
    }
}

while (true) {
    $leitura = [STDIN, $servidor];
    foreach ($conexoes as $c) {
        $leitura[] = $c['sock'];
    }
    $escrita = $excecao = null;
    if (@stream_select($leitura, $escrita, $excecao, 1) === false) {
        continue;
    }
    foreach ($leitura as $sock) {
        if ($sock === STDIN) {
            if (fread(STDIN, 1024) === '' && feof(STDIN)) {
                exit(0);
            }
            continue;
        }
        if ($sock === $servidor) {
            $novo = @stream_socket_accept($servidor, 0);
            if ($novo !== false) {
                stream_set_blocking($novo, false);
                $conexoes[(int) $novo] = ['sock' => $novo, 'buf' => '', 'pendurado' => false];
            }
            continue;
        }
        $id = (int) $sock;
        $dados = @fread($sock, 65536);
        if ($dados === '' || $dados === false) {
            if (feof($sock)) {
                fclose($sock);
                unset($conexoes[$id]);
            }
            continue;
        }
        if ($conexoes[$id]['pendurado']) {
            continue;
        }
        $conexoes[$id]['buf'] .= $dados;
        $req = analisar($conexoes[$id]['buf']);
        if ($req === null) {
            continue;
        }
        [$metodo, $caminho, $cabecalhos, $corpo] = $req;
        $rota = "$metodo $caminho";
        $n = $contagem[$rota] ?? 0;
        $contagem[$rota] = $n + 1;
        file_put_contents(
            $arquivoRegistro,
            json_encode([
                'metodo' => $metodo,
                'caminho' => $caminho,
                'cabecalhos' => $cabecalhos,
                'corpo' => $corpo,
                'chegouEm' => microtime(true) * 1000,
            ], JSON_UNESCAPED_SLASHES | JSON_UNESCAPED_UNICODE) . "\n",
            FILE_APPEND | LOCK_EX,
        );
        $roteiro = json_decode((string) file_get_contents($arquivoRoteiro), true);
        $acoes = $roteiro[$rota] ?? [['tipo' => 'responder', 'status' => 404, 'corpo' => '{"status":404,"code":"ROTA_DE_ENSAIO_AUSENTE"}']];
        $acao = $acoes[min($n, count($acoes) - 1)];
        switch ($acao['tipo']) {
            case 'pendurar':
                $conexoes[$id]['pendurado'] = true;
                break;
            case 'derrubar':
                fclose($sock);
                unset($conexoes[$id]);
                break;
            case 'token':
                escrever($sock, 200, [], json_encode([
                    'access_token' => 'tok-' . ($n + 1),
                    'token_type' => 'Bearer',
                    'expires_in' => $acao['expiresIn'] ?? 60,
                ]));
                fclose($sock);
                unset($conexoes[$id]);
                break;
            case 'lento':
                // Cabeçalhos e o começo do corpo, uma pausa, depois o resto (prazo que só deve valer até os cabeçalhos).
                $corpoLento = base64_decode($acao['corpoBase64']);
                $texto = "HTTP/1.1 {$acao['status']} X\r\n";
                foreach (($acao['cabecalhos'] ?? []) + ['Content-Length' => (string) strlen($corpoLento), 'Connection' => 'close'] as $nomeCab => $valorCab) {
                    $texto .= "$nomeCab: $valorCab\r\n";
                }
                stream_set_blocking($sock, true);
                @fwrite($sock, $texto . "\r\n" . substr($corpoLento, 0, $acao['primeiros']));
                fflush($sock);
                usleep($acao['pausaMs'] * 1000);
                $resto = substr($corpoLento, $acao['primeiros']);
                for ($enviado = 0; $enviado < strlen($resto);) {
                    $n = @fwrite($sock, substr($resto, $enviado));
                    if ($n === false || $n === 0) {
                        break;
                    }
                    $enviado += $n;
                }
                fclose($sock);
                unset($conexoes[$id]);
                break;
            default:
                $corpoResposta = isset($acao['corpoBase64']) ? base64_decode($acao['corpoBase64']) : ($acao['corpo'] ?? '');
                escrever($sock, $acao['status'], $acao['cabecalhos'] ?? [], $corpoResposta);
                fclose($sock);
                unset($conexoes[$id]);
        }
    }
}
