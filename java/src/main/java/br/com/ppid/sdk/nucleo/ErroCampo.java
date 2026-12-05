package br.com.ppid.sdk.nucleo;

import java.io.Serializable;

/**
 * Erro de validação de um campo ({@code errors[]} do {@code problem+json}).
 *
 * @param pointer JSON Pointer do campo no corpo enviado (ex.: {@code /inputs/cpf}), ou {@code null}
 * @param code    código estável do erro do campo, ou {@code null}
 * @param detail  descrição do erro, ou {@code null}
 */
public record ErroCampo(String pointer, String code, String detail) implements Serializable {
}
