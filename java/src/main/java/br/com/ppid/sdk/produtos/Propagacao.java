package br.com.ppid.sdk.produtos;

import br.com.ppid.sdk.nucleo.PpidError;
import br.com.ppid.sdk.nucleo.Relogio;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import java.util.function.Supplier;

/**
 * Uma operação biométrica é admitida no Core e só chega ao serviço de KYC pelo outbox, alguns centésimos de segundo
 * depois. Nessa janela o envio de imagem volta 409 {@code OPERATION_NOT_READY} e a leitura volta 404. As fachadas
 * esperam a propagação com este backoff, separado da retentativa genérica do núcleo.
 */
final class Propagacao {
    /** Janela de propagação: até quando, depois da criação por este cliente, um 404 ainda é "não chegou". */
    static final long JANELA_MS = 15_000;
    /** Primeira espera entre tentativas; dobra a cada repetição até {@link #ESPERA_MAXIMA_MS}. */
    static final long ESPERA_INICIAL_MS = 250;
    static final long ESPERA_MAXIMA_MS = 2_000;

    private Propagacao() {
    }

    /** Espera antes da repetição {@code n} (a partir de 0): 250, 500, 1000, 2000, 2000… (sem jitter). */
    static long espera(int n) {
        return Math.min(ESPERA_MAXIMA_MS, ESPERA_INICIAL_MS << Math.min(n, 10));
    }

    /** 409 {@code OPERATION_NOT_READY}: o KYC ainda não conhece a operação; o envio não foi aceito e pode ser repetido. */
    static boolean naoPronta(PpidError erro) {
        return erro.status() == 409 && "OPERATION_NOT_READY".equals(erro.code());
    }

    /** 404 {@code RESOURCE_NOT_FOUND} (do serviço): a operação ainda não chegou ao KYC. Outro 404 (rota, gateway) não conta. */
    static boolean naoEncontrado(PpidError erro) {
        return erro.status() == 404 && "RESOURCE_NOT_FOUND".equals(erro.code());
    }

    /**
     * Fim da espera pela chegada da operação no envio da imagem: o menor entre o prazo informado e a janela de 15 s,
     * contado de {@code agora}. Uma operação que nunca chega aparece em até 15 s.
     */
    static long limiteEnvio(long agora, java.time.Duration prazo) {
        long prazoMs = prazo != null ? prazo.toMillis() : JANELA_MS;
        return agora + Math.min(prazoMs, JANELA_MS);
    }

    /**
     * Ids criados por este cliente e o instante da criação (relógio injetado). Entradas fora da janela saem a cada
     * registro, então o mapa não cresce sem limite. Seguro para várias threads.
     */
    static final class Recentes {
        private final Map<String, Long> criadas = new ConcurrentHashMap<>();
        private final Relogio relogio;

        Recentes(Relogio relogio) {
            this.relogio = relogio;
        }

        void registrar(String id) {
            long agora = relogio.agora();
            criadas.values().removeIf(em -> agora - em >= JANELA_MS);
            criadas.put(id, agora);
        }

        /** Quantos ids estão no registro (testes). */
        int tamanho() {
            return criadas.size();
        }

        /** Fim da janela de propagação do id, ou {@code null} se o id não foi criado aqui (ou a janela já passou). */
        Long limite(String id) {
            Long em = criadas.get(id);
            if (em == null) {
                return null;
            }
            long limite = em + JANELA_MS;
            if (relogio.agora() >= limite) {
                criadas.remove(id, em);
                return null;
            }
            return limite;
        }

        @Override
        public String toString() {
            return "Recentes";
        }
    }

    /**
     * Chama {@code fn} e, enquanto o erro for {@code repetir}, espera o backoff e chama de novo, até {@code limite}
     * (instante do relógio). A última tentativa acontece no limite; depois disso sobe o último erro. Um
     * {@link PpidError} sobe sempre desembrulhado (como no resto das fachadas); outra exceção sobe como veio.
     * Interrupção da thread (na espera ou durante a chamada) ⇒ {@link CancellationException}, com a flag restaurada.
     */
    static <T> T repetir(Supplier<T> fn, Predicate<PpidError> repetir, long limite, Relogio relogio) {
        for (int n = 0; ; n++) {
            if (Thread.currentThread().isInterrupted()) {
                throw cancelado();
            }
            try {
                return fn.get();
            } catch (RuntimeException e) {
                if (Thread.currentThread().isInterrupted()) {
                    throw cancelado();
                }
                Throwable causa = PpidError.desembrulhar(e);
                if (!(causa instanceof PpidError erro)) {
                    throw e;
                }
                if (!repetir.test(erro)) {
                    throw erro;
                }
                long restante = limite - relogio.agora();
                if (restante <= 0) {
                    throw erro;
                }
                try {
                    relogio.dormir(Math.min(espera(n), restante));
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    throw cancelado();
                }
            }
        }
    }

    /** Leitura de uma operação: 404 de um id criado aqui, dentro da janela, é repetido; id desconhecido sobe na hora. */
    static <T> T ler(Supplier<T> fn, Recentes recentes, String id, Relogio relogio) {
        Long limite = recentes.limite(id);
        if (limite == null) {
            return fn.get();
        }
        return repetir(fn, Propagacao::naoEncontrado, limite, relogio);
    }

    private static CancellationException cancelado() {
        return new CancellationException("A espera foi cancelada (a thread foi interrompida).");
    }
}
