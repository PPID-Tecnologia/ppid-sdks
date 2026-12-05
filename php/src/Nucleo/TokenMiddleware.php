<?php

declare(strict_types=1);

namespace Ppid\Sdk\Nucleo;

use GuzzleHttp\Promise\Create;
use GuzzleHttp\Promise\PromiseInterface;
use Ppid\Sdk\RastroSemArgumentos;
use Psr\Http\Message\RequestInterface;

/**
 * Middleware Guzzle: põe `Authorization: Bearer` quando a requisição ainda não tem `Authorization` (o `uploadToken`
 * das rotas de envio vem de fora). 401 com o nosso token ⇒ invalida, troca e repete uma vez (se o corpo puder ser
 * reenviado). Fica dentro da retentativa: cada tentativa reconfere a validade do token.
 */
final class TokenMiddleware
{
    public function __construct(private readonly ProvedorToken $provedor)
    {
    }

    public function __invoke(callable $proximo): callable
    {
        return function (RequestInterface $requisicao, array $opcoes) use ($proximo): PromiseInterface {
            if ($requisicao->hasHeader('Authorization')) {
                return $proximo($requisicao, $opcoes);
            }
            try {
                $token = $this->provedor->obter();
                $resposta = $proximo($requisicao->withHeader('Authorization', "Bearer $token"), $opcoes)->wait();
                if ($resposta->getStatusCode() !== 401 || !Transporte::corpoRepetivel($requisicao)) {
                    return Create::promiseFor($resposta);
                }
                $this->provedor->invalidar($token);
                $novo = $this->provedor->obter();
                Transporte::rebobinar($requisicao);
                return Create::promiseFor($proximo($requisicao->withHeader('Authorization', "Bearer $novo"), $opcoes)->wait());
            } catch (\Throwable $erro) {
                RastroSemArgumentos::limpar($erro);
                return Create::rejectionFor($erro);
            }
        };
    }
}
