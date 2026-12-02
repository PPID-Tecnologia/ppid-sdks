package br.com.ppid.sdk;

import br.com.ppid.sdk.nucleo.Relogio;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.zip.CRC32;
import okhttp3.Headers;
import okhttp3.mockwebserver.Dispatcher;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import okhttp3.mockwebserver.RecordedRequest;

/** Servidor de ensaio local (MockWebServer, HTTP de verdade) e utilidades dos testes do núcleo. */
final class Ensaio implements AutoCloseable {
    static final String CAMINHO_TOKEN = "/v1/oauth/token";

    /** Uma chamada recebida. */
    record Chamada(String metodo, String caminho, Headers cabecalhos, String corpo, long chegouEm) {
        String cabecalho(String nome) {
            return cabecalhos.get(nome);
        }
    }

    /** Decide a resposta; {@code n} é a posição (a partir de 0) desta chamada entre as de mesmo método e caminho. */
    @FunctionalInterface
    interface Manipulador {
        MockResponse tratar(Chamada chamada, int n);
    }

    private final MockWebServer servidor = new MockWebServer();
    private final List<Chamada> chamadas = new CopyOnWriteArrayList<>();
    private final Map<String, Integer> contagem = new HashMap<>();

    Ensaio(Manipulador manipulador) {
        servidor.setDispatcher(new Dispatcher() {
            @Override
            public MockResponse dispatch(RecordedRequest r) {
                String caminho = r.getPath() == null ? "/" : r.getPath().split("\\?")[0];
                Chamada c = new Chamada(r.getMethod(), caminho, r.getHeaders(),
                        r.getBody().readString(StandardCharsets.UTF_8), System.currentTimeMillis());
                int n;
                synchronized (contagem) {
                    chamadas.add(c);
                    n = contagem.merge(c.metodo() + " " + caminho, 1, Integer::sum) - 1;
                }
                return manipulador.tratar(c, n);
            }
        });
        try {
            servidor.start();
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
    }

    String url() {
        return "http://127.0.0.1:" + servidor.getPort();
    }

    List<Chamada> chamadas() {
        return chamadas;
    }

    List<Chamada> doCaminho(String metodo, String caminho) {
        List<Chamada> r = new ArrayList<>();
        for (Chamada c : chamadas) {
            if (c.metodo().equals(metodo) && c.caminho().equals(caminho)) {
                r.add(c);
            }
        }
        return r;
    }

    @Override
    public void close() throws IOException {
        servidor.shutdown();
    }

    // ---- respostas ----

    static MockResponse json(int status, String corpo) {
        return new MockResponse().setResponseCode(status).setHeader("Content-Type", "application/json").setBody(corpo);
    }

    static MockResponse problema(int status, String camposExtras) {
        String extras = camposExtras == null || camposExtras.isEmpty() ? "" : "," + camposExtras;
        return new MockResponse().setResponseCode(status).setHeader("Content-Type", "application/problem+json")
                .setBody("{\"type\":\"about:blank\",\"title\":\"Erro " + status + "\",\"status\":" + status + extras + "}");
    }

    static MockResponse tokenOk(int n, int expiresIn) {
        return json(200, "{\"access_token\":\"tok-" + n + "\",\"token_type\":\"Bearer\",\"expires_in\":" + expiresIn + "}");
    }

    // ---- chave de teste ----

    record ChaveDeTeste(String chave, String clientId, String segredo) {
        @Override
        public String toString() {
            return "ChaveDeTeste[…]";
        }
    }

    private static final String CROCKFORD = "0123456789abcdefghjkmnpqrstvwxyz";
    private static final SecureRandom ALEATORIO = new SecureRandom();

    private static String aleatorio(int tamanho) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < tamanho; i++) {
            sb.append(CROCKFORD.charAt(ALEATORIO.nextInt(32)));
        }
        return sb.toString();
    }

    /** Chave válida (forma e CRC32 conferidos) para os testes. */
    static ChaveDeTeste gerarChave(String ambiente) {
        String id = aleatorio(26);
        String segredo = aleatorio(52);
        String cabeca = ("sandbox".equals(ambiente) ? "sbx" : "live") + "_key_" + id + "_" + segredo;
        CRC32 crc = new CRC32();
        crc.update(cabeca.getBytes(StandardCharsets.US_ASCII));
        long soma = crc.getValue();
        char[] c = new char[7];
        for (int i = 6; i >= 0; i--) {
            c[i] = CROCKFORD.charAt((int) (soma % 32));
            soma /= 32;
        }
        return new ChaveDeTeste(cabeca + "_" + new String(c), "apk_" + id, segredo);
    }

    // ---- relógio ----

    /** Relógio de mentira: {@code dormir} só avança o tempo e anota a espera. */
    static final class RelogioFalso implements Relogio {
        final List<Long> esperas = new CopyOnWriteArrayList<>();
        private volatile long instante = java.time.Instant.parse("2026-12-02T12:00:00Z").toEpochMilli();

        @Override
        public long agora() {
            return instante;
        }

        @Override
        public synchronized void dormir(long ms) {
            esperas.add(ms);
            instante += ms;
        }

        synchronized void avancar(long ms) {
            instante += ms;
        }
    }
}
