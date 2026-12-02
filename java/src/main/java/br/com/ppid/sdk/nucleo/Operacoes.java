package br.com.ppid.sdk.nucleo;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/**
 * Listas de {@code contrato/operacoes.json} (empacotado como recurso): quais POST levam {@code Idempotency-Key}
 * e quais podem ser repetidos sem ela.
 */
final class Operacoes {
    private record Entrada(String metodo, Pattern caminho) {
    }

    private static final List<Entrada> IDEMPOTENTES;
    private static final List<Entrada> REPETICAO_SEGURA;

    static {
        try (InputStream in = Operacoes.class.getResourceAsStream("/operacoes.json")) {
            if (in == null) {
                throw new IllegalStateException("Recurso operacoes.json ausente do pacote do SDK.");
            }
            try (Reader leitor = new InputStreamReader(in, StandardCharsets.UTF_8)) {
                JsonObject raiz = JsonParser.parseReader(leitor).getAsJsonObject();
                IDEMPOTENTES = compilar(raiz.getAsJsonArray("idempotentes"));
                REPETICAO_SEGURA = compilar(raiz.getAsJsonArray("repeticaoSegura"));
            }
        } catch (IOException e) {
            throw new IllegalStateException("Não foi possível ler operacoes.json.", e);
        }
    }

    private Operacoes() {
    }

    /** Converte {@code "POST /v1/x/{id}/y"} em método + expressão do caminho ({@code {x}} = um segmento). */
    private static List<Entrada> compilar(JsonArray entradas) {
        List<Entrada> lista = new ArrayList<>();
        entradas.forEach(e -> {
            String[] partes = e.getAsString().split(" ", 2);
            StringBuilder padrao = new StringBuilder();
            String[] segmentos = partes[1].split("/", -1);
            for (int i = 0; i < segmentos.length; i++) {
                if (i > 0) {
                    padrao.append('/');
                }
                String s = segmentos[i];
                padrao.append(s.startsWith("{") && s.endsWith("}") ? "[^/]+" : Pattern.quote(s));
            }
            lista.add(new Entrada(partes[0], Pattern.compile("^" + padrao + "$")));
        });
        return List.copyOf(lista);
    }

    private static boolean casa(List<Entrada> lista, String metodo, String caminho) {
        String limpo = caminho.length() > 1 ? caminho.replaceAll("/+$", "") : caminho;
        return lista.stream().anyMatch(e -> e.metodo().equals(metodo) && e.caminho().matcher(limpo).matches());
    }

    static boolean idempotente(String metodo, String caminho) {
        return casa(IDEMPOTENTES, metodo, caminho);
    }

    static boolean repeticaoSegura(String metodo, String caminho) {
        return casa(REPETICAO_SEGURA, metodo, caminho);
    }
}
