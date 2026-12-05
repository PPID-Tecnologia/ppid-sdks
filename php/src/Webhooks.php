<?php

declare(strict_types=1);

namespace Ppid\Sdk;

use StandardWebhooks\Webhook;

/**
 * Verificação dos webhooks da PPID (Standard Webhooks: `webhook-id`, `webhook-timestamp`, `webhook-signature`,
 * HMAC-SHA256 com segredo `whsec_…` em base64, tolerância de 5 min), pela biblioteca oficial
 * `standard-webhooks/standard-webhooks`.
 */
final class Webhooks
{
    private function __construct()
    {
    }

    /**
     * Confere a assinatura e devolve o evento JSON decodificado.
     *
     * @param string $corpo O corpo cru recebido, byte a byte, antes de qualquer `json_decode`
     *        (ex.: `file_get_contents('php://input')`, `$request->getContent()`, `(string) $request->getBody()`).
     * @param array<string, string|list<string>> $cabecalhos Cabeçalhos da requisição; nomes em qualquer caixa e valores
     *        em texto ou em lista (como `getHeaders()` do PSR-7).
     * @param string $segredo Segredo `whsec_…` do webhook.
     * @return array<mixed> o evento
     * @throws WebhookInvalido
     */
    public static function verificar(string $corpo, array $cabecalhos, #[\SensitiveParameter] string $segredo): array
    {
        try {
            $webhook = new Webhook($segredo);
        } catch (\Throwable) {
            throw new WebhookInvalido('segredo malformado');
        }
        try {
            $evento = $webhook->verify($corpo, self::normalizar($cabecalhos));
        } catch (\Throwable $erro) {
            throw new WebhookInvalido(self::motivo($erro));
        } finally {
            unset($webhook);
        }
        if (!is_array($evento)) {
            throw new WebhookInvalido('o corpo não é um objeto JSON');
        }
        return $evento;
    }

    /**
     * Nomes em minúsculas e um valor por cabeçalho (em lista, `webhook-signature` junta os valores com espaço, como
     * várias assinaturas; os outros ficam com o primeiro).
     *
     * @param array<string, string|list<string>> $cabecalhos
     * @return array<string, string>
     */
    private static function normalizar(array $cabecalhos): array
    {
        $normalizados = [];
        foreach ($cabecalhos as $nome => $valor) {
            $nome = strtolower(trim((string) $nome));
            if (is_array($valor)) {
                $valores = array_values(array_filter($valor, 'is_string'));
                if ($valores === []) {
                    continue;
                }
                $valor = $nome === 'webhook-signature' ? implode(' ', $valores) : $valores[0];
            }
            if (is_string($valor)) {
                $normalizados[$nome] = trim($valor);
            }
        }
        return $normalizados;
    }

    private static function motivo(\Throwable $erro): string
    {
        $mensagem = $erro->getMessage();
        if (preg_match('/missing required headers|invalid signature headers/i', $mensagem) === 1) {
            return 'cabeçalhos de assinatura ausentes ou inválidos';
        }
        if (stripos($mensagem, 'timestamp') !== false) {
            return 'carimbo de tempo fora da tolerância de 5 minutos';
        }
        return 'a assinatura não confere';
    }
}
