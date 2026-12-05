<?php

declare(strict_types=1);

namespace Ppid\Sdk\Produtos;

use Ppid\Sdk\Gerado\Models\AdmitDossierDto;
use Ppid\Sdk\Gerado\Models\AdmitDossierDto_inputs;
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
    public function __construct(private readonly PpidApi $api, private readonly NucleoInterno $interno)
    {
    }

    /**
     * Admite um dossiê (`POST /v1/dossies`).
     *
     * @param string $produtoId `prd_…` de um produto de dossiê habilitado.
     * @param array<string, mixed> $entradas Entradas do produto, como no corpo da API (`inputs`).
     * @param string|null $chaveIdempotencia Repetir com a mesma chave devolve o mesmo dossiê. Sem ela o SDK gera uma.
     * @param string|null $cenarioSandbox Só sandbox (`X-Sandbox-Scenario`), ex.: `completo`.
     * @throws PpidError
     */
    public function criar(string $produtoId, array $entradas, ?string $chaveIdempotencia = null, ?string $cenarioSandbox = null): DossierDto
    {
        $inputs = new AdmitDossierDto_inputs();
        $inputs->setAdditionalData($entradas);
        $corpo = new AdmitDossierDto();
        $corpo->setProductId($produtoId);
        $corpo->setInputs($inputs);
        $config = new DossiesRequestBuilderPostRequestConfiguration(Comum::cabecalhosCriacao($chaveIdempotencia, $cenarioSandbox));
        return Comum::exigir($this->api->v1()->dossies()->post($corpo, $config)->wait(), 'a criação do dossiê');
    }

    /** @throws PpidError */
    public function obter(string $id): DossierDto
    {
        return Comum::exigir($this->api->v1()->dossies()->byDossierId($id)->get()->wait(), 'a leitura do dossiê');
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
            fn (array $opcoes) => $item->get(new WithDossierItemRequestBuilderGetRequestConfiguration(null, $opcoes))->wait(),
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
        return Comum::exigir($this->api->v1()->dossieResultados()->byDos($id)->get()->wait(), 'o resultado do dossiê');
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
        return Comum::exigir($this->api->v1()->dossies()->byDossierId($id)->cancel()->post()->wait(), 'o cancelamento do dossiê');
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
