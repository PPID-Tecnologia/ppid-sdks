<?php

// Exemplo: criar um dossiê, aguardar o desfecho e ler o resultado.
// Uso (PHP 8.2+, no servidor): PPID_CHAVE=sbx_key_... PPID_PRODUTO=prd_... php dossie.php
// Requer: composer require ppid-tecnologia/sdk

declare(strict_types=1);

require __DIR__ . '/vendor/autoload.php';

use Ppid\Sdk\PpidClient;
use Ppid\Sdk\PpidClientOptions;
use Ppid\Sdk\PpidError;
use Ppid\Sdk\PpidTempoEsgotado;

$cliente = new PpidClient(new PpidClientOptions(chave: getenv('PPID_CHAVE') ?: ''));

try {
    $r = $cliente->dossies()->criarEAguardarResultado(
        getenv('PPID_PRODUTO') ?: '',
        ['cpf' => '00000000191'], // entradas do seu produto
        // cenarioSandbox: 'completo', // só na sandbox
    );
    echo "ambiente={$cliente->ambiente()} dossiê={$r->dossie->getId()} desfecho={$r->dossie->getOutcome()?->value()}\n";
} catch (PpidTempoEsgotado $e) {
    fwrite(STDERR, "o dossiê {$e->operacaoId} ainda não assentou; consulte depois com dossies()->obter\n");
    exit(1);
} catch (PpidError $e) {
    fwrite(STDERR, "erro {$e->status} {$e->code}: " . ($e->detail ?? $e->title) . " (correlação {$e->correlationId})\n");
    exit(1);
}
