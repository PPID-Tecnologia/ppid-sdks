<?php

declare(strict_types=1);

namespace Ppid\Sdk\Produtos;

use Ppid\Sdk\Gerado\Models\LivenessResultDto;
use Ppid\Sdk\Gerado\Models\OpenLivenessDto;
use Ppid\Sdk\Gerado\PpidApi;
use Ppid\Sdk\Gerado\V1\Liveness\Sessoes\Item\SessoesItemRequestBuilderGetRequestConfiguration;
use Ppid\Sdk\Gerado\V1\Liveness\Sessoes\SessoesRequestBuilderPostRequestConfiguration;
use Ppid\Sdk\Nucleo\NucleoInterno;
use Ppid\Sdk\PpidError;
use Ppid\Sdk\PpidTempoEsgotado;
use Psr\Http\Message\StreamInterface;

/**
 * Liveness ativa: o SDK abre a sessão e lê o resultado; a captura em si (token de captura) fica fora. Obtida por
 * `PpidClient::liveness()`.
 */
final class Liveness implements \JsonSerializable
{
    /** Folga sobre `expiraEm` no prazo padrão de {@see aguardar()}, em ms (30 s). */
    public const FOLGA_LIVENESS_MS = 30_000;

    /** Prazo padrão de {@see aguardar()} para sessão não aberta por este cliente, em ms (10 min). */
    public const PRAZO_LIVENESS_SEM_EXPIRACAO_MS = 600_000;

    /** Estados finais de `LivenessResultDto.estado` (contrato). */
    private const ESTADOS_FINAIS = ['aprovada', 'reprovada', 'inconclusiva', 'expirada', 'cancelada', 'falha_tecnica'];

    /** @var array<string, int> id da sessão aberta por este cliente ⇒ `expiraEm` em ms; vencidas saem a cada abertura */
    private array $expiracoes = [];

    private readonly IdsRecentes $recentes;

    /** @internal Criada pelo `PpidClient`. */
    public function __construct(private readonly PpidApi $api, private readonly NucleoInterno $interno)
    {
        $this->recentes = new IdsRecentes($interno->relogio);
    }

    /**
     * Abre a sessão e devolve só `id`, `captureUrl` e `expiraEm` (o token de captura nunca sai do SDK).
     *
     * @param string|null $returnUrl Para onde a página de captura volta (precisa estar na lista de URLs de retorno).
     * @param string|null $estiloId Estilo da página de captura criado no portal.
     * @param string|null $cenarioSandbox Só sandbox (`X-Sandbox-Scenario`).
     * @throws PpidError
     */
    public function abrirSessao(
        ?string $returnUrl = null,
        ?string $estiloId = null,
        ?bool $permitirPularCores = null,
        ?string $chaveIdempotencia = null,
        ?string $cenarioSandbox = null,
    ): SessaoLiveness {
        $corpo = new OpenLivenessDto();
        if ($returnUrl !== null) {
            $corpo->setReturnUrl($returnUrl);
        }
        if ($estiloId !== null) {
            $corpo->setEstiloId($estiloId);
        }
        if ($permitirPularCores !== null) {
            $corpo->setPermitirPularCores($permitirPularCores);
        }
        $config = new SessoesRequestBuilderPostRequestConfiguration(Comum::cabecalhosCriacao($chaveIdempotencia, $cenarioSandbox));
        $sessoes = $this->api->v1()->liveness()->sessoes();
        $sessao = Comum::exigir(Comum::esperar(static fn () => $sessoes->post($corpo, $config)->wait(), 'a abertura da sessão de liveness'), 'a abertura da sessão de liveness');
        $id = Comum::exigirId($sessao->getId(), 'a abertura da sessão de liveness');
        $captureUrl = Comum::exigirId($sessao->getCaptureUrl(), 'a abertura da sessão de liveness');
        $expiraEm = \DateTimeImmutable::createFromInterface(Comum::exigir($sessao->getExpiraEm(), 'a abertura da sessão de liveness'))
            ->setTimezone(new \DateTimeZone('UTC'));
        unset($sessao);
        $agora = $this->interno->relogio->agora();
        foreach ($this->expiracoes as $chave => $ate) {
            if ($ate + self::FOLGA_LIVENESS_MS < $agora) {
                unset($this->expiracoes[$chave]);
            }
        }
        $this->expiracoes[$id] = (int) $expiraEm->format('Uv');
        $this->recentes->registrar($id);
        return new SessaoLiveness($id, $captureUrl, $expiraEm);
    }

    /**
     * Lê a sessão. Logo depois da abertura por este cliente, espera até 15 s ela chegar ao KYC (404 é repetido).
     *
     * @throws PpidError
     */
    public function obter(string $id): LivenessResultDto
    {
        $item = $this->api->v1()->liveness()->sessoes()->byId($id);
        return Comum::exigir(
            Aguardar::lerDurantePropagacao(static fn () => Comum::esperar(static fn () => $item->get()->wait(), 'a leitura da sessão de liveness'), $this->recentes, $id, $this->interno->relogio),
            'a leitura da sessão de liveness',
        );
    }

    /**
     * Espera um estado final (inclusive `expirada`, que volta na hora em que o servidor a marca).
     *
     * @param int|null $prazoMs Padrão: até `expiraEm` + 30 s (sessão aberta por este cliente) ou 10 min (sessão
     *        desconhecida).
     * @throws PpidTempoEsgotado
     * @throws PpidError
     */
    public function aguardar(string $id, ?int $prazoMs = null): LivenessResultDto
    {
        $relogio = $this->interno->relogio;
        $expiraEm = $this->expiracoes[$id] ?? null;
        $prazo = $prazoMs ?? ($expiraEm !== null ? max(0, $expiraEm - $relogio->agora()) + self::FOLGA_LIVENESS_MS : self::PRAZO_LIVENESS_SEM_EXPIRACAO_MS);
        $item = $this->api->v1()->liveness()->sessoes()->byId($id);
        return Aguardar::executar(
            static fn (array $opcoes) => Comum::esperar(static fn () => $item->get(new SessoesItemRequestBuilderGetRequestConfiguration(null, $opcoes))->wait(), 'a leitura da sessão de liveness'),
            static fn (LivenessResultDto $resultado) => in_array($resultado->getEstado()?->value(), self::ESTADOS_FINAIS, true),
            $prazo,
            $id,
            $relogio,
            'a sessão de liveness',
            fn () => $this->recentes->limite($id),
        );
    }

    /**
     * Relatório em PDF, em stream (o `timeoutMs` vale só até os cabeçalhos).
     *
     * @throws PpidError
     */
    public function relatorioPdf(string $id): StreamInterface
    {
        return Comum::baixarPdf($this->interno, ['v1', 'liveness', 'sessoes', $id, 'relatorio.pdf']);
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
