<?php

declare(strict_types=1);

namespace Ppid\Sdk\Testes\Ensaio;

use Psr\SimpleCache\CacheInterface;

/**
 * Cache PSR-16 em memória para os testes; guarda o valor serializado (como um cache compartilhado de verdade, sem
 * dividir objetos) e anota o TTL de cada gravação.
 */
final class ArrayCache implements CacheInterface
{
    /** @var array<string, string> */
    private array $itens = [];

    /** @var array<string, int|\DateInterval|null> */
    public array $ttls = [];

    public function get(string $key, mixed $default = null): mixed
    {
        return array_key_exists($key, $this->itens) ? unserialize($this->itens[$key]) : $default;
    }

    public function set(string $key, mixed $value, null|int|\DateInterval $ttl = null): bool
    {
        $this->itens[$key] = serialize($value);
        $this->ttls[$key] = $ttl;
        return true;
    }

    public function delete(string $key): bool
    {
        unset($this->itens[$key]);
        return true;
    }

    public function clear(): bool
    {
        $this->itens = [];
        return true;
    }

    public function getMultiple(iterable $keys, mixed $default = null): iterable
    {
        $saida = [];
        foreach ($keys as $chave) {
            $saida[$chave] = $this->get($chave, $default);
        }
        return $saida;
    }

    public function setMultiple(iterable $values, null|int|\DateInterval $ttl = null): bool
    {
        foreach ($values as $chave => $valor) {
            $this->set((string) $chave, $valor, $ttl);
        }
        return true;
    }

    public function deleteMultiple(iterable $keys): bool
    {
        foreach ($keys as $chave) {
            $this->delete($chave);
        }
        return true;
    }

    public function has(string $key): bool
    {
        return array_key_exists($key, $this->itens);
    }

    /** @return list<string> */
    public function chaves(): array
    {
        return array_keys($this->itens);
    }
}
