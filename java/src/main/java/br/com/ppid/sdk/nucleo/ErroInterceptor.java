package br.com.ppid.sdk.nucleo;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import okhttp3.Interceptor;
import okhttp3.Response;
import okhttp3.ResponseBody;

/**
 * O mais externo da cadeia: resposta de erro (≥ 400, depois das retentativas) vira {@link PpidError} a partir do
 * {@code problem+json}. Vale igual para as fachadas e para chamadas cruas por {@code cliente.api()}, inclusive
 * 413/502, que não têm mapeamento gerado.
 */
public final class ErroInterceptor implements Interceptor {
    private final PpidLogger logger;

    public ErroInterceptor(PpidLogger logger) {
        this.logger = logger;
    }

    @Override
    public Response intercept(Chain chain) throws IOException {
        Response resposta = chain.proceed(chain.request());
        if (resposta.code() < 400) {
            return resposta;
        }
        String texto;
        try (Response r = resposta) {
            ResponseBody corpo = r.body();
            texto = corpo != null ? corpo.string() : "";
        } catch (IOException e) {
            texto = "";
        }
        PpidError erro = PpidError.deProblema(resposta.code(), texto);
        if (logger != null) {
            Map<String, Object> dados = new LinkedHashMap<>();
            dados.put("metodo", chain.request().method());
            dados.put("caminho", chain.request().url().encodedPath());
            dados.put("status", erro.status());
            dados.put("code", erro.code());
            dados.put("correlationId", erro.correlationId());
            logger.log("warn", "http.erro", dados);
        }
        throw erro;
    }

    @Override
    public String toString() {
        return "ErroInterceptor";
    }
}
