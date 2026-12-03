using Ppid.Sdk.Gerado;
using Ppid.Sdk.Gerado.Models;
using Ppid.Sdk.Nucleo;
using static Ppid.Sdk.Produtos.Comum;

namespace Ppid.Sdk.Produtos;

/// <summary>Parâmetros de <see cref="Facematch.VerificarAsync"/>.</summary>
public sealed class VerificarFacematchParametros
{
    /// <summary>Foto do documento: <c>byte[]</c> ou texto base64 (convertidos por <see cref="Imagem"/>).</summary>
    public required Imagem Documento { get; init; }

    /// <summary>Selfie. Obrigatória sem <see cref="LivenessSessionId"/>; com ele, proibida.</summary>
    public Imagem? Selfie { get; init; }

    /// <summary>Liveness aprovada cuja selfie é comparada com o documento.</summary>
    public string? LivenessSessionId { get; init; }

    /// <summary>Chave de idempotência; ausente, o SDK gera uma.</summary>
    public string? ChaveIdempotencia { get; init; }

    /// <summary>Só sandbox (<c>X-Sandbox-Scenario</c>), ex.: <c>match</c>.</summary>
    public string? CenarioSandbox { get; init; }

    /// <summary>Prazo da espera pelo resultado. Padrão 60 s.</summary>
    public TimeSpan? Prazo { get; init; }

    /// <inheritdoc />
    public override string ToString() => "VerificarFacematchParametros";
}

/// <summary>FaceMatch: documento contra selfie (ou contra uma Liveness aprovada). Seguro para várias threads.</summary>
public sealed class Facematch
{
    /// <summary>Prazo padrão do <c>AguardarAsync</c>.</summary>
    public static readonly TimeSpan PrazoPadrao = TimeSpan.FromSeconds(60);

    private readonly PpidApi _api;
    private readonly NucleoInterno _interno;

    internal Facematch(PpidApi api, NucleoInterno interno)
    {
        _api = api;
        _interno = interno;
    }

    /// <summary>Falha sem resposta do servidor (conexão caída ou tempo): o envio pode ou não ter chegado.</summary>
    private static bool SemResposta(PpidError erro) =>
        erro.Status == 0 && erro.Code is "FALHA_DE_REDE" or "TEMPO_ESGOTADO";

    /// <summary>Abre a operação, envia as imagens e espera <c>estado: concluida</c>.</summary>
    public async Task<FacematchResultDto> VerificarAsync(VerificarFacematchParametros parametros, CancellationToken ct = default)
    {
        ArgumentNullException.ThrowIfNull(parametros);
        var documento = parametros.Documento ?? throw new PpidError(0, "IMAGEM_INVALIDA", "Imagem inválida",
            "O campo documento não foi informado.", false);
        var imagens = new FacematchImagesDto { Documento = documento.BytesInternos, Selfie = parametros.Selfie?.BytesInternos };
        var abrir = new OpenFacematchDto();
        if (!string.IsNullOrEmpty(parametros.LivenessSessionId))
        {
            abrir.LivenessSessionId = parametros.LivenessSessionId;
        }
        var operacao = Exigir(await _api.V1.Facematch.PostAsync(abrir,
            cfg => CabecalhosCriacao(cfg.Headers, parametros.ChaveIdempotencia, parametros.CenarioSandbox), ct)
            .ConfigureAwait(false), "a abertura do FaceMatch");
        var id = ExigirId(operacao.Id, "a abertura do FaceMatch");
        // O uploadToken vive só aqui, nesta variável local.
        var uploadToken = ExigirId(operacao.UploadToken, "a abertura do FaceMatch");

        try
        {
            await Enviar(id, imagens, uploadToken, ct).ConfigureAwait(false);
        }
        catch (PpidError erro) when (SemResposta(erro))
        {
            // Resposta perdida: o núcleo não repete POST sem chave, então repetimos uma vez aqui.
            try
            {
                await Enviar(id, imagens, uploadToken, ct).ConfigureAwait(false);
            }
            catch (PpidError repeticao) when (repeticao is { Status: 409, Code: "OPERATION_NOT_OPEN" })
            {
                // O primeiro envio chegou: se a operação já saiu de "aberta", seguimos aguardando.
                var atual = await ObterAsync(id, ct).ConfigureAwait(false);
                if (atual.Estado == FacematchResultDto_estado.Aberta)
                {
                    throw;
                }
            }
        }
        return await AguardarAsync(id, new OpcoesAguardar { Prazo = parametros.Prazo }, ct).ConfigureAwait(false);
    }

    private Task Enviar(string id, FacematchImagesDto imagens, string uploadToken, CancellationToken ct) =>
        _api.V1.Facematch[id].Imagens.PostAsync(imagens, cfg => cfg.Headers.Add("Authorization", "Bearer " + uploadToken), ct);

    /// <summary>Lê o resultado do FaceMatch.</summary>
    public async Task<FacematchResultDto> ObterAsync(string id, CancellationToken ct = default) =>
        Exigir(await _api.V1.Facematch[id].GetAsync(cancellationToken: ct).ConfigureAwait(false), "a leitura do FaceMatch");

    /// <summary>Espera <c>estado: concluida</c>. Prazo padrão 60 s; esgotado ⇒ <see cref="PpidTempoEsgotado"/> com o id.</summary>
    public Task<FacematchResultDto> AguardarAsync(string id, OpcoesAguardar? opcoes = null, CancellationToken ct = default) =>
        Aguardar.Executar<FacematchResultDto>(
            (inspecao, token) => _api.V1.Facematch[id].GetAsync(cfg => cfg.Options.Add(inspecao), token),
            r => r.Estado == FacematchResultDto_estado.Concluida,
            opcoes?.Prazo ?? PrazoPadrao, id, _interno.Relogio, "o FaceMatch", ct);

    /// <summary>
    /// Relatório em PDF, em stream (o prazo por tentativa vale só até os cabeçalhos). Quem chama descarta o stream.
    /// </summary>
    public Task<Stream> RelatorioPdfAsync(string id, CancellationToken ct = default) =>
        BaixarPdf(_interno, new[] { "v1", "facematch", id, "relatorio.pdf" }, ct);

    /// <inheritdoc />
    public override string ToString() => "Facematch";
}
