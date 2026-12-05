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

    private readonly IdsRecentes $recentes;

    /** @internal Criada pelo `PpidClient`. */
    public function __construct(private readonly PpidApi $api, private readonly NucleoInterno $interno)
    {
        $this->recentes = new IdsRecentes($interno->relogio);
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
     * @throws PpidError `IMAGEM_INVALIDA` antes de qualquer chamada; ou o erro da API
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
            $envio->setModo(new LivenessPassivaEnvioDto_modo($modo));
        }

        $passiva = $this->api->v1()->livenessPassiva();
        $operacao = Comum::exigir(
            $passiva->post(new OpenLivenessPassivaDto(), new LivenessPassivaRequestBuilderPostRequestConfiguration(Comum::cabecalhosCriacao($chaveIdempotencia, $cenarioSandbox)))->wait(),
            'a abertura da liveness passiva',
        );
        $id = Comum::exigirId($operacao->getId(), 'a abertura da liveness passiva');
        $this->recentes->registrar($id);

        $relogio = $this->interno->relogio;
        $imagemDe = $passiva->byId($id)->imagem();
        // O uploadToken vive só nesta closure; nunca vai para log nem para erro.
        $enviar = (static function (string $uploadToken) use ($imagemDe, $envio): \Closure {
            return static fn () => $imagemDe->post($envio, new ImagemRequestBuilderPostRequestConfiguration(['Authorization' => "Bearer $uploadToken"]))->wait();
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
            Aguardar::lerDurantePropagacao(static fn () => $item->get()->wait(), $this->recentes, $id, $this->interno->relogio),
            'a leitura da liveness passiva',
        );
    }

    /**
     * Espera `estado: concluida`.
     *
     * @param int|null $prazoMs Padrão 60000 (60 s).
     * @throws PpidTempoEsgotado
     * @throws PpidError
     */
    public function aguardar(string $id, ?int $prazoMs = null): LivenessPassivaResultadoDto
    {
        $item = $this->api->v1()->livenessPassiva()->byId($id);
        return Aguardar::executar(
            static fn (array $opcoes) => $item->get(new LivenessPassivaItemRequestBuilderGetRequestConfiguration(null, $opcoes))->wait(),
            static fn (LivenessPassivaResultadoDto $resultado) => $resultado->getEstado()?->value() === 'concluida',
            $prazoMs ?? self::PRAZO_LIVENESS_PASSIVA_MS,
            $id,
            $this->interno->relogio,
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
