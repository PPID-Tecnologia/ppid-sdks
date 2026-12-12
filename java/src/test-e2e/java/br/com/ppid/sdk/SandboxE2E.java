package br.com.ppid.sdk;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import br.com.ppid.sdk.gerado.models.DossierDto;
import br.com.ppid.sdk.gerado.models.DossierDtoOutcome;
import br.com.ppid.sdk.gerado.models.FacematchResultDto;
import br.com.ppid.sdk.gerado.models.FacematchResultDtoEstado;
import br.com.ppid.sdk.gerado.models.LivenessPassivaResultadoDto;
import br.com.ppid.sdk.gerado.models.LivenessPassivaResultadoDtoEstado;
import br.com.ppid.sdk.gerado.models.LivenessResultDto;
import br.com.ppid.sdk.gerado.models.LivenessResultDtoEstado;
import br.com.ppid.sdk.gerado.models.WhoAmIDto;
import br.com.ppid.sdk.gerado.models.WhoAmIDtoEnvironment;
import br.com.ppid.sdk.produtos.Dossies;
import br.com.ppid.sdk.produtos.Facematch;
import br.com.ppid.sdk.produtos.Liveness;
import br.com.ppid.sdk.produtos.LivenessPassiva;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

/**
 * e2e na sandbox da PPID (tenant dedicado). Roda com {@code mvn -Pe2e verify}.
 *
 * <p>Variáveis obrigatórias: PPID_SDK_TEST_KEY (chave sbx_key_), PPID_SDK_TEST_PRODUTO (prd_… de dossiê
 * habilitado) e PPID_SDK_TEST_ENTRADAS (JSON das entradas). Faltou uma ⇒ falha (nunca é ignorado).
 */
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class SandboxE2E {

    private static final List<String> OBRIGATORIAS =
            List.of("PPID_SDK_TEST_KEY", "PPID_SDK_TEST_PRODUTO", "PPID_SDK_TEST_ENTRADAS");

    private PpidClient cliente;
    private String produtoId;
    private Map<String, Object> entradas;

    @BeforeAll
    void preparar() {
        List<String> faltando = new ArrayList<>();
        for (String nome : OBRIGATORIAS) {
            String valor = System.getenv(nome);
            if (valor == null || valor.isBlank()) {
                faltando.add(nome);
            }
        }
        if (!faltando.isEmpty()) {
            throw new IllegalStateException("e2e na sandbox: faltam variáveis de ambiente: " + String.join(", ", faltando)
                    + ". Defina PPID_SDK_TEST_KEY (chave sbx_key_ do tenant dedicado), PPID_SDK_TEST_PRODUTO (prd_…) e "
                    + "PPID_SDK_TEST_ENTRADAS (JSON das entradas do produto). O e2e não é ignorado sem elas: falha.");
        }
        String chave = System.getenv("PPID_SDK_TEST_KEY").trim();
        if (!chave.startsWith("sbx_key_")) {
            // Nunca imprime a chave. Só a sandbox é aceita.
            throw new IllegalStateException(
                    "e2e na sandbox: PPID_SDK_TEST_KEY precisa ser uma chave sbx_key_ (chaves de produção são recusadas).");
        }
        JsonElement json;
        try {
            json = JsonParser.parseString(System.getenv("PPID_SDK_TEST_ENTRADAS"));
        } catch (RuntimeException e) {
            throw new IllegalStateException("e2e na sandbox: PPID_SDK_TEST_ENTRADAS não é um JSON válido.");
        }
        if (!json.isJsonObject()) {
            throw new IllegalStateException("e2e na sandbox: PPID_SDK_TEST_ENTRADAS deve ser um objeto JSON.");
        }
        @SuppressWarnings("unchecked")
        Map<String, Object> mapa = (Map<String, Object>) paraJava(json);
        entradas = mapa;
        produtoId = System.getenv("PPID_SDK_TEST_PRODUTO").trim();
        cliente = PpidClient.builder().chave(chave).build();
    }

    /** Converte JSON em Map/List/String/Boolean/Long/Double (inteiros ficam inteiros). */
    private static Object paraJava(JsonElement e) {
        if (e.isJsonNull()) {
            return null;
        }
        if (e.isJsonObject()) {
            Map<String, Object> m = new LinkedHashMap<>();
            for (Map.Entry<String, JsonElement> par : ((JsonObject) e).entrySet()) {
                m.put(par.getKey(), paraJava(par.getValue()));
            }
            return m;
        }
        if (e.isJsonArray()) {
            List<Object> l = new ArrayList<>();
            for (JsonElement item : (JsonArray) e) {
                l.add(paraJava(item));
            }
            return l;
        }
        var p = e.getAsJsonPrimitive();
        if (p.isBoolean()) {
            return p.getAsBoolean();
        }
        if (p.isNumber()) {
            BigDecimal n = p.getAsBigDecimal();
            try {
                return n.longValueExact();
            } catch (ArithmeticException ex) {
                return n.doubleValue();
            }
        }
        return p.getAsString();
    }

    private static byte[] fixture(String nome) throws IOException {
        // O Maven roda com o diretório de trabalho em java/.
        return Files.readAllBytes(Path.of("..", "contrato", "fixtures", nome));
    }

    private Dossies.CriarParams.Builder criar() {
        return Dossies.CriarParams.builder().produtoId(produtoId).entradas(entradas).cenarioSandbox("completo");
    }

    @Test
    void E1_whoami() {
        assertEquals("sandbox", cliente.ambiente());
        WhoAmIDto quem = cliente.api().v1().whoami().get();
        assertNotNull(quem);
        assertEquals(WhoAmIDtoEnvironment.Sandbox, quem.getEnvironment());
        assertNotNull(quem.getTenantId());
        assertFalse(quem.getTenantId().isBlank());
    }

    @Test
    void E2_dossie_completo() {
        Dossies.DossieEResultado r = cliente.dossies().criarEAguardarResultado(criar().build());
        assertEquals(DossierDtoOutcome.Complete, r.dossie().getOutcome());
        assertNotNull(r.resultado());
    }

    @Test
    void E3_facematch_match() throws IOException {
        FacematchResultDto r = cliente.facematch().verificar(Facematch.VerificarParams.builder()
                .documento(fixture("documento-sintetico.jpg"))
                .selfie(fixture("rosto-sintetico.jpg"))
                .cenarioSandbox("match")
                .build());
        assertEquals(FacematchResultDtoEstado.Concluida, r.getEstado());
        assertEquals("match", r.getCenario());
    }

    @Test
    void E4_liveness_passiva_aprovada() throws IOException {
        LivenessPassivaResultadoDto r = cliente.livenessPassiva().verificar(LivenessPassiva.VerificarParams.builder()
                .imagem(fixture("rosto-sintetico.jpg"))
                .cenarioSandbox("aprovada")
                .build());
        assertEquals(LivenessPassivaResultadoDtoEstado.Concluida, r.getEstado());
    }

    @Test
    void E5_liveness_ativa_abre_sessao() {
        Liveness.SessaoLiveness sessao = cliente.liveness().abrirSessao(
                Liveness.AbrirSessaoParams.builder().cenarioSandbox("aprovada").build());
        assertTrue(sessao.captureUrl().startsWith("https://"));
        assertNotNull(sessao.id());
        assertNotNull(sessao.expiraEm());
        LivenessResultDto lida = cliente.liveness().obter(sessao.id());
        // Ainda não foi capturada: sem estado final.
        Set<LivenessResultDtoEstado> finais = Set.of(
                LivenessResultDtoEstado.Aprovada, LivenessResultDtoEstado.Reprovada,
                LivenessResultDtoEstado.Inconclusiva, LivenessResultDtoEstado.Expirada,
                LivenessResultDtoEstado.Cancelada, LivenessResultDtoEstado.Falha_tecnica);
        assertFalse(finais.contains(lida.getEstado()));
    }

    @Test
    void E7_liveness_passiva_abre_captura() {
        LivenessPassiva.CapturaLivenessPassiva aberta = cliente.livenessPassiva().abrirCaptura(
                LivenessPassiva.AbrirCapturaParams.builder().cenarioSandbox("aprovada").build());
        assertNotNull(aberta.id());
        assertNotNull(aberta.expiraEm());
        // Sem imprimir a URL: o token de captura está no fragmento.
        assertTrue(aberta.captureUrl().startsWith("https://"), "captureUrl deve ser https");
        assertTrue(aberta.captureUrl().contains("#t="), "captureUrl deve trazer o token no fragmento");
        LivenessPassivaResultadoDto lida = cliente.livenessPassiva().obter(aberta.id());
        // Ninguém capturou ainda: a operação espera o envio da página.
        assertEquals(LivenessPassivaResultadoDtoEstado.Aguardando_envio, lida.getEstado());
    }

    @Test
    void E6_idempotencia() {
        String chaveIdempotencia = UUID.randomUUID().toString();
        DossierDto a = cliente.dossies().criar(criar().chaveIdempotencia(chaveIdempotencia).build());
        DossierDto b = cliente.dossies().criar(criar().chaveIdempotencia(chaveIdempotencia).build());
        assertNotNull(a.getId());
        assertEquals(a.getId(), b.getId());
    }
}
