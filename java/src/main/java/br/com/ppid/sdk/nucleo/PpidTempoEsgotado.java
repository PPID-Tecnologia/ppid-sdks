package br.com.ppid.sdk.nucleo;

/** O prazo de espera de uma operação acabou antes do resultado final. */
public class PpidTempoEsgotado extends RuntimeException {
    private static final long serialVersionUID = 1L;

    private final String operacaoId;

    public PpidTempoEsgotado(String operacaoId, long prazoMs) {
        super("O prazo de " + prazoMs + " ms acabou antes do resultado final da operação " + operacaoId + ".");
        this.operacaoId = operacaoId;
    }

    /** Identificador da operação que ainda não terminou. */
    public String operacaoId() {
        return operacaoId;
    }
}
