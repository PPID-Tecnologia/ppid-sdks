using System.Text.Json.Serialization;

namespace Ppid.Sdk.Nucleo;

/// <summary>
/// Partes internas que as fachadas de produto reaproveitam (não fazem parte da API estável).
/// Não guarda chave nem token além do <see cref="ProvedorToken"/>, cujo <c>ToString</c> não revela nada.
/// </summary>
internal sealed class NucleoInterno
{
    /// <summary>URL base sem barra final.</summary>
    public string UrlBase { get; }

    /// <summary>Tempo máximo de cada tentativa até os cabeçalhos da resposta.</summary>
    public TimeSpan Timeout { get; }

    /// <summary>Retentativas além da primeira tentativa.</summary>
    public int MaxRetentativas { get; }

    /// <summary>Relógio em uso.</summary>
    public IRelogio Relogio { get; }

    /// <summary>Pode ser nulo.</summary>
    public IPpidLogger? Logger { get; }

    /// <summary>Provedor do token de 60 s.</summary>
    [JsonIgnore]
    public ProvedorToken ProvedorToken { get; }

    /// <summary>Cliente HTTP com a cadeia completa (erro, idempotência, retentativa, token); usado nos PDFs em stream.</summary>
    [JsonIgnore]
    public HttpClient Http { get; }

    public NucleoInterno(string urlBase, TimeSpan timeout, int maxRetentativas, IRelogio relogio, IPpidLogger? logger,
        ProvedorToken provedorToken, HttpClient http)
    {
        UrlBase = urlBase;
        Timeout = timeout;
        MaxRetentativas = maxRetentativas;
        Relogio = relogio;
        Logger = logger;
        ProvedorToken = provedorToken;
        Http = http;
    }

    /// <inheritdoc />
    public override string ToString() =>
        $"NucleoInterno[urlBase={UrlBase}, timeout={Timeout}, maxRetentativas={MaxRetentativas}]";
}
