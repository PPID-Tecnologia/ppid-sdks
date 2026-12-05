<?php

declare(strict_types=1);

namespace Ppid\Sdk\Testes\Ensaio;

/**
 * Servidor de ensaio local: `servidor-filho.php` num processo filho (`proc_open`), com o roteiro por rota num arquivo
 * temporário e o registro das chamadas em outro. Cada teste sobe o seu e o derruba no fim.
 */
final class Servidor
{
    public const CAMINHO_TOKEN = '/v1/oauth/token';

    public readonly string $url;

    /** @var resource */
    private $processo;

    /** @var array<int, resource> */
    private array $tubos;

    private bool $fechado = false;

    /** @param array<string, list<array<string, mixed>>> $rotas */
    private function __construct(private readonly string $arquivoRoteiro, private readonly string $arquivoRegistro, array $rotas)
    {
        $this->definir($rotas);
        file_put_contents($this->arquivoRegistro, '');
        $processo = proc_open(
            [PHP_BINARY, __DIR__ . '/servidor-filho.php', $this->arquivoRoteiro, $this->arquivoRegistro],
            [0 => ['pipe', 'r'], 1 => ['pipe', 'w'], 2 => ['file', $this->arquivoRegistro . '.err', 'w']],
            $tubos,
        );
        if ($processo === false) {
            throw new \RuntimeException('Não foi possível iniciar o servidor de ensaio.');
        }
        $this->processo = $processo;
        $this->tubos = $tubos;
        stream_set_timeout($tubos[1], 10);
        $porta = trim((string) fgets($tubos[1]));
        if ($porta === '' || !ctype_digit($porta)) {
            $erro = (string) @file_get_contents($this->arquivoRegistro . '.err');
            $this->fechar();
            throw new \RuntimeException("Servidor de ensaio não informou a porta: $erro");
        }
        $this->url = "http://127.0.0.1:$porta";
    }

    /**
     * Sobe o servidor. Sem rota de token no roteiro, a troca responde `tok-<n+1>` com 60 s.
     *
     * @param array<string, list<array<string, mixed>>> $rotas
     */
    public static function iniciar(array $rotas = []): self
    {
        $base = tempnam(sys_get_temp_dir(), 'ppid-ensaio-');
        return new self($base . '.roteiro.json', $base . '.chamadas.jsonl', $rotas + ['POST ' . self::CAMINHO_TOKEN => [self::token()]]);
    }

    /** @param array<string, list<array<string, mixed>>> $rotas */
    public function definir(array $rotas): void
    {
        file_put_contents($this->arquivoRoteiro, json_encode($rotas, JSON_UNESCAPED_SLASHES | JSON_UNESCAPED_UNICODE), LOCK_EX);
    }

    /** @return list<array{metodo: string, caminho: string, cabecalhos: array<string, string>, corpo: string, chegouEm: float}> */
    public function chamadas(): array
    {
        $chamadas = [];
        foreach (file($this->arquivoRegistro, FILE_IGNORE_NEW_LINES | FILE_SKIP_EMPTY_LINES) ?: [] as $linha) {
            $chamadas[] = json_decode($linha, true);
        }
        return $chamadas;
    }

    /** @return list<array{metodo: string, caminho: string, cabecalhos: array<string, string>, corpo: string, chegouEm: float}> */
    public function doCaminho(string $metodo, string $caminho): array
    {
        return array_values(array_filter($this->chamadas(), fn (array $c) => $c['metodo'] === $metodo && $c['caminho'] === $caminho));
    }

    public function trocas(): int
    {
        return count($this->doCaminho('POST', self::CAMINHO_TOKEN));
    }

    public function fechar(): void
    {
        if ($this->fechado) {
            return;
        }
        $this->fechado = true;
        foreach ($this->tubos as $tubo) {
            if (is_resource($tubo)) {
                fclose($tubo);
            }
        }
        if (is_resource($this->processo)) {
            // A entrada padrão fechada encerra o filho; o terminate é só garantia.
            proc_terminate($this->processo);
            proc_close($this->processo);
        }
        foreach ([$this->arquivoRoteiro, $this->arquivoRegistro, $this->arquivoRegistro . '.err', substr($this->arquivoRoteiro, 0, -strlen('.roteiro.json'))] as $arquivo) {
            if (is_file($arquivo)) {
                unlink($arquivo);
            }
        }
    }

    public function __destruct()
    {
        $this->fechar();
    }

    // ---- ações do roteiro ----

    /** @param array<string, string> $cabecalhos */
    public static function json(int $status, mixed $corpo, array $cabecalhos = [], string $tipo = 'application/json'): array
    {
        return [
            'tipo' => 'responder',
            'status' => $status,
            'cabecalhos' => ['Content-Type' => $tipo] + $cabecalhos,
            'corpo' => is_string($corpo) ? $corpo : json_encode($corpo, JSON_UNESCAPED_SLASHES | JSON_UNESCAPED_UNICODE),
        ];
    }

    /**
     * @param array<string, mixed> $campos
     * @param array<string, string> $cabecalhos
     */
    public static function problema(int $status, array $campos = [], array $cabecalhos = []): array
    {
        return self::json($status, array_merge(['type' => 'about:blank', 'title' => "Erro $status", 'status' => $status], $campos), $cabecalhos, 'application/problem+json');
    }

    /**
     * Corpo binário (ex.: PDF), sem passar pelo JSON do roteiro como texto.
     *
     * @param array<string, string> $cabecalhos
     */
    public static function binario(int $status, string $bytes, string $tipo = 'application/pdf', array $cabecalhos = []): array
    {
        return ['tipo' => 'responder', 'status' => $status, 'cabecalhos' => ['Content-Type' => $tipo] + $cabecalhos, 'corpoBase64' => base64_encode($bytes)];
    }

    /** Cabeçalhos e os `$primeiros` bytes do corpo, pausa de `$pausaMs`, depois o resto. */
    public static function lento(int $status, string $bytes, int $primeiros, int $pausaMs, string $tipo = 'application/pdf'): array
    {
        return ['tipo' => 'lento', 'status' => $status, 'cabecalhos' => ['Content-Type' => $tipo], 'corpoBase64' => base64_encode($bytes), 'primeiros' => $primeiros, 'pausaMs' => $pausaMs];
    }

    public static function token(int $expiresIn = 60): array
    {
        return ['tipo' => 'token', 'expiresIn' => $expiresIn];
    }

    public static function derrubar(): array
    {
        return ['tipo' => 'derrubar'];
    }

    public static function pendurar(): array
    {
        return ['tipo' => 'pendurar'];
    }
}
