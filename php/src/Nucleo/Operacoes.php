<?php

declare(strict_types=1);

namespace Ppid\Sdk\Nucleo;

/**
 * Listas de operações do contrato (`Recursos/operacoes.json`): POST idempotentes (recebem `Idempotency-Key`), rotas de
 * envio de imagem e POST que podem ser repetidos sem chave.
 *
 * @internal
 */
final class Operacoes
{
    /** @var array<string, list<array{string, string}>>|null */
    private static ?array $listas = null;

    /** @return list<array{string, string}> pares [método, expressão do caminho] */
    private static function lista(string $nome): array
    {
        if (self::$listas === null) {
            $json = json_decode((string) file_get_contents(__DIR__ . '/../Recursos/operacoes.json'), true, 8, JSON_THROW_ON_ERROR);
            self::$listas = [];
            foreach ($json as $chave => $entradas) {
                self::$listas[$chave] = array_map(self::compilar(...), $entradas);
            }
        }
        return self::$listas[$nome] ?? [];
    }

    /** `"POST /v1/x/{id}/y"` ⇒ [método, expressão] (`{x}` = um segmento). */
    private static function compilar(string $entrada): array
    {
        [$metodo, $modelo] = explode(' ', $entrada, 2);
        $partes = array_map(
            fn (string $parte) => preg_match('/^\{[^}]+\}$/', $parte) === 1 ? '[^/]+' : preg_quote($parte, '#'),
            explode('/', $modelo),
        );
        return [$metodo, '#^' . implode('/', $partes) . '$#D'];
    }

    private static function casa(string $nome, string $metodo, string $caminho): bool
    {
        $limpo = strlen($caminho) > 1 ? rtrim($caminho, '/') : $caminho;
        foreach (self::lista($nome) as [$m, $expressao]) {
            if ($m === $metodo && preg_match($expressao, $limpo) === 1) {
                return true;
            }
        }
        return false;
    }

    public static function idempotente(string $metodo, string $caminho): bool
    {
        return self::casa('idempotentes', $metodo, $caminho);
    }

    public static function repeticaoSegura(string $metodo, string $caminho): bool
    {
        return self::casa('repeticaoSegura', $metodo, $caminho);
    }

    public static function envio(string $metodo, string $caminho): bool
    {
        return self::casa('envio', $metodo, $caminho);
    }
}
