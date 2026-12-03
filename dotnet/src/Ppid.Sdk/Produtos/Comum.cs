using Microsoft.Kiota.Abstractions;
using Ppid.Sdk.Nucleo;

namespace Ppid.Sdk.Produtos;

/// <summary>Utilidades das fachadas de produto.</summary>
internal static class Comum
{
    /// <summary>Põe <c>Idempotency-Key</c> e <c>X-Sandbox-Scenario</c> na criação, quando informados.</summary>
    public static void CabecalhosCriacao(RequestHeaders cabecalhos, string? chaveIdempotencia, string? cenarioSandbox)
    {
        if (!string.IsNullOrEmpty(chaveIdempotencia))
        {
            cabecalhos.Add("Idempotency-Key", chaveIdempotencia);
        }
        if (!string.IsNullOrEmpty(cenarioSandbox))
        {
            cabecalhos.Add("X-Sandbox-Scenario", cenarioSandbox);
        }
    }

    /// <summary>Corpo vazio onde a API devia devolver conteúdo.</summary>
    public static T Exigir<T>(T? valor, string operacao) where T : class =>
        valor ?? throw new PpidError(0, "RESPOSTA_VAZIA", "Resposta vazia",
            $"A API não devolveu corpo em {operacao}.", false);

    /// <summary>Texto não vazio, ou erro de resposta inválida.</summary>
    public static string ExigirId(string? valor, string operacao) =>
        string.IsNullOrEmpty(valor)
            ? throw new PpidError(0, "RESPOSTA_INVALIDA", "Resposta inválida",
                $"A API não devolveu o id em {operacao}.", false)
            : valor;

    /// <summary>
    /// Baixa um PDF pela cadeia completa (erro, idempotência, retentativa, token) e devolve o corpo em stream; quem
    /// chama descarta o stream. O prazo por tentativa vale só até os cabeçalhos: um PDF que chega devagar enquanto o
    /// chamador lê não é cortado.
    /// </summary>
    public static async Task<Stream> BaixarPdf(NucleoInterno interno, string[] segmentos, CancellationToken ct)
    {
        var url = interno.UrlBase + "/" + string.Join('/', segmentos.Select(Uri.EscapeDataString));
        using var pedido = new HttpRequestMessage(HttpMethod.Get, url);
        pedido.Headers.TryAddWithoutValidation("Accept", "application/pdf");
        // ResponseHeadersRead: a resposta não é lida inteira para a memória.
        var resposta = await interno.Http.SendAsync(pedido, HttpCompletionOption.ResponseHeadersRead, ct).ConfigureAwait(false);
        try
        {
            return await resposta.Content.ReadAsStreamAsync(ct).ConfigureAwait(false);
        }
        catch
        {
            resposta.Dispose();
            throw;
        }
    }
}
