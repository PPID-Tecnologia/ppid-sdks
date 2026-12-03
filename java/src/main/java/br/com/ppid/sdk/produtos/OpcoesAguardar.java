package br.com.ppid.sdk.produtos;

import java.time.Duration;

/**
 * Opções comuns de todo {@code aguardar(id, opcoes)}. Sem {@code prazo}, vale o padrão do produto (dossiê 150 s;
 * FaceMatch e liveness passiva 60 s; liveness ativa até {@code expiraEm} + 30 s, ou 10 min se a sessão não foi
 * aberta por este cliente). O cancelamento é a interrupção da thread que espera.
 */
public final class OpcoesAguardar {
    private static final OpcoesAguardar PADRAO = new OpcoesAguardar(null);

    private final Duration prazo;

    private OpcoesAguardar(Duration prazo) {
        this.prazo = prazo;
    }

    /** Sem prazo próprio: vale o padrão do produto. */
    public static OpcoesAguardar padrao() {
        return PADRAO;
    }

    /** Tempo máximo de espera, contado do início. */
    public static OpcoesAguardar comPrazo(Duration prazo) {
        if (prazo == null || prazo.isNegative()) {
            throw new IllegalArgumentException("prazo não pode ser nulo nem negativo");
        }
        return new OpcoesAguardar(prazo);
    }

    /** O prazo informado, ou {@code null} para o padrão do produto. */
    public Duration prazo() {
        return prazo;
    }

    Duration prazoOu(Duration padrao) {
        return prazo != null ? prazo : padrao;
    }

    @Override
    public String toString() {
        return "OpcoesAguardar[prazo=" + prazo + "]";
    }
}
