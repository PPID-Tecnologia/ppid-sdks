<?php

declare(strict_types=1);

namespace Ppid\Sdk;

/**
 * Tira os argumentos das chamadas do rastro de pilha de uma exceção do SDK: com `zend.exception_ignore_args` desligado
 * (padrão sem `php.ini`), eles levariam requisições com `Authorization` para `print_r`/`var_dump` do erro.
 *
 * @internal
 */
final class RastroSemArgumentos
{
    public static function limpar(\Throwable $erro): void
    {
        $propriedade = new \ReflectionProperty($erro instanceof \Exception ? \Exception::class : \Error::class, 'trace');
        $rastro = $propriedade->getValue($erro);
        if (!is_array($rastro)) {
            return;
        }
        foreach ($rastro as $i => $quadro) {
            unset($rastro[$i]['args']);
        }
        $propriedade->setValue($erro, $rastro);
    }
}
