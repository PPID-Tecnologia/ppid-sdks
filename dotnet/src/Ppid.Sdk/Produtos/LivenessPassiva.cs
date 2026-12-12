using System.Collections.Concurrent;
using Ppid.Sdk.Gerado;
using Ppid.Sdk.Gerado.Models;
using Ppid.Sdk.Nucleo;
using static Ppid.Sdk.Produtos.Comum;

namespace Ppid.Sdk.Produtos;

/// <summary>Modo do envio da liveness passiva.</summary>
public enum ModoLivenessPassiva
{
    /// <summary>200 com o resultado se o desfecho sai dentro da espera do servidor, senão 202.</summary>
    Sincrono,

    /// <summary>202 e o processamento continua; o SDK espera pelo resultado.</summary>
    Assincrono,
}

/// <summary>Parâmetros de <see cref="LivenessPassiva.VerificarAsync"/>.</summary>
public sealed class VerificarLivenessPassivaParametros
{
    /// <summary>Foto do rosto: <c>byte[]</c> ou texto base64 (convertidos por <see cref="Imagem"/>).</summary>
    public required Imagem Imagem { get; init; }

    /// <summary>Sem modo, vale o padrão do servidor (síncrono).</summary>
    public ModoLivenessPassiva? Modo { get; init; }

    /// <summary>Chave de idempotência; ausente, o SDK gera uma.</summary>
    public string? ChaveIdempotencia { get; init; }

    /// <summary>Só sandbox (<c>X-Sandbox-Scenario</c>), ex.: <c>aprovada</c>.</summary>
    public string? CenarioSandbox { get; init; }

    /// <summary>Prazo da espera pelo resultado. Padrão 60 s.</summary>
    public TimeSpan? Prazo { get; init; }

    /// <inheritdoc />
    public override string ToString() => "VerificarLivenessPassivaParametros";
}

/// <summary>Parâmetros de <see cref="LivenessPassiva.AbrirCapturaAsync"/>; todos opcionais.</summary>
public sealed class AbrirCapturaLivenessPassivaParametros
{
    /// <summary>Para onde a página de captura volta (precisa estar na lista de URLs de retorno do Cliente).</summary>
    public string? ReturnUrl { get; init; }

    /// <summary>Estilo da página de captura criado no portal.</summary>
    public string? EstiloId { get; init; }

    /// <summary>Chave de idempotência; ausente, o SDK gera uma.</summary>
    public string? ChaveIdempotencia { get; init; }

    /// <summary>Só sandbox (<c>X-Sandbox-Scenario</c>), ex.: <c>aprovada</c>.</summary>
    public string? CenarioSandbox { get; init; }

    /// <inheritdoc />
    public override string ToString() => "AbrirCapturaLivenessPassivaParametros";
}

/// <summary>
/// Liveness passiva aberta para a página hospedada: a pessoa abre <see cref="CaptureUrl"/> (no navegador ou no SDK de
/// captura). Não carrega o token de envio nem o token de captura.
/// </summary>
public sealed class CapturaLivenessPassiva
{
    /// <summary>Id da operação.</summary>
    public string Id { get; }

    /// <summary>Endereço da página de captura.</summary>
    public string CaptureUrl { get; }

    /// <summary>Instante em que a operação expira.</summary>
    public DateTimeOffset ExpiraEm { get; }

    /// <summary>Cria a captura.</summary>
    public CapturaLivenessPassiva(string id, string captureUrl, DateTimeOffset expiraEm)
    {
        Id = id;
        CaptureUrl = captureUrl;
        ExpiraEm = expiraEm;
    }

    /// <inheritdoc />
    public override string ToString() => $"CapturaLivenessPassiva[id={Id}]";
}

/// <summary>Liveness passiva: uma foto, um veredito. Seguro para várias threads.</summary>
public sealed class LivenessPassiva
{
    /// <summary>Prazo padrão do <c>AguardarAsync</c> de uma operação que não foi aberta por <c>AbrirCapturaAsync</c> deste cliente.</summary>
    public static readonly TimeSpan PrazoPadrao = TimeSpan.FromSeconds(60);

    /// <summary>Folga depois de <c>ExpiraEm</c> no prazo padrão do <c>AguardarAsync</c> de uma captura aberta por este cliente.</summary>
    public static readonly TimeSpan FolgaExpiracao = TimeSpan.FromSeconds(30);

    private readonly PpidApi _api;
    private readonly NucleoInterno _interno;

    // id da operação aberta por AbrirCapturaAsync → expiraEm em ms; entradas vencidas saem a cada abertura.
    private readonly ConcurrentDictionary<string, long> _expiracoes = new();

    // Ids criados por este cliente, para esperar a operação chegar ao KYC logo depois da criação.
    private readonly Propagacao.Recentes _recentes;

    internal LivenessPassiva(PpidApi api, NucleoInterno interno)
    {
        _api = api;
        _interno = interno;
        _recentes = new Propagacao.Recentes(interno.Relogio);
    }

    /// <summary>
    /// Abre a operação para a página hospedada e devolve só <c>Id</c>, <c>CaptureUrl</c> e <c>ExpiraEm</c>: a pessoa faz
    /// a captura e a página envia a imagem. O token de envio e o token de captura nunca saem do SDK.
    /// </summary>
    public async Task<CapturaLivenessPassiva> AbrirCapturaAsync(AbrirCapturaLivenessPassivaParametros? parametros = null,
        CancellationToken ct = default)
    {
        parametros ??= new AbrirCapturaLivenessPassivaParametros();
        var corpo = new OpenLivenessPassivaDto();
        if (parametros.ReturnUrl is not null)
        {
            corpo.ReturnUrl = parametros.ReturnUrl;
        }
        if (parametros.EstiloId is not null)
        {
            corpo.EstiloId = parametros.EstiloId;
        }
        var operacao = Exigir(await _api.V1.LivenessPassiva.PostAsync(corpo,
            cfg => CabecalhosCriacao(cfg.Headers, parametros.ChaveIdempotencia, parametros.CenarioSandbox), ct)
            .ConfigureAwait(false), "a abertura da liveness passiva");
        var id = ExigirId(operacao.Id, "a abertura da liveness passiva");
        var captureUrl = ExigirId(operacao.CaptureUrl, "a abertura da liveness passiva");
        var expiraEm = operacao.ExpiraEm ?? throw new PpidError(0, "RESPOSTA_INVALIDA", "Resposta inválida",
            "A API não devolveu expiraEm na abertura da liveness passiva.", false);
        var agora = _interno.Relogio.Agora();
        foreach (var (chave, ate) in _expiracoes)
        {
            if (ate + (long)FolgaExpiracao.TotalMilliseconds < agora)
            {
                _expiracoes.TryRemove(chave, out _);
            }
        }
        _expiracoes[id] = expiraEm.ToUnixTimeMilliseconds();
        _recentes.Registrar(id);
        return new CapturaLivenessPassiva(id, captureUrl, expiraEm);
    }

    /// <summary>Abre a operação, envia a foto e espera <c>estado: concluida</c>.</summary>
    public async Task<LivenessPassivaResultadoDto> VerificarAsync(VerificarLivenessPassivaParametros parametros,
        CancellationToken ct = default)
    {
        ArgumentNullException.ThrowIfNull(parametros);
        var imagem = parametros.Imagem ?? throw new PpidError(0, "IMAGEM_INVALIDA", "Imagem inválida",
            "O campo imagem não foi informado.", false);
        var envio = new LivenessPassivaEnvioDto { Imagem = imagem.BytesInternos };
        if (parametros.Modo is { } modo)
        {
            envio.Modo = modo == ModoLivenessPassiva.Sincrono
                ? LivenessPassivaEnvioDto_modo.Sincrono
                : LivenessPassivaEnvioDto_modo.Assincrono;
        }
        var operacao = Exigir(await _api.V1.LivenessPassiva.PostAsync(new OpenLivenessPassivaDto(),
            cfg => CabecalhosCriacao(cfg.Headers, parametros.ChaveIdempotencia, parametros.CenarioSandbox), ct)
            .ConfigureAwait(false), "a abertura da liveness passiva");
        var id = ExigirId(operacao.Id, "a abertura da liveness passiva");
        _recentes.Registrar(id);
        // O uploadToken vive só aqui, nesta variável local.
        var uploadToken = ExigirId(operacao.UploadToken, "a abertura da liveness passiva");
        // Esta rota está na lista de repetição segura: o núcleo repete sozinho se a resposta se perder. 409
        // OPERATION_NOT_READY (a operação ainda não chegou ao KYC) é repetido aqui, até o prazo (no máximo 15 s).
        var limiteEnvio = Propagacao.LimiteEnvio(_interno.Relogio.Agora(), parametros.Prazo);
        await Propagacao.Repetir(
            () => _api.V1.LivenessPassiva[id].Imagem.PostAsync(envio,
                cfg => cfg.Headers.Add("Authorization", "Bearer " + uploadToken), ct),
            Propagacao.NaoPronta, limiteEnvio, _interno.Relogio, ct).ConfigureAwait(false);
        return await AguardarAsync(id, new OpcoesAguardar { Prazo = parametros.Prazo }, ct).ConfigureAwait(false);
    }

    /// <summary>
    /// Lê o resultado. Logo depois da criação por este cliente, espera até 15 s a operação chegar ao KYC (404 é
    /// repetido).
    /// </summary>
    public async Task<LivenessPassivaResultadoDto> ObterAsync(string id, CancellationToken ct = default) =>
        Exigir(await Propagacao.Ler(() => _api.V1.LivenessPassiva[id].GetAsync(cancellationToken: ct), _recentes, id,
            _interno.Relogio, ct).ConfigureAwait(false), "a leitura da liveness passiva");

    /// <summary>
    /// Espera <c>estado: concluida</c>. Prazo padrão: <c>ExpiraEm</c> + 30 s numa operação aberta por
    /// <see cref="AbrirCapturaAsync"/> deste cliente; 60 s nas demais. Esgotado ⇒ <see cref="PpidTempoEsgotado"/> com o id.
    /// </summary>
    public Task<LivenessPassivaResultadoDto> AguardarAsync(string id, OpcoesAguardar? opcoes = null, CancellationToken ct = default)
    {
        var padrao = _expiracoes.TryGetValue(id, out var expiraEm)
            ? TimeSpan.FromMilliseconds(Math.Max(0, expiraEm - _interno.Relogio.Agora())) + FolgaExpiracao
            : PrazoPadrao;
        return Aguardar.Executar<LivenessPassivaResultadoDto>(
            (inspecao, token) => _api.V1.LivenessPassiva[id].GetAsync(cfg => cfg.Options.Add(inspecao), token),
            r => r.Estado == LivenessPassivaResultadoDto_estado.Concluida,
            opcoes?.Prazo ?? padrao, id, _interno.Relogio, "a liveness passiva", ct, () => _recentes.Limite(id));
    }

    /// <inheritdoc />
    public override string ToString() => "LivenessPassiva";
}
