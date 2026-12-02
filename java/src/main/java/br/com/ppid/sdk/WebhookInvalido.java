package br.com.ppid.sdk;

/** Assinatura ausente, malformada, vencida (mais de 5 min) ou que não confere. Nunca carrega o segredo. */
public class WebhookInvalido extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public WebhookInvalido(String motivo) {
        super("Webhook inválido: " + motivo + ".");
    }
}
