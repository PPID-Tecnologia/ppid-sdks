<?php

declare(strict_types=1);

namespace Ppid\Sdk\Testes\Ensaio;

use Psr\Log\AbstractLogger;

/** Logger PSR-3 que guarda cada registro como uma linha JSON (nível, mensagem e contexto). */
final class LoggerMemoria extends AbstractLogger
{
    /** @var list<string> */
    public array $linhas = [];

    public function log($level, string|\Stringable $message, array $context = []): void
    {
        $this->linhas[] = json_encode(['nivel' => $level, 'evento' => (string) $message, 'dados' => $context], JSON_UNESCAPED_SLASHES | JSON_UNESCAPED_UNICODE);
    }

    public function tudo(): string
    {
        return implode("\n", $this->linhas);
    }
}
