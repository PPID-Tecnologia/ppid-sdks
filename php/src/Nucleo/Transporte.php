<?php

declare(strict_types=1);

namespace Ppid\Sdk\Nucleo;

use GuzzleHttp\Exception\BadResponseException;
use GuzzleHttp\Exception\TransferException;
use Psr\Http\Client\NetworkExceptionInterface;
use Psr\Http\Message\RequestInterface;

/**
 * Ajudas da cadeia de transporte.
 *
 * @internal
 */
final class Transporte
{
    /** Falha de transporte (rede, tempo, conexão fechada sem resposta), sem resposta HTTP. */
    public static function falhaDeTransporte(\Throwable $erro): bool
    {
        return ($erro instanceof TransferException && !$erro instanceof BadResponseException)
            || $erro instanceof NetworkExceptionInterface;
    }

    /** A falha foi tempo esgotado (cURL 28, ou a mensagem do handler de stream). */
    public static function ehTempo(\Throwable $erro): bool
    {
        if (method_exists($erro, 'getHandlerContext')) {
            $contexto = $erro->getHandlerContext();
            if (($contexto['errno'] ?? null) === 28) {
                return true;
            }
        }
        return stripos($erro->getMessage(), 'timed out') !== false;
    }

    /** O corpo pode ser reenviado (vazio ou com posição reajustável). */
    public static function corpoRepetivel(RequestInterface $requisicao): bool
    {
        $corpo = $requisicao->getBody();
        return $corpo->isSeekable() || $corpo->getSize() === 0;
    }

    /** Volta o corpo ao início antes de reenviar. */
    public static function rebobinar(RequestInterface $requisicao): void
    {
        $corpo = $requisicao->getBody();
        if ($corpo->isSeekable()) {
            $corpo->rewind();
        }
    }

    public static function caminho(RequestInterface $requisicao): string
    {
        $caminho = $requisicao->getUri()->getPath();
        return $caminho === '' ? '/' : $caminho;
    }
}
