<?php

declare(strict_types=1);

namespace Ppid\Sdk;

use GuzzleHttp\ClientInterface;
use Ppid\Sdk\Nucleo\Relogio;
use Psr\Log\LoggerInterface;
use Psr\SimpleCache\CacheInterface;

/**
 * Opções do {@see PpidClient}. A chave fica guardada em `\SensitiveParameterValue`: não aparece em `var_dump`,
 * `print_r`, `var_export` nem `json_encode`, e as opções não são serializáveis.
 */
final class PpidClientOptions implements \JsonSerializable
{
    private readonly \SensitiveParameterValue $chave;

    /**
     * @param string $chave Chave de API (`sbx_key_…` ou `live_key_…`).
     * @param string $urlBase Padrão `https://ppid.api.br`.
     * @param int $timeoutMs Tempo máximo de cada tentativa, em ms. Padrão 30000; precisa ser maior que zero.
     * @param int $maxRetentativas Retentativas além da primeira tentativa. Padrão 3 (4 tentativas); não pode ser negativo.
     * @param CacheInterface|null $cache Cache PSR-16 do token, compartilhável entre processos (ex.: Redis do Laravel).
     *        Item `ppid_sdk.token.<40 hex do SHA-256 de urlBase|id:chave>`, TTL `expires_in − 10 s`. Falha do cache não derruba a chamada.
     * @param LoggerInterface|null $logger Logger PSR-3; nunca recebe chave, segredo nem token.
     * @param Relogio|null $relogio Relógio injetável (testes). Padrão: o relógio do sistema.
     * @param ClientInterface|null $http Cliente Guzzle de transporte (proxy, CA própria, mTLS), usado na troca de token
     *        e nas chamadas à API; a cadeia do SDK (erro, idempotência, retentativa, token) e o `timeoutMs` ficam por cima.
     */
    public function __construct(
        #[\SensitiveParameter] string $chave,
        public readonly string $urlBase = PpidClient::URL_BASE_PADRAO,
        public readonly int $timeoutMs = 30_000,
        public readonly int $maxRetentativas = 3,
        public readonly ?CacheInterface $cache = null,
        public readonly ?LoggerInterface $logger = null,
        public readonly ?Relogio $relogio = null,
        public readonly ?ClientInterface $http = null,
    ) {
        $this->chave = new \SensitiveParameterValue($chave);
    }

    /** @internal Usada pelo {@see PpidClient}. */
    public function chave(): string
    {
        return $this->chave->getValue();
    }

    /** @return array<string, mixed> */
    public function __debugInfo(): array
    {
        return ['urlBase' => $this->urlBase, 'timeoutMs' => $this->timeoutMs, 'maxRetentativas' => $this->maxRetentativas];
    }

    /** @return array<string, mixed> */
    public function jsonSerialize(): array
    {
        return $this->__debugInfo();
    }

    public function __serialize(): array
    {
        throw new \LogicException('PpidClientOptions não é serializável.');
    }
}
