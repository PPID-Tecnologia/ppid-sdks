<?php

declare(strict_types=1);

namespace Ppid\Sdk;

use GuzzleHttp\Client;
use GuzzleHttp\ClientInterface;
use GuzzleHttp\HandlerStack;
use GuzzleHttp\Middleware as GuzzleMiddleware;
use GuzzleHttp\Utils;
use Microsoft\Kiota\Abstractions\Authentication\AnonymousAuthenticationProvider;
use Microsoft\Kiota\Http\GuzzleRequestAdapter;
use Microsoft\Kiota\Http\Middleware\HeadersInspectionHandler;
use Microsoft\Kiota\Http\Middleware\KiotaMiddleware;
use Microsoft\Kiota\Http\Middleware\ParametersNameDecodingHandler;
use Microsoft\Kiota\Http\Middleware\UrlReplaceHandler;
use Microsoft\Kiota\Http\Middleware\UserAgentHandler;
use Ppid\Sdk\Gerado\PpidApi;
use Ppid\Sdk\Nucleo\Chave;
use Ppid\Sdk\Nucleo\ErroMiddleware;
use Ppid\Sdk\Nucleo\IdempotenciaMiddleware;
use Ppid\Sdk\Nucleo\NucleoInterno;
use Ppid\Sdk\Nucleo\ProvedorToken;
use Ppid\Sdk\Nucleo\RelogioSistema;
use Ppid\Sdk\Nucleo\RetentativaMiddleware;
use Ppid\Sdk\Nucleo\TokenMiddleware;
use Ppid\Sdk\Produtos\Dossies;
use Ppid\Sdk\Produtos\Facematch;
use Ppid\Sdk\Produtos\Liveness;
use Ppid\Sdk\Produtos\LivenessPassiva;
use Psr\Http\Message\RequestInterface;
use Psr\Log\NullLogger;

/**
 * Cliente da API da PPID: recebe só a chave; troca por token de 60 s, repete com segurança, põe `Idempotency-Key` e
 * devolve `PpidError` (a partir do `problem+json`) também nas chamadas cruas por {@see api()}. Síncrono: as promessas
 * do Kiota se resolvem com `->wait()`.
 *
 * Cadeia Guzzle do adaptador Kiota, de fora para dentro: erro → idempotência → retentativa → token → padrões do Kiota
 * (sem o `RetryHandler`: a retentativa é a nossa) → transporte (cURL, ou o cliente Guzzle informado).
 */
final class PpidClient implements \JsonSerializable
{
    public const URL_BASE_PADRAO = 'https://ppid.api.br';

    private readonly string $ambiente;

    private readonly PpidApi $api;

    private readonly NucleoInterno $interno;

    private readonly Dossies $dossies;

    private readonly Facematch $facematch;

    private readonly LivenessPassiva $livenessPassiva;

    private readonly Liveness $liveness;

    /** Confere a chave (sem rede) e monta o cliente. Chave malformada ⇒ `PpidError` `CHAVE_INVALIDA`. */
    public function __construct(PpidClientOptions $opcoes)
    {
        $chave = Chave::ler($opcoes->chave());
        $urlBase = rtrim($opcoes->urlBase, '/');
        if ($opcoes->timeoutMs <= 0) {
            throw new \InvalidArgumentException('timeoutMs deve ser maior que zero.');
        }
        if ($opcoes->maxRetentativas < 0) {
            throw new \InvalidArgumentException('maxRetentativas não pode ser negativo.');
        }
        $relogio = $opcoes->relogio ?? new RelogioSistema();
        $logger = $opcoes->logger ?? new NullLogger();
        $transporteToken = $opcoes->http ?? new Client();

        $provedor = new ProvedorToken(
            $urlBase,
            $chave['clientId'],
            $opcoes->chave(),
            $transporteToken,
            $relogio,
            $logger,
            $opcoes->timeoutMs,
            $opcoes->maxRetentativas,
            $opcoes->cache,
        );

        $pilha = new HandlerStack($opcoes->http !== null ? self::transporteDe($opcoes->http) : Utils::chooseHandler());
        $pilha->push(new ErroMiddleware($logger), 'ppid.erro');
        $pilha->push(new IdempotenciaMiddleware(), 'ppid.idempotencia');
        $pilha->push(new RetentativaMiddleware($opcoes->maxRetentativas, $opcoes->timeoutMs, $relogio, $logger), 'ppid.retentativa');
        $pilha->push(new TokenMiddleware($provedor), 'ppid.token');
        // Os padrões do Kiota (KiotaClientFactory::getDefaultHandlerStack), menos o RetryHandler.
        $pilha->push(KiotaMiddleware::urlReplace(), UrlReplaceHandler::HANDLER_NAME);
        $pilha->push(KiotaMiddleware::parameterNamesDecoding(), ParametersNameDecodingHandler::HANDLER_NAME);
        $pilha->push(KiotaMiddleware::userAgent(), UserAgentHandler::HANDLER_NAME);
        $pilha->push(GuzzleMiddleware::redirect(), 'kiotaRedirectHandler');
        $pilha->push(KiotaMiddleware::headersInspection(), HeadersInspectionHandler::HANDLER_NAME);
        $http = new Client(['handler' => $pilha, 'http_errors' => false]);

        $adaptador = new GuzzleRequestAdapter(new AnonymousAuthenticationProvider(), null, null, $http);
        // Antes do PpidApi: o construtor dele copia a URL base do adaptador.
        $adaptador->setBaseUrl($urlBase);

        $this->ambiente = $chave['ambiente'];
        $this->api = new PpidApi($adaptador);
        $this->interno = new NucleoInterno($urlBase, $opcoes->timeoutMs, $opcoes->maxRetentativas, $relogio, $logger, $provedor, $http);
        // Uma instância de cada fachada por cliente: elas guardam os ids recém-criados (janela de propagação) e as
        // expirações das sessões de liveness abertas.
        $this->dossies = new Dossies($this->api, $this->interno, $adaptador);
        $this->facematch = new Facematch($this->api, $this->interno);
        $this->livenessPassiva = new LivenessPassiva($this->api, $this->interno);
        $this->liveness = new Liveness($this->api, $this->interno);
    }

    /** `sandbox` ou `producao` (vem do prefixo da chave; só informativo). */
    public function ambiente(): string
    {
        return $this->ambiente;
    }

    /**
     * Cliente Kiota gerado, já com token, idempotência e retentativa. Diferente das fachadas, um valor de enum que esta
     * versão do SDK não conhece na resposta sai como a `InvalidArgumentException` do Kiota, não como `PpidError`.
     */
    public function api(): PpidApi
    {
        return $this->api;
    }

    /** Dossiês: criar, obter, aguardar, resultado, criarEAguardarResultado e cancelar. */
    public function dossies(): Dossies
    {
        return $this->dossies;
    }

    /** FaceMatch: verificar (abre, envia as imagens e aguarda), obter, aguardar e relatorioPdf. */
    public function facematch(): Facematch
    {
        return $this->facematch;
    }

    /** Liveness passiva: verificar (abre, envia a foto e aguarda), obter e aguardar. */
    public function livenessPassiva(): LivenessPassiva
    {
        return $this->livenessPassiva;
    }

    /** Liveness ativa: abrirSessao, obter, aguardar e relatorioPdf. */
    public function liveness(): Liveness
    {
        return $this->liveness;
    }

    /** @internal Partes do núcleo para as fachadas de produto; não faz parte da API estável. */
    public function interno(): NucleoInterno
    {
        return $this->interno;
    }

    /**
     * O cliente Guzzle informado vira o transporte da cadeia: só repassa a requisição já pronta, sem erros HTTP como
     * exceção e sem redirecionamento próprio (os da cadeia já valem).
     *
     * @return callable(RequestInterface, array<string, mixed>): \GuzzleHttp\Promise\PromiseInterface
     */
    private static function transporteDe(ClientInterface $http): callable
    {
        return static function (RequestInterface $requisicao, array $opcoes) use ($http) {
            $repasse = array_intersect_key($opcoes, array_flip(['timeout', 'connect_timeout', 'read_timeout', 'stream', 'decode_content', 'synchronous', 'progress', 'on_headers', 'on_stats']));
            return $http->sendAsync($requisicao, $repasse + ['http_errors' => false, 'allow_redirects' => false]);
        };
    }

    /** @return array{ambiente: string} */
    public function __debugInfo(): array
    {
        return ['ambiente' => $this->ambiente];
    }

    /** @return array{ambiente: string} */
    public function jsonSerialize(): array
    {
        return ['ambiente' => $this->ambiente];
    }

    public function __serialize(): array
    {
        throw new \LogicException('PpidClient não é serializável.');
    }
}
