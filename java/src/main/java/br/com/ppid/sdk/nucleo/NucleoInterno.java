package br.com.ppid.sdk.nucleo;

import java.time.Duration;
import okhttp3.OkHttpClient;

/**
 * Partes internas que as fachadas de produto reaproveitam (não fazem parte da API estável).
 * Não guarda chave nem token além do {@link ProvedorToken}, cujo {@code toString} não revela nada.
 */
public final class NucleoInterno {
    private final String urlBase;
    private final Duration timeout;
    private final int maxRetentativas;
    private final Relogio relogio;
    private final PpidLogger logger;
    private final ProvedorToken provedorToken;
    private final OkHttpClient http;

    public NucleoInterno(String urlBase, Duration timeout, int maxRetentativas, Relogio relogio, PpidLogger logger,
                         ProvedorToken provedorToken, OkHttpClient http) {
        this.urlBase = urlBase;
        this.timeout = timeout;
        this.maxRetentativas = maxRetentativas;
        this.relogio = relogio;
        this.logger = logger;
        this.provedorToken = provedorToken;
        this.http = http;
    }

    /** URL base sem barra final. */
    public String urlBase() {
        return urlBase;
    }

    /** Tempo máximo de cada tentativa até os cabeçalhos da resposta. */
    public Duration timeout() {
        return timeout;
    }

    public int maxRetentativas() {
        return maxRetentativas;
    }

    public Relogio relogio() {
        return relogio;
    }

    /** Pode ser {@code null}. */
    public PpidLogger logger() {
        return logger;
    }

    public ProvedorToken provedorToken() {
        return provedorToken;
    }

    /** Cliente HTTP com a cadeia completa (erro, idempotência, retentativa, token); usado nos PDFs em stream. */
    public OkHttpClient http() {
        return http;
    }

    @Override
    public String toString() {
        return "NucleoInterno[urlBase=" + urlBase + ", timeout=" + timeout + ", maxRetentativas=" + maxRetentativas + "]";
    }
}
