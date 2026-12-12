package br.com.ppid.sdk;

import static br.com.ppid.sdk.Ensaio.CAMINHO_TOKEN;
import static br.com.ppid.sdk.Ensaio.json;
import static br.com.ppid.sdk.Ensaio.problema;
import static br.com.ppid.sdk.Ensaio.tokenOk;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import br.com.ppid.sdk.Ensaio.Chamada;
import br.com.ppid.sdk.Ensaio.ChaveDeTeste;
import br.com.ppid.sdk.Ensaio.Manipulador;
import br.com.ppid.sdk.Ensaio.RelogioFalso;
import br.com.ppid.sdk.gerado.models.DossierDto;
import br.com.ppid.sdk.gerado.models.DossierDtoOutcome;
import br.com.ppid.sdk.gerado.models.FacematchResultDto;
import br.com.ppid.sdk.gerado.models.FacematchResultDtoEstado;
import br.com.ppid.sdk.gerado.models.LivenessPassivaResultadoDtoDesfecho;
import br.com.ppid.sdk.gerado.models.LivenessPassivaResultadoDtoEstado;
import br.com.ppid.sdk.gerado.models.LivenessResultDtoEstado;
import br.com.ppid.sdk.nucleo.PpidError;
import br.com.ppid.sdk.nucleo.PpidLogger;
import br.com.ppid.sdk.nucleo.PpidTempoEsgotado;
import br.com.ppid.sdk.produtos.Dossies;
import br.com.ppid.sdk.produtos.Facematch;
import br.com.ppid.sdk.produtos.Liveness;
import br.com.ppid.sdk.produtos.LivenessPassiva;
import br.com.ppid.sdk.produtos.OpcoesAguardar;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.SocketPolicy;
import okio.Buffer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

/** Matriz de comportamento das fachadas de produto (C13–C17, C19, parte de C18), contra um servidor HTTP de verdade. */
class ProdutosTest {
    private final List<Ensaio> abertos = new ArrayList<>();

    @AfterEach
    void fechar() throws Exception {
        for (Ensaio e : abertos) {
            e.close();
        }
        abertos.clear();
    }

    private static final String ID_DOSSIE = "dos_0aaaaaaaaaaaaaaaaaaaaaaaaa";
    private static final byte[] IMAGEM = {(byte) 0xff, (byte) 0xd8, (byte) 0xff, (byte) 0xe0, 1, 2, 3, 4, 5};
    private static final String IMAGEM_B64 = Base64.getEncoder().encodeToString(IMAGEM);
    private static final String AGORA = "2026-12-02T12:00:00.000Z";

    private static final class Cenario {
        final Ensaio srv;
        final ChaveDeTeste chave = Ensaio.gerarChave("sandbox");
        final PpidClient cliente;

        Cenario(List<Ensaio> abertos, Manipulador api, Consumer<PpidClient.Builder> ajustes) {
            srv = new Ensaio((c, n) -> CAMINHO_TOKEN.equals(c.caminho()) ? tokenOk(n + 1, 60) : api.tratar(c, n));
            abertos.add(srv);
            PpidClient.Builder b = PpidClient.builder().chave(chave.chave()).urlBase(srv.url());
            ajustes.accept(b);
            cliente = b.build();
        }
    }

    private Cenario montar(Manipulador api) {
        return new Cenario(abertos, api, b -> {
        });
    }

    private Cenario montar(Manipulador api, Consumer<PpidClient.Builder> ajustes) {
        return new Cenario(abertos, api, ajustes);
    }

    private static MockResponse derrubar() {
        return new MockResponse().setSocketPolicy(SocketPolicy.DISCONNECT_AFTER_REQUEST);
    }

    private static MockResponse semResposta() {
        return new MockResponse().setSocketPolicy(SocketPolicy.NO_RESPONSE);
    }

    private static JsonObject corpo(Chamada c) {
        return JsonParser.parseString(c.corpo()).getAsJsonObject();
    }

    private static String dossie(String estado, String outcome, String id) {
        return "{\"id\":\"" + id + "\",\"state\":\"" + estado + "\",\"product\":{\"id\":\"prd_x\",\"version\":1},"
                + "\"offer\":{\"id\":\"ofe_x\"},\"admittedAt\":\"" + AGORA + "\",\"deadline\":\"" + AGORA + "\","
                + "\"outcome\":" + (outcome == null ? "null" : "\"" + outcome + "\"") + ",\"dispatchedAt\":null,"
                + "\"settledAt\":null,\"resultAvailable\":" + (outcome != null) + ",\"cancelRequestedAt\":null}";
    }

    // ---- dossiês ----

    @Test
    void C13_aguardar_espera_o_Retry_After_e_devolve_o_dossie_assentado() {
        RelogioFalso relogio = new RelogioFalso();
        Cenario c = montar((ch, n) -> n < 2
                ? json(200, dossie("admitted", null, ID_DOSSIE)).setHeader("Retry-After", "1")
                : json(200, dossie("settled", "complete", ID_DOSSIE)), b -> b.relogio(relogio));
        DossierDto resultado = c.cliente.dossies().aguardar(ID_DOSSIE);
        assertEquals(DossierDtoOutcome.Complete, resultado.getOutcome());
        assertEquals(3, c.srv.doCaminho("GET", "/v1/dossies/" + ID_DOSSIE).size());
        assertEquals(List.of(1000L, 1000L), relogio.esperas);
    }

    @Test
    void C13_outcome_desconhecido_com_settledAt_conta_como_assentado() {
        Cenario c = montar((ch, n) -> json(200, dossie("settled", null, "dos_novo").replace("\"settledAt\":null",
                "\"settledAt\":\"" + AGORA + "\"").replace("\"outcome\":null", "\"outcome\":\"novo_valor\"")),
                b -> b.relogio(new RelogioFalso()));
        DossierDto d = c.cliente.dossies().aguardar("dos_novo");
        assertEquals(AGORA, d.getSettledAt());
        assertEquals(1, c.srv.doCaminho("GET", "/v1/dossies/dos_novo").size());
    }

    @Test
    void C13_sem_Retry_After_espera_2_s_entre_leituras() {
        RelogioFalso relogio = new RelogioFalso();
        Cenario c = montar((ch, n) -> json(200, n < 1 ? dossie("admitted", null, "dos_a") : dossie("settled", "complete", "dos_a")),
                b -> b.relogio(relogio));
        c.cliente.dossies().aguardar("dos_a");
        assertEquals(List.of(2000L), relogio.esperas);
    }

    @Test
    void C13_prazo_menor_que_o_necessario_da_PpidTempoEsgotado_com_o_id() {
        RelogioFalso relogio = new RelogioFalso();
        Cenario c = montar((ch, n) -> json(200, dossie("admitted", null, "dos_lento")).setHeader("Retry-After", "1"),
                b -> b.relogio(relogio));
        PpidTempoEsgotado erro = assertThrows(PpidTempoEsgotado.class,
                () -> c.cliente.dossies().aguardar("dos_lento", OpcoesAguardar.comPrazo(Duration.ofMillis(1500))));
        assertEquals("dos_lento", erro.operacaoId());
        // 1000 + 500 (o que sobra do prazo), com a última leitura no prazo.
        assertEquals(List.of(1000L, 500L), relogio.esperas);
        assertEquals(3, c.srv.doCaminho("GET", "/v1/dossies/dos_lento").size());
    }

    /** Roda {@code acao} numa thread, interrompe-a depois de {@code apos} ms e devolve o que ela lançou. */
    private static Throwable interrompida(long aposMs, Runnable acao, AtomicBoolean flagRestaurada) throws Exception {
        AtomicReference<Throwable> lancado = new AtomicReference<>();
        Thread t = new Thread(() -> {
            try {
                acao.run();
            } catch (Throwable e) {
                lancado.set(e);
            }
            flagRestaurada.set(Thread.currentThread().isInterrupted());
        });
        t.start();
        Thread.sleep(aposMs);
        t.interrupt();
        t.join(10_000);
        assertFalse(t.isAlive(), "a espera não terminou depois da interrupção");
        return lancado.get();
    }

    @Test
    void C13_interrupcao_da_thread_cancela_a_espera_e_restaura_a_flag() throws Exception {
        Cenario c = montar((ch, n) -> json(200, dossie("admitted", null, "dos_a")).setHeader("Retry-After", "30"));
        AtomicBoolean flag = new AtomicBoolean();
        long inicio = System.currentTimeMillis();
        Throwable erro = interrompida(300, () -> c.cliente.dossies().aguardar("dos_a"), flag);
        assertTrue(erro instanceof CancellationException, "veio " + erro);
        assertTrue(flag.get(), "a flag de interrupção deve ser restaurada");
        assertTrue(System.currentTimeMillis() - inicio < 3000);
    }

    @Test
    void C13_interrupcao_alcanca_a_leitura_em_voo() throws Exception {
        Cenario c = montar((ch, n) -> semResposta());
        AtomicBoolean flag = new AtomicBoolean();
        long inicio = System.currentTimeMillis();
        Throwable erro = interrompida(300, () -> c.cliente.dossies().aguardar("dos_a"), flag);
        assertTrue(erro instanceof CancellationException, "veio " + erro);
        assertTrue(flag.get());
        assertTrue(System.currentTimeMillis() - inicio < 2500, "demorou " + (System.currentTimeMillis() - inicio));
        assertEquals(1, c.srv.doCaminho("GET", "/v1/dossies/dos_a").size());
    }

    @Test
    void C13_prazo_vencido_com_o_GET_em_voo_vira_PpidTempoEsgotado_sem_esperar_o_timeout() {
        Cenario c = montar((ch, n) -> semResposta());
        long inicio = System.currentTimeMillis();
        PpidTempoEsgotado erro = assertThrows(PpidTempoEsgotado.class,
                () -> c.cliente.facematch().aguardar("fcm_a", OpcoesAguardar.comPrazo(Duration.ofMillis(300))));
        assertEquals("fcm_a", erro.operacaoId());
        assertTrue(System.currentTimeMillis() - inicio < 2500, "demorou " + (System.currentTimeMillis() - inicio));
        assertEquals(1, c.srv.doCaminho("GET", "/v1/facematch/fcm_a").size());
    }

    @Test
    void C13_criarEAguardarResultado_cria_com_Idempotency_Key_e_cenario_espera_e_le_o_resultado() {
        RelogioFalso relogio = new RelogioFalso();
        Cenario c = montar((ch, n) -> {
            if (ch.metodo().equals("POST") && ch.caminho().equals("/v1/dossies")) {
                return json(201, dossie("admitted", null, "dos_novo"));
            }
            if (ch.caminho().equals("/v1/dossies/dos_novo")) {
                return json(200, n < 1 ? dossie("dispatched", null, "dos_novo") : dossie("settled", "complete", "dos_novo"));
            }
            if (ch.caminho().equals("/v1/dossie-resultados/dos_novo")) {
                return json(200, "{\"id\":\"dos_novo\",\"response\":{}}");
            }
            return problema(404, "");
        }, b -> b.relogio(relogio));
        Dossies.DossieEResultado r = c.cliente.dossies().criarEAguardarResultado(Dossies.CriarParams.builder()
                .produtoId("prd_x")
                .entrada("cpf", "12345678909")
                .entrada("dados", Map.of("nome", "Fulano"))
                .cenarioSandbox("completo")
                .build());
        assertEquals(DossierDtoOutcome.Complete, r.dossie().getOutcome());
        assertEquals("dos_novo", r.resultado().getId());
        Chamada criacao = c.srv.doCaminho("POST", "/v1/dossies").get(0);
        assertTrue(criacao.cabecalho("Idempotency-Key").matches("^[0-9a-f-]{36}$"));
        assertEquals("completo", criacao.cabecalho("X-Sandbox-Scenario"));
        JsonObject corpo = corpo(criacao);
        assertEquals("prd_x", corpo.get("productId").getAsString());
        assertEquals("12345678909", corpo.getAsJsonObject("inputs").get("cpf").getAsString());
        assertEquals("Fulano", corpo.getAsJsonObject("inputs").getAsJsonObject("dados").get("nome").getAsString());
    }

    @Test
    void criar_respeita_a_chaveIdempotencia_informada_e_cancelar_devolve_o_dossie() {
        Cenario c = montar((ch, n) -> ch.caminho().endsWith("/cancel")
                ? json(202, dossie("admitted", null, "dos_a")) : json(200, dossie("admitted", null, "dos_a")));
        c.cliente.dossies().criar(Dossies.CriarParams.builder().produtoId("prd_x").chaveIdempotencia("minha-chave-1").build());
        assertEquals("minha-chave-1", c.srv.doCaminho("POST", "/v1/dossies").get(0).cabecalho("Idempotency-Key"));
        DossierDto cancelado = c.cliente.dossies().cancelar("dos_a");
        assertEquals("dos_a", cancelado.getId());
        assertEquals(1, c.srv.doCaminho("POST", "/v1/dossies/dos_a/cancel").size());
    }

    // ---- FaceMatch ----

    private static String facematch(String estado) {
        return "{\"id\":\"fcm_x\",\"estado\":\"" + estado + "\",\"decisao\":" + ("concluida".equals(estado) ? "\"match\"" : "null")
                + ",\"motivo\":null,\"score\":null,\"limiar\":null,\"qualidade\":null,\"tentativas\":1,\"concluidoEm\":null,"
                + "\"livenessSessionId\":null,\"origem\":null}";
    }

    private static final String OPERACAO_FACEMATCH =
            "{\"id\":\"fcm_x\",\"uploadToken\":\"upl-segredo-facematch\",\"expiraEm\":\"" + AGORA + "\"}";

    private static Facematch.VerificarParams.Builder verificacao() {
        return Facematch.VerificarParams.builder().documento(IMAGEM).selfie(IMAGEM_B64);
    }

    @Test
    void C14_cria_envia_com_o_uploadToken_e_aguarda_concluida() {
        RelogioFalso relogio = new RelogioFalso();
        List<String> linhas = new CopyOnWriteArrayList<>();
        PpidLogger logger = (nivel, evento, dados) -> linhas.add(nivel + " " + evento + " " + dados);
        Cenario c = montar((ch, n) -> {
            if (ch.metodo().equals("POST") && ch.caminho().equals("/v1/facematch")) {
                return json(201, OPERACAO_FACEMATCH);
            }
            if (ch.metodo().equals("POST")) {
                return json(202, "{\"tentativas\":1}");
            }
            return n < 2 ? json(200, facematch("processando")).setHeader("Retry-After", "1") : json(200, facematch("concluida"));
        }, b -> b.relogio(relogio).logger(logger));
        FacematchResultDto r = c.cliente.facematch().verificar(
                Facematch.VerificarParams.builder().documento(IMAGEM).selfie(IMAGEM_B64).cenarioSandbox("match").build());
        assertEquals(FacematchResultDtoEstado.Concluida, r.getEstado());
        Chamada abertura = c.srv.doCaminho("POST", "/v1/facematch").get(0);
        assertTrue(abertura.cabecalho("Idempotency-Key").matches("^[0-9a-f-]{36}$"));
        assertEquals("match", abertura.cabecalho("X-Sandbox-Scenario"));
        List<Chamada> envio = c.srv.doCaminho("POST", "/v1/facematch/fcm_x/imagens");
        assertEquals(1, envio.size());
        assertEquals("Bearer upl-segredo-facematch", envio.get(0).cabecalho("Authorization"));
        JsonObject imagens = corpo(envio.get(0));
        assertEquals(IMAGEM_B64, imagens.get("documento").getAsString());
        assertEquals(IMAGEM_B64, imagens.get("selfie").getAsString());
        assertEquals(List.of(1000L, 1000L), relogio.esperas);
        // C18: nem chave, nem segredo, nem tokens nos logs.
        String tudo = String.join("\n", linhas);
        for (String segredo : List.of(c.chave.chave(), c.chave.segredo(), "tok-1", "upl-segredo-facematch")) {
            assertFalse(tudo.contains(segredo), "o log vazou um segredo");
        }
    }

    @Test
    void C14_envio_sem_resposta_conexao_fechada_e_repetido_uma_vez() {
        Cenario c = montar((ch, n) -> {
            if (ch.metodo().equals("POST") && ch.caminho().equals("/v1/facematch")) {
                return json(201, OPERACAO_FACEMATCH);
            }
            if (ch.metodo().equals("POST")) {
                return n == 0 ? derrubar() : json(202, "{}");
            }
            return json(200, facematch("concluida"));
        }, b -> b.relogio(new RelogioFalso()));
        c.cliente.facematch().verificar(verificacao().build());
        assertEquals(2, c.srv.doCaminho("POST", "/v1/facematch/fcm_x/imagens").size());
    }

    @Test
    void C14_envio_derrubado_duas_vezes_da_erro_de_rede_sem_terceira_tentativa() {
        Cenario c = montar((ch, n) -> ch.metodo().equals("POST") && ch.caminho().equals("/v1/facematch")
                ? json(201, OPERACAO_FACEMATCH) : derrubar(), b -> b.relogio(new RelogioFalso()));
        PpidError erro = assertThrows(PpidError.class, () -> c.cliente.facematch().verificar(verificacao().build()));
        assertEquals("FALHA_DE_REDE", erro.code());
        assertFalse(erro.getMessage().contains("upl-segredo-facematch"));
        assertEquals(2, c.srv.doCaminho("POST", "/v1/facematch/fcm_x/imagens").size());
    }

    @Test
    void C14_409_OPERATION_NOT_OPEN_na_repeticao_com_estado_diferente_de_aberta_segue_aguardando() {
        Cenario c = montar((ch, n) -> {
            if (ch.metodo().equals("POST") && ch.caminho().equals("/v1/facematch")) {
                return json(201, OPERACAO_FACEMATCH);
            }
            if (ch.metodo().equals("POST")) {
                return n == 0 ? derrubar() : problema(409, "\"code\":\"OPERATION_NOT_OPEN\"");
            }
            return json(200, n < 1 ? facematch("processando") : facematch("concluida"));
        }, b -> b.relogio(new RelogioFalso()));
        FacematchResultDto r = c.cliente.facematch().verificar(verificacao().build());
        assertEquals(FacematchResultDtoEstado.Concluida, r.getEstado());
        assertEquals(2, c.srv.doCaminho("POST", "/v1/facematch/fcm_x/imagens").size());
    }

    @Test
    void C14_409_OPERATION_NOT_OPEN_com_a_operacao_ainda_aberta_e_erro() {
        Cenario c = montar((ch, n) -> {
            if (ch.metodo().equals("POST") && ch.caminho().equals("/v1/facematch")) {
                return json(201, OPERACAO_FACEMATCH);
            }
            if (ch.metodo().equals("POST")) {
                return n == 0 ? derrubar() : problema(409, "\"code\":\"OPERATION_NOT_OPEN\"");
            }
            return json(200, facematch("aberta"));
        });
        PpidError erro = assertThrows(PpidError.class, () -> c.cliente.facematch().verificar(verificacao().build()));
        assertEquals(409, erro.status());
        assertEquals("OPERATION_NOT_OPEN", erro.code());
    }

    @Test
    void C11b_imagem_grande_demais_da_PpidError_413_com_o_code_do_servidor_sem_repetir_o_envio() {
        Cenario c = montar((ch, n) -> ch.metodo().equals("POST") && ch.caminho().equals("/v1/facematch")
                ? json(201, OPERACAO_FACEMATCH) : problema(413, "\"code\":\"PAYLOAD_TOO_LARGE\""));
        PpidError erro = assertThrows(PpidError.class, () -> c.cliente.facematch().verificar(verificacao().build()));
        assertEquals(413, erro.status());
        assertEquals("PAYLOAD_TOO_LARGE", erro.code());
        assertEquals(1, c.srv.doCaminho("POST", "/v1/facematch/fcm_x/imagens").size());
    }

    @Test
    void C14_com_livenessSessionId_abre_com_a_sessao_e_nao_manda_selfie() {
        Cenario c = montar((ch, n) -> {
            if (ch.metodo().equals("POST") && ch.caminho().equals("/v1/facematch")) {
                return json(201, OPERACAO_FACEMATCH);
            }
            return ch.metodo().equals("POST") ? json(202, "{}") : json(200, facematch("concluida"));
        });
        c.cliente.facematch().verificar(
                Facematch.VerificarParams.builder().documento(IMAGEM).livenessSessionId("lvs_a").build());
        assertEquals("lvs_a", corpo(c.srv.doCaminho("POST", "/v1/facematch").get(0)).get("livenessSessionId").getAsString());
        JsonObject imagens = corpo(c.srv.doCaminho("POST", "/v1/facematch/fcm_x/imagens").get(0));
        assertEquals(IMAGEM_B64, imagens.get("documento").getAsString());
        assertFalse(imagens.has("selfie"));
    }

    @Test
    void imagem_em_texto_que_nao_e_base64_falha_antes_de_qualquer_chamada() {
        Cenario c = montar((ch, n) -> problema(500, ""));
        PpidError erro = assertThrows(PpidError.class,
                () -> Facematch.VerificarParams.builder().documento("isto não é base64!"));
        assertEquals("IMAGEM_INVALIDA", erro.code());
        assertEquals(0, c.srv.chamadas().size());
    }

    @Test
    void data_URL_e_aceita_como_base64() {
        Cenario c = montar((ch, n) -> {
            if (ch.metodo().equals("POST") && ch.caminho().equals("/v1/facematch")) {
                return json(201, OPERACAO_FACEMATCH);
            }
            return ch.metodo().equals("POST") ? json(202, "{}") : json(200, facematch("concluida"));
        });
        c.cliente.facematch().verificar(Facematch.VerificarParams.builder()
                .documento("data:image/jpeg;base64," + IMAGEM_B64).selfie(IMAGEM).build());
        assertEquals(IMAGEM_B64, corpo(c.srv.doCaminho("POST", "/v1/facematch/fcm_x/imagens").get(0)).get("documento").getAsString());
    }

    // ---- liveness passiva ----

    private static String passiva(String estado, String desfecho) {
        return "{\"id\":\"lvp_x\",\"estado\":\"" + estado + "\",\"desfecho\":" + (desfecho == null ? "null" : "\"" + desfecho + "\"")
                + ",\"nota\":\"0.9100\",\"criadoEm\":\"" + AGORA + "\",\"concluidoEm\":null}";
    }

    @Test
    void liveness_passiva_cria_envia_a_imagem_com_o_uploadToken_e_aguarda_concluida() {
        Cenario c = montar((ch, n) -> {
            if (ch.metodo().equals("POST") && ch.caminho().equals("/v1/liveness-passiva")) {
                return json(201, "{\"id\":\"lvp_x\",\"uploadToken\":\"upl-passiva\",\"expiraEm\":\"" + AGORA + "\"}");
            }
            if (ch.metodo().equals("POST")) {
                return json(200, passiva("processando", null));
            }
            return json(200, n < 1 ? passiva("processando", null) : passiva("concluida", "aprovada"));
        }, b -> b.relogio(new RelogioFalso()));
        var r = c.cliente.livenessPassiva().verificar(LivenessPassiva.VerificarParams.builder()
                .imagem(IMAGEM).modo(LivenessPassiva.Modo.SINCRONO).cenarioSandbox("aprovada").build());
        assertEquals(LivenessPassivaResultadoDtoDesfecho.Aprovada, r.getDesfecho());
        Chamada envio = c.srv.doCaminho("POST", "/v1/liveness-passiva/lvp_x/imagem").get(0);
        assertEquals("Bearer upl-passiva", envio.cabecalho("Authorization"));
        JsonObject corpo = corpo(envio);
        assertEquals(IMAGEM_B64, corpo.get("imagem").getAsString());
        assertEquals("sincrono", corpo.get("modo").getAsString());
        assertEquals("aprovada", c.srv.doCaminho("POST", "/v1/liveness-passiva").get(0).cabecalho("X-Sandbox-Scenario"));
    }

    @Test
    void liveness_passiva_o_envio_e_repetido_pelo_nucleo_quando_a_conexao_cai() {
        Cenario c = montar((ch, n) -> {
            if (ch.metodo().equals("POST") && ch.caminho().equals("/v1/liveness-passiva")) {
                return json(201, "{\"id\":\"lvp_x\",\"uploadToken\":\"upl-passiva\",\"expiraEm\":\"" + AGORA + "\"}");
            }
            if (ch.metodo().equals("POST")) {
                return n == 0 ? derrubar() : json(202, passiva("processando", null));
            }
            return json(200, passiva("concluida", "aprovada"));
        }, b -> b.relogio(new RelogioFalso()));
        c.cliente.livenessPassiva().verificar(LivenessPassiva.VerificarParams.builder().imagem(IMAGEM).build());
        assertEquals(2, c.srv.doCaminho("POST", "/v1/liveness-passiva/lvp_x/imagem").size());
    }

    // ---- liveness passiva pela página hospedada (abrirCaptura) ----

    private static final String CAPTURA_PASSIVA = "{\"id\":\"lvp_x\",\"uploadToken\":\"upl-segredo\",\"captureToken\":\"cap-segredo\","
            + "\"captureUrl\":\"https://acme.ppid.app.br/onboarding/liveness-passiva#t=cap-segredo\",\"expiraEm\":\"" + AGORA + "\"}";

    @Test
    void abrirCaptura_devolve_so_id_captureUrl_e_expiraEm_e_manda_returnUrl_e_estiloId_no_corpo() {
        Cenario c = montar((ch, n) -> json(201, CAPTURA_PASSIVA));
        LivenessPassiva.CapturaLivenessPassiva aberta = c.cliente.livenessPassiva().abrirCaptura(LivenessPassiva.AbrirCapturaParams.builder()
                .returnUrl("https://cliente.exemplo/volta").estiloId("est_x").cenarioSandbox("aprovada").build());
        List<String> componentes = Arrays.stream(LivenessPassiva.CapturaLivenessPassiva.class.getRecordComponents())
                .map(rc -> rc.getName()).sorted().toList();
        assertEquals(List.of("captureUrl", "expiraEm", "id"), componentes);
        assertEquals("lvp_x", aberta.id());
        assertEquals("https://acme.ppid.app.br/onboarding/liveness-passiva#t=cap-segredo", aberta.captureUrl());
        assertEquals(Instant.parse(AGORA), aberta.expiraEm().toInstant());
        assertFalse(aberta.toString().contains("upl-segredo"));
        Chamada pedido = c.srv.doCaminho("POST", "/v1/liveness-passiva").get(0);
        assertEquals(JsonParser.parseString("{\"returnUrl\":\"https://cliente.exemplo/volta\",\"estiloId\":\"est_x\"}"), corpo(pedido));
        assertNotNull(pedido.cabecalho("Idempotency-Key"));
        assertFalse(pedido.cabecalho("Idempotency-Key").isBlank());
        assertEquals("aprovada", pedido.cabecalho("X-Sandbox-Scenario"));
    }

    @Test
    void abrirCaptura_sem_parametros_manda_corpo_vazio() {
        Cenario c = montar((ch, n) -> json(201, CAPTURA_PASSIVA));
        c.cliente.livenessPassiva().abrirCaptura();
        assertEquals(new JsonObject(), corpo(c.srv.doCaminho("POST", "/v1/liveness-passiva").get(0)));
    }

    @Test
    void abrirCaptura_o_prazo_padrao_da_espera_e_expiraEm_mais_30_s() {
        RelogioFalso relogio = new RelogioFalso();
        Cenario c = montar((ch, n) -> ch.metodo().equals("POST")
                ? json(201, "{\"id\":\"lvp_x\",\"uploadToken\":\"u\",\"captureToken\":\"c\",\"captureUrl\":\"https://c/#t=c\",\"expiraEm\":\""
                        + Instant.ofEpochMilli(relogio.agora() + 300_000) + "\"}")
                : json(200, passiva("aguardando_envio", null)), b -> b.relogio(relogio));
        c.cliente.livenessPassiva().abrirCaptura();
        assertThrows(PpidTempoEsgotado.class, () -> c.cliente.livenessPassiva().aguardar("lvp_x"));
        assertEquals(330_000L, soma(relogio));
    }

    @Test
    void abrirCaptura_operacao_que_este_cliente_nao_abriu_continua_com_60_s_de_prazo_padrao() {
        RelogioFalso relogio = new RelogioFalso();
        Cenario c = montar((ch, n) -> json(200, passiva("aguardando_envio", null)), b -> b.relogio(relogio));
        assertThrows(PpidTempoEsgotado.class, () -> c.cliente.livenessPassiva().aguardar("lvp_outra"));
        assertEquals(60_000L, soma(relogio));
    }

    @Test
    void abrirCaptura_logo_depois_de_abrir_obter_repete_o_404_de_propagacao() {
        RelogioFalso relogio = new RelogioFalso();
        Cenario c = montar((ch, n) -> ch.metodo().equals("POST") ? json(201, CAPTURA_PASSIVA)
                : n < 1 ? problema(404, NAO_ENCONTRADA) : json(200, passiva("aguardando_envio", null)), b -> b.relogio(relogio));
        LivenessPassiva.CapturaLivenessPassiva aberta = c.cliente.livenessPassiva().abrirCaptura();
        assertEquals(LivenessPassivaResultadoDtoEstado.Aguardando_envio, c.cliente.livenessPassiva().obter(aberta.id()).getEstado());
        assertEquals(2, c.srv.doCaminho("GET", "/v1/liveness-passiva/lvp_x").size());
    }

    // ---- liveness ativa ----

    private static String sessao(String estado) {
        return "{\"id\":\"lvs_x\",\"estado\":\"" + estado + "\",\"decisao\":null,\"motivo\":null}";
    }

    @Test
    void C15_abrirSessao_devolve_so_id_captureUrl_e_expiraEm() {
        Cenario c = montar((ch, n) -> json(201, "{\"id\":\"lvs_x\",\"captureUrl\":\"https://captura.ppid.api.br/c#t=abc\","
                + "\"captureToken\":\"cap-segredo\",\"expiraEm\":\"" + AGORA + "\"}"));
        Liveness.SessaoLiveness aberta = c.cliente.liveness().abrirSessao(Liveness.AbrirSessaoParams.builder()
                .returnUrl("https://cliente.exemplo/volta").permitirPularCores(true).cenarioSandbox("x").build());
        List<String> componentes = Arrays.stream(Liveness.SessaoLiveness.class.getRecordComponents()).map(rc -> rc.getName()).sorted().toList();
        assertEquals(List.of("captureUrl", "expiraEm", "id"), componentes);
        assertEquals("lvs_x", aberta.id());
        assertEquals("https://captura.ppid.api.br/c#t=abc", aberta.captureUrl());
        assertEquals(Instant.parse(AGORA), aberta.expiraEm().toInstant());
        assertFalse(aberta.toString().contains("cap-segredo"));
        JsonObject corpo = corpo(c.srv.doCaminho("POST", "/v1/liveness/sessoes").get(0));
        assertEquals("https://cliente.exemplo/volta", corpo.get("returnUrl").getAsString());
        assertTrue(corpo.get("permitirPularCores").getAsBoolean());
        assertEquals("x", c.srv.doCaminho("POST", "/v1/liveness/sessoes").get(0).cabecalho("X-Sandbox-Scenario"));
    }

    @Test
    void liveness_obter_le_a_sessao() {
        Cenario c = montar((ch, n) -> json(200, sessao("criada")));
        assertEquals(LivenessResultDtoEstado.Criada, c.cliente.liveness().obter("lvs_x").getEstado());
    }

    @Test
    void C19_estado_final_expirada_antes_do_prazo_volta_na_hora() {
        RelogioFalso relogio = new RelogioFalso();
        Cenario c = montar((ch, n) -> json(200, sessao("expirada")), b -> b.relogio(relogio));
        var r = c.cliente.liveness().aguardar("lvs_x");
        assertEquals(LivenessResultDtoEstado.Expirada, r.getEstado());
        assertEquals(1, c.srv.doCaminho("GET", "/v1/liveness/sessoes/lvs_x").size());
        assertTrue(relogio.esperas.isEmpty());
    }

    @Test
    void liveness_espera_estados_nao_finais_e_o_prazo_padrao_e_expiraEm_mais_30_s() {
        RelogioFalso relogio = new RelogioFalso();
        Cenario c = montar((ch, n) -> ch.metodo().equals("POST")
                ? json(201, "{\"id\":\"lvs_x\",\"captureUrl\":\"https://c/\",\"captureToken\":\"t\",\"expiraEm\":\""
                        + Instant.ofEpochMilli(relogio.agora() + 10_000) + "\"}")
                : json(200, sessao("em_captura")), b -> b.relogio(relogio));
        c.cliente.liveness().abrirSessao();
        assertThrows(PpidTempoEsgotado.class, () -> c.cliente.liveness().aguardar("lvs_x"));
        assertEquals(40_000L, relogio.esperas.stream().mapToLong(Long::longValue).sum());
    }

    // ---- propagação ao KYC (operação admitida no Core, ainda não no KYC) ----

    private static final String NAO_PRONTA = "\"code\":\"OPERATION_NOT_READY\",\"retryable\":true";
    private static final String NAO_ENCONTRADA = "\"code\":\"RESOURCE_NOT_FOUND\",\"retryable\":false";
    private static final String OPERACAO_PASSIVA = "{\"id\":\"lvp_x\",\"uploadToken\":\"upl-passiva\",\"expiraEm\":\"" + AGORA + "\"}";
    private static final String SESSAO_ABERTA = "{\"id\":\"lvs_x\",\"captureUrl\":\"https://c/\",\"captureToken\":\"t\",\"expiraEm\":\"" + AGORA + "\"}";

    private static long soma(RelogioFalso relogio) {
        return relogio.esperas.stream().mapToLong(Long::longValue).sum();
    }

    @Test
    void propagacao_envio_do_FaceMatch_com_409_NOT_READY_duas_vezes_e_repetido_e_conclui() {
        RelogioFalso relogio = new RelogioFalso();
        Cenario c = montar((ch, n) -> {
            if (ch.metodo().equals("POST") && ch.caminho().equals("/v1/facematch")) {
                return json(201, OPERACAO_FACEMATCH);
            }
            if (ch.metodo().equals("POST")) {
                return n < 2 ? problema(409, NAO_PRONTA) : json(202, "{}");
            }
            return json(200, facematch("concluida"));
        }, b -> b.relogio(relogio));
        assertEquals(FacematchResultDtoEstado.Concluida, c.cliente.facematch().verificar(verificacao().build()).getEstado());
        List<Chamada> envios = c.srv.doCaminho("POST", "/v1/facematch/fcm_x/imagens");
        assertEquals(3, envios.size());
        // Mesmo corpo e mesmo uploadToken em todas as tentativas.
        assertEquals(1, envios.stream().map(Chamada::corpo).distinct().count());
        assertTrue(envios.stream().allMatch(e -> "Bearer upl-segredo-facematch".equals(e.cabecalho("Authorization"))));
        assertEquals(List.of(250L, 500L), relogio.esperas);
    }

    @Test
    void propagacao_envio_da_liveness_passiva_com_409_NOT_READY_duas_vezes_e_repetido_e_conclui() {
        RelogioFalso relogio = new RelogioFalso();
        Cenario c = montar((ch, n) -> {
            if (ch.metodo().equals("POST") && ch.caminho().equals("/v1/liveness-passiva")) {
                return json(201, OPERACAO_PASSIVA);
            }
            if (ch.metodo().equals("POST")) {
                return n < 2 ? problema(409, NAO_PRONTA) : json(202, passiva("processando", null));
            }
            return json(200, passiva("concluida", "aprovada"));
        }, b -> b.relogio(relogio));
        c.cliente.livenessPassiva().verificar(LivenessPassiva.VerificarParams.builder().imagem(IMAGEM).build());
        assertEquals(3, c.srv.doCaminho("POST", "/v1/liveness-passiva/lvp_x/imagem").size());
        assertEquals(List.of(250L, 500L), relogio.esperas);
    }

    @Test
    void propagacao_NOT_READY_ate_o_prazo_desiste_no_prazo_com_o_409() {
        RelogioFalso relogio = new RelogioFalso();
        Cenario c = montar((ch, n) -> ch.metodo().equals("POST") && ch.caminho().equals("/v1/facematch")
                ? json(201, OPERACAO_FACEMATCH) : problema(409, NAO_PRONTA), b -> b.relogio(relogio));
        PpidError erro = assertThrows(PpidError.class,
                () -> c.cliente.facematch().verificar(verificacao().prazo(Duration.ofMillis(3000)).build()));
        assertEquals(409, erro.status());
        assertEquals("OPERATION_NOT_READY", erro.code());
        // 250 + 500 + 1000 + 1250 (o que sobra do prazo); a última tentativa é no prazo.
        assertEquals(List.of(250L, 500L, 1000L, 1250L), relogio.esperas);
        assertEquals(5, c.srv.doCaminho("POST", "/v1/facematch/fcm_x/imagens").size());
    }

    @Test
    void propagacao_NOT_READY_sem_prazo_informado_desiste_em_15_s() {
        RelogioFalso relogio = new RelogioFalso();
        Cenario c = montar((ch, n) -> ch.metodo().equals("POST") && ch.caminho().equals("/v1/liveness-passiva")
                ? json(201, OPERACAO_PASSIVA) : problema(409, NAO_PRONTA), b -> b.relogio(relogio));
        PpidError erro = assertThrows(PpidError.class,
                () -> c.cliente.livenessPassiva().verificar(LivenessPassiva.VerificarParams.builder().imagem(IMAGEM).build()));
        assertEquals("OPERATION_NOT_READY", erro.code());
        assertEquals(15_000L, soma(relogio));
        assertEquals(2000L, relogio.esperas.stream().mapToLong(Long::longValue).max().orElse(0));
    }

    @Test
    void propagacao_interrupcao_da_thread_cancela_a_espera_pela_propagacao() {
        RelogioFalso base = new RelogioFalso();
        // Relógio que é "interrompido" na segunda espera, como se a thread fosse interrompida durante o sono.
        br.com.ppid.sdk.nucleo.Relogio relogio = new br.com.ppid.sdk.nucleo.Relogio() {
            @Override
            public long agora() {
                return base.agora();
            }

            @Override
            public void dormir(long ms) throws InterruptedException {
                if (base.esperas.size() == 1) {
                    throw new InterruptedException();
                }
                base.dormir(ms);
            }
        };
        Cenario c = montar((ch, n) -> ch.metodo().equals("POST") && ch.caminho().equals("/v1/facematch")
                ? json(201, OPERACAO_FACEMATCH) : problema(409, NAO_PRONTA), b -> b.relogio(relogio));
        try {
            assertThrows(CancellationException.class, () -> c.cliente.facematch().verificar(verificacao().build()));
            assertTrue(Thread.currentThread().isInterrupted(), "a flag de interrupção foi restaurada");
        } finally {
            Thread.interrupted();
        }
        assertEquals(2, c.srv.doCaminho("POST", "/v1/facematch/fcm_x/imagens").size());
    }

    @Test
    void propagacao_409_com_outro_code_nao_e_repetido() {
        RelogioFalso relogio = new RelogioFalso();
        Cenario c = montar((ch, n) -> ch.metodo().equals("POST") && ch.caminho().equals("/v1/facematch")
                ? json(201, OPERACAO_FACEMATCH) : problema(409, "\"code\":\"OPERATION_NOT_OPEN\""), b -> b.relogio(relogio));
        PpidError erro = assertThrows(PpidError.class, () -> c.cliente.facematch().verificar(verificacao().build()));
        assertEquals("OPERATION_NOT_OPEN", erro.code());
        assertEquals(1, c.srv.doCaminho("POST", "/v1/facematch/fcm_x/imagens").size());
        assertTrue(relogio.esperas.isEmpty());
    }

    @Test
    void propagacao_obter_logo_depois_de_abrir_a_sessao_repete_o_404_e_le_a_sessao() {
        RelogioFalso relogio = new RelogioFalso();
        Cenario c = montar((ch, n) -> ch.metodo().equals("POST") ? json(201, SESSAO_ABERTA)
                : n < 1 ? problema(404, NAO_ENCONTRADA) : json(200, sessao("criada")), b -> b.relogio(relogio));
        Liveness.SessaoLiveness aberta = c.cliente.liveness().abrirSessao();
        assertEquals(LivenessResultDtoEstado.Criada, c.cliente.liveness().obter(aberta.id()).getEstado());
        assertEquals(2, c.srv.doCaminho("GET", "/v1/liveness/sessoes/lvs_x").size());
        assertEquals(List.of(250L), relogio.esperas);
    }

    @Test
    void propagacao_aguardar_logo_depois_de_criar_repete_o_404() {
        RelogioFalso relogio = new RelogioFalso();
        Cenario c = montar((ch, n) -> {
            if (ch.metodo().equals("POST") && ch.caminho().equals("/v1/facematch")) {
                return json(201, OPERACAO_FACEMATCH);
            }
            if (ch.metodo().equals("POST")) {
                return json(202, "{}");
            }
            return n < 2 ? problema(404, NAO_ENCONTRADA) : json(200, facematch("concluida"));
        }, b -> b.relogio(relogio));
        assertEquals(FacematchResultDtoEstado.Concluida, c.cliente.facematch().verificar(verificacao().build()).getEstado());
        assertEquals(3, c.srv.doCaminho("GET", "/v1/facematch/fcm_x").size());
        assertEquals(List.of(250L, 500L), relogio.esperas);
    }

    /** Relógio falso que lança {@link InterruptedException} na espera de número {@code naEspera} (a partir de 0). */
    private static br.com.ppid.sdk.nucleo.Relogio interrompidoNa(RelogioFalso base, int naEspera) {
        return new br.com.ppid.sdk.nucleo.Relogio() {
            @Override
            public long agora() {
                return base.agora();
            }

            @Override
            public void dormir(long ms) throws InterruptedException {
                if (base.esperas.size() == naEspera) {
                    throw new InterruptedException();
                }
                base.dormir(ms);
            }
        };
    }

    @Test
    void propagacao_prazo_maior_que_15_s_a_espera_no_envio_ainda_para_em_15_s() {
        RelogioFalso relogio = new RelogioFalso();
        Cenario c = montar((ch, n) -> ch.metodo().equals("POST") && ch.caminho().equals("/v1/facematch")
                ? json(201, OPERACAO_FACEMATCH) : problema(409, NAO_PRONTA), b -> b.relogio(relogio));
        PpidError erro = assertThrows(PpidError.class,
                () -> c.cliente.facematch().verificar(verificacao().prazo(Duration.ofSeconds(120)).build()));
        assertEquals("OPERATION_NOT_READY", erro.code());
        assertEquals(15_000L, soma(relogio));
    }

    @Test
    void propagacao_C14_com_NOT_READY_409_depois_resposta_perdida_depois_reenvio_unico_aceito() {
        RelogioFalso relogio = new RelogioFalso();
        Cenario c = montar((ch, n) -> {
            if (ch.metodo().equals("POST") && ch.caminho().equals("/v1/facematch")) {
                return json(201, OPERACAO_FACEMATCH);
            }
            if (ch.metodo().equals("POST")) {
                return n == 0 ? problema(409, NAO_PRONTA) : n == 1 ? derrubar() : json(202, "{}");
            }
            return json(200, facematch("concluida"));
        }, b -> b.relogio(relogio));
        assertEquals(FacematchResultDtoEstado.Concluida, c.cliente.facematch().verificar(verificacao().build()).getEstado());
        assertEquals(3, c.srv.doCaminho("POST", "/v1/facematch/fcm_x/imagens").size());
        assertEquals(List.of(250L), relogio.esperas);
    }

    @Test
    void propagacao_404_com_outro_code_num_id_recem_criado_nao_e_tolerado() {
        RelogioFalso relogio = new RelogioFalso();
        Cenario c = montar((ch, n) -> ch.metodo().equals("POST") ? json(201, SESSAO_ABERTA)
                : problema(404, "\"code\":\"NOT_FOUND\""), b -> b.relogio(relogio));
        c.cliente.liveness().abrirSessao();
        assertEquals("NOT_FOUND", assertThrows(PpidError.class, () -> c.cliente.liveness().obter("lvs_x")).code());
        assertEquals(1, c.srv.doCaminho("GET", "/v1/liveness/sessoes/lvs_x").size());
        assertTrue(relogio.esperas.isEmpty());
    }

    @Test
    void propagacao_interrupcao_durante_a_espera_do_404_no_obter() {
        RelogioFalso base = new RelogioFalso();
        Cenario c = montar((ch, n) -> ch.metodo().equals("POST") ? json(201, SESSAO_ABERTA) : problema(404, NAO_ENCONTRADA),
                b -> b.relogio(interrompidoNa(base, 0)));
        c.cliente.liveness().abrirSessao();
        try {
            assertThrows(CancellationException.class, () -> c.cliente.liveness().obter("lvs_x"));
            assertTrue(Thread.currentThread().isInterrupted(), "a flag de interrupção foi restaurada");
        } finally {
            Thread.interrupted();
        }
        assertEquals(1, c.srv.doCaminho("GET", "/v1/liveness/sessoes/lvs_x").size());
    }

    @Test
    void propagacao_interrupcao_durante_a_espera_do_404_no_aguardar() {
        RelogioFalso base = new RelogioFalso();
        Cenario c = montar((ch, n) -> ch.metodo().equals("POST") ? json(201, SESSAO_ABERTA) : problema(404, NAO_ENCONTRADA),
                b -> b.relogio(interrompidoNa(base, 0)));
        c.cliente.liveness().abrirSessao();
        try {
            assertThrows(CancellationException.class, () -> c.cliente.liveness().aguardar("lvs_x"));
            assertTrue(Thread.currentThread().isInterrupted(), "a flag de interrupção foi restaurada");
        } finally {
            Thread.interrupted();
        }
        assertEquals(1, c.srv.doCaminho("GET", "/v1/liveness/sessoes/lvs_x").size());
    }

    @Test
    void propagacao_aguardar_com_prazo_menor_que_a_janela_da_PpidTempoEsgotado() {
        RelogioFalso relogio = new RelogioFalso();
        Cenario c = montar((ch, n) -> ch.metodo().equals("POST") ? json(201, SESSAO_ABERTA) : problema(404, NAO_ENCONTRADA),
                b -> b.relogio(relogio));
        c.cliente.liveness().abrirSessao();
        PpidTempoEsgotado erro = assertThrows(PpidTempoEsgotado.class,
                () -> c.cliente.liveness().aguardar("lvs_x", OpcoesAguardar.comPrazo(Duration.ofMillis(1000))));
        assertEquals("lvs_x", erro.operacaoId());
        assertEquals(List.of(250L, 500L, 250L), relogio.esperas);
        assertEquals(4, c.srv.doCaminho("GET", "/v1/liveness/sessoes/lvs_x").size());
    }

    @Test
    void propagacao_aberturas_e_leituras_em_paralelo_toleram_o_404_de_cada_id() throws Exception {
        RelogioFalso relogio = new RelogioFalso();
        Cenario c = montar((ch, n) -> {
            if (ch.metodo().equals("POST")) {
                return json(201, "{\"id\":\"lvs_" + n + "\",\"captureUrl\":\"https://c/\",\"captureToken\":\"t\",\"expiraEm\":\"" + AGORA + "\"}");
            }
            return n < 1 ? problema(404, NAO_ENCONTRADA) : json(200, sessao("criada"));
        }, b -> b.relogio(relogio));
        int quantas = 16;
        java.util.concurrent.ExecutorService pool = java.util.concurrent.Executors.newFixedThreadPool(8);
        try {
            List<java.util.concurrent.Future<String>> futuros = new ArrayList<>();
            for (int i = 0; i < quantas; i++) {
                futuros.add(pool.submit(() -> {
                    Liveness.SessaoLiveness s = c.cliente.liveness().abrirSessao();
                    assertEquals(LivenessResultDtoEstado.Criada, c.cliente.liveness().obter(s.id()).getEstado());
                    return s.id();
                }));
            }
            List<String> ids = new ArrayList<>();
            for (java.util.concurrent.Future<String> f : futuros) {
                ids.add(f.get(30, java.util.concurrent.TimeUnit.SECONDS));
            }
            assertEquals(quantas, ids.stream().distinct().count());
            for (String id : ids) {
                assertEquals(2, c.srv.doCaminho("GET", "/v1/liveness/sessoes/" + id).size());
            }
        } finally {
            pool.shutdownNow();
        }
    }

    @Test
    void propagacao_obter_de_id_desconhecido_da_404_na_hora_sem_repetir() {
        RelogioFalso relogio = new RelogioFalso();
        Cenario c = montar((ch, n) -> problema(404, NAO_ENCONTRADA), b -> b.relogio(relogio));
        assertEquals(404, assertThrows(PpidError.class, () -> c.cliente.liveness().obter("lvs_outro")).status());
        assertEquals(404, assertThrows(PpidError.class, () -> c.cliente.facematch().obter("fcm_outro")).status());
        assertEquals(404, assertThrows(PpidError.class, () -> c.cliente.livenessPassiva().obter("lvp_outro")).status());
        assertEquals(404, assertThrows(PpidError.class, () -> c.cliente.facematch().aguardar("fcm_outro")).status());
        assertEquals(4, c.srv.chamadas().stream().filter(ch -> ch.metodo().equals("GET")).count());
        assertTrue(relogio.esperas.isEmpty());
    }

    @Test
    void propagacao_404_que_passa_da_janela_de_15_s_sobe() {
        RelogioFalso relogio = new RelogioFalso();
        Cenario c = montar((ch, n) -> ch.metodo().equals("POST") ? json(201, SESSAO_ABERTA) : problema(404, NAO_ENCONTRADA),
                b -> b.relogio(relogio));
        c.cliente.liveness().abrirSessao();
        assertEquals(404, assertThrows(PpidError.class, () -> c.cliente.liveness().obter("lvs_x")).status());
        assertEquals(15_000L, soma(relogio));
        // Janela vencida: a próxima leitura do mesmo id não espera mais.
        int quantas = c.srv.doCaminho("GET", "/v1/liveness/sessoes/lvs_x").size();
        assertEquals(404, assertThrows(PpidError.class, () -> c.cliente.liveness().aguardar("lvs_x")).status());
        assertEquals(quantas + 1, c.srv.doCaminho("GET", "/v1/liveness/sessoes/lvs_x").size());
        assertEquals(15_000L, soma(relogio));
    }

    // ---- PpidError.erros ----

    @Test
    void PpidError_expoe_os_erros_por_campo_do_problem_json_400() {
        Cenario c = montar((ch, n) -> problema(400, "\"code\":\"VALIDATION_FAILED\",\"correlationId\":\"cor-1\",\"errors\":["
                + "{\"pointer\":\"/inputs/cnpj\",\"code\":\"INVALID_FORMAT\",\"detail\":\"Use só dígitos.\",\"value\":\"nao-deve-aparecer\"},"
                + "{\"pointer\":\"/productId\",\"code\":\"REQUIRED\"}]"));
        PpidError erro = assertThrows(PpidError.class,
                () -> c.cliente.dossies().criar(Dossies.CriarParams.builder().produtoId("prd_x").build()));
        assertEquals(400, erro.status());
        assertEquals(List.of(new br.com.ppid.sdk.nucleo.ErroCampo("/inputs/cnpj", "INVALID_FORMAT", "Use só dígitos."),
                new br.com.ppid.sdk.nucleo.ErroCampo("/productId", "REQUIRED", null)), erro.erros());
        assertThrows(UnsupportedOperationException.class, () -> erro.erros().clear());
        assertFalse(erro.erros().toString().contains("nao-deve-aparecer"));
    }

    @Test
    void PpidError_sem_errors_no_corpo_tem_erros_vazio() {
        Cenario c = montar((ch, n) -> problema(404, "\"code\":\"NOT_FOUND\""));
        PpidError erro = assertThrows(PpidError.class, () -> c.cliente.dossies().obter("dos_a"));
        assertTrue(erro.erros().isEmpty());
        assertTrue(new PpidError(0, "X", null, null, false).erros().isEmpty());
    }

    // ---- PDF ----

    private static byte[] pdf() {
        byte[] miolo = new byte[200_000];
        Arrays.fill(miolo, (byte) 7);
        byte[] cabeca = "%PDF-1.7\n".getBytes();
        byte[] fim = "\n%%EOF".getBytes();
        byte[] tudo = new byte[cabeca.length + miolo.length + fim.length];
        System.arraycopy(cabeca, 0, tudo, 0, cabeca.length);
        System.arraycopy(miolo, 0, tudo, cabeca.length, miolo.length);
        System.arraycopy(fim, 0, tudo, cabeca.length + miolo.length, fim.length);
        return tudo;
    }

    @Test
    void C17_relatorioPdf_devolve_um_stream_com_os_mesmos_bytes_servidos() throws IOException {
        byte[] pdf = pdf();
        Cenario c = montar((ch, n) -> new MockResponse().setResponseCode(200).setHeader("Content-Type", "application/pdf")
                .setBody(new Buffer().write(pdf)));
        try (InputStream in = c.cliente.facematch().relatorioPdf("fcm_x")) {
            assertArrayEquals(pdf, in.readAllBytes());
        }
        try (InputStream in = c.cliente.liveness().relatorioPdf("lvs_x")) {
            assertArrayEquals(pdf, in.readAllBytes());
        }
        assertEquals("Bearer tok-1", c.srv.doCaminho("GET", "/v1/facematch/fcm_x/relatorio.pdf").get(0).cabecalho("Authorization"));
        assertEquals(1, c.srv.doCaminho("GET", "/v1/liveness/sessoes/lvs_x/relatorio.pdf").size());
    }

    @Test
    void C17_o_timeout_nao_corta_a_leitura_do_corpo_depois_dos_cabecalhos() throws IOException {
        byte[] pdf = Arrays.copyOf(pdf(), 3000);
        Cenario c = montar((ch, n) -> new MockResponse().setResponseCode(200).setHeader("Content-Type", "application/pdf")
                .setBody(new Buffer().write(pdf)).throttleBody(1000, 700, java.util.concurrent.TimeUnit.MILLISECONDS),
                b -> b.timeout(Duration.ofMillis(250)));
        try (InputStream in = c.cliente.facematch().relatorioPdf("fcm_x")) {
            assertArrayEquals(pdf, in.readAllBytes());
        }
    }

    @Test
    void C17_erro_na_busca_do_PDF_vira_PpidError() {
        Cenario c = montar((ch, n) -> problema(404, "\"code\":\"NOT_FOUND\""));
        PpidError erro = assertThrows(PpidError.class, () -> c.cliente.facematch().relatorioPdf("fcm_x"));
        assertEquals(404, erro.status());
        assertEquals("NOT_FOUND", erro.code());
    }

    @Test
    void as_fachadas_nao_revelam_segredos_no_toString() {
        Cenario c = montar((ch, n) -> problema(500, ""));
        for (Object o : List.of(c.cliente.dossies(), c.cliente.facematch(), c.cliente.livenessPassiva(), c.cliente.liveness())) {
            assertFalse(o.toString().contains(c.chave.segredo()));
            assertNotNull(o.toString());
        }
    }
}
