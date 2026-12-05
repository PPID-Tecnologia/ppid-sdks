<?php

declare(strict_types=1);

namespace Ppid\Sdk;

/** Webhook com assinatura ausente, malformada, vencida (mais de 5 min) ou que não confere, ou corpo que não é JSON. */
class WebhookInvalido extends \RuntimeException
{
    public function __construct(string $motivo)
    {
        parent::__construct("Webhook inválido: $motivo.");
        RastroSemArgumentos::limpar($this);
    }
}
