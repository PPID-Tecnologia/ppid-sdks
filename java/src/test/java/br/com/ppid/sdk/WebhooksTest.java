package br.com.ppid.sdk;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.google.gson.JsonObject;
import com.standardwebhooks.Webhook;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

/** C16: verificação de webhooks (Standard Webhooks). */
class WebhooksTest {
    private static final String SEGREDO = "whsec_" + Base64.getEncoder().encodeToString("segredo-de-teste-do-sdk-0123456789".getBytes(StandardCharsets.UTF_8));
    private static final String OUTRO_SEGREDO = "whsec_" + Base64.getEncoder().encodeToString("outro-segredo-de-teste-9876543210".getBytes(StandardCharsets.UTF_8));
    private static final String CORPO = "{\"type\":\"dossie.assentado\",\"data\":{\"id\":\"dos_1\",\"numero\":12345678901234567}}";

    private static String assinar(String segredo, String id, long segundos, String corpo) throws Exception {
        return new Webhook(segredo).sign(id, segundos, corpo);
    }

    private static Map<String, String> cabecalhos(String id, long segundos, String assinatura) {
        Map<String, String> h = new HashMap<>();
        h.put("webhook-id", id);
        h.put("webhook-timestamp", Long.toString(segundos));
        h.put("webhook-signature", assinatura);
        return h;
    }

    private static long agora() {
        return System.currentTimeMillis() / 1000;
    }

    private static byte[] bytes(String s) {
        return s.getBytes(StandardCharsets.UTF_8);
    }

    @Test
    void C16_assinatura_valida_devolve_o_evento_json() throws Exception {
        long ts = agora();
        JsonObject evento = Webhooks.verificar(bytes(CORPO), cabecalhos("msg_1", ts, assinar(SEGREDO, "msg_1", ts, CORPO)), SEGREDO);
        assertEquals("dossie.assentado", evento.get("type").getAsString());
        assertEquals("dos_1", evento.getAsJsonObject("data").get("id").getAsString());
        // Números grandes não perdem precisão (árvore JSON, não Map de Double).
        assertEquals("12345678901234567", evento.getAsJsonObject("data").get("numero").getAsBigDecimal().toPlainString());
    }

    @Test
    void C16_nomes_de_cabecalho_sem_diferenca_de_caixa() throws Exception {
        long ts = agora();
        Map<String, String> h = new HashMap<>();
        h.put("Webhook-Id", "msg_1");
        h.put("WEBHOOK-TIMESTAMP", Long.toString(ts));
        h.put("Webhook-Signature", assinar(SEGREDO, "msg_1", ts, CORPO));
        assertEquals("dossie.assentado", Webhooks.verificar(bytes(CORPO), h, SEGREDO).get("type").getAsString());
    }

    @Test
    void C16_varias_assinaturas_com_uma_valida_e_aceito() throws Exception {
        long ts = agora();
        String valida = assinar(SEGREDO, "msg_1", ts, CORPO);
        String falsa = assinar(OUTRO_SEGREDO, "msg_1", ts, CORPO);
        assertTrue(Webhooks.verificar(bytes(CORPO), cabecalhos("msg_1", ts, falsa + " " + valida), SEGREDO).has("type"));
        assertTrue(Webhooks.verificar(bytes(CORPO), cabecalhos("msg_1", ts, valida + " " + falsa), SEGREDO).has("type"));
    }

    @Test
    void C16_assinatura_errada_e_recusada() throws Exception {
        long ts = agora();
        WebhookInvalido erro = assertThrows(WebhookInvalido.class,
                () -> Webhooks.verificar(bytes(CORPO), cabecalhos("msg_1", ts, assinar(OUTRO_SEGREDO, "msg_1", ts, CORPO)), SEGREDO));
        assertFalse(erro.getMessage().contains(SEGREDO));
    }

    @Test
    void C16_corpo_alterado_e_recusado() throws Exception {
        long ts = agora();
        String assinatura = assinar(SEGREDO, "msg_1", ts, CORPO);
        assertThrows(WebhookInvalido.class, () -> Webhooks.verificar(bytes(CORPO + " "), cabecalhos("msg_1", ts, assinatura), SEGREDO));
    }

    @Test
    void C16_timestamp_com_mais_de_5_minutos_e_recusado_no_passado_e_no_futuro() throws Exception {
        long velho = agora() - 6 * 60;
        long futuro = agora() + 6 * 60;
        assertThrows(WebhookInvalido.class,
                () -> Webhooks.verificar(bytes(CORPO), cabecalhos("msg_1", velho, assinar(SEGREDO, "msg_1", velho, CORPO)), SEGREDO));
        assertThrows(WebhookInvalido.class,
                () -> Webhooks.verificar(bytes(CORPO), cabecalhos("msg_1", futuro, assinar(SEGREDO, "msg_1", futuro, CORPO)), SEGREDO));
        long quaseVelho = agora() - 4 * 60;
        assertTrue(Webhooks.verificar(bytes(CORPO), cabecalhos("msg_1", quaseVelho, assinar(SEGREDO, "msg_1", quaseVelho, CORPO)), SEGREDO).has("type"));
    }

    @Test
    void C16_cabecalho_ausente_e_recusado() throws Exception {
        long ts = agora();
        for (String faltando : new String[] {"webhook-id", "webhook-timestamp", "webhook-signature"}) {
            Map<String, String> h = cabecalhos("msg_1", ts, assinar(SEGREDO, "msg_1", ts, CORPO));
            h.remove(faltando);
            assertThrows(WebhookInvalido.class, () -> Webhooks.verificar(bytes(CORPO), h, SEGREDO), faltando);
        }
        assertThrows(WebhookInvalido.class, () -> Webhooks.verificar(bytes(CORPO), new HashMap<>(), SEGREDO));
    }

    @Test
    void C16_segredo_malformado_e_corpo_que_nao_e_json_sao_recusados_sem_vazar_o_segredo() throws Exception {
        long ts = agora();
        WebhookInvalido erro = assertThrows(WebhookInvalido.class,
                () -> Webhooks.verificar(bytes(CORPO), cabecalhos("msg_1", ts, assinar(SEGREDO, "msg_1", ts, CORPO)), ""));
        assertFalse(erro.getMessage().contains(SEGREDO));
        String lixo = "isto não é json";
        assertThrows(WebhookInvalido.class,
                () -> Webhooks.verificar(bytes(lixo), cabecalhos("msg_1", ts, assinar(SEGREDO, "msg_1", ts, lixo)), SEGREDO));
    }
}
