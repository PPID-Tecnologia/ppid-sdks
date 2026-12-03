package br.com.ppid.sdk.nucleo;

import com.microsoft.kiota.RequestOption;
import okhttp3.Call;

/**
 * Opção de requisição que dá ao chamador um jeito de abortar a chamada HTTP em voo (prazo vencido ou thread
 * interrompida). O {@link CancelamentoInterceptor} registra aqui a chamada do OkHttp; {@link #cancelar()} fecha o
 * socket, o que acorda a thread que está lendo a resposta (a interrupção da thread sozinha não faz isso).
 */
public final class SinalOption implements RequestOption {
    private volatile Call chamada;
    private volatile boolean cancelado;

    /** Chamado pelo interceptor quando a requisição entra na cadeia. */
    void registrar(Call nova) {
        this.chamada = nova;
        if (cancelado) {
            nova.cancel();
        }
    }

    /** Aborta a chamada em voo (e qualquer uma que ainda entre na cadeia com esta opção). */
    public void cancelar() {
        cancelado = true;
        Call atual = chamada;
        if (atual != null) {
            atual.cancel();
        }
    }

    public boolean cancelado() {
        return cancelado;
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T extends RequestOption> Class<T> getType() {
        return (Class<T>) SinalOption.class;
    }

    @Override
    public String toString() {
        return "SinalOption";
    }
}
