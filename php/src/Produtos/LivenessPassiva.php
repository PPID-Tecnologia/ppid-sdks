<?php

declare(strict_types=1);

namespace Ppid\Sdk\Produtos;

use GuzzleHttp\Psr7\Utils;
use Ppid\Sdk\Gerado\Models\LivenessPassivaEnvioDto;
use Ppid\Sdk\Gerado\Models\LivenessPassivaEnvioDto_modo;
use Ppid\Sdk\Gerado\Models\LivenessPassivaResultadoDto;
use Ppid\Sdk\Gerado\Models\OpenLivenessPassivaDto;
use Ppid\Sdk\Gerado\PpidApi;
use Ppid\Sdk\Gerado\V1\LivenessPassiva\Item\Imagem\ImagemRequestBuilderPostRequestConfiguration;
use Ppid\Sdk\Gerado\V1\LivenessPassiva\Item\LivenessPassivaItemRequestBuilderGetRequestConfiguration;
use Ppid\Sdk\Gerado\V1\LivenessPassiva\LivenessPassivaRequestBuilderPostRequestConfiguration;
use Ppid\Sdk\Nucleo\NucleoInterno;
use Ppid\Sdk\PpidError;
use Ppid\Sdk\PpidTempoEsgotado;

/** Liveness passiva: uma foto, um desfecho. Obtida por `PpidClient::livenessPassiva()`. */
final class LivenessPassiva implements \JsonSerializable
{
    /** Prazo padrão da espera pelo resultado, em ms (60 s). */
    public const PRAZO_LIVENESS_PASSIVA_MS = 60_000;

    /** Folga sobre `expiraEm` no prazo padrão de {@see aguardar()} para captura aberta por este cliente, em ms (30 s). */
    public const FOLGA_LIVENESS_PASSIVA_MS = 30_000;

    /** @var array<string, int> id da operação aberta por {@see abrirCaptura()} ⇒ `expiraEm` em ms; vencidas saem a cada abertura */
    private array $expiracoes = [];

    private readonly IdsRecentes $recentes;

    /** @internal Criada pelo `PpidClient`. */
    public function __construct(private readonly PpidApi $api, private readonly NucleoInterno $interno)
    {
        $this->recentes = new IdsRecentes($interno->relogio);
    }

    /**
     * Abre a operação para a página hospedada e devolve só `id`, `captureUrl` e `expiraEm`: a pessoa faz a captura e a
     * página envia as imagens. O `uploadToken` e o token de captura nunca saem do SDK.
     *
     * @param string|null $returnUrl Para onde a página de captura volta (precisa estar na lista de URLs de retorno).
     * @param string|null $estiloId Estilo da página de captura criado no portal.
     * @param string|null $chaveIdempotencia Repetir com a mesma chave devolve a mesma operação. Sem ela o SDK gera uma.
     * @param string|null $cenarioSandbox Só sandbox (`X-Sandbox-Scenario`), ex.: `aprovada`.
     * @throws PpidError
     */
    public function abrirCaptura(
        ?string $returnUrl = null,
        ?string $estiloId = null,
        ?string $chaveIdempotencia = null,
        ?string $cenarioSandbox = null,
    ): CapturaLivenessPassiva {
        $corpo = new OpenLivenessPassivaDto();
        if ($returnUrl !== null) {
            $corpo->setReturnUrl($returnUrl);
        }
        if ($estiloId !== null) {
            $corpo->setEstiloId($estiloId);
        }
        $config = new LivenessPassivaRequestBuilderPostRequestConfiguration(Comum::cabecalhosCriacao($chaveIdempotencia, $cenarioSandbox));
        $passiva = $this->api->v1()->livenessPassiva();
        $operacao = Comum::exigir(
            Comum::esperar(static fn () => $passiva->post($corpo, $config)->wait(), 'a abertura da liveness passiva'),
            'a abertura da liveness passiva',
        );
        $id = Comum::exigirId($operacao->getId(), 'a abertura da liveness passiva');
        $captureUrl = Comum::exigirId($operacao->getCaptureUrl(), 'a abertura da liveness passiva');
        $expiraEm = \DateTimeImmutable::createFromInterface(Comum::exigir($operacao->getExpiraEm(), 'a abertura da liveness passiva'))
            ->setTimezone(new \DateTimeZone('UTC'));
        // Os tokens (upload e captura) ficam só na resposta, descartada aqui.
        unset($operacao);
        $agora = $this->interno->relogio->agora();
        foreach ($this->expiracoes as $chave => $ate) {
            if ($ate + self::FOLGA_LIVENESS_PASSIVA_MS < $agora) {
                unset($this->expiracoes[$chave]);
            }
        }
        $this->expiracoes[$id] = (int) $expiraEm->format('Uv');
        $this->recentes->registrar($id);
        return new CapturaLivenessPassiva($id, $captureUrl, $expiraEm);
    }

    /**
     * Abre a operação, envia a foto com o `uploadToken` da abertura e espera `estado: concluida`.
     *
     * @param Imagem|string $imagem Foto do rosto: {@see Imagem::deBytes()} ou texto base64 (aceita data URL).
     * @param string|null $modo `sincrono` (padrão do servidor) ou `assincrono`.
     * @param string|null $chaveIdempotencia Repetir com a mesma chave devolve a mesma operação. Sem ela o SDK gera uma.
     * @param string|null $cenarioSandbox Só sandbox (`X-Sandbox-Scenario`), ex.: `aprovada`.
     * @param int|null $prazoMs Prazo da espera pelo resultado, em ms. Padrão 60000 (60 s). A espera pela operação
     *        chegar ao KYC no envio da imagem dura o menor entre este prazo e 15 s.
     * @throws PpidTempoEsgotado
     * @throws PpidError `IMAGEM_INVALIDA` ou `MODO_INVALIDO` antes de qualquer chamada; `RESPOSTA_INVALIDA` se a resposta
     *         trouxer um valor que esta versão do SDK não conhece; ou o erro da API
     */
    public function verificar(
        Imagem|string $imagem,
        ?string $modo = null,
        ?string $chaveIdempotencia = null,
        ?string $cenarioSandbox = null,
        ?int $prazoMs = null,
    ): LivenessPassivaResultadoDto {
        $envio = new LivenessPassivaEnvioDto();
        $envio->setImagem(Utils::streamFor(Imagem::de($imagem, 'imagem')->base64()));
        if ($modo !== null) {
            // Conferido aqui, antes da rede: o enum do Kiota aceitaria também combinações como `sincrono,assincrono`.
            if (!in_array($modo, [LivenessPassivaEnvioDto_modo::SINCRONO, LivenessPassivaEnvioDto_modo::ASSINCRONO], true)) {
                throw new PpidError(0, 'MODO_INVALIDO', 'Modo inválido', 'O modo da liveness passiva deve ser sincrono ou assincrono.', false);
            }
            $envio->setModo(new LivenessPassivaEnvioDto_modo($modo));
        }

        $passiva = $this->api->v1()->livenessPassiva();
        $configAbertura = new LivenessPassivaRequestBuilderPostRequestConfiguration(Comum::cabecalhosCriacao($chaveIdempotencia, $cenarioSandbox));
        $operacao = Comum::exigir(
            Comum::esperar(static fn () => $passiva->post(new OpenLivenessPassivaDto(), $configAbertura)->wait(), 'a abertura da liveness passiva'),
            'a abertura da liveness passiva',
        );
        $id = Comum::exigirId($operacao->getId(), 'a abertura da liveness passiva');
        $this->recentes->registrar($id);

        $relogio = $this->interno->relogio;
        $imagemDe = $passiva->byId($id)->imagem();
        // O uploadToken vive só nesta closure; nunca vai para log nem para erro.
        $enviar = (static function (string $uploadToken) use ($imagemDe, $envio): \Closure {
            return static fn () => Comum::esperar(
                static fn () => $imagemDe->post($envio, new ImagemRequestBuilderPostRequestConfiguration(['Authorization' => "Bearer $uploadToken"]))->wait(),
                'o envio da imagem da liveness passiva',
            );
        })(Comum::exigirId($operacao->getUploadToken(), 'a abertura da liveness passiva'));
        unset($operacao);
        // Esta rota está na lista de repetição segura: o núcleo repete sozinho se a resposta se perder. 409
        // OPERATION_NOT_READY (a operação ainda não chegou ao KYC) é repetido aqui, até o prazo (no máximo 15 s).
        Aguardar::repetirDurantePropagacao($enviar, Aguardar::naoPronta(...), Aguardar::limiteEnvio($relogio->agora(), $prazoMs), $relogio);
        return $this->aguardar($id, $prazoMs);
    }

    /**
     * Lê a operação. Logo depois da criação por este cliente, espera até 15 s ela chegar ao KYC (404 é repetido).
     *
     * @throws PpidError
     */
    public function obter(string $id): LivenessPassivaResultadoDto
    {
        $item = $this->api->v1()->livenessPassiva()->byId($id);
        return Comum::exigir(
            Aguardar::lerDurantePropagacao(static fn () => Comum::esperar(static fn () => $item->get()->wait(), 'a leitura da liveness passiva'), $this->recentes, $id, $this->interno->relogio),
            'a leitura da liveness passiva',
        );
    }

    /**
     * Espera `estado: concluida`.
     *
     * @param int|null $prazoMs Padrão: até `expiraEm` + 30 s (operação aberta por {@see abrirCaptura()} deste cliente)
     *        ou 60000 (60 s) nas demais.
     * @throws PpidTempoEsgotado
     * @throws PpidError
     */
    public function aguardar(string $id, ?int $prazoMs = null): LivenessPassivaResultadoDto
    {
        $relogio = $this->interno->relogio;
        $expiraEm = $this->expiracoes[$id] ?? null;
        $prazo = $prazoMs ?? ($expiraEm !== null ? max(0, $expiraEm - $relogio->agora()) + self::FOLGA_LIVENESS_PASSIVA_MS : self::PRAZO_LIVENESS_PASSIVA_MS);
        $item = $this->api->v1()->livenessPassiva()->byId($id);
        return Aguardar::executar(
            static fn (array $opcoes) => Comum::esperar(static fn () => $item->get(new LivenessPassivaItemRequestBuilderGetRequestConfiguration(null, $opcoes))->wait(), 'a leitura da liveness passiva'),
            static fn (LivenessPassivaResultadoDto $resultado) => $resultado->getEstado()?->value() === 'concluida',
            $prazo,
            $id,
            $relogio,
            'a liveness passiva',
            fn () => $this->recentes->limite($id),
        );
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
