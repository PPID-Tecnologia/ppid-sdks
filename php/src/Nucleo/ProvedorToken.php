<?php

declare(strict_types=1);

namespace Ppid\Sdk\Nucleo;

use GuzzleHttp\ClientInterface;
use Ppid\Sdk\PpidError;
use Ppid\Sdk\RastroSemArgumentos;
use Psr\Log\LoggerInterface;
use Psr\SimpleCache\CacheInterface;

/**
 * Troca a chave de API por um token de 60 s e o guarda em memória e, se houver, no cache PSR-16 (compartilhado entre
 * processos/instâncias). Renova quando faltam ≤ 10 s para o fim da validade. A troca usa o cliente Guzzle direto,
 * fora da cadeia do Kiota, com a sua própria retentativa.
 *
 * Segredos (o cabeçalho Basic e o token em memória) ficam em `\SensitiveParameterValue`: não aparecem em `var_dump`,
 * `print_r`, `var_export` nem `json_encode`, e o objeto não é serializável.
 *
 * Cache: chave do item `ppid_sdk.token.<40 primeiros hex do SHA-256 de "<urlBase>|apk_<id>:<chave de API>">` (55 caracteres, dentro do limite de 64 do PSR-16), valor `['token' => …, 'expiraEm' => ms]`,
 * TTL `expires_in − 10 s`. Falha do cache (exceção de qualquer tipo) ⇒ aviso no log, sem dados sensíveis, e segue com
 * a memória.
 */
final class ProvedorToken
{
    /** Renova quando faltar esta folga (ms) para o fim da validade. */
    public const FOLGA_RENOVACAO_MS = 10_000;

    private const CAMINHO = '/v1/oauth/token';

    private readonly \SensitiveParameterValue $basic;

    private readonly string $chaveCache;

    private ?\SensitiveParameterValue $token = null;

    private int $expiraEm = 0;

    public function __construct(
        private readonly string $urlBase,
        string $clientId,
        #[\SensitiveParameter] string $chave,
        private readonly ClientInterface $http,
        private readonly Relogio $relogio,
        private readonly LoggerInterface $logger,
        private readonly int $timeoutMs,
        private readonly int $maxRetentativas,
        private readonly ?CacheInterface $cache = null,
    ) {
        $this->basic = new \SensitiveParameterValue('Basic ' . base64_encode("$clientId:$chave"));
        // A URL base entra no hash: a mesma chave contra outra URL (outro ambiente, proxy) nunca reaproveita o token.
        $this->chaveCache = 'ppid_sdk.token.' . substr(hash('sha256', "$urlBase|$clientId:$chave"), 0, 40);
    }

    /** Token válido (da memória, do cache ou de uma troca nova). */
    public function obter(): string
    {
        if ($this->token !== null && $this->relogio->agora() < $this->expiraEm - self::FOLGA_RENOVACAO_MS) {
            return $this->token->getValue();
        }
        $doCache = $this->lerCache();
        if ($doCache !== null) {
            [$valor, $expiraEm] = $doCache;
            $this->token = new \SensitiveParameterValue($valor);
            $this->expiraEm = $expiraEm;
            return $valor;
        }
        [$valor, $expiresIn] = $this->trocar();
        $this->token = new \SensitiveParameterValue($valor);
        $this->expiraEm = $this->relogio->agora() + $expiresIn * 1000;
        $ttl = $expiresIn - intdiv(self::FOLGA_RENOVACAO_MS, 1000);
        if ($ttl > 0) {
            $this->usarCache('set', fn (CacheInterface $c) => $c->set($this->chaveCache, ['token' => $valor, 'expiraEm' => $this->expiraEm], $ttl));
        }
        return $valor;
    }

    /**
     * Descarta o token em memória e no cache. Com `$token`, só descarta se ainda for esse (várias chamadas com 401
     * provocam uma só nova troca, e o token novo de outra instância no cache é preservado).
     */
    public function invalidar(#[\SensitiveParameter] ?string $token = null): void
    {
        if ($token === null || ($this->token !== null && hash_equals($this->token->getValue(), $token))) {
            $this->token = null;
            $this->expiraEm = 0;
        }
        $this->usarCache('delete', function (CacheInterface $c) use ($token): void {
            if ($token !== null) {
                $item = $c->get($this->chaveCache);
                if (!is_array($item) || !is_string($item['token'] ?? null) || !hash_equals($item['token'], $token)) {
                    return;
                }
            }
            $c->delete($this->chaveCache);
        });
    }

    /** @return array{string, int}|null [token, expiraEm] ainda válido no cache */
    private function lerCache(): ?array
    {
        $item = $this->usarCache('get', fn (CacheInterface $c) => $c->get($this->chaveCache));
        if (!is_array($item) || !is_string($item['token'] ?? null) || !is_int($item['expiraEm'] ?? null)) {
            return null;
        }
        if ($this->relogio->agora() >= $item['expiraEm'] - self::FOLGA_RENOVACAO_MS) {
            return null;
        }
        return [$item['token'], $item['expiraEm']];
    }

    /** Executa uma operação do cache; qualquer falha vira aviso (só a operação e o tipo do erro) e `null`. */
    private function usarCache(string $operacao, callable $acao): mixed
    {
        if ($this->cache === null) {
            return null;
        }
        try {
            return $acao($this->cache);
        } catch (\Throwable $erro) {
            $this->logger->warning('token.cache_indisponivel', ['operacao' => $operacao, 'erro' => $erro::class]);
            return null;
        }
    }

    /** @return array{string, int} [access_token, expires_in] */
    private function trocar(): array
    {
        for ($tentativa = 0; ; $tentativa += 1) {
            $podeRepetir = $tentativa < $this->maxRetentativas;
            try {
                $resposta = $this->http->request('POST', $this->urlBase . self::CAMINHO, [
                    'headers' => [
                        'Authorization' => $this->basic->getValue(),
                        'Content-Type' => 'application/x-www-form-urlencoded',
                        'Accept' => 'application/json',
                    ],
                    'body' => 'grant_type=client_credentials',
                    'timeout' => $this->timeoutMs / 1000,
                    'connect_timeout' => $this->timeoutMs / 1000,
                    'http_errors' => false,
                    'allow_redirects' => false,
                ]);
            } catch (\Throwable $erro) {
                if (!Transporte::falhaDeTransporte($erro)) {
                    RastroSemArgumentos::limpar($erro);
                    throw $erro;
                }
                $tempo = Transporte::ehTempo($erro);
                if (!$podeRepetir) {
                    throw PpidError::deRede($tempo, $this->timeoutMs);
                }
                $espera = RetryAfter::backoffMs($tentativa);
                $this->logger->warning('http.retentativa', ['caminho' => self::CAMINHO, 'tentativa' => $tentativa + 1, 'motivo' => $tempo ? 'tempo' : 'rede', 'esperaMs' => $espera]);
                $this->relogio->dormir($espera);
                continue;
            }
            $status = $resposta->getStatusCode();
            if ($status >= 200 && $status < 300) {
                $corpo = json_decode((string) $resposta->getBody(), true);
                $valor = is_array($corpo) ? ($corpo['access_token'] ?? null) : null;
                $expiresIn = is_array($corpo) ? ($corpo['expires_in'] ?? null) : null;
                if (!is_string($valor) || !(is_int($expiresIn) || is_float($expiresIn)) || !is_finite((float) $expiresIn) || $expiresIn < 0) {
                    throw new PpidError(status: $status, code: 'RESPOSTA_INVALIDA', title: 'Resposta de token inválida', detail: 'A troca de token não devolveu access_token e expires_in.');
                }
                $expiresIn = (int) $expiresIn;
                $this->logger->debug('token.trocado', ['expiraEmSegundos' => $expiresIn]);
                return [$valor, $expiresIn];
            }
            if (RetryAfter::retentavel($status) && $podeRepetir) {
                $espera = RetryAfter::ler($resposta->getHeaderLine('Retry-After') ?: null, $this->relogio->agora()) ?? RetryAfter::backoffMs($tentativa);
                $this->logger->warning('http.retentativa', ['caminho' => self::CAMINHO, 'tentativa' => $tentativa + 1, 'status' => $status, 'esperaMs' => $espera]);
                $this->relogio->dormir($espera);
                continue;
            }
            $erro = PpidError::deProblema($status, json_decode((string) $resposta->getBody(), true));
            $this->logger->warning('http.erro', ['caminho' => self::CAMINHO, 'status' => $status, 'code' => $erro->code]);
            throw $erro;
        }
    }

    /** @return array<string, mixed> */
    public function __debugInfo(): array
    {
        return ['urlBase' => $this->urlBase, 'cache' => $this->cache !== null ? $this->cache::class : null];
    }

    public function __serialize(): array
    {
        throw new \LogicException('ProvedorToken não é serializável.');
    }
}
