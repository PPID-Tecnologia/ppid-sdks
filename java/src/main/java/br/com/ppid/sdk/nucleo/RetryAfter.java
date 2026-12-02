package br.com.ppid.sdk.nucleo;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Set;
import java.util.function.DoubleSupplier;
import java.util.regex.Pattern;

/** Leitura do {@code Retry-After}, backoff e estados HTTP que valem retentativa. */
public final class RetryAfter {
    /** Teto da espera pedida pelo servidor, para não travar o chamador por um {@code Retry-After} absurdo. */
    public static final long TETO_RETRY_AFTER_MS = 60_000L;
    private static final long BASE_MS = 500L;
    private static final long TETO_BACKOFF_MS = 8_000L;

    /** Estados HTTP que valem retentativa. */
    public static final Set<Integer> ESTADOS_RETENTAVEIS = Set.of(429, 502, 503, 504);

    /** IMF-fixdate (RFC 7231), ex.: {@code Wed, 02 Dec 2026 12:00:05 GMT}. Outros formatos de data são ignorados. */
    private static final Pattern IMF_FIXDATE = Pattern.compile(
            "^(Mon|Tue|Wed|Thu|Fri|Sat|Sun), \\d{2} (Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec) \\d{4} \\d{2}:\\d{2}:\\d{2} GMT$");
    private static final DateTimeFormatter FORMATO =
            DateTimeFormatter.ofPattern("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.ENGLISH);
    private static final Pattern SEGUNDOS = Pattern.compile("^\\d{1,9}$");

    private RetryAfter() {
    }

    /**
     * Lê {@code Retry-After}: segundos inteiros ou data HTTP em IMF-fixdate. Devolve a espera em milissegundos,
     * ou {@code null} se ausente ou ilegível. {@code agoraMs} é a hora de referência para a data HTTP.
     */
    public static Long ler(String valor, long agoraMs) {
        if (valor == null) {
            return null;
        }
        String texto = valor.trim();
        if (texto.isEmpty()) {
            return null;
        }
        if (SEGUNDOS.matcher(texto).matches()) {
            return Math.min(Long.parseLong(texto) * 1000L, TETO_RETRY_AFTER_MS);
        }
        if (!IMF_FIXDATE.matcher(texto).matches()) {
            return null;
        }
        try {
            long data = LocalDateTime.parse(texto, FORMATO).toInstant(ZoneOffset.UTC).toEpochMilli();
            return Math.min(Math.max(0L, data - agoraMs), TETO_RETRY_AFTER_MS);
        } catch (RuntimeException e) {
            return null;
        }
    }

    /** Backoff exponencial (base 500 ms, teto 8 s) com jitter de 50% a 100% do valor. {@code retentativa} começa em 0. */
    public static long backoffMs(int retentativa) {
        return backoffMs(retentativa, Math::random);
    }

    public static long backoffMs(int retentativa, DoubleSupplier aleatorio) {
        long bruto = Math.min(TETO_BACKOFF_MS, BASE_MS * (1L << Math.min(retentativa, 20)));
        return Math.round(bruto * (0.5 + aleatorio.getAsDouble() * 0.5));
    }
}
