package br.com.ppid.sdk;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.standardwebhooks.Webhook;
import com.standardwebhooks.exceptions.EmptyWebhookSecretException;
import com.standardwebhooks.exceptions.WebhookVerificationException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Verificação de webhooks pela biblioteca oficial Standard Webhooks (cabeçalhos {@code webhook-id},
 * {@code webhook-timestamp} e {@code webhook-signature}; HMAC-SHA256 com segredo {@code whsec_…} em base64;
 * tolerância de 5 minutos; várias assinaturas separadas por espaço).
 */
public final class Webhooks {
    private Webhooks() {
    }

    /**
     * Confere a assinatura e devolve o evento JSON.
     *
     * @param corpo      corpo cru recebido, antes de qualquer interpretação (UTF-8)
     * @param cabecalhos cabeçalhos da requisição (nomes sem diferença de caixa)
     * @param segredo    segredo do endpoint ({@code whsec_…})
     * @return o evento como árvore JSON (Gson), sem perda de precisão nos números
     * @throws WebhookInvalido assinatura ausente, malformada, fora da tolerância ou que não confere
     */
    public static JsonObject verificar(byte[] corpo, Map<String, String> cabecalhos, String segredo) {
        if (corpo == null || cabecalhos == null) {
            throw new WebhookInvalido("corpo ou cabeçalhos ausentes");
        }
        Webhook webhook;
        try {
            webhook = new Webhook(segredo);
        } catch (EmptyWebhookSecretException | RuntimeException e) {
            throw new WebhookInvalido("segredo malformado");
        }
        String texto = new String(corpo, StandardCharsets.UTF_8);
        Map<String, List<String>> porNome = new java.util.HashMap<>();
        for (Map.Entry<String, String> e : cabecalhos.entrySet()) {
            if (e.getKey() != null && e.getValue() != null) {
                porNome.computeIfAbsent(e.getKey(), k -> new ArrayList<>()).add(e.getValue());
            }
        }
        try {
            webhook.verify(texto, porNome);
        } catch (WebhookVerificationException e) {
            throw new WebhookInvalido(motivoDe(e.getMessage()));
        } catch (RuntimeException e) {
            throw new WebhookInvalido("a assinatura não confere");
        }
        try {
            JsonElement evento = JsonParser.parseString(texto);
            if (!evento.isJsonObject()) {
                throw new WebhookInvalido("o corpo não é um objeto JSON");
            }
            return evento.getAsJsonObject();
        } catch (JsonParseException e) {
            throw new WebhookInvalido("o corpo não é JSON");
        }
    }

    private static String motivoDe(String mensagem) {
        String m = mensagem == null ? "" : mensagem.toLowerCase(java.util.Locale.ROOT);
        if (m.contains("missing required headers") || m.contains("signature header")) {
            return "cabeçalhos de assinatura ausentes ou inválidos";
        }
        if (m.contains("timestamp")) {
            return "carimbo de tempo fora da tolerância de 5 minutos";
        }
        return "a assinatura não confere";
    }
}
