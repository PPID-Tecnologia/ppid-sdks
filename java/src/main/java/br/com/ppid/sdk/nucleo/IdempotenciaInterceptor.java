package br.com.ppid.sdk.nucleo;

import java.io.IOException;
import java.util.UUID;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/**
 * {@code Idempotency-Key} (UUID v4) nos POST idempotentes que ainda não têm. Fica antes da retentativa, então
 * vale para todas as tentativas.
 */
public final class IdempotenciaInterceptor implements Interceptor {
    @Override
    public Response intercept(Chain chain) throws IOException {
        Request pedido = chain.request();
        if ("POST".equals(pedido.method())
                && pedido.header("Idempotency-Key") == null
                && Operacoes.idempotente("POST", pedido.url().encodedPath())) {
            pedido = pedido.newBuilder().header("Idempotency-Key", UUID.randomUUID().toString()).build();
        }
        return chain.proceed(pedido);
    }

    @Override
    public String toString() {
        return "IdempotenciaInterceptor";
    }
}
