<?php

declare(strict_types=1);

namespace Ppid\Sdk\Testes\Ensaio;

use Psr\SimpleCache\CacheInterface;

/** Cache PSR-16 fora do ar (ex.: Redis caído): toda operação lança. */
final class CacheComFalha implements CacheInterface
{
    public int $tentativas = 0;

    private function falhar(): never
    {
        $this->tentativas += 1;
        throw new \RuntimeException('Connection refused (redis://cache-interno:6379)');
    }

    public function get(string $key, mixed $default = null): mixed
    {
        $this->falhar();
    }

    public function set(string $key, mixed $value, null|int|\DateInterval $ttl = null): bool
    {
        $this->falhar();
    }

    public function delete(string $key): bool
    {
        $this->falhar();
    }

    public function clear(): bool
    {
        $this->falhar();
    }

    public function getMultiple(iterable $keys, mixed $default = null): iterable
    {
        $this->falhar();
    }

    public function setMultiple(iterable $values, null|int|\DateInterval $ttl = null): bool
    {
        $this->falhar();
    }

    public function deleteMultiple(iterable $keys): bool
    {
        $this->falhar();
    }

    public function has(string $key): bool
    {
        $this->falhar();
    }
}
