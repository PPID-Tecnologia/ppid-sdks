package br.com.ppid.sdk.produtos;

import br.com.ppid.sdk.nucleo.NucleoInterno;
import br.com.ppid.sdk.nucleo.PpidError;
import com.microsoft.kiota.BaseRequestConfiguration;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.net.SocketException;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/** Utilidades das fachadas de produto. */
final class Comum {
    private Comum() {
    }

    /** Põe {@code Idempotency-Key} e {@code X-Sandbox-Scenario} na criação, quando informados. */
    static void cabecalhosCriacao(BaseRequestConfiguration cfg, String chaveIdempotencia, String cenarioSandbox) {
        if (chaveIdempotencia != null && !chaveIdempotencia.isEmpty()) {
            cfg.headers.add("Idempotency-Key", chaveIdempotencia);
        }
        if (cenarioSandbox != null && !cenarioSandbox.isEmpty()) {
            cfg.headers.add("X-Sandbox-Scenario", cenarioSandbox);
        }
    }

    /** Corpo vazio onde a API devia devolver conteúdo. */
    static <T> T exigir(T valor, String operacao) {
        if (valor == null) {
            throw new PpidError(0, "RESPOSTA_VAZIA", "Resposta vazia", "A API não devolveu corpo em " + operacao + ".", false);
        }
        return valor;
    }

    /** Texto não vazio, ou erro de uso. */
    static String exigirId(String valor, String operacao) {
        if (valor == null || valor.isEmpty()) {
            throw new PpidError(0, "RESPOSTA_INVALIDA", "Resposta inválida", "A API não devolveu o id em " + operacao + ".", false);
        }
        return valor;
    }

    /**
     * Depois dos cabeçalhos de uma resposta de sucesso, tira o limite de tempo de leitura do corpo (o de
     * {@code timeout} vale até os cabeçalhos): um PDF que chega devagar enquanto o chamador lê não é cortado.
     */
    private static final Interceptor SEM_PRAZO_NO_CORPO = chain -> {
        Response resposta = chain.proceed(chain.request());
        if (resposta.isSuccessful()) {
            ResponseBody corpo = resposta.body();
            if (corpo != null) {
                corpo.source().timeout().clearTimeout();
            }
            if (resposta.protocol() == Protocol.HTTP_1_1 && chain.connection() != null) {
                try {
                    chain.connection().socket().setSoTimeout(0);
                } catch (SocketException ignorada) {
                    // o socket já foi fechado; a leitura do corpo vai falhar sozinha
                }
            }
        }
        return resposta;
    };

    /**
     * Baixa um PDF pela cadeia completa (token, retentativa, erros) e devolve o corpo em stream; quem chama fecha o
     * stream. O corpo não tem prazo de leitura além do próprio TCP.
     */
    static InputStream baixarPdf(NucleoInterno interno, String... segmentos) {
        HttpUrl.Builder url = HttpUrl.get(interno.urlBase()).newBuilder();
        for (String s : segmentos) {
            url.addPathSegment(s);
        }
        Request pedido = new Request.Builder().url(url.build()).get().header("Accept", "application/pdf").build();
        OkHttpClient cliente = interno.http().newBuilder().addNetworkInterceptor(SEM_PRAZO_NO_CORPO).build();
        try {
            Response resposta = cliente.newCall(pedido).execute();
            ResponseBody corpo = resposta.body();
            if (corpo == null) {
                resposta.close();
                throw new PpidError(resposta.code(), "RESPOSTA_VAZIA", "Resposta vazia", "O relatório veio sem conteúdo.", false);
            }
            return corpo.byteStream();
        } catch (IOException e) {
            if (e instanceof java.io.InterruptedIOException && Thread.currentThread().isInterrupted()) {
                throw new java.util.concurrent.CancellationException("O download do relatório foi cancelado.");
            }
            throw new UncheckedIOException("Falha ao baixar o relatório.", e);
        }
    }
}
