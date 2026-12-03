package br.com.ppid.sdk.produtos;

import br.com.ppid.sdk.nucleo.PpidError;
import br.com.ppid.sdk.nucleo.PpidTempoEsgotado;
import br.com.ppid.sdk.nucleo.Relogio;
import br.com.ppid.sdk.nucleo.RetryAfter;
import br.com.ppid.sdk.nucleo.SinalOption;
import com.microsoft.kiota.RequestOption;
import com.microsoft.kiota.http.middleware.options.HeadersInspectionOption;
import java.time.Duration;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.function.Predicate;
import java.util.function.Supplier;

/**
 * Laço de espera comum aos quatro {@code aguardar}. Lê, confere se terminou e, se não, espera o {@code Retry-After}
 * da resposta (senão 2 s) sem passar do prazo; a última leitura acontece no prazo. Vencido o prazo sem resultado
 * final, lança {@link PpidTempoEsgotado} com o id da operação.
 *
 * <p>Cada leitura roda numa thread de apoio e quem chama espera por ela: assim o prazo e a interrupção da thread de
 * quem chama alcançam também a requisição em voo (que é abortada fechando o socket, pela {@link SinalOption}).
 * Interrupção: a flag é restaurada e lança {@link CancellationException}.
 */
final class Aguardar {
    /** Intervalo entre leituras quando o servidor não manda {@code Retry-After}. */
    static final long INTERVALO_PADRAO_MS = 2_000;
    /** Tempo extra da última leitura, feita quando o prazo já acabou. */
    static final long FOLGA_LEITURA_FINAL_MS = 1_000;

    private static final ExecutorService LEITORES = Executors.newCachedThreadPool(r -> {
        Thread t = new Thread(r, "ppid-sdk-leitura");
        t.setDaemon(true);
        return t;
    });

    private Aguardar() {
    }

    /** Uma leitura: o valor e, se o servidor mandou, a espera sugerida até a próxima. */
    record Leitura<T>(T valor, Long retryAfterMs) {
    }

    /** Faz a chamada Kiota aplicando as opções recebidas (inspeção de cabeçalhos e sinal de cancelamento). */
    @FunctionalInterface
    interface Chamada<T> {
        T executar(List<RequestOption> opcoes);
    }

    static <T> T aguardar(Chamada<T> chamada, Predicate<T> pronto, Duration prazo, String operacaoId, Relogio relogio,
                          String operacao) {
        return aguardar(chamada, pronto, prazo, operacaoId, relogio, operacao, () -> null);
    }

    /**
     * Como o outro, e {@code propagacao} dá o fim da janela de propagação do id (criado por este cliente), ou
     * {@code null}. Enquanto houver, um 404 na leitura é "a operação ainda não chegou ao KYC" e a leitura é repetida
     * com o backoff curto de {@link Propagacao}.
     */
    static <T> T aguardar(Chamada<T> chamada, Predicate<T> pronto, Duration prazo, String operacaoId, Relogio relogio,
                          String operacao, Supplier<Long> propagacao) {
        long prazoMs = prazo.toMillis();
        long limite = relogio.agora() + prazoMs;
        int repeticoesPropagacao = 0;
        for (;;) {
            if (Thread.currentThread().isInterrupted()) {
                throw cancelado();
            }
            // A leitura é limitada pelo que resta do prazo; a final, já no prazo, ganha uma folga curta para não
            // ser abortada antes de responder.
            long restanteLeitura = limite - relogio.agora();
            long janela = restanteLeitura > 0 ? restanteLeitura : FOLGA_LEITURA_FINAL_MS;
            Leitura<T> leitura;
            try {
                leitura = lerComJanela(chamada, relogio, operacao, janela, operacaoId, prazoMs);
            } catch (PpidError erro) {
                Long fimPropagacao = Propagacao.naoEncontrado(erro) ? propagacao.get() : null;
                if (fimPropagacao == null) {
                    throw erro;
                }
                long restantePrazo = limite - relogio.agora();
                if (restantePrazo <= 0) {
                    throw new PpidTempoEsgotado(operacaoId, prazoMs);
                }
                long espera = Math.min(Propagacao.espera(repeticoesPropagacao++),
                        Math.min(fimPropagacao - relogio.agora(), restantePrazo));
                try {
                    relogio.dormir(espera);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw cancelado();
                }
                continue;
            }
            if (pronto.test(leitura.valor())) {
                return leitura.valor();
            }
            long restante = limite - relogio.agora();
            if (restante <= 0) {
                throw new PpidTempoEsgotado(operacaoId, prazoMs);
            }
            long espera = leitura.retryAfterMs() != null ? leitura.retryAfterMs() : INTERVALO_PADRAO_MS;
            try {
                relogio.dormir(Math.min(espera, restante));
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw cancelado();
            }
        }
    }

    private static <T> Leitura<T> lerComJanela(Chamada<T> chamada, Relogio relogio, String operacao, long janelaMs,
                                               String operacaoId, long prazoMs) {
        SinalOption sinal = new SinalOption();
        CompletableFuture<Leitura<T>> futuro =
                CompletableFuture.supplyAsync(() -> ler(chamada, relogio, operacao, sinal), LEITORES);
        try {
            return futuro.get(janelaMs, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            sinal.cancelar();
            futuro.cancel(true);
            Thread.currentThread().interrupt();
            throw cancelado();
        } catch (TimeoutException e) {
            sinal.cancelar();
            futuro.cancel(true);
            throw new PpidTempoEsgotado(operacaoId, prazoMs);
        } catch (ExecutionException e) {
            Throwable causa = PpidError.desembrulhar(e.getCause());
            if (causa instanceof RuntimeException r) {
                throw r;
            }
            if (causa instanceof Error er) {
                throw er;
            }
            throw new PpidError(0, "FALHA_DE_REDE", "Falha de rede", "Não foi possível ler " + operacao + ".", true);
        }
    }

    /**
     * Uma leitura pela API Kiota (com token, retentativa e erros do núcleo) que devolve também o {@code Retry-After}
     * da resposta final, lido pelo {@code HeadersInspectionHandler} do Kiota. É o único caminho de leitura dos
     * {@code aguardar}.
     */
    static <T> Leitura<T> ler(Chamada<T> chamada, Relogio relogio, String operacao, SinalOption sinal) {
        HeadersInspectionOption inspecao = new HeadersInspectionOption(false, true);
        T valor = chamada.executar(List.of(inspecao, sinal));
        if (valor == null) {
            throw new PpidError(0, "RESPOSTA_VAZIA", "Resposta vazia",
                    "A API não devolveu corpo na leitura de " + operacao + ".", false);
        }
        Set<String> bruto = inspecao.getResponseHeaders().get("retry-after");
        String primeiro = bruto == null || bruto.isEmpty() ? null : bruto.iterator().next();
        return new Leitura<>(valor, RetryAfter.ler(primeiro, relogio.agora()));
    }

    private static CancellationException cancelado() {
        return new CancellationException("A espera foi cancelada (a thread foi interrompida).");
    }
}
