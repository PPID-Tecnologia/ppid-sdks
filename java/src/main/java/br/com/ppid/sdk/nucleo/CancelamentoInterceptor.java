package br.com.ppid.sdk.nucleo;

import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Response;

/** Entrega a chamada do OkHttp à {@link SinalOption} da requisição, se houver, para que possa ser abortada. */
public final class CancelamentoInterceptor implements Interceptor {
    @Override
    public Response intercept(Chain chain) throws IOException {
        SinalOption sinal = chain.request().tag(SinalOption.class);
        if (sinal != null) {
            sinal.registrar(chain.call());
        }
        return chain.proceed(chain.request());
    }

    @Override
    public String toString() {
        return "CancelamentoInterceptor";
    }
}
