package br.com.ppid.sdk.nucleo;

/**
 * Relógio injetável: permite testar a renovação do token e as esperas de retentativa sem dormir de verdade.
 * O cancelamento, em Java, é a interrupção da thread (ou o cancelamento do {@code CompletableFuture}).
 */
public interface Relogio {
    /** Instante atual, em milissegundos desde a época Unix. */
    long agora();

    /** Espera {@code ms} milissegundos; lança {@link InterruptedException} se a thread for interrompida. */
    void dormir(long ms) throws InterruptedException;

    /** Relógio de verdade ({@code System.currentTimeMillis} e {@code Thread.sleep}). */
    Relogio PADRAO = new Relogio() {
        @Override
        public long agora() {
            return System.currentTimeMillis();
        }

        @Override
        public void dormir(long ms) throws InterruptedException {
            if (ms > 0) {
                Thread.sleep(ms);
            }
        }

        @Override
        public String toString() {
            return "Relogio.PADRAO";
        }
    };
}
