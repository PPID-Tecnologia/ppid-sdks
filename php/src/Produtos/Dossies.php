<?php

declare(strict_types=1);

namespace Ppid\Sdk\Produtos;

use GuzzleHttp\Psr7\Utils;
use Microsoft\Kiota\Abstractions\RequestAdapter;
use Ppid\Sdk\Gerado\Models\AdmitDossierDto;
use Ppid\Sdk\Gerado\Models\DossierDto;
use Ppid\Sdk\Gerado\Models\DossierResultDto;
use Ppid\Sdk\Gerado\PpidApi;
use Ppid\Sdk\Gerado\V1\Dossies\DossiesRequestBuilderPostRequestConfiguration;
use Ppid\Sdk\Gerado\V1\Dossies\Item\WithDossierItemRequestBuilderGetRequestConfiguration;
use Ppid\Sdk\Nucleo\NucleoInterno;
use Ppid\Sdk\PpidError;
use Ppid\Sdk\PpidTempoEsgotado;

/** Dossiês: admissão, leitura, espera do desfecho, resultado e cancelamento. Obtida por `PpidClient::dossies()`. */
final class Dossies implements \JsonSerializable
{
    /** Prazo padrão de {@see aguardar()}, em ms (150 s). */
    public const PRAZO_DOSSIE_MS = 150_000;

    /** @internal Criada pelo `PpidClient`. */
    public function __construct(private readonly PpidApi $api, private readonly NucleoInterno $interno, private readonly RequestAdapter $adaptador)
    {
    }

    /**
     * Admite um dossiê (`POST /v1/dossies`).
     *
     * @param string $produtoId `prd_…` de um produto de dossiê habilitado.
     * @param array<string, mixed> $entradas Entradas do produto, como no corpo da API (`inputs`), enviadas como o
     *        `JSON.stringify` do SDK TypeScript: array associativo ⇒ objeto, lista ⇒ lista (`[]` ⇒ lista vazia),
     *        `new \stdClass()` ou `ArrayObject` vazio ⇒ objeto vazio `{}`; aninhamento livre.
     * @param string|null $chaveIdempotencia Repetir com a mesma chave devolve o mesmo dossiê. Sem ela o SDK gera uma.
     * @param string|null $cenarioSandbox Só sandbox (`X-Sandbox-Scenario`), ex.: `completo`.
     * @throws PpidError `ENTRADAS_INVALIDAS` antes de qualquer chamada (lista no lugar do mapa, NaN/INF, texto que não é
     *         UTF-8); ou o erro da API
     */
    public function criar(string $produtoId, array $entradas, ?string $chaveIdempotencia = null, ?string $cenarioSandbox = null): DossierDto
    {
        $json = self::corpoCriacao($produtoId, $entradas);
        // O serializador JSON do Kiota PHP perde listas vazias (e, dentro de objeto, chega a gerar JSON inválido): o
        // corpo sai do json_encode, e a requisição continua a do cliente gerado (rota, cabeçalhos, cadeia do núcleo).
        $base = new AdmitDossierDto();
        $base->setProductId($produtoId);
        $config = new DossiesRequestBuilderPostRequestConfiguration(Comum::cabecalhosCriacao($chaveIdempotencia, $cenarioSandbox));
        $requisicao = $this->api->v1()->dossies()->toPostRequestInformation($base, $config);
        $requisicao->setStreamContent(Utils::streamFor($json), 'application/json');
        return Comum::exigir(
            Comum::esperar(fn () => $this->adaptador->sendAsync($requisicao, [DossierDto::class, 'createFromDiscriminatorValue'])->wait(), 'a criação do dossiê'),
            'a criação do dossiê',
        );
    }

    /** @throws PpidError */
    public function obter(string $id): DossierDto
    {
        return Comum::exigir(Comum::esperar(fn () => $this->api->v1()->dossies()->byDossierId($id)->get()->wait(), 'a leitura do dossiê'), 'a leitura do dossiê');
    }

    /**
     * Espera `outcome` deixar de ser nulo (dossiê assentado), respeitando o `Retry-After` do servidor (senão 2 s).
     *
     * @param int|null $prazoMs Padrão 150000 (150 s).
     * @throws PpidTempoEsgotado prazo vencido antes do desfecho
     * @throws PpidError
     */
    public function aguardar(string $id, ?int $prazoMs = null): DossierDto
    {
        $item = $this->api->v1()->dossies()->byDossierId($id);
        return Aguardar::executar(
            static fn (array $opcoes) => Comum::esperar(static fn () => $item->get(new WithDossierItemRequestBuilderGetRequestConfiguration(null, $opcoes))->wait(), 'a leitura do dossiê'),
            fn (DossierDto $dossie) => $dossie->getOutcome() !== null,
            $prazoMs ?? self::PRAZO_DOSSIE_MS,
            $id,
            $this->interno->relogio,
            'o dossiê',
        );
    }

    /**
     * Resultado do dossiê (`GET /v1/dossie-resultados/{id}`), disponível depois de assentado.
     *
     * @throws PpidError
     */
    public function resultado(string $id): DossierResultDto
    {
        return Comum::exigir(Comum::esperar(fn () => $this->api->v1()->dossieResultados()->byDos($id)->get()->wait(), 'o resultado do dossiê'), 'o resultado do dossiê');
    }

    /**
     * {@see criar()}, {@see aguardar()} e {@see resultado()} em sequência.
     *
     * @param array<string, mixed> $entradas
     * @throws PpidTempoEsgotado
     * @throws PpidError
     */
    public function criarEAguardarResultado(string $produtoId, array $entradas, ?string $chaveIdempotencia = null, ?string $cenarioSandbox = null, ?int $prazoMs = null): DossieEResultado
    {
        $criado = $this->criar($produtoId, $entradas, $chaveIdempotencia, $cenarioSandbox);
        $id = Comum::exigirId($criado->getId(), 'a criação do dossiê');
        $dossie = $this->aguardar($id, $prazoMs);
        return new DossieEResultado($dossie, $this->resultado($id));
    }

    /**
     * Pede o cancelamento; repetir é seguro.
     *
     * @throws PpidError
     */
    public function cancelar(string $id): DossierDto
    {
        return Comum::exigir(Comum::esperar(fn () => $this->api->v1()->dossies()->byDossierId($id)->cancel()->post()->wait(), 'o cancelamento do dossiê'), 'o cancelamento do dossiê');
    }

    /**
     * `{"productId":…,"inputs":…}` como o `JSON.stringify` do TS: sem escapar `/` nem Unicode, `[]` vira lista vazia e
     * entradas vazias viram `{}`.
     *
     * @param array<string, mixed> $entradas
     */
    private static function corpoCriacao(string $produtoId, array $entradas): string
    {
        if ($entradas !== [] && array_is_list($entradas)) {
            throw self::entradasInvalidas('precisam ser um mapa nome ⇒ valor, não uma lista');
        }
        try {
            return json_encode(
                ['productId' => $produtoId, 'inputs' => $entradas === [] ? new \stdClass() : $entradas],
                JSON_THROW_ON_ERROR | JSON_UNESCAPED_SLASHES | JSON_UNESCAPED_UNICODE,
            );
        } catch (\JsonException $erro) {
            // Só o tipo do problema; os valores (dados pessoais) ficam fora da mensagem.
            throw self::entradasInvalidas('não viram JSON (' . $erro->getMessage() . ')');
        }
    }

    private static function entradasInvalidas(string $motivo): PpidError
    {
        return new PpidError(0, 'ENTRADAS_INVALIDAS', 'Entradas inválidas', "As entradas do dossiê $motivo.", false);
    }

    /** @return array<string, never> */
    public function __debugInfo(): array
    {
        return [];
    }

    /** @return array<string, never> */
    public function jsonSerialize(): array
    {
        return [];
    }
}
