namespace Ppid.Sdk.Nucleo;

/// <summary>Utilidades sobre <see cref="HttpRequestMessage"/>, que o .NET não deixa enviar duas vezes.</summary>
internal static class Requisicao
{
    /// <summary>
    /// O corpo só pode ser enviado uma vez (stream sem tamanho conhecido, não rebobinável): não dá para repetir a requisição.
    /// </summary>
    public static bool CorpoDeUmaVez(HttpRequestMessage pedido) =>
        pedido.Content is { } c && c.Headers.ContentLength is null;

    /// <summary>Lê o corpo (repetível) para reenvio; nulo se não há corpo.</summary>
    public static async Task<byte[]?> LerCorpo(HttpRequestMessage pedido, CancellationToken ct) =>
        pedido.Content is null ? null : await pedido.Content.ReadAsByteArrayAsync(ct).ConfigureAwait(false);

    /// <summary>Cópia nova e enviável da requisição, com cabeçalhos, opções e o corpo já lido.</summary>
    public static HttpRequestMessage Clonar(HttpRequestMessage origem, byte[]? corpo)
    {
        var copia = new HttpRequestMessage(origem.Method, origem.RequestUri)
        {
            Version = origem.Version,
            VersionPolicy = origem.VersionPolicy,
        };
        foreach (var h in origem.Headers)
        {
            copia.Headers.TryAddWithoutValidation(h.Key, h.Value);
        }
        foreach (var o in origem.Options)
        {
            ((IDictionary<string, object?>)copia.Options)[o.Key] = o.Value;
        }
        if (corpo is not null)
        {
            copia.Content = new ByteArrayContent(corpo);
            foreach (var h in origem.Content!.Headers)
            {
                if (!string.Equals(h.Key, "Content-Length", StringComparison.OrdinalIgnoreCase))
                {
                    copia.Content.Headers.TryAddWithoutValidation(h.Key, h.Value);
                }
            }
        }
        return copia;
    }

    public static string Caminho(HttpRequestMessage pedido) => pedido.RequestUri?.AbsolutePath ?? "/";

    public static void Log(IPpidLogger? logger, string nivel, string evento, Dictionary<string, object?> dados) =>
        logger?.Log(nivel, evento, dados);
}
