using System.Globalization;
using System.Text.RegularExpressions;

namespace Ppid.Sdk.Nucleo;

/// <summary>Leitura do <c>Retry-After</c>, backoff e estados HTTP que valem retentativa.</summary>
internal static class RetryAfter
{
    /// <summary>Teto da espera pedida pelo servidor, para não travar o chamador por um <c>Retry-After</c> absurdo.</summary>
    public const long TetoRetryAfterMs = 60_000L;
    private const long BaseMs = 500L;
    private const long TetoBackoffMs = 8_000L;

    /// <summary>Estados HTTP que valem retentativa.</summary>
    public static readonly IReadOnlySet<int> EstadosRetentaveis = new HashSet<int> { 429, 502, 503, 504 };

    // IMF-fixdate (RFC 7231), ex.: Wed, 02 Dec 2026 12:00:05 GMT. Outros formatos de data são ignorados.
    private static readonly Regex ImfFixdate = new(
        @"^(Mon|Tue|Wed|Thu|Fri|Sat|Sun), \d{2} (Jan|Feb|Mar|Apr|May|Jun|Jul|Aug|Sep|Oct|Nov|Dec) \d{4} \d{2}:\d{2}:\d{2} GMT\z",
        RegexOptions.CultureInvariant);
    private static readonly Regex Segundos = new(@"^\d{1,9}\z", RegexOptions.CultureInvariant);

    /// <summary>
    /// Lê <c>Retry-After</c>: segundos inteiros ou data HTTP em IMF-fixdate. Devolve a espera em milissegundos,
    /// ou nulo se ausente ou ilegível. <paramref name="agoraMs"/> é a hora de referência para a data HTTP.
    /// </summary>
    public static long? Ler(string? valor, long agoraMs)
    {
        var texto = valor?.Trim();
        if (string.IsNullOrEmpty(texto))
        {
            return null;
        }
        if (Segundos.IsMatch(texto))
        {
            return Math.Min(long.Parse(texto, CultureInfo.InvariantCulture) * 1000L, TetoRetryAfterMs);
        }
        if (!ImfFixdate.IsMatch(texto))
        {
            return null;
        }
        if (!DateTimeOffset.TryParseExact(texto, "ddd, dd MMM yyyy HH:mm:ss 'GMT'", CultureInfo.InvariantCulture,
                DateTimeStyles.AssumeUniversal | DateTimeStyles.AdjustToUniversal, out var data))
        {
            return null;
        }
        return Math.Min(Math.Max(0L, data.ToUnixTimeMilliseconds() - agoraMs), TetoRetryAfterMs);
    }

    /// <summary>Backoff exponencial (base 500 ms, teto 8 s) com jitter de 50% a 100% do valor. <paramref name="retentativa"/> começa em 0.</summary>
    public static long BackoffMs(int retentativa, Func<double>? aleatorio = null)
    {
        var bruto = Math.Min(TetoBackoffMs, BaseMs * (1L << Math.Min(retentativa, 20)));
        var r = aleatorio is null ? Random.Shared.NextDouble() : aleatorio();
        return (long)Math.Round(bruto * (0.5 + r * 0.5), MidpointRounding.AwayFromZero);
    }

    /// <summary>Lê o <c>Retry-After</c> cru de uma resposta.</summary>
    public static long? De(HttpResponseMessage resposta, long agoraMs)
    {
        if (!resposta.Headers.TryGetValues("Retry-After", out var valores))
        {
            return null;
        }
        return Ler(valores.FirstOrDefault(), agoraMs);
    }
}
