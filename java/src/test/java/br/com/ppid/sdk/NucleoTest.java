package br.com.ppid.sdk;

import static br.com.ppid.sdk.Ensaio.CAMINHO_TOKEN;
import static br.com.ppid.sdk.Ensaio.json;
import static br.com.ppid.sdk.Ensaio.problema;
import static br.com.ppid.sdk.Ensaio.tokenOk;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import br.com.ppid.sdk.Ensaio.ChaveDeTeste;
import br.com.ppid.sdk.Ensaio.Chamada;
import br.com.ppid.sdk.Ensaio.Manipulador;
import br.com.ppid.sdk.Ensaio.RelogioFalso;
import br.com.ppid.sdk.gerado.models.AdmitDossierDto;
import br.com.ppid.sdk.gerado.models.AdmitDossierDtoInputs;
import br.com.ppid.sdk.gerado.models.DossierDto;
import br.com.ppid.sdk.gerado.models.FacematchImagesDto;
import br.com.ppid.sdk.nucleo.PpidError;
import br.com.ppid.sdk.nucleo.PpidLogger;
import br.com.ppid.sdk.nucleo.RetryAfter;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.SocketPolicy;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

/** Matriz de comportamento do núcleo (C01–C12, C07b, C11b, C18, C20), contra um servidor HTTP de verdade. */
class NucleoTest {
    private final List<Ensaio> abertos = new ArrayList<>();

    @AfterEach
    void fechar() throws Exception {
        for (Ensaio e : abertos) {
            e.close();
        }
        abertos.clear();
    }

    private static final Manipulador TOKEN_PADRAO = (c, n) -> tokenOk(n + 1, 60);

    /** Cenário: servidor com a rota de token embutida e um cliente apontado para ele. */
    private final class Cenario {
        final Ensaio srv;
        final ChaveDeTeste chave = Ensaio.gerarChave("sandbox");
        final PpidClient cliente;

        Cenario(Manipulador api, Manipulador token, Consumer<PpidClient.Builder> ajustes) {
            srv = new Ensaio((c, n) -> CAMINHO_TOKEN.equals(c.caminho()) ? token.tratar(c, n) : api.tratar(c, n));
            abertos.add(srv);
            PpidClient.Builder b = PpidClient.builder().chave(chave.chave()).urlBase(srv.url());
            ajustes.accept(b);
            cliente = b.build();
        }

        int trocas() {
            return srv.doCaminho("POST", CAMINHO_TOKEN).size();
        }

        List<Chamada> dossies() {
            return srv.doCaminho("GET", "/v1/dossies");
        }

        void listar() {
            cliente.api().v1().dossies().get();
        }
    }

    private Cenario montar(Manipulador api) {
        return new Cenario(api, TOKEN_PADRAO, b -> {
        });
    }

    private Cenario montar(Manipulador api, Consumer<PpidClient.Builder> ajustes) {
        return new Cenario(api, TOKEN_PADRAO, ajustes);
    }

    private Cenario montar(Manipulador api, Manipulador token, Consumer<PpidClient.Builder> ajustes) {
        return new Cenario(api, token, ajustes);
    }

    private static final Manipulador LISTA = (c, n) -> json(200, "{\"itens\":[]}");

    /** Executa e devolve o {@code PpidError} lançado, sem desembrulhar nada: o erro tem de chegar direto. */
    private static PpidError falha(Executable acao) {
        Throwable t = assertThrows(Throwable.class, acao);
        assertTrue(t instanceof PpidError, "era esperado PpidError direto, veio " + t);
        return (PpidError) t;
    }

    // ---- C01–C05 ----

    @Test
    void C01_troca_chave_por_token_e_segue_com_bearer() {
        Cenario c = montar(LISTA);
        c.listar();
        List<Chamada> trocas = c.srv.doCaminho("POST", CAMINHO_TOKEN);
        assertEquals(1, trocas.size());
        String esperado = "Basic " + Base64.getEncoder().encodeToString((c.chave.clientId() + ":" + c.chave.chave()).getBytes());
        assertEquals(esperado, trocas.get(0).cabecalho("Authorization"));
        assertEquals("grant_type=client_credentials", trocas.get(0).corpo());
        assertTrue(trocas.get(0).cabecalho("Content-Type").contains("application/x-www-form-urlencoded"));
        assertEquals(1, c.dossies().size());
        assertEquals("Bearer tok-1", c.dossies().get(0).cabecalho("Authorization"));
    }

    @Test
    void C02_duas_chamadas_dentro_da_validade_fazem_uma_troca() {
        Cenario c = montar(LISTA);
        c.listar();
        c.listar();
        assertEquals(1, c.trocas());
    }

    @Test
    void C03_token_de_60_s_e_renovado_quando_faltam_9_s() {
        RelogioFalso relogio = new RelogioFalso();
        Cenario c = montar(LISTA, b -> b.relogio(relogio));
        c.listar();
        relogio.avancar(49_000);
        c.listar();
        assertEquals(1, c.trocas());
        relogio.avancar(2_000); // 51 s no total
        c.listar();
        assertEquals(2, c.trocas());
        assertEquals("Bearer tok-2", c.dossies().get(2).cabecalho("Authorization"));
    }

    @Test
    void C04_uma_troca_com_chamadas_concorrentes() throws Exception {
        Cenario c = montar(LISTA, (ch, n) -> tokenOk(n + 1, 60).setBodyDelay(150, TimeUnit.MILLISECONDS), b -> {
        });
        int threads = 10;
        ExecutorService pool = Executors.newFixedThreadPool(threads);
        try {
            CountDownLatch largada = new CountDownLatch(1);
            List<Future<Void>> futuros = new ArrayList<>();
            for (int i = 0; i < threads; i++) {
                futuros.add(pool.submit((Callable<Void>) () -> {
                    largada.await();
                    c.listar();
                    return null;
                }));
            }
            largada.countDown();
            for (Future<Void> f : futuros) {
                f.get(20, TimeUnit.SECONDS);
            }
        } finally {
            pool.shutdownNow();
        }
        assertEquals(1, c.trocas());
        assertEquals(threads, c.dossies().size());
    }

    @Test
    void C05_401_invalida_o_token_troca_de_novo_e_repete_uma_vez() {
        Cenario c = montar((ch, n) -> "Bearer tok-1".equals(ch.cabecalho("Authorization"))
                ? problema(401, "\"code\":\"UNAUTHORIZED\"")
                : json(200, "{\"itens\":[]}"));
        c.listar();
        assertEquals(2, c.trocas());
        assertEquals(List.of("Bearer tok-1", "Bearer tok-2"),
                c.dossies().stream().map(x -> x.cabecalho("Authorization")).toList());
    }

    @Test
    void C05_segundo_401_vira_PpidError_401() {
        Cenario c = montar((ch, n) -> problema(401, "\"code\":\"UNAUTHORIZED\""));
        PpidError erro = falha(c::listar);
        assertEquals(401, erro.status());
        assertEquals(2, c.trocas());
        assertEquals(2, c.dossies().size());
    }

    // ---- C06 ----

    @Test
    void C06_troca_com_401_invalid_client_nao_repete() {
        Cenario c = montar(LISTA, (ch, n) -> problema(401, "\"code\":\"invalid_client\""), b -> {
        });
        PpidError erro = falha(c::listar);
        assertEquals(401, erro.status());
        assertEquals("invalid_client", erro.code());
        assertEquals(1, c.trocas());
        assertEquals(0, c.dossies().size());
    }

    @Test
    void C06_troca_com_403_ENVIRONMENT_NOT_ALLOWED_nao_repete() {
        Cenario c = montar(LISTA, (ch, n) -> problema(403, "\"code\":\"ENVIRONMENT_NOT_ALLOWED\""), b -> {
        });
        PpidError erro = falha(c::listar);
        assertEquals(403, erro.status());
        assertEquals("ENVIRONMENT_NOT_ALLOWED", erro.code());
        assertEquals(1, c.trocas());
    }

    @Test
    void C06_troca_com_429_slow_down_e_Retry_After_1_espera_ao_menos_1_s_e_repete() {
        RelogioFalso relogio = new RelogioFalso();
        Cenario c = montar(LISTA,
                (ch, n) -> n == 0 ? problema(429, "\"code\":\"slow_down\"").setHeader("Retry-After", "1") : tokenOk(n, 60),
                b -> b.relogio(relogio));
        c.listar();
        assertEquals(2, c.trocas());
        assertTrue(relogio.esperas.get(0) >= 1000);
    }

    // ---- C07 ----

    @Test
    void C07_503_com_Retry_After_1_espera_ao_menos_1_s_de_verdade_e_tem_sucesso() {
        Cenario c = montar((ch, n) -> n == 0 ? problema(503, "").setHeader("Retry-After", "1") : json(200, "{\"itens\":[]}"));
        c.listar();
        List<Chamada> l = c.dossies();
        assertEquals(2, l.size());
        assertTrue(l.get(1).chegouEm() - l.get(0).chegouEm() >= 950, "esperou " + (l.get(1).chegouEm() - l.get(0).chegouEm()));
    }

    private void repetido(int status, boolean comRetryAfter) {
        RelogioFalso relogio = new RelogioFalso();
        Cenario c = montar((ch, n) -> {
            if (n != 0) {
                return json(200, "{\"itens\":[]}");
            }
            MockResponse r = problema(status, "");
            return comRetryAfter ? r.setHeader("Retry-After", "1") : r;
        }, b -> b.relogio(relogio));
        c.listar();
        assertEquals(2, c.dossies().size());
        if (comRetryAfter) {
            assertEquals(1000L, relogio.esperas.get(0));
        } else {
            assertTrue(relogio.esperas.get(0) >= 250 && relogio.esperas.get(0) <= 500, "backoff " + relogio.esperas.get(0));
        }
    }

    @Test
    void C07_429_e_repetido_com_Retry_After() {
        repetido(429, true);
    }

    @Test
    void C07_502_e_repetido_com_backoff() {
        repetido(502, false);
    }

    @Test
    void C07_504_e_repetido_com_backoff() {
        repetido(504, false);
    }

    @Test
    void C07_conexao_fechada_sem_resposta_e_repetida() {
        RelogioFalso relogio = new RelogioFalso();
        Cenario c = montar((ch, n) -> n == 0
                ? new MockResponse().setSocketPolicy(SocketPolicy.DISCONNECT_AFTER_REQUEST)
                : json(200, "{\"itens\":[]}"), b -> b.relogio(relogio));
        c.listar();
        assertEquals(2, c.dossies().size());
        assertEquals(1, relogio.esperas.size());
    }

    @Test
    void C07b_Retry_After_em_data_HTTP_2_s_a_frente_espera_ate_a_data() {
        RelogioFalso relogio = new RelogioFalso();
        // IMF-fixdate com dia de dois dígitos (o RFC_1123_DATE_TIME do JDK não zera à esquerda).
        String data = java.time.format.DateTimeFormatter
                .ofPattern("EEE, dd MMM yyyy HH:mm:ss 'GMT'", java.util.Locale.ENGLISH)
                .format(java.time.Instant.ofEpochMilli(relogio.agora() + 2000).atOffset(java.time.ZoneOffset.UTC));
        Cenario c = montar((ch, n) -> n == 0 ? problema(503, "").setHeader("Retry-After", data) : json(200, "{\"itens\":[]}"),
                b -> b.relogio(relogio));
        c.listar();
        assertEquals(2000L, relogio.esperas.get(0));
    }

    @Test
    void C07b_so_aceita_data_em_IMF_fixdate() {
        long agora = java.time.Instant.parse("2026-12-02T12:00:00Z").toEpochMilli();
        assertEquals(5000L, RetryAfter.ler("Wed, 02 Dec 2026 12:00:05 GMT", agora));
        assertNull(RetryAfter.ler("Wednesday, 02-Dec-26 12:00:05 GMT", agora));
        assertNull(RetryAfter.ler("2026-12-02T12:00:05Z", agora));
        assertNull(RetryAfter.ler("Wed Dec  2 12:00:05 2026", agora));
        assertEquals(3000L, RetryAfter.ler("3", agora));
        assertEquals(60_000L, RetryAfter.ler("3600", agora));
        assertNull(RetryAfter.ler(null, agora));
        assertNull(RetryAfter.ler("", agora));
    }

    @Test
    void C07_backoff_tem_base_500_teto_8_s_e_jitter_de_50_a_100_por_cento() {
        assertEquals(250L, RetryAfter.backoffMs(0, () -> 0.0));
        assertEquals(500L, RetryAfter.backoffMs(0, () -> 1.0));
        assertEquals(8000L, RetryAfter.backoffMs(10, () -> 1.0));
        assertEquals(4000L, RetryAfter.backoffMs(10, () -> 0.0));
    }

    // ---- C08–C10 ----

    @Test
    void C08_quatro_503_com_o_padrao_de_3_retentativas_dao_PpidError_503_apos_4_tentativas() {
        RelogioFalso relogio = new RelogioFalso();
        Cenario c = montar((ch, n) -> problema(503, "\"code\":\"SERVICE_UNAVAILABLE\""), b -> b.relogio(relogio));
        PpidError erro = falha(c::listar);
        assertEquals(503, erro.status());
        assertEquals(4, c.dossies().size());
        assertEquals(3, relogio.esperas.size());
    }

    @Test
    void C09_POST_dossies_sem_chave_informada_leva_Idempotency_Key_UUID_v4_igual_nas_duas_tentativas() {
        RelogioFalso relogio = new RelogioFalso();
        Cenario c = montar((ch, n) -> n == 0 ? problema(503, "") : json(201, "{\"id\":\"dos_1\"}"), b -> b.relogio(relogio));
        DossierDto dossie = c.cliente.api().v1().dossies().post(novoDossie());
        assertEquals("dos_1", dossie.getId());
        List<Chamada> chamadas = c.srv.doCaminho("POST", "/v1/dossies");
        assertEquals(2, chamadas.size());
        String chave = chamadas.get(0).cabecalho("Idempotency-Key");
        assertNotNull(chave);
        assertTrue(chave.matches("^[0-9a-f]{8}-[0-9a-f]{4}-4[0-9a-f]{3}-[89ab][0-9a-f]{3}-[0-9a-f]{12}$"), chave);
        assertEquals(chave, chamadas.get(1).cabecalho("Idempotency-Key"));
    }

    @Test
    void C09_chave_de_idempotencia_informada_e_respeitada() {
        Cenario c = montar((ch, n) -> json(201, "{\"id\":\"dos_1\"}"));
        c.cliente.api().v1().dossies().post(novoDossie(), cfg -> cfg.headers.add("Idempotency-Key", "minha-chave-1"));
        assertEquals("minha-chave-1", c.srv.doCaminho("POST", "/v1/dossies").get(0).cabecalho("Idempotency-Key"));
    }

    private static AdmitDossierDto novoDossie() {
        AdmitDossierDto corpo = new AdmitDossierDto();
        corpo.setProductId("prd_1");
        corpo.setInputs(new AdmitDossierDtoInputs());
        return corpo;
    }

    private static FacematchImagesDto imagens() {
        FacematchImagesDto corpo = new FacematchImagesDto();
        corpo.setDocumento(new byte[] {1, 2, 3});
        return corpo;
    }

    @Test
    void C10_POST_de_envio_de_imagens_recebe_503_e_nao_repete() {
        Cenario c = montar((ch, n) -> problema(503, "\"code\":\"SERVICE_UNAVAILABLE\""));
        PpidError erro = falha(() -> c.cliente.api().v1().facematch().byId("fcm_1").imagens().post(imagens()));
        assertEquals(503, erro.status());
        assertEquals(1, c.srv.doCaminho("POST", "/v1/facematch/fcm_1/imagens").size());
    }

    // ---- C11 ----

    @Test
    void C11_problem_json_vira_PpidError_com_todos_os_campos_e_sem_chave_nem_token_no_texto() {
        Cenario c = montar((ch, n) -> problema(404,
                "\"code\":\"NOT_FOUND\",\"title\":\"Não encontrado\",\"detail\":\"O dossiê não existe.\","
                        + "\"retryable\":false,\"correlationId\":\"cor_123\"").setHeader("Content-Type", "application/problem+json; charset=utf-8"));
        PpidError erro = falha(() -> c.cliente.api().v1().dossies().byDossierId("dos_x").get());
        assertEquals(404, erro.status());
        assertEquals("NOT_FOUND", erro.code());
        assertEquals("Não encontrado", erro.title());
        assertEquals("O dossiê não existe.", erro.detail());
        assertFalse(erro.retryable());
        assertEquals("cor_123", erro.correlationId());
        String texto = erro.getMessage() + " " + erro + " " + java.util.Arrays.toString(erro.getStackTrace());
        assertFalse(texto.contains(c.chave.chave()));
        assertFalse(texto.contains(c.chave.segredo()));
        assertFalse(texto.contains("tok-1"));
    }

    @Test
    void C11b_413_com_PAYLOAD_TOO_LARGE_vira_PpidError_413_sem_retentativa() {
        Cenario c = montar((ch, n) -> problema(413, "\"code\":\"PAYLOAD_TOO_LARGE\",\"title\":\"Imagem grande demais\""));
        PpidError erro = falha(() -> c.cliente.api().v1().facematch().byId("fcm_1").imagens().post(imagens()));
        assertEquals(413, erro.status());
        assertEquals("PAYLOAD_TOO_LARGE", erro.code());
        assertEquals(1, c.srv.doCaminho("POST", "/v1/facematch/fcm_1/imagens").size());
    }

    // ---- C12 ----

    @Test
    void C12_chave_malformada_falha_na_construcao_sem_rede_e_sem_a_chave_na_mensagem() {
        String boa = Ensaio.gerarChave("sandbox").chave();
        String ultimo = boa.substring(boa.length() - 1);
        List<String> ruins = List.of(
                "abc",
                boa.replaceFirst("^sbx_key_", ""),
                boa.substring(0, boa.length() - 1), // CRC curto
                boa.substring(0, boa.length() - 1) + ("0".equals(ultimo) ? "1" : "0"), // CRC errado
                boa.replace("sbx_key_", "xyz_key_"));
        for (String ruim : ruins) {
            PpidError erro = assertThrows(PpidError.class,
                    () -> PpidClient.builder().chave(ruim).urlBase("http://127.0.0.1:1").build());
            assertEquals("CHAVE_INVALIDA", erro.code());
            assertFalse(erro.getMessage().contains(ruim));
        }
        assertThrows(PpidError.class, () -> PpidClient.builder().build());
    }

    @Test
    void C12_chave_valida_informa_o_ambiente() {
        assertEquals("sandbox", PpidClient.builder().chave(Ensaio.gerarChave("sandbox").chave()).build().ambiente());
        assertEquals("producao", PpidClient.builder().chave(Ensaio.gerarChave("producao").chave()).build().ambiente());
    }

    // ---- C18 ----

    @Test
    void C18_o_logger_nunca_recebe_chave_segredo_access_token_nem_uploadToken() {
        List<String> linhas = new CopyOnWriteArrayList<>();
        PpidLogger logger = (nivel, evento, dados) -> linhas.add(nivel + " " + evento + " " + dados);
        RelogioFalso relogio = new RelogioFalso();
        Cenario c = montar((ch, n) -> {
            if ("POST".equals(ch.metodo()) && "/v1/dossies".equals(ch.caminho())) {
                return n == 0 ? problema(503, "") : json(201, "{\"id\":\"dos_1\"}");
            }
            if ("/v1/facematch".equals(ch.caminho())) {
                return json(201, "{\"id\":\"fcm_1\",\"uploadToken\":\"upl-super-secreto\"}");
            }
            if ("/v1/dossies/dos_x".equals(ch.caminho())) {
                return problema(404, "\"code\":\"NOT_FOUND\"");
            }
            return n == 0 ? problema(401, "") : problema(503, "");
        }, b -> b.relogio(relogio).logger(logger));
        c.cliente.api().v1().dossies().post(novoDossie());
        falha(() -> c.cliente.api().v1().dossies().byDossierId("dos_x").get());
        falha(c::listar);
        String tudo = String.join("\n", linhas);
        assertFalse(linhas.isEmpty());
        assertTrue(tudo.contains("http.retentativa"), tudo);
        assertTrue(tudo.contains("http.erro"), tudo);
        assertTrue(tudo.contains("token.trocado"), tudo);
        for (String segredo : List.of(c.chave.chave(), c.chave.segredo(), "tok-", "upl-super-secreto", "Bearer", "Basic")) {
            assertFalse(tudo.contains(segredo), "vazou " + segredo);
        }
    }

    @Test
    void C18_chave_e_token_nao_aparecem_no_toString_do_cliente_nem_dos_internos() {
        Cenario c = montar(LISTA);
        c.listar(); // deixa um token em cache
        List<String> saidas = List.of(
                String.valueOf(c.cliente),
                c.cliente.toString(),
                String.valueOf(c.cliente.interno()),
                String.valueOf(c.cliente.interno().provedorToken()),
                String.valueOf(c.cliente.interno().relogio()),
                String.valueOf(c.cliente.api()),
                String.valueOf(PpidClient.builder().chave(c.chave.chave())));
        for (String saida : saidas) {
            assertFalse(saida.contains(c.chave.chave()), saida);
            assertFalse(saida.contains(c.chave.segredo()), saida);
            assertFalse(saida.contains("tok-1"), saida);
            assertFalse(saida.contains(Base64.getEncoder().encodeToString((c.chave.clientId() + ":" + c.chave.chave()).getBytes())), saida);
        }
    }

    // ---- C20 ----

    @Test
    void C20_servidor_que_aceita_e_nao_responde_com_timeout_200_repete_e_termina_com_PpidError_de_tempo_em_menos_de_4_s() {
        RelogioFalso relogio = new RelogioFalso(); // as esperas do backoff não são o que se mede aqui
        Cenario c = montar((ch, n) -> new MockResponse().setSocketPolicy(SocketPolicy.NO_RESPONSE),
                b -> b.relogio(relogio).timeout(Duration.ofMillis(200)));
        long inicio = System.currentTimeMillis();
        PpidError erro = falha(c::listar);
        assertTrue(System.currentTimeMillis() - inicio < 4000, "demorou " + (System.currentTimeMillis() - inicio) + " ms");
        assertEquals("TEMPO_ESGOTADO", erro.code());
        assertEquals(0, erro.status());
        assertTrue(erro.retryable());
        assertEquals(4, c.dossies().size());
    }

    // ---- Cliente HTTP substituível ----

    @Test
    void cliente_http_informado_e_usado_na_troca_de_token_e_na_chamada_a_api_com_a_cadeia_valendo() {
        List<String> vistos = new CopyOnWriteArrayList<>();
        okhttp3.OkHttpClient meu = new okhttp3.OkHttpClient.Builder()
                .addInterceptor(chain -> {
                    okhttp3.Request r = chain.request();
                    String auth = r.header("Authorization");
                    vistos.add(r.method() + " " + r.url().encodedPath() + " " + (auth == null ? "-" : auth.startsWith("Basic ") ? "Basic" : auth));
                    return chain.proceed(r);
                })
                .build();
        RelogioFalso relogio = new RelogioFalso();
        Cenario c = montar((ch, n) -> n == 0 ? problema(503, "").setHeader("Retry-After", "1") : json(200, "{\"itens\":[]}"),
                b -> b.clienteHttp(meu).relogio(relogio));
        c.listar();
        assertEquals(3, vistos.size(), vistos + " servidor=" + c.srv.chamadas());
        assertEquals("POST /v1/oauth/token Basic", vistos.get(0));
        assertEquals("GET /v1/dossies Bearer tok-1", vistos.get(1));
        assertEquals("GET /v1/dossies Bearer tok-1", vistos.get(2));
        assertEquals(2, c.dossies().size());
    }
}
