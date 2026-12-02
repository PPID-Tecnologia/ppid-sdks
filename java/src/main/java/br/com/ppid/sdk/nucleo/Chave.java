package br.com.ppid.sdk.nucleo;

import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.CRC32;

/**
 * Chave de API já conferida. Guarda só o {@code client_id} e o ambiente: o texto da chave não fica aqui.
 */
public final class Chave {
    // Forma: <sbx|live>_key_<id 26 Crockford>_<segredo 52>_<crc 7> (Crockford minúsculo, sem i, l, o, u).
    private static final String ALFABETO = "0123456789abcdefghjkmnpqrstvwxyz";
    private static final Pattern FORMA = Pattern.compile(
            "^(sbx|live)_key_([0-9a-hjkmnp-tv-z]{26})_([0-9a-hjkmnp-tv-z]{52})_([0-9a-hjkmnp-tv-z]{7})$");

    private final String clientId;
    private final String ambiente;

    private Chave(String clientId, String ambiente) {
        this.clientId = clientId;
        this.ambiente = ambiente;
    }

    /** {@code apk_<id>}: o {@code client_id} da troca de token. */
    public String clientId() {
        return clientId;
    }

    /** {@code "sandbox"} ou {@code "producao"}. */
    public String ambiente() {
        return ambiente;
    }

    @Override
    public String toString() {
        return "Chave[ambiente=" + ambiente + "]";
    }

    private static PpidError invalida() {
        return new PpidError(0, "CHAVE_INVALIDA", "Chave de API inválida",
                "A chave não tem a forma esperada (sbx_key_… ou live_key_…). Confira se foi copiada por inteiro.", false);
    }

    private static String crockford(long valor, int tamanho) {
        char[] saida = new char[tamanho];
        long resto = valor;
        for (int i = tamanho - 1; i >= 0; i--) {
            saida[i] = ALFABETO.charAt((int) (resto % 32));
            resto /= 32;
        }
        return new String(saida);
    }

    /**
     * Confere a forma e o CRC da chave. Chave malformada ⇒ {@link PpidError} (código {@code CHAVE_INVALIDA});
     * a mensagem nunca traz o texto da chave.
     */
    public static Chave ler(String texto) {
        if (texto == null || texto.length() > 120) {
            throw invalida();
        }
        Matcher m = FORMA.matcher(texto);
        if (!m.matches()) {
            throw invalida();
        }
        CRC32 crc = new CRC32();
        crc.update(texto.substring(0, texto.length() - 8).getBytes(StandardCharsets.US_ASCII));
        if (!crockford(crc.getValue(), 7).equals(m.group(4))) {
            throw invalida();
        }
        return new Chave("apk_" + m.group(2), "sbx".equals(m.group(1)) ? "sandbox" : "producao");
    }
}
