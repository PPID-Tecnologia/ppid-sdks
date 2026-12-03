package br.com.ppid.sdk.nucleo;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.ArrayList;
import java.util.List;

/**
 * Erro devolvido pela API (ou falha de rede, de tempo ou de chave, com {@code status} 0).
 * Nunca carrega chave nem token.
 */
public class PpidError extends RuntimeException {
    private static final long serialVersionUID = 1L;

    private final int status;
    private final String code;
    private final String title;
    private final String detail;
    private final boolean retryable;
    private final String correlationId;
    private final String instance;
    private final String type;
    private final List<ErroCampo> erros;

    public PpidError(int status, String code, String title, String detail, Boolean retryable,
                     String correlationId, String instance, String type) {
        this(status, code, title, detail, retryable, correlationId, instance, type, List.of());
    }

    /** Como o outro, com os erros por campo ({@code errors[]} do {@code problem+json}). */
    public PpidError(int status, String code, String title, String detail, Boolean retryable,
                     String correlationId, String instance, String type, List<ErroCampo> erros) {
        super(montarMensagem(status, code, title, detail, correlationId));
        this.status = status;
        this.code = code;
        this.title = title;
        this.detail = detail;
        this.retryable = retryable != null && retryable;
        this.correlationId = correlationId;
        this.instance = instance;
        this.type = type;
        this.erros = erros == null ? List.of() : List.copyOf(erros);
    }

    /** Atalho para erros gerados pelo próprio SDK (sem correlationId, instance nem type). */
    public PpidError(int status, String code, String title, String detail, boolean retryable) {
        this(status, code, title, detail, retryable, null, null, null);
    }

    private static String montarMensagem(int status, String code, String title, String detail, String correlationId) {
        String titulo = title != null ? title : (status != 0 ? "Erro HTTP " + status : "Falha na chamada");
        StringBuilder sb = new StringBuilder(titulo);
        if (detail != null && !detail.isEmpty()) {
            sb.append(": ").append(detail);
        }
        sb.append(" (status ").append(status);
        if (code != null && !code.isEmpty()) {
            sb.append(", ").append(code);
        }
        if (correlationId != null && !correlationId.isEmpty()) {
            sb.append(", correlationId ").append(correlationId);
        }
        return sb.append(')').toString();
    }

    /** Status HTTP (0 quando não houve resposta: rede, tempo ou chave inválida). */
    public int status() {
        return status;
    }

    /** Código estável do erro (ex.: {@code NOT_FOUND}), ou {@code null}. */
    public String code() {
        return code;
    }

    public String title() {
        return title;
    }

    public String detail() {
        return detail;
    }

    /** Repetir a mesma requisição é seguro. */
    public boolean retryable() {
        return retryable;
    }

    public String correlationId() {
        return correlationId;
    }

    public String instance() {
        return instance;
    }

    public String type() {
        return type;
    }

    /** Erros por campo (ex.: validação 400), em lista imutável; vazia quando o servidor não mandou. */
    public List<ErroCampo> erros() {
        return erros;
    }

    /** Lê {@code errors: [{pointer, code, detail}]}; só esses três campos, só texto. */
    private static List<ErroCampo> errosDeCampo(JsonObject o) {
        JsonElement e = o.get("errors");
        if (e == null || !e.isJsonArray()) {
            return List.of();
        }
        JsonArray lista = e.getAsJsonArray();
        List<ErroCampo> erros = new ArrayList<>(lista.size());
        for (JsonElement item : lista) {
            if (item.isJsonObject()) {
                JsonObject campo = item.getAsJsonObject();
                erros.add(new ErroCampo(texto(campo, "pointer"), texto(campo, "code"), texto(campo, "detail")));
            }
        }
        return erros;
    }

    private static String texto(JsonObject o, String campo) {
        JsonElement e = o.get(campo);
        return e != null && e.isJsonPrimitive() && e.getAsJsonPrimitive().isString() ? e.getAsString() : null;
    }

    /**
     * Monta um {@code PpidError} a partir do corpo {@code problem+json} (ou de um erro OAuth
     * {@code {error, error_description}}). Corpo vazio ou ilegível ⇒ só o status.
     */
    public static PpidError deProblema(int status, String corpo) {
        JsonObject o = new JsonObject();
        try {
            if (corpo != null && !corpo.isBlank()) {
                JsonElement raiz = JsonParser.parseString(corpo);
                if (raiz.isJsonObject()) {
                    o = raiz.getAsJsonObject();
                }
            }
        } catch (RuntimeException ignorado) {
            // corpo que não é JSON: fica só o status
        }
        int st = status;
        JsonElement s = o.get("status");
        if (s != null && s.isJsonPrimitive() && s.getAsJsonPrimitive().isNumber()) {
            st = s.getAsInt();
        }
        String code = texto(o, "code");
        if (code == null) {
            code = texto(o, "error");
        }
        String detail = texto(o, "detail");
        if (detail == null) {
            detail = texto(o, "error_description");
        }
        JsonElement r = o.get("retryable");
        Boolean retryable = r != null && r.isJsonPrimitive() && r.getAsJsonPrimitive().isBoolean() ? r.getAsBoolean() : null;
        return new PpidError(st, code, texto(o, "title"), detail, retryable,
                texto(o, "correlationId"), texto(o, "instance"), texto(o, "type"), errosDeCampo(o));
    }

    /**
     * Procura, na cadeia de causas, o {@code PpidError} ou {@code PpidTempoEsgotado} que o Kiota possa ter embrulhado.
     * Devolve a própria exceção quando não há nenhum dos dois.
     */
    public static Throwable desembrulhar(Throwable erro) {
        for (Throwable t = erro; t != null; t = t.getCause()) {
            if (t instanceof PpidError || t instanceof PpidTempoEsgotado) {
                return t;
            }
            if (t.getCause() == t) {
                break;
            }
        }
        return erro;
    }
}
