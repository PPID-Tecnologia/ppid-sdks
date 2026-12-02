package br.com.ppid.sdk.nucleo;

import java.util.Map;

/**
 * Registro opcional de eventos ({@code token.trocado}, {@code http.retentativa}, {@code http.erro}).
 * Nunca recebe chave, segredo, {@code access_token} nem {@code uploadToken}.
 */
public interface PpidLogger {
    /**
     * @param nivel  {@code "debug"}, {@code "info"} ou {@code "warn"}
     * @param evento nome do evento
     * @param dados  campos do evento (nunca nulo)
     */
    void log(String nivel, String evento, Map<String, Object> dados);
}
