<?php

declare(strict_types=1);

namespace Ppid\Sdk\Produtos;

use Ppid\Sdk\Nucleo\Relogio;

/**
 * Ids criados por esta fachada e o instante da criação (relógio injetado). Uma operação biométrica é admitida no Core
 * e só chega ao KYC pelo outbox, alguns centésimos de segundo depois: nessa janela a leitura volta 404. Só ids daqui,
 * dentro da janela, têm o 404 tolerado. Entradas fora da janela saem a cada registro, então o mapa não cresce sem
 * limite.
 *
 * @internal
 */
final class IdsRecentes
{
    /** Janela de propagação: até quando, depois da criação por este cliente, um 404 ainda é "não chegou". */
    public const JANELA_PROPAGACAO_MS = 15_000;

    /** @var array<string, int> id ⇒ instante da criação (ms) */
    private array $criadas = [];

    public function __construct(private readonly Relogio $relogio)
    {
    }

    public function registrar(string $id): void
    {
        $agora = $this->relogio->agora();
        foreach ($this->criadas as $chave => $em) {
            if ($agora - $em >= self::JANELA_PROPAGACAO_MS) {
                unset($this->criadas[$chave]);
            }
        }
        $this->criadas[$id] = $agora;
    }

    /** Quantos ids estão no registro. */
    public function tamanho(): int
    {
        return count($this->criadas);
    }

    /** Fim da janela de propagação do id (ms), ou `null` se o id não foi criado aqui (ou a janela já passou). */
    public function limite(string $id): ?int
    {
        $em = $this->criadas[$id] ?? null;
        if ($em === null) {
            return null;
        }
        $limite = $em + self::JANELA_PROPAGACAO_MS;
        if ($this->relogio->agora() >= $limite) {
            unset($this->criadas[$id]);
            return null;
        }
        return $limite;
    }

    /** @return array{tamanho: int} */
    public function __debugInfo(): array
    {
        return ['tamanho' => $this->tamanho()];
    }
}
