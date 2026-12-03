package br.com.ppid.sdk.nucleo;

import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/**
 * Põe {@code Authorization: Bearer} quando a requisição ainda não tem {@code Authorization} (o {@code uploadToken}
 * das rotas de envio vem de fora). 401 com o nosso token ⇒ invalida, troca e repete uma vez.
 */
public final class TokenInterceptor implements Interceptor {
    private final ProvedorToken provedor;

    public TokenInterceptor(ProvedorToken provedor) {
        this.provedor = provedor;
    }

    @Override
    public Response intercept(Chain chain) throws IOException {
        Request pedido = chain.request();
        if (pedido.header("Authorization") != null) {
            return chain.proceed(pedido);
        }
        String token = provedor.obter();
        Response resposta = chain.proceed(pedido.newBuilder().header("Authorization", "Bearer " + token).build());
        if (resposta.code() != 401 || RetentativaInterceptor.corpoDeUmaVez(pedido)) {
            return resposta;
        }
        resposta.close();
        provedor.invalidar(token);
        String novo = provedor.obter();
        return chain.proceed(pedido.newBuilder().header("Authorization", "Bearer " + novo).build());
    }

    @Override
    public String toString() {
        return "TokenInterceptor";
    }
}
