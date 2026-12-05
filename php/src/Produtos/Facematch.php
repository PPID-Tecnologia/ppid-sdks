<?php

declare(strict_types=1);

namespace Ppid\Sdk\Produtos;

use GuzzleHttp\Psr7\Utils;
use Ppid\Sdk\Gerado\Models\FacematchImagesDto;
use Ppid\Sdk\Gerado\Models\FacematchResultDto;
use Ppid\Sdk\Gerado\Models\OpenFacematchDto;
use Ppid\Sdk\Gerado\PpidApi;
use Ppid\Sdk\Gerado\V1\Facematch\FacematchRequestBuilderPostRequestConfiguration;
use Ppid\Sdk\Gerado\V1\Facematch\Item\FacematchItemRequestBuilderGetRequestConfiguration;
use Ppid\Sdk\Gerado\V1\Facematch\Item\Imagens\ImagensRequestBuilderPostRequestConfiguration;
use Ppid\Sdk\Nucleo\NucleoInterno;
use Ppid\Sdk\PpidError;
use Ppid\Sdk\PpidTempoEsgotado;
use Psr\Http\Message\StreamInterface;

/** FaceMatch: documento contra selfie (ou contra uma Liveness aprovada). Obtida por `PpidClient::facematch()`. */
final class Facematch implements \JsonSerializable
{
    /** Prazo padrão da espera pelo resultado, em ms (60 s). */
    public const PRAZO_FACEMATCH_MS = 60_000;

    private readonly IdsRecentes $recentes;

    /** @internal Criada pelo `PpidClient`. */
    public function __construct(private readonly PpidApi $api, private readonly NucleoInterno $interno)
    {
        $this->recentes = new IdsRecentes($interno->relogio);
    }

    /**
     * Abre a operação, envia as imagens com o `uploadToken` da abertura e espera `estado: concluida`.
     *
     * @param Imagem|string $documento Foto do documento: {@see Imagem::deBytes()} ou texto base64 (aceita data URL).
     * @param Imagem|string|null $selfie Selfie. Obrigatória sem `$livenessSessionId`; com ele, proibida.
     * @param string|null $livenessSessionId Liveness aprovada cuja selfie é comparada com o documento.
     * @param string|null $chaveIdempotencia Repetir com a mesma chave devolve a mesma operação. Sem ela o SDK gera uma.
     * @param string|null $cenarioSandbox Só sandbox (`X-Sandbox-Scenario`), ex.: `match`.
     * @param int|null $prazoMs Prazo da espera pelo resultado, em ms. Padrão 60000 (60 s). A espera pela operação
     *        chegar ao KYC no envio das imagens dura o menor entre este prazo e 15 s.
     * @throws PpidTempoEsgotado
     * @throws PpidError `IMAGEM_INVALIDA` antes de qualquer chamada; ou o erro da API
     */
    public function verificar(
        Imagem|string $documento,
        Imagem|string|null $selfie = null,
        ?string $livenessSessionId = null,
        ?string $chaveIdempotencia = null,
        ?string $cenarioSandbox = null,
        ?int $prazoMs = null,
    ): FacematchResultDto {
        $imagens = new FacematchImagesDto();
        $imagens->setDocumento(Utils::streamFor(Imagem::de($documento, 'documento')->base64()));
        if ($selfie !== null) {
            $imagens->setSelfie(Utils::streamFor(Imagem::de($selfie, 'selfie')->base64()));
        }
        $abrir = new OpenFacematchDto();
        if ($livenessSessionId !== null && $livenessSessionId !== '') {
            $abrir->setLivenessSessionId($livenessSessionId);
        }

        $facematch = $this->api->v1()->facematch();
        $configAbertura = new FacematchRequestBuilderPostRequestConfiguration(Comum::cabecalhosCriacao($chaveIdempotencia, $cenarioSandbox));
        $operacao = Comum::exigir(
            Comum::esperar(static fn () => $facematch->post($abrir, $configAbertura)->wait(), 'a abertura do FaceMatch'),
            'a abertura do FaceMatch',
        );
        $id = Comum::exigirId($operacao->getId(), 'a abertura do FaceMatch');
        $this->recentes->registrar($id);

        $relogio = $this->interno->relogio;
        $imagensDe = $facematch->byId($id)->imagens();
        // O uploadToken vive só nesta closure; nunca vai para log nem para erro.
        $enviarUmaVez = (static function (string $uploadToken) use ($imagensDe, $imagens): \Closure {
            return static fn () => Comum::esperar(
                static fn () => $imagensDe->post($imagens, new ImagensRequestBuilderPostRequestConfiguration(['Authorization' => "Bearer $uploadToken"]))->wait(),
                'o envio das imagens do FaceMatch',
            );
        })(Comum::exigirId($operacao->getUploadToken(), 'a abertura do FaceMatch'));
        unset($operacao);
        // 409 OPERATION_NOT_READY: a operação ainda não chegou ao KYC e o envio não foi aceito; repete até o prazo (no
        // máximo 15 s).
        $limite = Aguardar::limiteEnvio($relogio->agora(), $prazoMs);
        $enviar = static fn () => Aguardar::repetirDurantePropagacao($enviarUmaVez, Aguardar::naoPronta(...), $limite, $relogio);
        try {
            $enviar();
        } catch (PpidError $erro) {
            if (!self::semResposta($erro)) {
                throw $erro;
            }
            // Resposta perdida: o núcleo não repete POST sem chave, então repetimos uma vez aqui.
            try {
                $enviar();
            } catch (PpidError $repeticao) {
                $jaRecebido = $repeticao->status === 409 && $repeticao->code === 'OPERATION_NOT_OPEN';
                if (!$jaRecebido) {
                    throw $repeticao;
                }
                if ($this->obter($id)->getEstado()?->value() === 'aberta') {
                    throw $repeticao;
                }
            }
        }
        return $this->aguardar($id, $prazoMs);
    }

    /**
     * Lê a operação. Logo depois da criação por este cliente, espera até 15 s ela chegar ao KYC (404 é repetido).
     *
     * @throws PpidError
     */
    public function obter(string $id): FacematchResultDto
    {
        $item = $this->api->v1()->facematch()->byId($id);
        return Comum::exigir(
            Aguardar::lerDurantePropagacao(static fn () => Comum::esperar(static fn () => $item->get()->wait(), 'a leitura do FaceMatch'), $this->recentes, $id, $this->interno->relogio),
            'a leitura do FaceMatch',
        );
    }

    /**
     * Espera `estado: concluida`.
     *
     * @param int|null $prazoMs Padrão 60000 (60 s).
     * @throws PpidTempoEsgotado
     * @throws PpidError
     */
    public function aguardar(string $id, ?int $prazoMs = null): FacematchResultDto
    {
        $item = $this->api->v1()->facematch()->byId($id);
        return Aguardar::executar(
            static fn (array $opcoes) => Comum::esperar(static fn () => $item->get(new FacematchItemRequestBuilderGetRequestConfiguration(null, $opcoes))->wait(), 'a leitura do FaceMatch'),
            static fn (FacematchResultDto $resultado) => $resultado->getEstado()?->value() === 'concluida',
            $prazoMs ?? self::PRAZO_FACEMATCH_MS,
            $id,
            $this->interno->relogio,
            'o FaceMatch',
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
        return Comum::baixarPdf($this->interno, ['v1', 'facematch', $id, 'relatorio.pdf']);
    }

    /** Falha sem resposta do servidor (conexão caída ou tempo): o envio pode ou não ter chegado. */
    private static function semResposta(PpidError $erro): bool
    {
        return $erro->status === 0 && ($erro->code === 'FALHA_DE_REDE' || $erro->code === 'TEMPO_ESGOTADO');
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
