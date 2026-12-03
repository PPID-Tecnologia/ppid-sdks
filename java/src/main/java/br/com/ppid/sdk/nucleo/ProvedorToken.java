package br.com.ppid.sdk.nucleo;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/**
 * Troca a chave de API por um token de 60 s e o guarda; uma única troca em voo atende todas as chamadas
 * concorrentes. A troca usa um {@link OkHttpClient} próprio (derivado do cliente HTTP informado, se houver), fora
 * da cadeia de interceptors.
 *
 * <p>A chave não é guardada: só o cabeçalho {@code Basic} já montado, em campo privado, e {@link #toString()}
 * não revela nada disso.
 */
public final class ProvedorToken {
    /** Renova quando faltar esta folga (ms) para o fim da validade. */
    private static final long FOLGA_RENOVACAO_MS = 10_000L;

    private record TokenEmCache(String valor, long expiraEm) {
        @Override
        public String toString() {
            return "TokenEmCache[…]";
        }
    }

    private final String urlToken;
    private final String basic;
    private final Relogio relogio;
    private final PpidLogger logger;
    private final long timeoutMs;
    private final int maxRetentativas;
    private final OkHttpClient http;

    private final Object trava = new Object();
    private volatile TokenEmCache cache;
    private CompletableFuture<String> emVoo;

    public ProvedorToken(String urlBase, Chave chaveLida, String chave, Relogio relogio, PpidLogger logger,
                         Duration timeout, int maxRetentativas) {
        this(urlBase, chaveLida, chave, relogio, logger, timeout, maxRetentativas, null);
    }

    /**
     * Com {@code base}, a troca sai de um {@code newBuilder()} dele (proxy, CA, mTLS e interceptors do cliente),
     * com os prazos e as regras de redirecionamento do SDK.
     */
    public ProvedorToken(String urlBase, Chave chaveLida, String chave, Relogio relogio, PpidLogger logger,
                         Duration timeout, int maxRetentativas, OkHttpClient base) {
        this.urlToken = urlBase + "/v1/oauth/token";
        this.basic = "Basic " + Base64.getEncoder()
                .encodeToString((chaveLida.clientId() + ":" + chave).getBytes(StandardCharsets.UTF_8));
        this.relogio = relogio;
        this.logger = logger;
        this.timeoutMs = timeout.toMillis();
        this.maxRetentativas = maxRetentativas;
        this.http = (base != null ? base.newBuilder() : new OkHttpClient.Builder())
                .connectTimeout(timeout)
                .readTimeout(timeout)
                .writeTimeout(timeout)
                .callTimeout(timeout)
                .followRedirects(false)
                .retryOnConnectionFailure(false)
                .build();
    }

    private String valido() {
        TokenEmCache c = cache;
        return c != null && relogio.agora() < c.expiraEm() - FOLGA_RENOVACAO_MS ? c.valor() : null;
    }

    /**
     * Token válido (renovado quando faltam ≤ 10 s). Falha de troca ⇒ {@link PpidError}; interrupção da thread
     * ⇒ {@link InterruptedIOException} (com a flag de interrupção restaurada).
     */
    public String obter() throws IOException {
        while (true) {
            String ok = valido();
            if (ok != null) {
                return ok;
            }
            CompletableFuture<String> futuro;
            boolean lider = false;
            synchronized (trava) {
                ok = valido();
                if (ok != null) {
                    return ok;
                }
                if (emVoo == null) {
                    emVoo = new CompletableFuture<>();
                    lider = true;
                }
                futuro = emVoo;
            }
            if (lider) {
                String token = null;
                Throwable falha = null;
                try {
                    token = trocar();
                } catch (Throwable e) {
                    falha = e;
                }
                synchronized (trava) {
                    emVoo = null;
                }
                if (falha == null) {
                    futuro.complete(token);
                    return token;
                }
                futuro.completeExceptionally(falha);
                throw sneaky(falha);
            }
            try {
                return futuro.get();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new InterruptedIOException("Interrompido enquanto aguardava a troca de token.");
            } catch (ExecutionException e) {
                Throwable causa = e.getCause();
                if (causa instanceof InterruptedIOException) {
                    continue; // o líder foi interrompido; este chamador tenta por conta própria
                }
                throw sneaky(causa);
            }
        }
    }

    /**
     * Descarta o token em cache. Com {@code token}, só descarta se ainda for esse (várias chamadas com 401 ao
     * mesmo tempo provocam uma só nova troca).
     */
    public void invalidar(String token) {
        synchronized (trava) {
            TokenEmCache c = cache;
            if (token == null || (c != null && c.valor().equals(token))) {
                cache = null;
            }
        }
    }

    /** Descarta o token em cache, qualquer que seja. */
    public void invalidar() {
        invalidar(null);
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException sneaky(Throwable t) throws T {
        throw (T) t;
    }

    private void log(String nivel, String evento, Map<String, Object> dados) {
        if (logger != null) {
            logger.log(nivel, evento, dados);
        }
    }

    private String trocar() throws IOException {
        for (int tentativa = 0; ; tentativa++) {
            boolean podeRepetir = tentativa < maxRetentativas;
            Request pedido = new Request.Builder()
                    .url(urlToken)
                    .header("Authorization", basic)
                    .header("Accept", "application/json")
                    .post(new FormBody.Builder().add("grant_type", "client_credentials").build())
                    .build();
            Response resposta;
            try {
                resposta = http.newCall(pedido).execute();
            } catch (IOException e) {
                if (Thread.currentThread().isInterrupted()) {
                    throw e;
                }
                boolean tempo = e instanceof SocketTimeoutException;
                if (!podeRepetir) {
                    throw RetentativaInterceptor.erroDeRede(tempo, timeoutMs);
                }
                long espera = RetryAfter.backoffMs(tentativa);
                Map<String, Object> dados = new LinkedHashMap<>();
                dados.put("caminho", "/v1/oauth/token");
                dados.put("tentativa", tentativa + 1);
                dados.put("motivo", tempo ? "tempo" : "rede");
                dados.put("esperaMs", espera);
                log("warn", "http.retentativa", dados);
                dormir(espera);
                continue;
            }
            try (Response r = resposta) {
                ResponseBody corpo = r.body();
                String texto = corpo != null ? lerCorpo(corpo) : "";
                if (r.isSuccessful()) {
                    return guardar(r.code(), texto);
                }
                if (RetryAfter.ESTADOS_RETENTAVEIS.contains(r.code()) && podeRepetir) {
                    Long pedida = RetryAfter.ler(r.header("Retry-After"), relogio.agora());
                    long espera = pedida != null ? pedida : RetryAfter.backoffMs(tentativa);
                    Map<String, Object> dados = new LinkedHashMap<>();
                    dados.put("caminho", "/v1/oauth/token");
                    dados.put("tentativa", tentativa + 1);
                    dados.put("status", r.code());
                    dados.put("esperaMs", espera);
                    log("warn", "http.retentativa", dados);
                    dormir(espera);
                    continue;
                }
                PpidError erro = PpidError.deProblema(r.code(), texto);
                Map<String, Object> dados = new LinkedHashMap<>();
                dados.put("caminho", "/v1/oauth/token");
                dados.put("status", r.code());
                dados.put("code", erro.code());
                log("warn", "http.erro", dados);
                throw erro;
            }
        }
    }

    private static String lerCorpo(ResponseBody corpo) {
        try {
            return corpo.string();
        } catch (IOException e) {
            return "";
        }
    }

    private String guardar(int status, String texto) {
        String token = null;
        Long expiresIn = null;
        try {
            JsonElement raiz = JsonParser.parseString(texto);
            if (raiz.isJsonObject()) {
                JsonObject o = raiz.getAsJsonObject();
                JsonElement a = o.get("access_token");
                JsonElement e = o.get("expires_in");
                if (a != null && a.isJsonPrimitive() && a.getAsJsonPrimitive().isString()) {
                    token = a.getAsString();
                }
                if (e != null && e.isJsonPrimitive() && e.getAsJsonPrimitive().isNumber()) {
                    expiresIn = e.getAsLong();
                }
            }
        } catch (RuntimeException ignorado) {
            // tratado abaixo como resposta inválida
        }
        if (token == null || expiresIn == null) {
            throw new PpidError(status, "RESPOSTA_INVALIDA", "Resposta de token inválida",
                    "A troca de token não devolveu access_token e expires_in.", false);
        }
        cache = new TokenEmCache(token, relogio.agora() + expiresIn * 1000L);
        Map<String, Object> dados = new LinkedHashMap<>();
        dados.put("expiraEmSegundos", expiresIn);
        log("debug", "token.trocado", dados);
        return token;
    }

    private void dormir(long ms) throws IOException {
        try {
            relogio.dormir(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("Interrompido durante a espera de retentativa.");
        }
    }

    @Override
    public String toString() {
        return "ProvedorToken[…]";
    }
}
