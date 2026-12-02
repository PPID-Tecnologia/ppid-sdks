package br.com.ppid.sdk.nucleo;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.time.Duration;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/**
 * Repete falha de rede, tempo esgotado e 429/502/503/504, respeitando {@code Retry-After} (segundos ou data HTTP)
 * ou, sem ele, backoff exponencial com jitter. POST só repete com {@code Idempotency-Key} ou na lista de repetição
 * segura; corpo de uma só vez (stream) nunca repete.
 *
 * <p>O prazo de cada tentativa vale até os cabeçalhos da resposta (timeouts de conexão, escrita e leitura do
 * OkHttp, que são por operação de socket e não cortam um PDF que chega aos poucos).
 */
public final class RetentativaInterceptor implements Interceptor {
    private final int maxRetentativas;
    private final long timeoutMs;
    private final Relogio relogio;
    private final PpidLogger logger;

    public RetentativaInterceptor(int maxRetentativas, Duration timeout, Relogio relogio, PpidLogger logger) {
        this.maxRetentativas = maxRetentativas;
        this.timeoutMs = timeout.toMillis();
        this.relogio = relogio;
        this.logger = logger;
    }

    /** O corpo só pode ser enviado uma vez (stream): não dá para repetir a requisição. */
    static boolean corpoDeUmaVez(Request pedido) {
        RequestBody corpo = pedido.body();
        return corpo != null && (corpo.isOneShot() || corpo.isDuplex());
    }

    /** Erro de transporte (rede ou tempo) sem resposta do servidor. */
    static PpidError erroDeRede(boolean tempo, long timeoutMs) {
        return tempo
                ? new PpidError(0, "TEMPO_ESGOTADO", "Tempo esgotado",
                        "O servidor não respondeu em " + timeoutMs + " ms.", true)
                : new PpidError(0, "FALHA_DE_REDE", "Falha de rede",
                        "Não foi possível falar com o servidor.", true);
    }

    @Override
    public Response intercept(Chain chain) throws IOException {
        Request pedido = chain.request();
        String metodo = pedido.method();
        String caminho = pedido.url().encodedPath();
        boolean naoIdempotente = "POST".equals(metodo) || "PATCH".equals(metodo);
        boolean repetivel = !corpoDeUmaVez(pedido)
                && (!naoIdempotente || pedido.header("Idempotency-Key") != null
                        || Operacoes.repeticaoSegura(metodo, caminho));
        int limite = repetivel ? maxRetentativas : 0;
        int prazo = (int) Math.min(Integer.MAX_VALUE, timeoutMs);

        for (int tentativa = 0; ; tentativa++) {
            Response resposta;
            try {
                resposta = chain.withConnectTimeout(prazo, TimeUnit.MILLISECONDS)
                        .withReadTimeout(prazo, TimeUnit.MILLISECONDS)
                        .withWriteTimeout(prazo, TimeUnit.MILLISECONDS)
                        .proceed(pedido);
            } catch (IOException e) {
                if (chain.call().isCanceled() || Thread.currentThread().isInterrupted()) {
                    throw e;
                }
                boolean tempo = e instanceof SocketTimeoutException;
                if (!tempo && e instanceof InterruptedIOException) {
                    throw e;
                }
                if (tentativa >= limite) {
                    throw erroDeRede(tempo, timeoutMs);
                }
                long espera = RetryAfter.backoffMs(tentativa);
                Map<String, Object> dados = new LinkedHashMap<>();
                dados.put("metodo", metodo);
                dados.put("caminho", caminho);
                dados.put("tentativa", tentativa + 1);
                dados.put("motivo", tempo ? "tempo" : "rede");
                dados.put("esperaMs", espera);
                log(dados);
                dormir(espera);
                continue;
            }
            if (!RetryAfter.ESTADOS_RETENTAVEIS.contains(resposta.code()) || tentativa >= limite) {
                return resposta;
            }
            Long pedida = RetryAfter.ler(resposta.header("Retry-After"), relogio.agora());
            long espera = pedida != null ? pedida : RetryAfter.backoffMs(tentativa);
            int status = resposta.code();
            resposta.close();
            Map<String, Object> dados = new LinkedHashMap<>();
            dados.put("metodo", metodo);
            dados.put("caminho", caminho);
            dados.put("tentativa", tentativa + 1);
            dados.put("status", status);
            dados.put("esperaMs", espera);
            log(dados);
            dormir(espera);
        }
    }

    private void log(Map<String, Object> dados) {
        if (logger != null) {
            logger.log("warn", "http.retentativa", dados);
        }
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
        return "RetentativaInterceptor";
    }
}
