package br.com.ppid.sdk.produtos;

import br.com.ppid.sdk.nucleo.PpidError;
import java.util.Arrays;
import java.util.Base64;
import java.util.regex.Pattern;

/**
 * Imagem de entrada (JPEG, PNG ou WebP): bytes ou texto já em base64 (aceita o prefixo {@code data:...;base64,}).
 * O contrato descreve as imagens como base64 ({@code format: byte}); o Kiota serializa {@code byte[]} nesse formato.
 * Texto que não é base64 falha aqui, antes de qualquer chamada de rede.
 */
public final class Imagem {
    private static final Pattern PREFIXO_DATA_URL = Pattern.compile("^data:[^,]*;base64,", Pattern.CASE_INSENSITIVE);
    private static final Pattern BASE64 = Pattern.compile("^[A-Za-z0-9+/_-]+={0,2}$");

    private final byte[] bytes;

    private Imagem(byte[] bytes) {
        this.bytes = bytes;
    }

    /** Imagem a partir dos bytes (o vetor é copiado). */
    public static Imagem deBytes(byte[] bytes, String campo) {
        if (bytes == null || bytes.length == 0) {
            throw invalida(campo, "está vazio");
        }
        return new Imagem(bytes.clone());
    }

    /** Imagem a partir de texto base64; {@code campo} só aparece na mensagem de erro. */
    public static Imagem deBase64(String texto, String campo) {
        if (texto == null) {
            throw invalida(campo, "não foi informado");
        }
        String limpo = PREFIXO_DATA_URL.matcher(texto).replaceFirst("").replaceAll("\\s+", "");
        if (limpo.isEmpty() || !BASE64.matcher(limpo).matches()) {
            throw invalida(campo, "não é uma imagem em bytes nem texto base64");
        }
        String padrao = limpo.replace('-', '+').replace('_', '/');
        int sobra = padrao.length() % 4;
        if (sobra == 1) {
            throw invalida(campo, "não é uma imagem em bytes nem texto base64");
        }
        if (sobra != 0 && !padrao.endsWith("=")) {
            padrao = padrao + "=".repeat(4 - sobra);
        }
        try {
            return new Imagem(Base64.getDecoder().decode(padrao));
        } catch (IllegalArgumentException e) {
            throw invalida(campo, "não é uma imagem em bytes nem texto base64");
        }
    }

    /** Os bytes da imagem (cópia). */
    public byte[] bytes() {
        return bytes.clone();
    }

    byte[] bytesInternos() {
        return bytes;
    }

    private static PpidError invalida(String campo, String motivo) {
        return new PpidError(0, "IMAGEM_INVALIDA", "Imagem inválida", "O campo " + campo + " " + motivo + ".", false);
    }

    @Override
    public boolean equals(Object outro) {
        return outro instanceof Imagem i && Arrays.equals(bytes, i.bytes);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(bytes);
    }

    @Override
    public String toString() {
        return "Imagem[" + bytes.length + " bytes]";
    }
}
